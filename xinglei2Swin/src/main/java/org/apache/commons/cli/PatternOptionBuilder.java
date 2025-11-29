package org.apache.commons.cli;

import com.seven.movie.common.utils.IOUtils;
import kotlin.text.Typography;

public class PatternOptionBuilder {
    public static final Class CLASS_VALUE;
    public static final Class DATE_VALUE;
    public static final Class EXISTING_FILE_VALUE;
    public static final Class FILES_VALUE;
    public static final Class FILE_VALUE;
    public static final Class NUMBER_VALUE;
    public static final Class OBJECT_VALUE;
    public static final Class STRING_VALUE;
    public static final Class URL_VALUE;
    static /* synthetic */ Class array$Ljava$io$File;
    static /* synthetic */ Class class$java$io$File;
    static /* synthetic */ Class class$java$io$FileInputStream;
    static /* synthetic */ Class class$java$lang$Class;
    static /* synthetic */ Class class$java$lang$Number;
    static /* synthetic */ Class class$java$lang$Object;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$java$net$URL;
    static /* synthetic */ Class class$java$util$Date;

    public static boolean isValueCode(char c) {
        if (!(c == '@' || c == ':' || c == '%' || c == '+' || c == '#' || c == Typography.less || c == Typography.greater || c == '*' || c == IOUtils.DIR_SEPARATOR_UNIX)) {
            if (c != '!') {
                return false;
            }
        }
        return true;
    }

    static {
        Class cls = class$java$lang$String;
        if (cls == null) {
            cls = class$("java.lang.String");
            class$java$lang$String = cls;
        }
        STRING_VALUE = cls;
        cls = class$java$lang$Object;
        if (cls == null) {
            cls = class$("java.lang.Object");
            class$java$lang$Object = cls;
        }
        OBJECT_VALUE = cls;
        cls = class$java$lang$Number;
        if (cls == null) {
            cls = class$("java.lang.Number");
            class$java$lang$Number = cls;
        }
        NUMBER_VALUE = cls;
        cls = class$java$util$Date;
        if (cls == null) {
            cls = class$("java.util.Date");
            class$java$util$Date = cls;
        }
        DATE_VALUE = cls;
        cls = class$java$lang$Class;
        if (cls == null) {
            cls = class$("java.lang.Class");
            class$java$lang$Class = cls;
        }
        CLASS_VALUE = cls;
        cls = class$java$io$FileInputStream;
        if (cls == null) {
            cls = class$("java.io.FileInputStream");
            class$java$io$FileInputStream = cls;
        }
        EXISTING_FILE_VALUE = cls;
        cls = class$java$io$File;
        if (cls == null) {
            cls = class$("java.io.File");
            class$java$io$File = cls;
        }
        FILE_VALUE = cls;
        cls = array$Ljava$io$File;
        if (cls == null) {
            cls = class$("[Ljava.io.File;");
            array$Ljava$io$File = cls;
        }
        FILES_VALUE = cls;
        cls = class$java$net$URL;
        if (cls == null) {
            cls = class$("java.net.URL");
            class$java$net$URL = cls;
        }
        URL_VALUE = cls;
    }

    static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            throw new NoClassDefFoundError().initCause(str2);
        }
    }

    public static Object getValueClass(char c) {
        if (c == '#') {
            return DATE_VALUE;
        }
        if (c == '%') {
            return NUMBER_VALUE;
        }
        if (c == IOUtils.DIR_SEPARATOR_UNIX) {
            return URL_VALUE;
        }
        if (c == ':') {
            return STRING_VALUE;
        }
        if (c == Typography.less) {
            return EXISTING_FILE_VALUE;
        }
        if (c == Typography.greater) {
            return FILE_VALUE;
        }
        if (c == '@') {
            return OBJECT_VALUE;
        }
        if (c != '*') {
            return c != '+' ? '\u0000' : CLASS_VALUE;
        } else {
            return FILES_VALUE;
        }
    }

    public static Options parsePattern(String str) {
        Options options = new Options();
        boolean z = false;
        Object obj = null;
        int i = 0;
        char c = ' ';
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i >= str.length()) {
                break;
            }
            char charAt = str.charAt(i);
            if (!isValueCode(charAt)) {
                if (c != ' ') {
                    if (obj == null) {
                        z3 = false;
                    }
                    OptionBuilder.hasArg(z3);
                    OptionBuilder.isRequired(z2);
                    OptionBuilder.withType(obj);
                    options.addOption(OptionBuilder.create(c));
                    obj = null;
                    z2 = false;
                }
                c = charAt;
            } else if (charAt == '!') {
                z2 = true;
            } else {
                obj = getValueClass(charAt);
            }
            i++;
        }
        if (c != ' ') {
            if (obj != null) {
                z = true;
            }
            OptionBuilder.hasArg(z);
            OptionBuilder.isRequired(z2);
            OptionBuilder.withType(obj);
            options.addOption(OptionBuilder.create(c));
        }
        return options;
    }
}
