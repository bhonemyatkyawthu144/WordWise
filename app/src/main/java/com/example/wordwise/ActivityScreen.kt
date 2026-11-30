package com.example.wordwise

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordwise.ui.theme.WordWiseTheme
import androidx.compose.runtime.LaunchedEffect
import com.example.wordwise.viewmodel.WordViewModel
import android.media.AudioManager
import android.media.ToneGenerator
import androidx.compose.runtime.DisposableEffect
import androidx.compose.foundation.clickable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(
    questionCount: Int,
    difficulty: String,
    soundEnabled: Boolean
) {

    val viewModel: WordViewModel = org.koin.androidx.compose.koinViewModel()

    val word = viewModel.word
    val errorMessage = viewModel.errorMessage
    val toneGenerator = remember {
        ToneGenerator(AudioManager.STREAM_NOTIFICATION, 80)
    }

    DisposableEffect(Unit) {
        onDispose {
            toneGenerator.release()
        }
    }

    val easyWords = listOf(
        "happy",
        "brave",
        "honest",
        "clever",
        "friendly",
        "quiet",
        "simple",
        "strong",
        "kind",
        "careful",
        "helpful",
        "polite",
        "bright",
        "calm",
        "quick"
    )

    val mediumWords = listOf(
        "curious",
        "generous",
        "confident",
        "ancient",
        "patient",
        "fragile",
        "enormous",
        "eager",
        "reliable",
        "cautious",
        "creative",
        "responsible",
        "ordinary",
        "determined",
        "comfortable"
    )

    val hardWords = listOf(
        "persistent",
        "reluctant",
        "significant",
        "ambitious",
        "accurate",
        "essential",
        "independent",
        "responsible",
        "conventional",
        "complex",
        "efficient",
        "consequence",
        "temporary",
        "substantial",
        "remarkable"
    )

    val allQuizWords = when (difficulty) {
        "Easy" -> easyWords
        "Hard" -> hardWords
        else -> mediumWords
    }

    val quizWords = allQuizWords.take(
        questionCount.coerceIn(5, allQuizWords.size)
    )

    var currentQuestion by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }

    LaunchedEffect(currentQuestion) {
        viewModel.loadWord(quizWords[currentQuestion])
    }

    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var answerSubmitted by remember { mutableStateOf(false) }

    val correctAnswer = word?.meanings
        ?.firstOrNull()
        ?.definitions
        ?.firstOrNull()
        ?.definition

    val wrongAnswersByWord = mapOf(
        "happy" to listOf(
            "Feeling worried about something.",
            "Being unable to make a decision.",
            "Having no interest in other people."
        ),
        "brave" to listOf(
            "Being afraid to face a difficult situation.",
            "Feeling tired after doing something.",
            "Avoiding something because it is easy."
        ),
        "honest" to listOf(
            "Being unwilling to tell the truth.",
            "Trying to hide important information.",
            "Changing a story to avoid responsibility."
        ),
        "clever" to listOf(
            "Having difficulty understanding simple ideas.",
            "Being unable to solve problems.",
            "Having little interest in learning."
        ),
        "friendly" to listOf(
            "Being unwilling to talk to others.",
            "Having a negative attitude toward people.",
            "Avoiding all social situations."
        ),
        "quiet" to listOf(
            "Making a lot of noise.",
            "Speaking very loudly.",
            "Being difficult to control."
        ),
        "simple" to listOf(
            "Being extremely complicated.",
            "Being difficult to understand.",
            "Containing many unnecessary parts."
        ),
        "strong" to listOf(
            "Having very little physical power.",
            "Being unable to carry heavy objects.",
            "Easily becoming damaged."
        ),
        "kind" to listOf(
            "Being unfriendly toward others.",
            "Refusing to help people.",
            "Treating people without respect."
        ),
        "careful" to listOf(
            "Doing things without thinking.",
            "Ignoring possible problems.",
            "Making decisions very quickly."
        ),
        "helpful" to listOf(
            "Refusing to assist other people.",
            "Making a problem more difficult.",
            "Avoiding people who need support."
        ),
        "polite" to listOf(
            "Being rude toward other people.",
            "Ignoring basic manners.",
            "Speaking disrespectfully."
        ),
        "bright" to listOf(
            "Having very little light.",
            "Being difficult to notice.",
            "Having a dark appearance."
        ),
        "calm" to listOf(
            "Feeling extremely angry.",
            "Being nervous and worried.",
            "Reacting strongly to every situation."
        ),
        "quick" to listOf(
            "Moving very slowly.",
            "Taking a long time to finish.",
            "Being unable to react quickly."
        ),

        "curious" to listOf(
            "Having no interest in learning new things.",
            "Avoiding questions about unfamiliar topics.",
            "Being unwilling to explore new ideas."
        ),
        "generous" to listOf(
            "Being unwilling to share with others.",
            "Keeping everything for yourself.",
            "Refusing to help people in need."
        ),
        "confident" to listOf(
            "Being unsure about your abilities.",
            "Feeling unable to make decisions.",
            "Being afraid to express your ideas."
        ),
        "ancient" to listOf(
            "Something that was created very recently.",
            "Something that is completely new.",
            "Something that will happen in the future."
        ),
        "patient" to listOf(
            "Becoming angry when things take time.",
            "Being unable to wait for something.",
            "Wanting everything to happen immediately."
        ),
        "fragile" to listOf(
            "Something that is very difficult to break.",
            "Something that can withstand heavy pressure.",
            "Something that is extremely strong."
        ),
        "enormous" to listOf(
            "Something that is extremely small.",
            "Something that takes up very little space.",
            "Something that is smaller than average."
        ),
        "eager" to listOf(
            "Having no interest in doing something.",
            "Being unwilling to participate.",
            "Wanting to avoid an activity."
        ),
        "reliable" to listOf(
            "Someone who cannot be trusted.",
            "Someone who often fails to keep promises.",
            "Someone who frequently changes plans."
        ),
        "cautious" to listOf(
            "Acting without thinking about danger.",
            "Ignoring possible risks.",
            "Taking unnecessary risks."
        ),
        "creative" to listOf(
            "Having difficulty producing new ideas.",
            "Always following exactly the same method.",
            "Being unable to imagine different possibilities."
        ),
        "responsible" to listOf(
            "Avoiding duties and obligations.",
            "Refusing to accept the results of your actions.",
            "Ignoring important tasks."
        ),
        "ordinary" to listOf(
            "Something that is extremely unusual.",
            "Something that is rare and unexpected.",
            "Something that is completely unique."
        ),
        "determined" to listOf(
            "Giving up easily when something is difficult.",
            "Being unwilling to continue a task.",
            "Changing your goal whenever problems appear."
        ),
        "comfortable" to listOf(
            "Feeling physically uncomfortable.",
            "Being difficult to relax in.",
            "Causing pain or discomfort."
        ),

        "persistent" to listOf(
            "Giving up after the first difficulty.",
            "Stopping an activity immediately.",
            "Being unwilling to continue trying."
        ),
        "reluctant" to listOf(
            "Being very willing to do something.",
            "Showing great enthusiasm for an activity.",
            "Wanting to participate immediately."
        ),
        "significant" to listOf(
            "Having very little importance.",
            "Being completely unimportant.",
            "Having no noticeable effect."
        ),
        "ambitious" to listOf(
            "Having no desire to achieve anything.",
            "Being satisfied with never improving.",
            "Avoiding challenging goals."
        ),
        "accurate" to listOf(
            "Containing many mistakes.",
            "Being incorrect or unreliable.",
            "Not matching the real facts."
        ),
        "essential" to listOf(
            "Something that is completely unnecessary.",
            "Something that can easily be removed.",
            "Something that has no importance."
        ),
        "independent" to listOf(
            "Always needing other people for help.",
            "Being unable to make decisions alone.",
            "Depending completely on someone else."
        ),
        "conventional" to listOf(
            "Being completely unusual or unconventional.",
            "Rejecting commonly accepted practices.",
            "Being unlike normal traditions."
        ),
        "complex" to listOf(
            "Being very easy to understand.",
            "Having only one simple part.",
            "Requiring almost no thought."
        ),
        "efficient" to listOf(
            "Wasting a lot of time and resources.",
            "Working very slowly without good results.",
            "Using more resources than necessary."
        ),
        "consequence" to listOf(
            "Something that happens before an event.",
            "A decision made without any result.",
            "An unrelated event."
        ),
        "temporary" to listOf(
            "Continuing permanently.",
            "Existing for a very long time.",
            "Never expected to end."
        ),
        "substantial" to listOf(
            "Very small or insignificant.",
            "Having almost no importance.",
            "Being much less than expected."
        ),
        "remarkable" to listOf(
            "Being completely ordinary.",
            "Not attracting any attention.",
            "Being difficult to notice."
        )
    )

    val answers = listOf(
        correctAnswer ?: "Loading...",
        *wrongAnswersByWord[quizWords[currentQuestion]]
            .orEmpty()
            .toTypedArray()
    ).shuffled()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Learn & Practise",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Learn the word",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            if (viewModel.isLoading) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Loading word...",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Please wait while we prepare your question.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

            } else if (errorMessage != null) {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            text = "Unable to load word",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Please check your internet connection and try again.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

            } else {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = word?.word ?: "Loading...",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = word?.meanings?.firstOrNull()?.partOfSpeech ?: "",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = word?.meanings?.firstOrNull()
                                ?.definitions?.firstOrNull()
                                ?.definition ?: "Loading definition...",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Example",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = word?.meanings?.firstOrNull()
                                ?.definitions?.firstOrNull()
                                ?.example
                                ?: "No example available.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Text(
                text = "Question ${currentQuestion + 1} of ${quizWords.size}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "What does \"${word?.word ?: "this word"}\" mean?",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            answers.forEach { answer ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth(),
                    onClick = {
                        if (!answerSubmitted) {
                            selectedAnswer = answer
                        }
                    },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedAnswer == answer) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    ),
                    border = if (selectedAnswer == answer) {
                        androidx.compose.foundation.BorderStroke(
                            2.dp,
                            MaterialTheme.colorScheme.primary
                        )
                    } else {
                        null
                    }
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (!answerSubmitted) {
                                    selectedAnswer = answer
                                }
                            }
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                    ) {

                        RadioButton(
                            selected = selectedAnswer == answer,
                            onClick = {
                                if (!answerSubmitted) {
                                    selectedAnswer = answer
                                }
                            }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = answer,
                            modifier = Modifier
                                .weight(1f)
                                .padding(vertical = 12.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            if (answerSubmitted) {

                val isCorrect = selectedAnswer == correctAnswer

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCorrect) {
                            MaterialTheme.colorScheme.primaryContainer
                        } else {
                            MaterialTheme.colorScheme.errorContainer
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = if (isCorrect) {
                                "Correct!"
                            } else {
                                "Not quite."
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = if (isCorrect) {
                                "Great job! You selected the correct meaning."
                            } else {
                                "The correct answer is: $correctAnswer"
                            },
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (selectedAnswer != null) {

                        val isCorrect = selectedAnswer == correctAnswer

                        if (isCorrect) {
                            score++

                            if (soundEnabled) {
                                toneGenerator.startTone(ToneGenerator.TONE_PROP_ACK, 150)
                            }
                        } else {
                            if (soundEnabled) {
                                toneGenerator.startTone(ToneGenerator.TONE_PROP_NACK, 150)
                            }
                        }

                        answerSubmitted = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedAnswer != null && !answerSubmitted
            ) {
                Text("Check Answer")
            }

            if (answerSubmitted) {

                OutlinedButton(
                    onClick = {
                        if (currentQuestion < quizWords.lastIndex) {
                            currentQuestion++
                            selectedAnswer = null
                            answerSubmitted = false
                        } else {
                            viewModel.saveQuizResult(
                                score = score,
                                totalQuestions = quizWords.size
                            )

                            score = 0
                            currentQuestion = 0
                            selectedAnswer = null
                            answerSubmitted = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (currentQuestion < quizWords.lastIndex) {
                            "Next Question"
                        } else {
                            "Restart Quiz"
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ActivityScreenPreview() {
    WordWiseTheme {
        ActivityScreen(
            questionCount = 10,
            difficulty = "Medium",
            soundEnabled = true
        )
    }
}