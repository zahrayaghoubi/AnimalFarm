package models;

public class Result {

    private boolean success;
    private String message;
    private boolean shouldPassTurn;

    public Result(
            boolean success,
            String message,
            boolean shouldPassTurn
    ) {
        this.success = success;
        this.message = message;
        this.shouldPassTurn = shouldPassTurn;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public boolean shouldPassTurn() {
        return shouldPassTurn;
    }
}
