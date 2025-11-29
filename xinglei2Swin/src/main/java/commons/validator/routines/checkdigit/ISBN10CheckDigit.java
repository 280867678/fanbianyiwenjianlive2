package commons.validator.routines.checkdigit;

public final class ISBN10CheckDigit extends ModulusCheckDigit {
    public static final CheckDigit ISBN10_CHECK_DIGIT = new ISBN10CheckDigit();
    private static final long serialVersionUID = 8000855044504864964L;

    protected int weightedValue(int i, int i2, int i3) {
        return i * i3;
    }

    public ISBN10CheckDigit() {
        super(11);
    }

    protected int toInt(char c, int i, int i2) throws CheckDigitException {
        return (i2 == 1 && c == 'X') ? '\n' : super.toInt(c, i, i2);
    }

    protected String toCheckDigit(int i) throws CheckDigitException {
        return i == 10 ? "X" : super.toCheckDigit(i);
    }
}
