package commons.validator.routines.checkdigit;

public final class LuhnCheckDigit extends ModulusCheckDigit {
    public static final CheckDigit LUHN_CHECK_DIGIT = new LuhnCheckDigit();
    private static final int[] POSITION_WEIGHT = new int[]{2, 1};
    private static final long serialVersionUID = -2976900113942875999L;

    public LuhnCheckDigit() {
        super(10);
    }

    protected int weightedValue(int i, int i2, int i3) {
        i *= POSITION_WEIGHT[i3 % 2];
        return i > 9 ? i - 9 : i;
    }
}
