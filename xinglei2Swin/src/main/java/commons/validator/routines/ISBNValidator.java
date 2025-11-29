package commons.validator.routines;

import commons.validator.routines.checkdigit.EAN13CheckDigit;
import commons.validator.routines.checkdigit.ISBN10CheckDigit;
import java.io.Serializable;

public class ISBNValidator implements Serializable {
    private static final String GROUP = "(\\d{1,5})";
    static final String ISBN10_REGEX = "^(?:(\\d{9}[0-9X])|(?:(\\d{1,5})(?:\\-|\\s)(\\d{1,7})(?:\\-|\\s)(\\d{1,6})(?:\\-|\\s)([0-9X])))$";
    static final String ISBN13_REGEX = "^(978|979)(?:(\\d{10})|(?:(?:\\-|\\s)(\\d{1,5})(?:\\-|\\s)(\\d{1,7})(?:\\-|\\s)(\\d{1,6})(?:\\-|\\s)([0-9])))$";
    private static final ISBNValidator ISBN_VALIDATOR = new ISBNValidator();
    private static final ISBNValidator ISBN_VALIDATOR_NO_CONVERT = new ISBNValidator(false);
    private static final String PUBLISHER = "(\\d{1,7})";
    private static final String SEP = "(?:\\-|\\s)";
    private static final String TITLE = "(\\d{1,6})";
    private static final long serialVersionUID = 4319515687976420405L;
    private final boolean convert;
    private final CodeValidator isbn10Validator;
    private final CodeValidator isbn13Validator;

    public static ISBNValidator getInstance() {
        return ISBN_VALIDATOR;
    }

    public static ISBNValidator getInstance(boolean z) {
        return z ? ISBN_VALIDATOR : ISBN_VALIDATOR_NO_CONVERT;
    }

    public ISBNValidator() {
        this(true);
    }

    public ISBNValidator(boolean z) {
        this.isbn10Validator = new CodeValidator(ISBN10_REGEX, 10, ISBN10CheckDigit.ISBN10_CHECK_DIGIT);
        this.isbn13Validator = new CodeValidator(ISBN13_REGEX, 13, EAN13CheckDigit.EAN13_CHECK_DIGIT);
        this.convert = z;
    }

    public boolean isValid(String str) {
        if (!isValidISBN13(str)) {
            if (isValidISBN10(str) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean isValidISBN10(String str) {
        return this.isbn10Validator.isValid(str);
    }

    public boolean isValidISBN13(String str) {
        return this.isbn13Validator.isValid(str);
    }

    public String validate(String str) {
        String validateISBN13 = validateISBN13(str);
        if (validateISBN13 != null) {
            return validateISBN13;
        }
        validateISBN13 = validateISBN10(str);
        return (validateISBN13 == null || this.convert == null) ? validateISBN13 : convertToISBN13(validateISBN13);
    }

    public String validateISBN10(String str) {
        str = this.isbn10Validator.validate(str);
        if (str == null) {
            return null;
        }
        return str.toString();
    }

    public String validateISBN13(String str) {
        str = this.isbn13Validator.validate(str);
        if (str == null) {
            return null;
        }
        return str.toString();
    }

    public String convertToISBN13(String str) {
        if (str == null) {
            return null;
        }
        str = str.trim();
        if (str.length() == 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("978");
            stringBuilder.append(str.substring(0, 9));
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3;
            try {
                String calculate = this.isbn13Validator.getCheckDigit().calculate(stringBuilder2);
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(calculate);
                str = stringBuilder3.toString();
                return str;
            } catch (Exception e) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Check digit error for '");
                stringBuilder3.append(str);
                stringBuilder3.append("' - ");
                stringBuilder3.append(e.getMessage());
                throw new IllegalArgumentException(stringBuilder3.toString());
            }
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("Invalid length ");
        stringBuilder4.append(str.length());
        stringBuilder4.append(" for '");
        stringBuilder4.append(str);
        stringBuilder4.append("'");
        throw new IllegalArgumentException(stringBuilder4.toString());
    }
}
