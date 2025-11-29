package tencent.p468oa;

import java.lang.reflect.Field;
import java.util.Locale;
import tencent.p583s1.outline;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* renamed from: tencent.oa.c */
/* loaded from: classes.dex */
public abstract class FieldNamingPolicy extends Enum<FieldNamingPolicy> implements FieldNamingStrategy {

    /* renamed from: a */
    public static final FieldNamingPolicy f16337a;

    /* renamed from: b */
    public static final FieldNamingPolicy f16338b;

    /* renamed from: c */
    public static final FieldNamingPolicy f16339c;

    /* renamed from: d */
    public static final FieldNamingPolicy f16340d;

    /* renamed from: e */
    public static final FieldNamingPolicy f16341e;

    /* renamed from: f */
    public static final FieldNamingPolicy f16342f;

    /* renamed from: g */
    public static final /* synthetic */ FieldNamingPolicy[] f16343g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: FieldNamingPolicy.java */
    /* renamed from: tencent.oa.c$a */
    /* loaded from: classes.dex */
    public final class C4088a extends FieldNamingPolicy {
        public C4088a(String str, int i) {
            super(str, i, null);
        }

        @Override // tencent.p468oa.FieldNamingStrategy
        /* renamed from: a */
        public String mo5371a(Field field) {
            return field.getName();
        }
    }

    static {
        C4088a aVar = new C4088a("IDENTITY", 0);
        f16337a = aVar;
        FieldNamingPolicy bVar = new FieldNamingPolicy("UPPER_CAMEL_CASE", 1) { // from class: tencent.oa.c.b
            @Override // tencent.p468oa.FieldNamingStrategy
            /* renamed from: a */
            public String mo5371a(Field field) {
                return FieldNamingPolicy.m5372f(field.getName());
            }
        };
        f16338b = bVar;
        FieldNamingPolicy cVar = new FieldNamingPolicy("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: tencent.oa.c.c
            @Override // tencent.p468oa.FieldNamingStrategy
            /* renamed from: a */
            public String mo5371a(Field field) {
                return FieldNamingPolicy.m5372f(FieldNamingPolicy.m5373b(field.getName(), " "));
            }
        };
        f16339c = cVar;
        FieldNamingPolicy dVar = new FieldNamingPolicy("LOWER_CASE_WITH_UNDERSCORES", 3) { // from class: tencent.oa.c.d
            @Override // tencent.p468oa.FieldNamingStrategy
            /* renamed from: a */
            public String mo5371a(Field field) {
                return FieldNamingPolicy.m5373b(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        f16340d = dVar;
        FieldNamingPolicy eVar = new FieldNamingPolicy("LOWER_CASE_WITH_DASHES", 4) { // from class: tencent.oa.c.e
            @Override // tencent.p468oa.FieldNamingStrategy
            /* renamed from: a */
            public String mo5371a(Field field) {
                return FieldNamingPolicy.m5373b(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f16341e = eVar;
        FieldNamingPolicy fVar = new FieldNamingPolicy("LOWER_CASE_WITH_DOTS", 5) { // from class: tencent.oa.c.f
            @Override // tencent.p468oa.FieldNamingStrategy
            /* renamed from: a */
            public String mo5371a(Field field) {
                return FieldNamingPolicy.m5373b(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        f16342f = fVar;
        f16343g = new FieldNamingPolicy[]{aVar, bVar, cVar, dVar, eVar, fVar};
    }

    public FieldNamingPolicy(String str, int i, C4088a aVar) {
    }

    /* renamed from: b */
    public static String m5373b(String str, String str2) {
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

    /* renamed from: f */
    public static String m5372f(String str) {
        int length = str.length() - 1;
        int i = 0;
        while (!Character.isLetter(str.charAt(i)) && i < length) {
            i++;
        }
        char charAt = str.charAt(i);
        if (Character.isUpperCase(charAt)) {
            return str;
        }
        char upperCase = Character.toUpperCase(charAt);
        if (i == 0) {
            StringBuilder P = outline.m3650P(upperCase);
            P.append(str.substring(1));
            return P.toString();
        }
        return str.substring(0, i) + upperCase + str.substring(i + 1);
    }

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) f16343g.clone();
    }
}
