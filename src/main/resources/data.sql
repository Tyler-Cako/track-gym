CREATE EXTENSION IF NOT EXISTS pgcrypto;

-- USERS
INSERT INTO public.USERS(id, name, email, password_hash)
VALUES (1, 'Tyler', 'tyler@track-gym.com', '1234');

-- EXERCISES
INSERT INTO public.exercises(id, name, created_by)
VALUES (1, 'Squat', 1);
INSERT INTO public.exercises(id, name, created_by)
VALUES (2, 'Bench', 1);
INSERT INTO public.exercises(id, name, created_by)
VALUES (3, 'Deadlift', 1);
INSERT INTO public.exercises(id, name, created_by)
VALUES (4, 'Overhead Press', 1);

-- WORKOUTS
INSERT INTO public.workouts(id, name, created_by)
VALUES (1, 'Squat Beginner', 1);
INSERT INTO public.workouts(id, name, created_by)
VALUES (2, 'Bench Beginner', 1);
INSERT INTO public.workouts(id, name, created_by)
VALUES (3, 'Deadlift Beginner', 1);

INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (1, 1, 'primary', 1, NULL, NULL);
INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (1, 2, 'primary', 2, NULL, NULL);

INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (2, 3, 'primary', 1, NULL, NULL);
INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (2, 4, 'primary', 1, NULL, NULL);

INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (3, 2, 'primary', 1, NULL, NULL);
INSERT INTO public.workout_exercises(workout_id, exercise_id, role, position, assistance_sets, assistance_reps)
VALUES (3, 1, 'primary', 1, NULL, NULL);

-- SPLITS
INSERT INTO splits(id, name) VALUES (1, '5x3');
INSERT INTO splits(id, name) VALUES (2, '3x3');
INSERT INTO splits(id, name) VALUES (3, '5/3/1');
