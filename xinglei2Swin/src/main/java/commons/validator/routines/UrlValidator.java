package commons.validator.routines;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public class UrlValidator implements Serializable {
    public static final long ALLOW_2_SLASHES = 2;
    public static final long ALLOW_ALL_SCHEMES = 1;
    public static final long ALLOW_LOCAL_URLS = 8;
    private static final String AUTHORITY_CHARS_REGEX = "\\p{Alnum}\\-\\.";
    private static final Pattern AUTHORITY_PATTERN = Pattern.compile(AUTHORITY_REGEX);
    private static final String AUTHORITY_REGEX = "^([\\p{Alnum}\\-\\.]*)(:\\d*)?(.*)?";
    private static final String[] DEFAULT_SCHEMES = new String[]{"http", "https", "ftp"};
    private static final UrlValidator DEFAULT_URL_VALIDATOR = new UrlValidator();
    public static final long NO_FRAGMENTS = 4;
    private static final int PARSE_AUTHORITY_EXTRA = 3;
    private static final int PARSE_AUTHORITY_HOST_IP = 1;
    private static final int PARSE_AUTHORITY_PORT = 2;
    private static final int PARSE_URL_AUTHORITY = 4;
    private static final int PARSE_URL_FRAGMENT = 9;
    private static final int PARSE_URL_PATH = 5;
    private static final int PARSE_URL_QUERY = 7;
    private static final int PARSE_URL_SCHEME = 2;
    private static final Pattern PATH_PATTERN = Pattern.compile(PATH_REGEX);
    private static final String PATH_REGEX = "^(/[-\\w:@&?=+,.!/~*'%$_;\\(\\)]*)?$";
    private static final Pattern PORT_PATTERN = Pattern.compile(PORT_REGEX);
    private static final String PORT_REGEX = "^:(\\d{1,5})$";
    private static final Pattern QUERY_PATTERN = Pattern.compile(QUERY_REGEX);
    private static final String QUERY_REGEX = "^(.*)$";
    private static final Pattern SCHEME_PATTERN = Pattern.compile(SCHEME_REGEX);
    private static final String SCHEME_REGEX = "^\\p{Alpha}[\\p{Alnum}\\+\\-\\.]*";
    private static final Pattern URL_PATTERN = Pattern.compile(URL_REGEX);
    private static final String URL_REGEX = "^(([^:/?#]+):)?(//([^/?#]*))?([^?#]*)(\\?([^#]*))?(#(.*))?";
    private static final long serialVersionUID = 7557161713937335013L;
    private final Set allowedSchemes;
    private final RegexValidator authorityValidator;
    private final long options;

    public static UrlValidator getInstance() {
        return DEFAULT_URL_VALIDATOR;
    }

    public UrlValidator() {
        this(null);
    }

    public UrlValidator(String[] strArr) {
        this(strArr, 0);
    }

    public UrlValidator(long j) {
        this(null, null, j);
    }

    public UrlValidator(String[] strArr, long j) {
        this(strArr, null, j);
    }

    public UrlValidator(RegexValidator regexValidator, long j) {
        this(null, regexValidator, j);
    }

    public UrlValidator(String[] strArr, RegexValidator regexValidator, long j) {
        this.options = j;
        if (isOn(1) != null) {
            this.allowedSchemes = Collections.EMPTY_SET;
        } else {
            if (strArr == null) {
                strArr = DEFAULT_SCHEMES;
            }
            this.allowedSchemes = new HashSet(strArr.length);
            for (String toLowerCase : strArr) {
                this.allowedSchemes.add(toLowerCase.toLowerCase(Locale.ENGLISH));
            }
        }
        this.authorityValidator = regexValidator;
    }

    public boolean isValid(String str) {
        if (str == null) {
            return false;
        }
        str = URL_PATTERN.matcher(str);
        if (!str.matches()) {
            return false;
        }
        String group = str.group(2);
        if (!isValidScheme(group)) {
            return false;
        }
        String group2 = str.group(4);
        if (!"file".equals(group) || !"".equals(group2)) {
            if (!isValidAuthority(group2)) {
                return false;
            }
        }
        if (isValidPath(str.group(5)) && isValidQuery(str.group(7)) && isValidFragment(str.group(9)) != null) {
            return true;
        }
        return false;
    }

    protected boolean isValidScheme(String str) {
        if (str == null || !SCHEME_PATTERN.matcher(str).matches()) {
            return false;
        }
        if (isOff(1) && this.allowedSchemes.contains(str.toLowerCase(Locale.ENGLISH)) == null) {
            return false;
        }
        return true;
    }

    protected boolean isValidAuthority(String str) {
        if (str == null) {
            return false;
        }
        RegexValidator regexValidator = this.authorityValidator;
        if (regexValidator != null && regexValidator.isValid(str)) {
            return true;
        }
        str = AUTHORITY_PATTERN.matcher(DomainValidator.unicodeToASCII(str));
        if (!str.matches()) {
            return false;
        }
        String group = str.group(1);
        if (!DomainValidator.getInstance(isOn(8)).isValid(group) && !InetAddressValidator.getInstance().isValid(group)) {
            return false;
        }
        CharSequence group2 = str.group(2);
        if (group2 != null && !PORT_PATTERN.matcher(group2).matches()) {
            return false;
        }
        str = str.group(3);
        return str == null || str.trim().length() <= null;
    }

    protected boolean isValidPath(String str) {
        if (str == null || !PATH_PATTERN.matcher(str).matches()) {
            return false;
        }
        int countToken = countToken("//", str);
        if (isOff(2) && countToken > 0) {
            return false;
        }
        int countToken2 = countToken("/", str);
        str = countToken("..", str);
        if (str <= null || (countToken2 - countToken) - 1 > str) {
            return true;
        }
        return false;
    }

    protected boolean isValidQuery(String str) {
        return str == null ? true : QUERY_PATTERN.matcher(str).matches();
    }

    protected boolean isValidFragment(String str) {
        return str == null ? true : isOff(4);
    }

    protected int countToken(String str, String str2) {
        int i = 0;
        int i2 = 0;
        while (i != -1) {
            i = str2.indexOf(str, i);
            if (i > -1) {
                i++;
                i2++;
            }
        }
        return i2;
    }

    private boolean isOn(long j) {
        return (j & this.options) > 0 ? 1 : 0;
    }

    private boolean isOff(long j) {
        return (j & this.options) == 0 ? 1 : 0;
    }
}
