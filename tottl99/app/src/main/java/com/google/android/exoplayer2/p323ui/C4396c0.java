package com.google.android.exoplayer2.p323ui;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;

/* renamed from: com.google.android.exoplayer2.ui.c0 */
/* loaded from: classes.dex */
public class C4396c0 implements AbstractC4460v0 {

    /* renamed from: a */
    private final Resources f16917a;

    public C4396c0(Resources resources) {
        this.f16917a = (Resources) C2427f.m11766e(resources);
    }

    /* renamed from: b */
    private String m19294b(C2503v0 c2503v0) {
        Resources resources;
        int i;
        int i2 = c2503v0.f10675y;
        if (i2 == -1 || i2 < 1) {
            return "";
        }
        if (i2 == 1) {
            resources = this.f16917a;
            i = C4418n0.f17034q;
        } else if (i2 == 2) {
            resources = this.f16917a;
            i = C4418n0.f17043z;
        } else if (i2 == 6 || i2 == 7) {
            resources = this.f16917a;
            i = C4418n0.f17015B;
        } else if (i2 != 8) {
            resources = this.f16917a;
            i = C4418n0.f17014A;
        } else {
            resources = this.f16917a;
            i = C4418n0.f17016C;
        }
        return resources.getString(i);
    }

    /* renamed from: c */
    private String m19295c(C2503v0 c2503v0) {
        int i = c2503v0.f10658h;
        return i == -1 ? "" : this.f16917a.getString(C4418n0.f17033p, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m19296d(C2503v0 c2503v0) {
        return TextUtils.isEmpty(c2503v0.f10652b) ? "" : c2503v0.f10652b;
    }

    /* renamed from: e */
    private String m19297e(C2503v0 c2503v0) {
        String m19302j = m19302j(m19298f(c2503v0), m19300h(c2503v0));
        return TextUtils.isEmpty(m19302j) ? m19296d(c2503v0) : m19302j;
    }

    /* renamed from: f */
    private String m19298f(C2503v0 c2503v0) {
        String str = c2503v0.f10653c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (C2458p0.f10466a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    /* renamed from: g */
    private String m19299g(C2503v0 c2503v0) {
        int i = c2503v0.f10667q;
        int i2 = c2503v0.f10668r;
        return (i == -1 || i2 == -1) ? "" : this.f16917a.getString(C4418n0.f17035r, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: h */
    private String m19300h(C2503v0 c2503v0) {
        String string = (c2503v0.f10655e & 2) != 0 ? this.f16917a.getString(C4418n0.f17036s) : "";
        if ((c2503v0.f10655e & 4) != 0) {
            string = m19302j(string, this.f16917a.getString(C4418n0.f17039v));
        }
        if ((c2503v0.f10655e & 8) != 0) {
            string = m19302j(string, this.f16917a.getString(C4418n0.f17038u));
        }
        return (c2503v0.f10655e & 1088) != 0 ? m19302j(string, this.f16917a.getString(C4418n0.f17037t)) : string;
    }

    /* renamed from: i */
    private static int m19301i(C2503v0 c2503v0) {
        int m12074l = C2470x.m12074l(c2503v0.f10662l);
        if (m12074l != -1) {
            return m12074l;
        }
        if (C2470x.m12077o(c2503v0.f10659i) != null) {
            return 2;
        }
        if (C2470x.m12065c(c2503v0.f10659i) != null) {
            return 1;
        }
        if (c2503v0.f10667q != -1 || c2503v0.f10668r != -1) {
            return 2;
        }
        return (c2503v0.f10675y == -1 && c2503v0.f10676z == -1) ? -1 : 1;
    }

    /* renamed from: j */
    private String m19302j(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f16917a.getString(C4418n0.f17032o, str, str2);
            }
        }
        return str;
    }

    @Override // com.google.android.exoplayer2.p323ui.AbstractC4460v0
    /* renamed from: a */
    public String mo15615a(C2503v0 c2503v0) {
        int m19301i = m19301i(c2503v0);
        String m19302j = m19301i == 2 ? m19302j(m19300h(c2503v0), m19299g(c2503v0), m19295c(c2503v0)) : m19301i == 1 ? m19302j(m19297e(c2503v0), m19294b(c2503v0), m19295c(c2503v0)) : m19297e(c2503v0);
        return m19302j.length() == 0 ? this.f16917a.getString(C4418n0.f17017D) : m19302j;
    }
}
