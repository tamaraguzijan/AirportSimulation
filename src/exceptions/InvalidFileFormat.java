package exceptions;

public class InvalidFileFormat extends RuntimeException {
    public InvalidFileFormat() {
        super("File content is not valid.");
    }
}
