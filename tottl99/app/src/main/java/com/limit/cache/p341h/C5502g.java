package com.limit.cache.p341h;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.g */
/* loaded from: classes.dex */
public final class C5502g implements InputFilter {

    /* renamed from: a */
    public static final C5503a f21035a = new C5503a(null);

    /* renamed from: b */
    private Pattern f21036b;

    /* renamed from: com.limit.cache.h.g$a */
    /* loaded from: classes.dex */
    public static final class C5503a {
        private C5503a() {
        }

        public /* synthetic */ C5503a(C7229g c7229g) {
            this();
        }
    }

    public C5502g() {
        Pattern compile = Pattern.compile("([0-9]|\\.)*");
        C7234l.m30616d(compile, "compile(\"([0-9]|\\\\.)*\")");
        this.f21036b = compile;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        boolean m30333E;
        int m30344P;
        C7234l.m30617e(charSequence, "source");
        C7234l.m30617e(spanned, "dest");
        String obj = charSequence.toString();
        String obj2 = spanned.toString();
        if (TextUtils.isEmpty(obj)) {
            return "";
        }
        Matcher matcher = this.f21036b.matcher(charSequence);
        C7234l.m30616d(matcher, "mPattern.matcher(source)");
        m30333E = C7096q.m30333E(obj2, ".", false, 2, null);
        boolean matches = matcher.matches();
        if (m30333E) {
            if (!matches || C7234l.m30613a(".", charSequence.toString())) {
                return "";
            }
            m30344P = C7096q.m30344P(obj2, ".", 0, false, 6, null);
            if (i4 - m30344P > 2) {
                return spanned.subSequence(i3, i4);
            }
        } else if (!matches) {
            return "";
        } else {
            if (C7234l.m30613a(".", charSequence.toString()) && TextUtils.isEmpty(obj2)) {
                return "";
            }
            if (!C7234l.m30613a(".", charSequence.toString()) && C7234l.m30613a("0", obj2)) {
                return "";
            }
        }
        if (Double.parseDouble(C7234l.m30623k(obj2, obj)) > 2.147483647E9d) {
            return spanned.subSequence(i3, i4);
        }
        return ((Object) spanned.subSequence(i3, i4)) + obj;
    }
}
