package CS201LLab5Base;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String inputFile = "student.txt";
        String reportFile = "report.txt";
        String errorFile = "error.txt";

        try {
            //create the IO files
            File file = new File(inputFile);
            Scanner input = new Scanner(file);
            PrintWriter reportWriter = new PrintWriter(new FileWriter(reportFile));
            PrintWriter errorWriter = new PrintWriter(new FileWriter(errorFile));
        
            int totalStudents = 0;
            double totalPercent = 0;
            int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;
            
            String inputLine;
            boolean idValid = false, answersValid = false;
            //print header to reportWriter before continuing

            String answerKey = input.nextLine().trim();

            while (input.hasNextLine()) {
                inputLine = input.nextLine();

                //if this is the first line - this contains the answers
                
                
                //use substring to get the 2 parts of each input line
                //validate each part
                String studentId = inputLine.substring(0,6).trim();
                String studentAnswers = inputLine.substring(6).trim();
                
                idValid = idValid(studentId);
                answersValid = answersValid(studentAnswers);

                //if valid, calculate student values
                //create the student object (done for you)
                if (idValid && answersValid) {
                    //score student record
                    int studentScore = getStudentScore(studentAnswers, answerKey); 
                    double studentPercent = (studentScore / 40.0) * 100;           
                    char studentGrade = getStudentGrade(studentPercent);

                    totalStudents++;
                    totalPercent += studentPercent;

                    switch (studentGrade) {
                        case 'A': countA++; break;
                        case 'B': countB++; break;
                        case 'C': countC++; break;
                        case 'D': countD++; break;
                        case 'F': countF++; break;
                    }

                    //once all is calculated, use reportWriter.printf command to print student information
                    reportWriter.printf("%s %d %.2f %c\n", studentId, studentScore, studentPercent, studentGrade);
                } else {
                    //write errors to the error file
                    errorWriter.println(inputLine);
                }
            }

            double classAverage = (totalStudents > 0) ? totalPercent / totalStudents : 0;
            reportWriter.printf("GRADE TOTALS:\n");
            reportWriter.printf("A: %d\nB: %d\nC: %d\nD: %d\nF: %d\n", countA, countB, countC, countD, countF);
            reportWriter.printf("CLASS AVERAGE: %.2f\n\n", classAverage);

            System.out.println("Processing complete. Check 'report.txt' and 'error.txt'.");

            input.close();
            errorWriter.close();
            reportWriter.close();
        } 
        catch (FileNotFoundException e) {
            System.out.println("An error occurred: " + e.getMessage());
            return;
        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
            return;
        }
    }

    //include at least 3 functions 

    // PRE: id is a string from input file
    // POST: returns true if id contains only digits
    public static boolean idValid(String id) {
        for (int i = 0; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    // this code looks at the characters, if there is a letter or not a digit, then it will return false


    // PRE: answers is a string of student answers
    // POST: returns true if every char is 'A'-'E' or space
    public static boolean answersValid(String answers) {
        for (int i = 0; i < answers.length(); i++) {
            char c = answers.charAt(i);
            if (!(c == 'A' || c == 'B' || c == 'C' || c == 'D' || c == 'E' || c == ' ')) {
                return false;
            }
        }
        return true;
    }
    //in this function, if the character isnt a, b, c, d, or e, then it returns false

    public static int getStudentScore(String answers, String key){
        int score = 0;
        for (int i = 0; i < key.length() && i < answers.length(); i++){
            char studentAns = answers.charAt(i);
            char correctAns = key.charAt(i);

            if (studentAns == ' '){
                score += 0;
            }
            else if (studentAns == correctAns){
                score += 2;
            }
            else {
                score +=1;
            }
        }
        return score;
    }
    // this function gets the code, if sutdent score equals blank then add 0, if is correct then add 2 else adds 1

    // PRE: percent is between 0-100
    // POST: returns grade char (A-F)
    public static char getStudentGrade(double percent) {
        if (percent >= 90.0) return 'A';
        else if (percent >= 80.0) return 'B';
        else if (percent >= 70.0) return 'C';
        else if (percent >= 60.0) return 'D';
        else return 'F';
    }
    // this function is the grading system, just printing the grade based on the numeric value
}