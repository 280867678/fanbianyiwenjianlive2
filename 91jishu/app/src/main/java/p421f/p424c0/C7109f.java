package p421f.p424c0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p421f.p425s.C7169k;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7287f;

/* renamed from: f.c0.f */
/* loaded from: classes2.dex */
public final class C7109f implements Serializable {

    /* renamed from: a */
    public static final C7110a f29123a = new C7110a(null);

    /* renamed from: b */
    private final Pattern f29124b;

    /* renamed from: f.c0.f$a */
    /* loaded from: classes2.dex */
    public static final class C7110a {
        private C7110a() {
        }

        public /* synthetic */ C7110a(C7256g c7256g) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7109f(String str) {
        this(r2);
        C7261l.m1863e(str, "pattern");
        Pattern compile = Pattern.compile(str);
        C7261l.m1864d(compile, "Pattern.compile(pattern)");
    }

    public C7109f(Pattern pattern) {
        C7261l.m1863e(pattern, "nativePattern");
        this.f29124b = pattern;
    }

    /* renamed from: a */
    public final boolean m2190a(CharSequence charSequence) {
        C7261l.m1863e(charSequence, "input");
        return this.f29124b.matcher(charSequence).matches();
    }

    /* renamed from: b */
    public final String m2189b(CharSequence charSequence, String str) {
        C7261l.m1863e(charSequence, "input");
        C7261l.m1863e(str, "replacement");
        String replaceAll = this.f29124b.matcher(charSequence).replaceAll(str);
        C7261l.m1864d(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    /* renamed from: c */
    public final List<String> m2188c(CharSequence charSequence, int i) {
        List<String> m1985b;
        C7261l.m1863e(charSequence, "input");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        Matcher matcher = this.f29124b.matcher(charSequence);
        if (!matcher.find() || i == 1) {
            m1985b = C7169k.m1985b(charSequence.toString());
            return m1985b;
        }
        int i3 = 10;
        if (i > 0) {
            i3 = C7287f.m1801c(i, 10);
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
        String pattern = this.f29124b.toString();
        C7261l.m1864d(pattern, "nativePattern.toString()");
        return pattern;
    }
}
