package commons.validator.routines;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexValidator implements Serializable {
    private static final long serialVersionUID = -8832409930574867162L;
    private final Pattern[] patterns;

    public RegexValidator(String str) {
        this(str, true);
    }

    public RegexValidator(String str, boolean z) {
        this(new String[]{str}, z);
    }

    public RegexValidator(String[] strArr) {
        this(strArr, true);
    }

    public RegexValidator(String[] strArr, boolean z) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("Regular expressions are missing");
        }
        this.patterns = new Pattern[strArr.length];
        int i = 0;
        z = z ? false : true;
        while (i < strArr.length) {
            if (strArr[i] == null || strArr[i].length() == 0) {
                z = new StringBuilder();
                z.append("Regular expression[");
                z.append(i);
                z.append("] is missing");
                throw new IllegalArgumentException(z.toString());
            }
            this.patterns[i] = Pattern.compile(strArr[i], z);
            i++;
        }
    }

    public boolean isValid(String str) {
        if (str == null) {
            return false;
        }
        int i = 0;
        while (true) {
            Pattern[] patternArr = this.patterns;
            if (i >= patternArr.length) {
                return false;
            }
            if (patternArr[i].matcher(str).matches()) {
                return true;
            }
            i++;
        }
    }

    public String[] match(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher;
        int i = 0;
        int i2 = 0;
        while (true) {
            Pattern[] patternArr = this.patterns;
            if (i2 >= patternArr.length) {
                return null;
            }
            matcher = patternArr[i2].matcher(str);
            if (matcher.matches()) {
                break;
            }
            i2++;
        }
        str = matcher.groupCount();
        String[] strArr = new String[str];
        while (i < str) {
            i2 = i + 1;
            strArr[i] = matcher.group(i2);
            i = i2;
        }
        return strArr;
    }

    public String validate(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher;
        int i = 0;
        int i2 = 0;
        while (true) {
            Pattern[] patternArr = this.patterns;
            if (i2 >= patternArr.length) {
                return null;
            }
            matcher = patternArr[i2].matcher(str);
            if (matcher.matches()) {
                break;
            }
            i2++;
        }
        str = matcher.groupCount();
        if (str == 1) {
            return matcher.group(1);
        }
        StringBuffer stringBuffer = new StringBuffer();
        while (i < str) {
            i++;
            String group = matcher.group(i);
            if (group != null) {
                stringBuffer.append(group);
            }
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("RegexValidator{");
        for (int i = 0; i < this.patterns.length; i++) {
            if (i > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(this.patterns[i].pattern());
        }
        stringBuffer.append(i.d);
        return stringBuffer.toString();
    }
}
