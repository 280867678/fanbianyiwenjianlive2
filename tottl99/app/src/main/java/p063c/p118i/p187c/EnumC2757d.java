package p063c.p118i.p187c;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.i.c.d */
/* loaded from: classes.dex */
public abstract class EnumC2757d extends Enum<EnumC2757d> implements AbstractC2764e {
    private static final /* synthetic */ EnumC2757d[] $VALUES;
    public static final EnumC2757d IDENTITY;
    public static final EnumC2757d LOWER_CASE_WITH_DASHES;
    public static final EnumC2757d LOWER_CASE_WITH_DOTS;
    public static final EnumC2757d LOWER_CASE_WITH_UNDERSCORES;
    public static final EnumC2757d UPPER_CAMEL_CASE;
    public static final EnumC2757d UPPER_CAMEL_CASE_WITH_SPACES;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.i.c.d$a */
    /* loaded from: classes.dex */
    static class C2758a extends EnumC2757d {
        C2758a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        C2758a c2758a = new C2758a("IDENTITY", 0);
        IDENTITY = c2758a;
        EnumC2757d enumC2757d = new EnumC2757d("UPPER_CAMEL_CASE", 1) { // from class: c.i.c.d.b
            @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
            public String translateName(Field field) {
                return EnumC2757d.upperCaseFirstLetter(field.getName());
            }
        };
        UPPER_CAMEL_CASE = enumC2757d;
        EnumC2757d enumC2757d2 = new EnumC2757d("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: c.i.c.d.c
            @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
            public String translateName(Field field) {
                return EnumC2757d.upperCaseFirstLetter(EnumC2757d.separateCamelCase(field.getName(), " "));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = enumC2757d2;
        EnumC2757d enumC2757d3 = new EnumC2757d("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: c.i.c.d.d
            @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
            public String translateName(Field field) {
                return EnumC2757d.separateCamelCase(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = enumC2757d3;
        EnumC2757d enumC2757d4 = new EnumC2757d("LOWER_CASE_WITH_DASHES", 4) { // from class: c.i.c.d.e
            @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
            public String translateName(Field field) {
                return EnumC2757d.separateCamelCase(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = enumC2757d4;
        EnumC2757d enumC2757d5 = new EnumC2757d("LOWER_CASE_WITH_DOTS", 5) { // from class: c.i.c.d.f
            @Override // p063c.p118i.p187c.EnumC2757d, p063c.p118i.p187c.AbstractC2764e
            public String translateName(Field field) {
                return EnumC2757d.separateCamelCase(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = enumC2757d5;
        $VALUES = new EnumC2757d[]{c2758a, enumC2757d, enumC2757d2, enumC2757d3, enumC2757d4, enumC2757d5};
    }

    private EnumC2757d(String str, int i) {
    }

    /* synthetic */ EnumC2757d(String str, int i, C2758a c2758a) {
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

    public static EnumC2757d valueOf(String str) {
        return (EnumC2757d) Enum.valueOf(EnumC2757d.class, str);
    }

    public static EnumC2757d[] values() {
        return (EnumC2757d[]) $VALUES.clone();
    }

    @Override // p063c.p118i.p187c.AbstractC2764e
    public abstract /* synthetic */ String translateName(Field field);
}
