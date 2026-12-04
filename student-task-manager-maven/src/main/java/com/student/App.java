package com.student;

public class App {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        manager.addTask("Complete Java assignment");
        manager.addTask("Practice Jenkins");
        manager.addTask("Push project to GitHub");

        manager.completeTask(1);

        System.out.println("=== Student Task Manager ===");
        manager.printTasks();
    }
}
