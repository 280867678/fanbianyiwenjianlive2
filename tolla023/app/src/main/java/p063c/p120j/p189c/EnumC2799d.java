package p063c.p120j.p189c;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: c.j.c.d */
/* loaded from: classes.dex */
public abstract class EnumC2799d extends Enum<EnumC2799d> implements AbstractC2806e {
    private static final /* synthetic */ EnumC2799d[] $VALUES;
    public static final EnumC2799d IDENTITY;
    public static final EnumC2799d LOWER_CASE_WITH_DASHES;
    public static final EnumC2799d LOWER_CASE_WITH_DOTS;
    public static final EnumC2799d LOWER_CASE_WITH_UNDERSCORES;
    public static final EnumC2799d UPPER_CAMEL_CASE;
    public static final EnumC2799d UPPER_CAMEL_CASE_WITH_SPACES;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: c.j.c.d$a */
    /* loaded from: classes.dex */
    static class C2800a extends EnumC2799d {
        C2800a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
        public String translateName(Field field) {
            return field.getName();
        }
    }

    static {
        C2800a c2800a = new C2800a("IDENTITY", 0);
        IDENTITY = c2800a;
        EnumC2799d enumC2799d = new EnumC2799d("UPPER_CAMEL_CASE", 1) { // from class: c.j.c.d.b
            @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
            public String translateName(Field field) {
                return EnumC2799d.upperCaseFirstLetter(field.getName());
            }
        };
        UPPER_CAMEL_CASE = enumC2799d;
        EnumC2799d enumC2799d2 = new EnumC2799d("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: c.j.c.d.c
            @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
            public String translateName(Field field) {
                return EnumC2799d.upperCaseFirstLetter(EnumC2799d.separateCamelCase(field.getName(), " "));
            }
        };
        UPPER_CAMEL_CASE_WITH_SPACES = enumC2799d2;
        EnumC2799d enumC2799d3 = new EnumC2799d("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: c.j.c.d.d
            @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
            public String translateName(Field field) {
                return EnumC2799d.separateCamelCase(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_UNDERSCORES = enumC2799d3;
        EnumC2799d enumC2799d4 = new EnumC2799d("LOWER_CASE_WITH_DASHES", 4) { // from class: c.j.c.d.e
            @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
            public String translateName(Field field) {
                return EnumC2799d.separateCamelCase(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DASHES = enumC2799d4;
        EnumC2799d enumC2799d5 = new EnumC2799d("LOWER_CASE_WITH_DOTS", 5) { // from class: c.j.c.d.f
            @Override // p063c.p120j.p189c.EnumC2799d, p063c.p120j.p189c.AbstractC2806e
            public String translateName(Field field) {
                return EnumC2799d.separateCamelCase(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        LOWER_CASE_WITH_DOTS = enumC2799d5;
        $VALUES = new EnumC2799d[]{c2800a, enumC2799d, enumC2799d2, enumC2799d3, enumC2799d4, enumC2799d5};
    }

    private EnumC2799d(String str, int i) {
    }

    /* synthetic */ EnumC2799d(String str, int i, C2800a c2800a) {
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

    public static EnumC2799d valueOf(String str) {
        return (EnumC2799d) Enum.valueOf(EnumC2799d.class, str);
    }

    public static EnumC2799d[] values() {
        return (EnumC2799d[]) $VALUES.clone();
    }

    @Override // p063c.p120j.p189c.AbstractC2806e
    public abstract /* synthetic */ String translateName(Field field);
}
