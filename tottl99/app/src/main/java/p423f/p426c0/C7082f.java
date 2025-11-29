package p423f.p426c0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p423f.p427s.C7142k;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7260f;

/* renamed from: f.c0.f */
/* loaded from: classes2.dex */
public final class C7082f implements Serializable {

    /* renamed from: a */
    public static final C7083a f26274a = new C7083a(null);

    /* renamed from: b */
    private final Pattern f26275b;

    /* renamed from: f.c0.f$a */
    /* loaded from: classes2.dex */
    public static final class C7083a {
        private C7083a() {
        }

        public /* synthetic */ C7083a(C7229g c7229g) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7082f(String str) {
        this(r2);
        C7234l.m30617e(str, "pattern");
        Pattern compile = Pattern.compile(str);
        C7234l.m30616d(compile, "Pattern.compile(pattern)");
    }

    public C7082f(Pattern pattern) {
        C7234l.m30617e(pattern, "nativePattern");
        this.f26275b = pattern;
    }

    /* renamed from: a */
    public final boolean mo24811a(CharSequence charSequence) {
        C7234l.m30617e(charSequence, "input");
        return this.f26275b.matcher(charSequence).matches();
    }

    /* renamed from: b */
    public final String mo24812b(CharSequence charSequence, String str) {
        C7234l.m30617e(charSequence, "input");
        C7234l.m30617e(str, "replacement");
        String replaceAll = this.f26275b.matcher(charSequence).replaceAll(str);
        C7234l.m30616d(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    /* renamed from: c */
    public final List<String> mo24813c(CharSequence charSequence, int i) {
        List<String> m30481b;
        C7234l.m30617e(charSequence, "input");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
        }
        Matcher matcher = this.f26275b.matcher(charSequence);
        if (!matcher.find() || i == 1) {
            m30481b = C7142k.m30481b(charSequence.toString());
            return m30481b;
        }
        int i3 = 10;
        if (i > 0) {
            i3 = C7260f.m30689c(i, 10);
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
        String pattern = this.f26275b.toString();
        C7234l.m30616d(pattern, "nativePattern.toString()");
        return pattern;
    }
}
