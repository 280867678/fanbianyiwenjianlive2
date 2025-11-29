package p426f.p429c0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p426f.p430s.C7511k;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7630f;

/* renamed from: f.c0.f */
/* loaded from: classes2.dex */
public final class C7451f implements Serializable {

    /* renamed from: a */
    public static final C7452a f29881a = new C7452a(null);

    /* renamed from: b */
    private final Pattern f29882b;

    /* renamed from: f.c0.f$a */
    /* loaded from: classes2.dex */
    public static final class C7452a {
        private C7452a() {
        }

        public /* synthetic */ C7452a(C7598g c7598g) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7451f(String str) {
        this(r2);
        C7603l.m1980e(str, "pattern");
        Pattern compile = Pattern.compile(str);
        C7603l.m1981d(compile, "Pattern.compile(pattern)");
    }

    public C7451f(Pattern pattern) {
        C7603l.m1980e(pattern, "nativePattern");
        this.f29882b = pattern;
    }

    /* renamed from: a */
    public final boolean m2319a(CharSequence charSequence) {
        C7603l.m1980e(charSequence, "input");
        return this.f29882b.matcher(charSequence).matches();
    }

    /* renamed from: b */
    public final String m2318b(CharSequence charSequence, String str) {
        C7603l.m1980e(charSequence, "input");
        C7603l.m1980e(str, "replacement");
        String replaceAll = this.f29882b.matcher(charSequence).replaceAll(str);
        C7603l.m1981d(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    /* renamed from: c */
    public final List<String> m2317c(CharSequence charSequence, int i) {
        List<String> m2105b;
        C7603l.m1980e(charSequence, "input");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        Matcher matcher = this.f29882b.matcher(charSequence);
        if (!matcher.find() || i == 1) {
            m2105b = C7511k.m2105b(charSequence.toString());
            return m2105b;
        }
        int i3 = 10;
        if (i > 0) {
            i3 = C7630f.m1918c(i, 10);
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = i - 1;
        do {
            arrayList.add(charSequence.subSequence(i2, matcher.start()).toString());
            i2 = matcher.end();
            if (i4 >= 0 && arrayList.size() == i4) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String pattern = this.f29882b.toString();
        C7603l.m1981d(pattern, "nativePattern.toString()");
        return pattern;
    }
}
