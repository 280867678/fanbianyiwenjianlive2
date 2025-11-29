package commons.validator.routines;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.Format;
import java.text.NumberFormat;
import java.util.Locale;

public abstract class AbstractNumberValidator extends AbstractFormatValidator {
    public static final int CURRENCY_FORMAT = 1;
    public static final int PERCENT_FORMAT = 2;
    public static final int STANDARD_FORMAT = 0;
    private static final long serialVersionUID = -3088817875906765463L;
    private final boolean allowFractions;
    private final int formatType;

    protected abstract Object processParsedValue(Object obj, Format format);

    public AbstractNumberValidator(boolean z, int i, boolean z2) {
        super(z);
        this.allowFractions = z2;
        this.formatType = i;
    }

    public boolean isAllowFractions() {
        return this.allowFractions;
    }

    public int getFormatType() {
        return this.formatType;
    }

    public boolean isValid(String str, String str2, Locale locale) {
        return parse(str, str2, locale) == null ? null : true;
    }

    public boolean isInRange(Number number, Number number2, Number number3) {
        return (minValue(number, number2) == null || maxValue(number, number3) == null) ? null : true;
    }

    public boolean minValue(Number number, Number number2) {
        boolean z = true;
        if (isAllowFractions()) {
            if (number.doubleValue() < number2.doubleValue()) {
                z = false;
            }
            return z;
        }
        if (number.longValue() < number2.longValue()) {
            z = false;
        }
        return z;
    }

    public boolean maxValue(Number number, Number number2) {
        boolean z = true;
        if (isAllowFractions()) {
            if (number.doubleValue() > number2.doubleValue()) {
                z = false;
            }
            return z;
        }
        if (number.longValue() > number2.longValue()) {
            z = false;
        }
        return z;
    }

    protected Object parse(String str, String str2, Locale locale) {
        str = str == null ? null : str.trim();
        if (str != null) {
            if (str.length() != 0) {
                return parse(str, getFormat(str2, locale));
            }
        }
        return null;
    }

    protected Format getFormat(String str, Locale locale) {
        Object obj = (str == null || str.length() <= 0) ? null : 1;
        if (obj == null) {
            locale = (NumberFormat) getFormat(locale);
        } else if (locale == null) {
            locale = new DecimalFormat(str);
        } else {
            locale = new DecimalFormat(str, new DecimalFormatSymbols(locale));
        }
        if (determineScale(locale) == null) {
            locale.setParseIntegerOnly(true);
        }
        return locale;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected int determineScale(java.text.NumberFormat r4) {
        /*
        r3 = this;
        r0 = r3.isStrict();
        r1 = -1;
        if (r0 != 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = r3.isAllowFractions();
        if (r0 == 0) goto L_0x003e;
    L_0x000e:
        r0 = r4.isParseIntegerOnly();
        if (r0 == 0) goto L_0x0015;
    L_0x0014:
        goto L_0x003e;
    L_0x0015:
        r0 = r4.getMinimumFractionDigits();
        r2 = r4.getMaximumFractionDigits();
        if (r0 == r2) goto L_0x0020;
    L_0x001f:
        return r1;
    L_0x0020:
        r1 = r4 instanceof java.text.DecimalFormat;
        if (r1 == 0) goto L_0x0036;
    L_0x0024:
        r4 = (java.text.DecimalFormat) r4;
        r4 = r4.getMultiplier();
        r1 = 100;
        if (r4 != r1) goto L_0x002f;
    L_0x002e:
        goto L_0x003b;
    L_0x002f:
        r1 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        if (r4 != r1) goto L_0x003d;
    L_0x0033:
        r0 = r0 + 3;
        goto L_0x003d;
    L_0x0036:
        r4 = r3.formatType;
        r1 = 2;
        if (r4 != r1) goto L_0x003d;
    L_0x003b:
        r0 = r0 + 2;
    L_0x003d:
        return r0;
    L_0x003e:
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: commons.validator.routines.AbstractNumberValidator.determineScale(java.text.NumberFormat):int");
    }

    protected Format getFormat(Locale locale) {
        int i = this.formatType;
        if (i != 1) {
            if (i != 2) {
                if (locale == null) {
                    return NumberFormat.getInstance();
                }
                return NumberFormat.getInstance(locale);
            } else if (locale == null) {
                return NumberFormat.getPercentInstance();
            } else {
                return NumberFormat.getPercentInstance(locale);
            }
        } else if (locale == null) {
            return NumberFormat.getCurrencyInstance();
        } else {
            return NumberFormat.getCurrencyInstance(locale);
        }
    }
}
