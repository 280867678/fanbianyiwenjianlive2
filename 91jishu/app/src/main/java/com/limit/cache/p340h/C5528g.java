package com.limit.cache.p340h;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.g */
/* loaded from: classes.dex */
public final class C5528g implements InputFilter {

    /* renamed from: a */
    public static final C5529a f23187a = new C5529a(null);

    /* renamed from: b */
    private Pattern f23188b;

    /* renamed from: com.limit.cache.h.g$a */
    /* loaded from: classes.dex */
    public static final class C5529a {
        private C5529a() {
        }

        public /* synthetic */ C5529a(C7256g c7256g) {
            this();
        }
    }

    public C5528g() {
        Pattern compile = Pattern.compile("([0-9]|\\.)*");
        C7261l.m1864d(compile, "compile(\"([0-9]|\\\\.)*\")");
        this.f23188b = compile;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        boolean m2127E;
        int m2116P;
        C7261l.m1863e(charSequence, "source");
        C7261l.m1863e(spanned, "dest");
        String obj = charSequence.toString();
        String obj2 = spanned.toString();
        if (TextUtils.isEmpty(obj)) {
            return "";
        }
        Matcher matcher = this.f23188b.matcher(charSequence);
        C7261l.m1864d(matcher, "mPattern.matcher(source)");
        m2127E = C7123q.m2127E(obj2, ".", false, 2, null);
        boolean matches = matcher.matches();
        if (m2127E) {
            if (!matches || C7261l.m1867a(".", charSequence.toString())) {
                return "";
            }
            m2116P = C7123q.m2116P(obj2, ".", 0, false, 6, null);
            if (i4 - m2116P > 2) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matches) {
            return "";
        } else {
            if (C7261l.m1867a(".", charSequence.toString()) && TextUtils.isEmpty(obj2)) {
                return "";
            }
            if (!C7261l.m1867a(".", charSequence.toString()) && C7261l.m1867a("0", obj2)) {
                return "";
            }
        }
        if (Double.parseDouble(C7261l.m1857k(obj2, obj)) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + obj;
    }
}
