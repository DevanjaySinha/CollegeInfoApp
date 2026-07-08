package com.example.collegeinfoapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Course(
    val name: String,
    val duration: String,
    val description: String
)

@Composable
fun CoursesScreen() {

    val courses = listOf(
        Course("B.Tech Computer Science", "4 Years", "Study of computers and computational systems."),
        Course("B.Tech Information Technology", "4 Years", "Focuses on the use of systems for storing and sending information."),
        Course("B.Tech Mechanical Engineering", "4 Years", "Deals with design, manufacturing, and operation of machinery."),
        Course("B.Tech Electrical Engineering", "4 Years", "Study of electricity, electronics, and electromagnetism."),
        Course("B.Tech Civil Engineering", "4 Years", "Focuses on the design and construction of the physical environment."),
        Course("BCA", "3 Years", "Undergraduate course in computer applications."),
        Course("MCA", "2 Years", "Postgraduate course in computer applications."),
        Course("MBA", "2 Years", "Focuses on business administration and management."),
        Course("BBA", "3 Years", "Undergraduate course in business administration."),
        Course("B.Sc Physics", "3 Years", "Fundamental science of matter and energy."),
        Course("B.Sc Mathematics", "3 Years", "Study of numbers, quantity, and space."),
        Course("M.Tech AI & Data Science", "2 Years", "Advanced study of artificial intelligence and data analysis."),
        Course("M.Sc Biotechnology", "2 Years", "Application of biology and technology."),
        Course("Law (LLB)", "3 Years", "Professional degree in law and legal systems.")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(courses) { course ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = course.name,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "Duration: ${course.duration}",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = course.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

            }

        }

    }

}