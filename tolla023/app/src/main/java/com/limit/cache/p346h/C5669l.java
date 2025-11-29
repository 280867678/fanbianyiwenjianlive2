package com.limit.cache.p346h;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.l */
/* loaded from: classes.dex */
public final class C5669l implements InputFilter {

    /* renamed from: a */
    public static final C5670a f23527a = new C5670a(null);

    /* renamed from: b */
    private Pattern f23528b;

    /* renamed from: com.limit.cache.h.l$a */
    /* loaded from: classes.dex */
    public static final class C5670a {
        private C5670a() {
        }

        public /* synthetic */ C5670a(C7598g c7598g) {
            this();
        }
    }

    public C5669l() {
        Pattern compile = Pattern.compile("([0-9]|\\.)*");
        C7603l.m1981d(compile, "compile(\"([0-9]|\\\\.)*\")");
        this.f23528b = compile;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        boolean m2253F;
        int m2242Q;
        C7603l.m1980e(charSequence, "source");
        C7603l.m1980e(spanned, "dest");
        String obj = charSequence.toString();
        String obj2 = spanned.toString();
        if (TextUtils.isEmpty(obj)) {
            return "";
        }
        Matcher matcher = this.f23528b.matcher(charSequence);
        C7603l.m1981d(matcher, "mPattern.matcher(source)");
        m2253F = C7465q.m2253F(obj2, ".", false, 2, null);
        boolean matches = matcher.matches();
        if (m2253F) {
            if (!matches || C7603l.m1984a(".", charSequence.toString())) {
                return "";
            }
            m2242Q = C7465q.m2242Q(obj2, ".", 0, false, 6, null);
            if (i4 - m2242Q > 2) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matches) {
            return "";
        } else {
            if (C7603l.m1984a(".", charSequence.toString()) && TextUtils.isEmpty(obj2)) {
                return "";
            }
            if (!C7603l.m1984a(".", charSequence.toString()) && C7603l.m1984a("0", obj2)) {
                return "";
            }
        }
        if (Double.parseDouble(C7603l.m1974k(obj2, obj)) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + obj;
    }
}
