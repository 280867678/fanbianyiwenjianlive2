package com.google.android.exoplayer2.p322ui;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;

/* renamed from: com.google.android.exoplayer2.ui.c0 */
/* loaded from: classes.dex */
public class C4418c0 implements AbstractC4482v0 {

    /* renamed from: a */
    private final Resources f16930a;

    public C4418c0(Resources resources) {
        this.f16930a = (Resources) C2445f.m17560e(resources);
    }

    /* renamed from: b */
    private String m11373b(C2521v0 c2521v0) {
        Resources resources;
        int i;
        int i2 = c2521v0.f10681y;
        if (i2 == -1 || i2 < 1) {
            return "";
        }
        if (i2 == 1) {
            resources = this.f16930a;
            i = C4440n0.f17047q;
        } else if (i2 == 2) {
            resources = this.f16930a;
            i = C4440n0.f17056z;
        } else if (i2 == 6 || i2 == 7) {
            resources = this.f16930a;
            i = C4440n0.f17028B;
        } else if (i2 != 8) {
            resources = this.f16930a;
            i = C4440n0.f17027A;
        } else {
            resources = this.f16930a;
            i = C4440n0.f17029C;
        }
        return resources.getString(i);
    }

    /* renamed from: c */
    private String m11372c(C2521v0 c2521v0) {
        int i = c2521v0.f10664h;
        return i == -1 ? "" : this.f16930a.getString(C4440n0.f17046p, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m11371d(C2521v0 c2521v0) {
        return TextUtils.isEmpty(c2521v0.f10658b) ? "" : c2521v0.f10658b;
    }

    /* renamed from: e */
    private String m11370e(C2521v0 c2521v0) {
        String m11365j = m11365j(m11369f(c2521v0), m11367h(c2521v0));
        return TextUtils.isEmpty(m11365j) ? m11371d(c2521v0) : m11365j;
    }

    /* renamed from: f */
    private String m11369f(C2521v0 c2521v0) {
        String str = c2521v0.f10659c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (C2476p0.f10472a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    /* renamed from: g */
    private String m11368g(C2521v0 c2521v0) {
        int i = c2521v0.f10673q;
        int i2 = c2521v0.f10674r;
        return (i == -1 || i2 == -1) ? "" : this.f16930a.getString(C4440n0.f17048r, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: h */
    private String m11367h(C2521v0 c2521v0) {
        String string = (c2521v0.f10661e & 2) != 0 ? this.f16930a.getString(C4440n0.f17049s) : "";
        if ((c2521v0.f10661e & 4) != 0) {
            string = m11365j(string, this.f16930a.getString(C4440n0.f17052v));
        }
        if ((c2521v0.f10661e & 8) != 0) {
            string = m11365j(string, this.f16930a.getString(C4440n0.f17051u));
        }
        return (c2521v0.f10661e & 1088) != 0 ? m11365j(string, this.f16930a.getString(C4440n0.f17050t)) : string;
    }

    /* renamed from: i */
    private static int m11366i(C2521v0 c2521v0) {
        int m17276l = C2488x.m17276l(c2521v0.f10668l);
        if (m17276l != -1) {
            return m17276l;
        }
        if (C2488x.m17273o(c2521v0.f10665i) != null) {
            return 2;
        }
        if (C2488x.m17285c(c2521v0.f10665i) != null) {
            return 1;
        }
        if (c2521v0.f10673q != -1 || c2521v0.f10674r != -1) {
            return 2;
        }
        return (c2521v0.f10681y == -1 && c2521v0.f10682z == -1) ? -1 : 1;
    }

    /* renamed from: j */
    private String m11365j(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f16930a.getString(C4440n0.f17045o, str, str2);
            }
        }
        return str;
    }

    @Override // com.google.android.exoplayer2.p322ui.AbstractC4482v0
    /* renamed from: a */
    public String mo11250a(C2521v0 c2521v0) {
        int m11366i = m11366i(c2521v0);
        String m11365j = m11366i == 2 ? m11365j(m11367h(c2521v0), m11368g(c2521v0), m11372c(c2521v0)) : m11366i == 1 ? m11365j(m11370e(c2521v0), m11373b(c2521v0), m11372c(c2521v0)) : m11370e(c2521v0);
        return m11365j.length() == 0 ? this.f16930a.getString(C4440n0.f17030D) : m11365j;
    }
}
