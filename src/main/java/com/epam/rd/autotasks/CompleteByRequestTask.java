package com.epam.rd.autotasks;

public class CompleteByRequestTask implements Task {


        private boolean completedRequested = false;
        private boolean finished = false;

        @Override
        public void execute() {
            if (finished) {
                return;
            }

            if (completedRequested) {
                finished = true;
            }
        }

        public void complete() {
            completedRequested = true;
        }

        @Override
        public boolean isFinished() {
            return finished;
        }
    }
}
