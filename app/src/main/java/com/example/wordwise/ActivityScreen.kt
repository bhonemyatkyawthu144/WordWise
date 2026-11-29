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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(
    questionCount: Int
) {

    val viewModel: WordViewModel = org.koin.androidx.compose.koinViewModel()

    val word = viewModel.word
    val errorMessage = viewModel.errorMessage

    val allQuizWords = listOf(
        "curious",
        "brave",
        "generous",
        "confident",
        "ancient",
        "honest",
        "clever",
        "patient",
        "fragile",
        "enormous",
        "eager",
        "reliable",
        "cautious",
        "joyful",
        "ordinary"
    )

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

    val wrongAnswers = listOf(
        listOf(
            "Feeling nervous about asking questions.",
            "Having no interest in learning new things.",
            "Being unable to understand a simple idea."
        ),
        listOf(
            "Being afraid to try something new.",
            "Feeling tired after studying.",
            "Avoiding difficult situations."
        ),
        listOf(
            "Being unwilling to share with others.",
            "Having difficulty making new friends.",
            "Being afraid of meeting new people."
        ),
        listOf(
            "Being unsure about your abilities.",
            "Having difficulty making a decision.",
            "Feeling unable to speak in front of others."
        ),
        listOf(
            "Something that is happening right now.",
            "Being created very recently.",
            "Something that is easy to replace."
        ),
        listOf(
            "Being unable to tell the truth.",
            "Having difficulty remembering information.",
            "Being afraid of meeting new people."
        ),
        listOf(
            "Being unable to solve a problem.",
            "Having a serious or unfriendly personality.",
            "Being unwilling to learn new things."
        ),
        listOf(
            "Being unable to wait for something.",
            "Feeling angry about a situation.",
            "Being unwilling to help other people."
        ),
        listOf(
            "Something that breaks very easily.",
            "Something that is difficult to see.",
            "Something that cannot be moved."
        ),
        listOf(
            "Something that is very small.",
            "Something that is difficult to remember.",
            "Something that moves very slowly."
        ),
        listOf(
            "Having no interest in something.",
            "Feeling worried about the future.",
            "Being unwilling to participate."
        ),
        listOf(
            "Someone who cannot be trusted.",
            "Someone who often changes their plans.",
            "Someone who avoids responsibility."
        ),
        listOf(
            "Being careless about possible problems.",
            "Being unwilling to take action.",
            "Feeling excited about something."
        ),
        listOf(
            "Feeling unhappy about a situation.",
            "Being afraid of trying new things.",
            "Having difficulty communicating with others."
        ),
        listOf(
            "Something that is very unusual.",
            "Something that is difficult to understand.",
            "Something that happens very quickly."
        )
    )

    val answers = listOf(
        correctAnswer ?: "Loading...",
        *wrongAnswers.getOrElse(currentQuestion) {
            listOf(
                "Something completely different.",
                "An unrelated idea.",
                "A meaning that does not fit the word."
            )
        }.toTypedArray()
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
                        if (selectedAnswer == correctAnswer) {
                            score++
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
            questionCount = 10
        )
    }
}