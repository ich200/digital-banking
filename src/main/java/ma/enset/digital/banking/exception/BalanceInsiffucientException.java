package ma.enset.digital.banking.exception;

public class BalanceInsiffucientException extends Exception {
    public BalanceInsiffucientException(String insufficientBalance) {
        super(insufficientBalance);
    }
}
