package b.b.b;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public abstract class c extends Enum<c> implements b.b.b.d {

    /* renamed from: b  reason: collision with root package name */
    public static final c f2412b;

    /* renamed from: c  reason: collision with root package name */
    public static final c f2413c;

    /* renamed from: d  reason: collision with root package name */
    public static final c f2414d;

    /* renamed from: e  reason: collision with root package name */
    public static final c f2415e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f2416f;

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ c[] f2417g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    public static class a extends c {
        public a(String str, int i) {
            super(str, i, null);
        }

        @Override // b.b.b.d
        public String a(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f2412b = aVar;
        c bVar = new c("UPPER_CAMEL_CASE", 1) { // from class: b.b.b.c.b
            @Override // b.b.b.d
            public String a(Field field) {
                return c.c(field.getName());
            }
        };
        f2413c = bVar;
        c cVar = new c("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: b.b.b.c.c
            @Override // b.b.b.d
            public String a(Field field) {
                return c.c(c.b(field.getName(), " "));
            }
        };
        f2414d = cVar;
        c dVar = new c("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: b.b.b.c.d
            @Override // b.b.b.d
            public String a(Field field) {
                return c.b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        f2415e = dVar;
        c eVar = new c("LOWER_CASE_WITH_DASHES", 4) { // from class: b.b.b.c.e
            @Override // b.b.b.d
            public String a(Field field) {
                return c.b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f2416f = eVar;
        f2417g = new c[]{aVar, bVar, cVar, dVar, eVar};
    }

    public c(String str, int i, a aVar) {
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(str2);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static String c(String str) {
        char charAt;
        int i;
        String str2;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            charAt = str.charAt(i2);
            if (i2 >= str.length() - 1 || Character.isLetter(charAt)) {
                break;
            }
            sb.append(charAt);
            i2++;
        }
        if (i2 == str.length()) {
            return sb.toString();
        }
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i2 + 1 < str.length()) {
            str2 = upperCase + str.substring(i);
        } else {
            str2 = String.valueOf(upperCase);
        }
        sb.append(str2);
        return sb.toString();
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f2417g.clone();
    }
}
