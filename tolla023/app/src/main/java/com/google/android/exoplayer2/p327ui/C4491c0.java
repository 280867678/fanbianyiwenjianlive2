package com.google.android.exoplayer2.p327ui;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;

/* renamed from: com.google.android.exoplayer2.ui.c0 */
/* loaded from: classes.dex */
public class C4491c0 implements AbstractC4555v0 {

    /* renamed from: a */
    private final Resources f17103a;

    public C4491c0(Resources resources) {
        this.f17103a = (Resources) C2469f.m18567e(resources);
    }

    /* renamed from: b */
    private String m12283b(C2545v0 c2545v0) {
        Resources resources;
        int i;
        int i2 = c2545v0.f10709y;
        if (i2 == -1 || i2 < 1) {
            return "";
        }
        if (i2 == 1) {
            resources = this.f17103a;
            i = C4513n0.f17220q;
        } else if (i2 == 2) {
            resources = this.f17103a;
            i = C4513n0.f17229z;
        } else if (i2 == 6 || i2 == 7) {
            resources = this.f17103a;
            i = C4513n0.f17201B;
        } else if (i2 != 8) {
            resources = this.f17103a;
            i = C4513n0.f17200A;
        } else {
            resources = this.f17103a;
            i = C4513n0.f17202C;
        }
        return resources.getString(i);
    }

    /* renamed from: c */
    private String m12282c(C2545v0 c2545v0) {
        int i = c2545v0.f10692h;
        return i == -1 ? "" : this.f17103a.getString(C4513n0.f17219p, Float.valueOf(i / 1000000.0f));
    }

    /* renamed from: d */
    private String m12281d(C2545v0 c2545v0) {
        return TextUtils.isEmpty(c2545v0.f10686b) ? "" : c2545v0.f10686b;
    }

    /* renamed from: e */
    private String m12280e(C2545v0 c2545v0) {
        String m12275j = m12275j(m12279f(c2545v0), m12277h(c2545v0));
        return TextUtils.isEmpty(m12275j) ? m12281d(c2545v0) : m12275j;
    }

    /* renamed from: f */
    private String m12279f(C2545v0 c2545v0) {
        String str = c2545v0.f10687c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        return (C2500p0.f10500a >= 21 ? Locale.forLanguageTag(str) : new Locale(str)).getDisplayName();
    }

    /* renamed from: g */
    private String m12278g(C2545v0 c2545v0) {
        int i = c2545v0.f10701q;
        int i2 = c2545v0.f10702r;
        return (i == -1 || i2 == -1) ? "" : this.f17103a.getString(C4513n0.f17221r, Integer.valueOf(i), Integer.valueOf(i2));
    }

    /* renamed from: h */
    private String m12277h(C2545v0 c2545v0) {
        String string = (c2545v0.f10689e & 2) != 0 ? this.f17103a.getString(C4513n0.f17222s) : "";
        if ((c2545v0.f10689e & 4) != 0) {
            string = m12275j(string, this.f17103a.getString(C4513n0.f17225v));
        }
        if ((c2545v0.f10689e & 8) != 0) {
            string = m12275j(string, this.f17103a.getString(C4513n0.f17224u));
        }
        return (c2545v0.f10689e & 1088) != 0 ? m12275j(string, this.f17103a.getString(C4513n0.f17223t)) : string;
    }

    /* renamed from: i */
    private static int m12276i(C2545v0 c2545v0) {
        int m18283l = C2512x.m18283l(c2545v0.f10696l);
        if (m18283l != -1) {
            return m18283l;
        }
        if (C2512x.m18280o(c2545v0.f10693i) != null) {
            return 2;
        }
        if (C2512x.m18292c(c2545v0.f10693i) != null) {
            return 1;
        }
        if (c2545v0.f10701q != -1 || c2545v0.f10702r != -1) {
            return 2;
        }
        return (c2545v0.f10709y == -1 && c2545v0.f10710z == -1) ? -1 : 1;
    }

    /* renamed from: j */
    private String m12275j(String... strArr) {
        String str = "";
        for (String str2 : strArr) {
            if (str2.length() > 0) {
                str = TextUtils.isEmpty(str) ? str2 : this.f17103a.getString(C4513n0.f17218o, str, str2);
            }
        }
        return str;
    }

    @Override // com.google.android.exoplayer2.p327ui.AbstractC4555v0
    /* renamed from: a */
    public String mo12160a(C2545v0 c2545v0) {
        int m12276i = m12276i(c2545v0);
        String m12275j = m12276i == 2 ? m12275j(m12277h(c2545v0), m12278g(c2545v0), m12282c(c2545v0)) : m12276i == 1 ? m12275j(m12280e(c2545v0), m12283b(c2545v0), m12282c(c2545v0)) : m12280e(c2545v0);
        return m12275j.length() == 0 ? this.f17103a.getString(C4513n0.f17203D) : m12275j;
    }
}
