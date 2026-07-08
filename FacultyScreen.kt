package com.example.collegeinfoapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Faculty(
    val name: String,
    val position: String,
    val department: String
)

@Composable
fun FacultyScreen() {

    val faculty = listOf(
        Faculty("Dr. Anuj Sharma", "Head of Department", "Computer Science"),
        Faculty("Dr. Megha Gupta", "Associate Professor (AI & DS)", "Computer Science"),
        Faculty("Prof. Arshiya", "Assistant Professor", "Information Technology"),
        Faculty("Prof. Prince Rana", "Associate Professor", "Mechanical Engineering"),
        Faculty("Prof. Rahul Verma", "Head of Department", "Electrical Engineering"),
        Faculty("Dr. Suresh Mani", "Professor", "Civil Engineering"),
        Faculty("Prof. Harshpreet Kaur", "Assistant Professor (Mathematics)", "Applied Sciences"),
        Faculty("Dr. Ritesh Deshmukh", "Assistant Professor (Physics)", "Applied Sciences"),
        Faculty("Prof. Madhavi Batra", "Assistant Professor", "Business Administration"),
        Faculty("Dr. Avtar Singh", "Associate Professor", "Biotechnology"),
        Faculty("Adv. Rajesh Khanna", "Visiting Professor", "Law"),
        Faculty("Dr. Simran Kaur", "Assistant Professor", "Law")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(faculty) { member ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {

                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = member.name,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = member.position,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = member.department,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }

            }

        }

    }

}