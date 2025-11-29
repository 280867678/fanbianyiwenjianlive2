package commons.validator.routines;

import java.text.Format;
import java.util.Locale;

public class IntegerValidator extends AbstractNumberValidator {
    private static final IntegerValidator VALIDATOR = new IntegerValidator();
    private static final long serialVersionUID = 422081746310306596L;

    public boolean isInRange(int i, int i2, int i3) {
        return i >= i2 && i <= i3;
    }

    public boolean maxValue(int i, int i2) {
        return i <= i2;
    }

    public boolean minValue(int i, int i2) {
        return i >= i2;
    }

    public static IntegerValidator getInstance() {
        return VALIDATOR;
    }

    public IntegerValidator() {
        this(true, 0);
    }

    public IntegerValidator(boolean z, int i) {
        super(z, i, false);
    }

    public Integer validate(String str) {
        return (Integer) parse(str, null, null);
    }

    public Integer validate(String str, String str2) {
        return (Integer) parse(str, str2, null);
    }

    public Integer validate(String str, Locale locale) {
        return (Integer) parse(str, null, locale);
    }

    public Integer validate(String str, String str2, Locale locale) {
        return (Integer) parse(str, str2, locale);
    }

    public boolean isInRange(Integer num, int i, int i2) {
        return isInRange(num.intValue(), i, i2);
    }

    public boolean minValue(Integer num, int i) {
        return minValue(num.intValue(), i);
    }

    public boolean maxValue(Integer num, int i) {
        return maxValue(num.intValue(), i);
    }

    protected Object processParsedValue(Object obj, Format format) {
        obj = ((Number) obj).longValue();
        if (obj >= -2147483648L) {
            if (obj <= 2147483647L) {
                return new Integer((int) obj);
            }
        }
        return null;
    }
}
