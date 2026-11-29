CREATE TABLE IF NOT EXISTS Users
(
    id   INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(256)
);

CREATE TABLE IF NOT EXISTS TrackedUserExerciseSets
(
    exercise_type VARCHAR(64),
    user_id INT,
    one_rep_max FLOAT

)

CREATE TABLE IF NOT EXISTS Splits531
(
    id          INT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(256),

    multiplier1 FLOAT,
    reps1       TINYINT,

    multiplier2 FLOAT,
    reps2       TINYINT,

    multiplier3 FLOAT,
    reps3       TINYINT
);

CREATE TABLE IF NOT EXISTS ReppedExercise
(
    id INT PRIMARY KEY,
    exercise_id INT,
    weight TINYINT,
    target_reps TINYINT,
    reps1 TINYINT,
    reps2 TINYINT NULL,
    reps3 TINYINT NULL,
    reps4 TINYINT NULL,
    date_completed TIMESTAMP,
);

CREATE TABLE IF NOT EXISTS Exercises531
(
    exercise_name             VARCHAR(64) unique primary key,

    warmup_split_id INT,

    split1_id                 INT,
    split1_is_completed       BOOLEAN,
    split1_completed_date     TIMESTAMP,

    split2_id                 INT,
    split2_is_completed       BOOLEAN,
    split2_completed_date     TIMESTAMP,

    split3_id                 INT,
    split3_is_completed       BOOLEAN,
    split3_completed_date     TIMESTAMP,

    deload_split_id           INT     NULL,
    deload_split_is_completed BOOLEAN NULL,

    FOREIGN KEY (warmup_split_id) REFERENCES Splits531,
    FOREIGN KEY (split1_id) REFERENCES Splits531 (id),
    FOREIGN KEY (split2_id) REFERENCES Splits531 (id),
    FOREIGN KEY (split3_id) REFERENCES Splits531 (id),
    FOREIGN KEY (deload_split_id) REFERENCES Splits531 (id)
);

CREATE TABLE IF NOT EXISTS User531ExerciseInfo
(
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    exercise_531_name VARCHAR(64),
    one_rep_max FLOAT,

    FOREIGN KEY (user_id) REFERENCES Users,
    FOREIGN KEY (exercise_531_name) REFERENCES Exercises531
);


CREATE TABLE IF NOT EXISTS Workout531Beginner
(
    id                    INT PRIMARY KEY AUTO_INCREMENT,
    workout_name          VARCHAR(256),

    primary_exercise_1 VARCHAR(64),
    primary_exercise_2 VARCHAR(64),

    assistance_exercise_1_id INT NULL,
    assistance_exercise_2_id INT NULL,
    assistance_exercise_3_id INT NULL,
    assistance_exercise_4_id INT NULL,

    FOREIGN KEY (primary_exercise_1) REFERENCES Exercises531 (exercise_name),
    FOREIGN KEY (primary_exercise_2) REFERENCES Exercises531 (exercise_name),
    FOREIGN KEY (assistance_exercise_1_id) REFERENCES ReppedExercise(id),
    FOREIGN KEY (assistance_exercise_2_id) REFERENCES ReppedExercise(id),
    FOREIGN KEY (assistance_exercise_3_id) REFERENCES ReppedExercise(id),
    FOREIGN KEY (assistance_exercise_4_id) REFERENCES ReppedExercise(id)
);