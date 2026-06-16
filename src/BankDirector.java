public class BankDirector extends ApprovalAuthority{
    @Override
    protected double getConfirmableLimit() {
        return 100000;
    }

    @Override
    protected String getRole() {
        return "Bank Director";
    }
}
