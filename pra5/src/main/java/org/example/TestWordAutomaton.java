package org.example;

public final class TestWordAutomaton {
    public enum State {
        START("0"), T("1"), TE("2"), TES("3"), F("F");

        private final String label;

        State(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private TestWordAutomaton() {
    }

    public static State recognize(String input) {
        State state = State.START;
        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);
            // A T can begin a new match when the previous prefix fails.
            State restart = symbol == 'T' ? State.T : State.START;
            state = switch (state) {
                case START -> restart;
                case T -> symbol == 'E' ? State.TE : restart;
                case TE -> symbol == 'S' ? State.TES : restart;
                case TES -> symbol == 'T' ? State.F : State.START;
                case F -> State.F;
            };
        }
        return state;
    }
}
