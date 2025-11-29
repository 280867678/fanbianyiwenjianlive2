package commons.validator.routines;

import commons.validator.routines.checkdigit.CheckDigit;
import commons.validator.routines.checkdigit.LuhnCheckDigit;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class CreditCardValidator implements Serializable {
    public static final long AMEX = 1;
    public static final CodeValidator AMEX_VALIDATOR = new CodeValidator("^(3[47]\\d{13})$", LUHN_VALIDATOR);
    public static final long DINERS = 16;
    public static final CodeValidator DINERS_VALIDATOR = new CodeValidator("^(30[0-5]\\d{11}|3095\\d{10}|36\\d{12}|3[8-9]\\d{12})$", LUHN_VALIDATOR);
    public static final long DISCOVER = 8;
    private static final RegexValidator DISCOVER_REGEX = new RegexValidator(new String[]{"^(6011\\d{12})$", "^(64[4-9]\\d{13})$", "^(65\\d{14})$"});
    public static final CodeValidator DISCOVER_VALIDATOR = new CodeValidator(DISCOVER_REGEX, LUHN_VALIDATOR);
    private static final CheckDigit LUHN_VALIDATOR = LuhnCheckDigit.LUHN_CHECK_DIGIT;
    public static final long MASTERCARD = 4;
    public static final CodeValidator MASTERCARD_VALIDATOR = new CodeValidator("^(5[1-5]\\d{14})$", LUHN_VALIDATOR);
    public static final long NONE = 0;
    public static final long VISA = 2;
    public static final CodeValidator VISA_VALIDATOR = new CodeValidator("^(4)(\\d{12}|\\d{15})$", LUHN_VALIDATOR);
    private static final long serialVersionUID = 5955978921148959496L;
    private final List cardTypes;

    private boolean isOn(long j, long j2) {
        return (j & j2) > 0;
    }

    public CreditCardValidator() {
        this(15);
    }

    public CreditCardValidator(long j) {
        this.cardTypes = new ArrayList();
        if (isOn(j, 2)) {
            this.cardTypes.add(VISA_VALIDATOR);
        }
        if (isOn(j, 1)) {
            this.cardTypes.add(AMEX_VALIDATOR);
        }
        if (isOn(j, 4)) {
            this.cardTypes.add(MASTERCARD_VALIDATOR);
        }
        if (isOn(j, 8)) {
            this.cardTypes.add(DISCOVER_VALIDATOR);
        }
        if (isOn(j, 16) != null) {
            this.cardTypes.add(DINERS_VALIDATOR);
        }
    }

    public CreditCardValidator(CodeValidator[] codeValidatorArr) {
        this.cardTypes = new ArrayList();
        if (codeValidatorArr != null) {
            for (Object add : codeValidatorArr) {
                this.cardTypes.add(add);
            }
            return;
        }
        throw new IllegalArgumentException("Card validators are missing");
    }

    public boolean isValid(String str) {
        if (str != null) {
            if (str.length() != 0) {
                for (int i = 0; i < this.cardTypes.size(); i++) {
                    if (((CodeValidator) this.cardTypes.get(i)).isValid(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public Object validate(String str) {
        if (str != null) {
            if (str.length() != 0) {
                for (int i = 0; i < this.cardTypes.size(); i++) {
                    Object validate = ((CodeValidator) this.cardTypes.get(i)).validate(str);
                    if (validate != null) {
                        return validate;
                    }
                }
            }
        }
        return null;
    }
}
