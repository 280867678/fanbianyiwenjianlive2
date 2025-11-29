package p063c.p118i.p187c;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.i.c.d */
/* loaded from: classes.dex */
public abstract class EnumC2775d extends Enum<EnumC2775d> implements AbstractC2782e {
    private static final /* synthetic */ EnumC2775d[] $VALUES;
    public static final EnumC2775d IDENTITY;
    public static final EnumC2775d LOWER_CASE_WITH_DASHES;
    public static final EnumC2775d LOWER_CASE_WITH_DOTS;
    public static final EnumC2775d LOWER_CASE_WITH_UNDERSCORES;
    public static final EnumC2775d UPPER_CAMEL_CASE;
    public static final EnumC2775d UPPER_CAMEL_CASE_WITH_SPACES;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.i.c.d$a */
    /* loaded from: classes.dex */
    static class C2776a extends EnumC2775d {
        C2776a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        C2776a c2776a = new C2776a("IDENTITY", 0);
        IDENTITY = c2776a;
        EnumC2775d enumC2775d = new EnumC2775d("UPPER_CAMEL_CASE", 1) { // from class: c.i.c.d.b
            @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
            public String translateName(Field field) {
                return EnumC2775d.upperCaseFirstLetter(field.getName());
            }
        };
        UPPER_CAMEL_CASE = enumC2775d;
        EnumC2775d enumC2775d2 = new EnumC2775d("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: c.i.c.d.c
            @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
            public String translateName(Field field) {
                return EnumC2775d.upperCaseFirstLetter(EnumC2775d.separateCamelCase(field.getName(), " "));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = enumC2775d2;
        EnumC2775d enumC2775d3 = new EnumC2775d("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: c.i.c.d.d
            @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
            public String translateName(Field field) {
                return EnumC2775d.separateCamelCase(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = enumC2775d3;
        EnumC2775d enumC2775d4 = new EnumC2775d("LOWER_CASE_WITH_DASHES", 4) { // from class: c.i.c.d.e
            @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
            public String translateName(Field field) {
                return EnumC2775d.separateCamelCase(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = enumC2775d4;
        EnumC2775d enumC2775d5 = new EnumC2775d("LOWER_CASE_WITH_DOTS", 5) { // from class: c.i.c.d.f
            @Override // p063c.p118i.p187c.EnumC2775d, p063c.p118i.p187c.AbstractC2782e
            public String translateName(Field field) {
                return EnumC2775d.separateCamelCase(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = enumC2775d5;
        $VALUES = new EnumC2775d[]{c2776a, enumC2775d, enumC2775d2, enumC2775d3, enumC2775d4, enumC2775d5};
    }

    private EnumC2775d(String str, int i) {
    }

    /* synthetic */ EnumC2775d(String str, int i, C2776a c2776a) {
        this(str, i);
    }

    private static String modifyString(char c, String str, int i) {
        if (i < str.length()) {
            return c + str.substring(i);
        }
        return String.valueOf(c);
    }

    static String separateCamelCase(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    static String upperCaseFirstLetter(String str) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        char charAt = str.charAt(0);
        int length = str.length();
        while (i < length - 1 && !Character.isLetter(charAt)) {
            sb.append(charAt);
            i++;
            charAt = str.charAt(i);
        }
        if (!Character.isUpperCase(charAt)) {
            sb.append(modifyString(Character.toUpperCase(charAt), str, i + 1));
            return sb.toString();
        }
        return str;
    }

    public static EnumC2775d valueOf(String str) {
        return (EnumC2775d) Enum.valueOf(EnumC2775d.class, str);
    }

    public static EnumC2775d[] values() {
        return (EnumC2775d[]) $VALUES.clone();
    }

    @Override // p063c.p118i.p187c.AbstractC2782e
    public abstract /* synthetic */ String translateName(Field field);
}
