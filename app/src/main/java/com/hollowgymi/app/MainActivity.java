package com.hollowgymi.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Exercise> exercises;
    private int currentIndex = 0;

    private TextView tvExerciseNumber;
    private TextView tvExerciseName;
    private TextView tvExerciseDescription;
    private TextView tvStatus;
    private Button btnStart;
    private Button btnDone;
    private View layoutExercise;
    private View layoutComplete;
    private TextView tvCompleteMessage;
    private Button btnRestart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        exercises = new ArrayList<>();
        exercises.add(new Exercise("Push-Ups", "Standard push-ups — 3 sets of 10 reps"));
        exercises.add(new Exercise("Squats", "Bodyweight squats — 3 sets of 15 reps"));
        exercises.add(new Exercise("Plank", "Hold plank position — 3 sets of 30 seconds"));

        tvExerciseNumber = findViewById(R.id.tv_exercise_number);
        tvExerciseName = findViewById(R.id.tv_exercise_name);
        tvExerciseDescription = findViewById(R.id.tv_exercise_description);
        tvStatus = findViewById(R.id.tv_status);
        btnStart = findViewById(R.id.btn_start);
        btnDone = findViewById(R.id.btn_done);
        layoutExercise = findViewById(R.id.layout_exercise);
        layoutComplete = findViewById(R.id.layout_complete);
        tvCompleteMessage = findViewById(R.id.tv_complete_message);
        btnRestart = findViewById(R.id.btn_restart);

        btnStart.setOnClickListener(v -> onStartClicked());
        btnDone.setOnClickListener(v -> onDoneClicked());
        btnRestart.setOnClickListener(v -> onRestartClicked());

        showExercise(currentIndex);
    }

    private void showExercise(int index) {
        layoutExercise.setVisibility(View.VISIBLE);
        layoutComplete.setVisibility(View.GONE);

        Exercise exercise = exercises.get(index);
        tvExerciseNumber.setText("Exercise " + (index + 1) + " of " + exercises.size());
        tvExerciseName.setText(exercise.getName());
        tvExerciseDescription.setText(exercise.getDescription());

        btnStart.setEnabled(!exercise.isStarted());
        btnDone.setEnabled(exercise.isStarted() && !exercise.isDone());

        if (!exercise.isStarted()) {
            tvStatus.setText("Ready to start");
            btnStart.setAlpha(1.0f);
            btnDone.setAlpha(0.4f);
        } else {
            tvStatus.setText("In progress — tap Done when finished");
            btnStart.setAlpha(0.4f);
            btnDone.setAlpha(1.0f);
        }
    }

    private void onStartClicked() {
        Exercise exercise = exercises.get(currentIndex);
        exercise.start();
        tvStatus.setText("In progress — tap Done when finished");
        btnStart.setEnabled(false);
        btnStart.setAlpha(0.4f);
        btnDone.setEnabled(true);
        btnDone.setAlpha(1.0f);
    }

    private void onDoneClicked() {
        Exercise exercise = exercises.get(currentIndex);
        exercise.markDone();
        currentIndex++;

        if (currentIndex < exercises.size()) {
            showExercise(currentIndex);
        } else {
            showComplete();
        }
    }

    private void showComplete() {
        layoutExercise.setVisibility(View.GONE);
        layoutComplete.setVisibility(View.VISIBLE);
        tvCompleteMessage.setText("All " + exercises.size() + " exercises complete!\nGreat work!");
    }

    private void onRestartClicked() {
        currentIndex = 0;
        exercises.clear();
        exercises.add(new Exercise("Push-Ups", "Standard push-ups — 3 sets of 10 reps"));
        exercises.add(new Exercise("Squats", "Bodyweight squats — 3 sets of 15 reps"));
        exercises.add(new Exercise("Plank", "Hold plank position — 3 sets of 30 seconds"));
        showExercise(currentIndex);
    }
}
