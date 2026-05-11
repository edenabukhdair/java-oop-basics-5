import java.util.Arrays;
    public class B {
        private int[] scores;
        private boolean[] answers;
        public B(int[] scores, boolean[] answers) {
            this.scores = scores;
            this.answers = answers;
        }
        public void updateScores(int bonus) {
            for (int i = 0; i < scores.length; i++)
                scores[i] += bonus;
        }
        public int[] getScores() {
            return scores;
        }
        public boolean[] getAnswers() {
            return answers;
        }
        public void setAnswers(boolean[] answers) {
            this.answers = answers;
        }
        public void setScores(int[] scores) {
            this.scores = scores;
        }

        @Override
        public String toString() {
            return "scores: " + Arrays.toString(scores) + ", answers: " + Arrays.toString(answers);
        }
    }

