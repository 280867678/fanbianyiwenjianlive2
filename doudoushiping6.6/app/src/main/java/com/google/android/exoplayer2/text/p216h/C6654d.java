package com.google.android.exoplayer2.text.p216h;

import android.text.Layout;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.h.d */
/* loaded from: classes4.dex */
public final class C6654d {

    /* renamed from: a */
    public static final int f21627a = -1;

    /* renamed from: b */
    public static final int f21628b = 0;

    /* renamed from: c */
    public static final int f21629c = 1;

    /* renamed from: d */
    public static final int f21630d = 2;

    /* renamed from: e */
    public static final int f21631e = 3;

    /* renamed from: f */
    public static final int f21632f = 1;

    /* renamed from: g */
    public static final int f21633g = 2;

    /* renamed from: h */
    public static final int f21634h = 3;

    /* renamed from: i */
    private static final int f21635i = 0;

    /* renamed from: j */
    private static final int f21636j = 1;

    /* renamed from: k */
    private String f21637k;

    /* renamed from: l */
    private String f21638l;

    /* renamed from: m */
    private List<String> f21639m;

    /* renamed from: n */
    private String f21640n;

    /* renamed from: o */
    private String f21641o;

    /* renamed from: p */
    private int f21642p;

    /* renamed from: q */
    private boolean f21643q;

    /* renamed from: r */
    private int f21644r;

    /* renamed from: s */
    private boolean f21645s;

    /* renamed from: t */
    private int f21646t;

    /* renamed from: u */
    private int f21647u;

    /* renamed from: v */
    private int f21648v;

    /* renamed from: w */
    private int f21649w;

    /* renamed from: x */
    private int f21650x;

    /* renamed from: y */
    private float f21651y;

    /* renamed from: z */
    private Layout.Alignment f21652z;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.h.d$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6655a {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.h.d$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6656b {
    }

    public C6654d() {
        m48525a();
    }

    /* renamed from: a */
    public void m48525a() {
        this.f21637k = "";
        this.f21638l = "";
        this.f21639m = Collections.emptyList();
        this.f21640n = "";
        this.f21641o = null;
        this.f21643q = false;
        this.f21645s = false;
        this.f21646t = -1;
        this.f21647u = -1;
        this.f21648v = -1;
        this.f21649w = -1;
        this.f21650x = -1;
        this.f21652z = null;
    }

    /* renamed from: a */
    public void m48519a(String str) {
        this.f21637k = str;
    }

    /* renamed from: b */
    public void m48512b(String str) {
        this.f21638l = str;
    }

    /* renamed from: a */
    public void m48515a(String[] strArr) {
        this.f21639m = Arrays.asList(strArr);
    }

    /* renamed from: c */
    public void m48509c(String str) {
        this.f21640n = str;
    }

    /* renamed from: a */
    public int m48518a(String str, String str2, String[] strArr, String str3) {
        if (this.f21637k.isEmpty() && this.f21638l.isEmpty() && this.f21639m.isEmpty() && this.f21640n.isEmpty()) {
            return str2.isEmpty() ? 1 : 0;
        }
        int a = m48522a(m48522a(m48522a(0, this.f21637k, str, 1073741824), this.f21638l, str2, 2), this.f21640n, str3, 4);
        if (a == -1 || !Arrays.asList(strArr).containsAll(this.f21639m)) {
            return 0;
        }
        return a + (this.f21639m.size() * 4);
    }

    /* renamed from: b */
    public int m48514b() {
        if (this.f21648v == -1 && this.f21649w == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f21648v == 1 ? 1 : 0;
        if (this.f21649w == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: c */
    public boolean m48510c() {
        return this.f21646t == 1;
    }

    /* renamed from: a */
    public C6654d m48516a(boolean z) {
        this.f21646t = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public boolean m48507d() {
        return this.f21647u == 1;
    }

    /* renamed from: b */
    public C6654d m48511b(boolean z) {
        this.f21647u = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public C6654d m48508c(boolean z) {
        this.f21648v = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public C6654d m48505d(boolean z) {
        this.f21649w = z ? 1 : 0;
        return this;
    }

    /* renamed from: e */
    public String m48504e() {
        return this.f21641o;
    }

    /* renamed from: d */
    public C6654d m48506d(String str) {
        this.f21641o = C6812ad.m47737d(str);
        return this;
    }

    /* renamed from: f */
    public int m48503f() {
        if (this.f21643q) {
            return this.f21642p;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* renamed from: a */
    public C6654d m48523a(int i) {
        this.f21642p = i;
        this.f21643q = true;
        return this;
    }

    /* renamed from: g */
    public boolean m48502g() {
        return this.f21643q;
    }

    /* renamed from: h */
    public int m48501h() {
        if (this.f21645s) {
            return this.f21644r;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* renamed from: b */
    public C6654d m48513b(int i) {
        this.f21644r = i;
        this.f21645s = true;
        return this;
    }

    /* renamed from: i */
    public boolean m48500i() {
        return this.f21645s;
    }

    /* renamed from: j */
    public Layout.Alignment m48499j() {
        return this.f21652z;
    }

    /* renamed from: a */
    public C6654d m48521a(Layout.Alignment alignment) {
        this.f21652z = alignment;
        return this;
    }

    /* renamed from: a */
    public C6654d m48524a(float f) {
        this.f21651y = f;
        return this;
    }

    /* renamed from: a */
    public C6654d m48517a(short s) {
        this.f21650x = s;
        return this;
    }

    /* renamed from: k */
    public int m48498k() {
        return this.f21650x;
    }

    /* renamed from: l */
    public float m48497l() {
        return this.f21651y;
    }

    /* renamed from: a */
    public void m48520a(C6654d dVar) {
        if (dVar.f21643q) {
            m48523a(dVar.f21642p);
        }
        int i = dVar.f21648v;
        if (i != -1) {
            this.f21648v = i;
        }
        int i2 = dVar.f21649w;
        if (i2 != -1) {
            this.f21649w = i2;
        }
        String str = dVar.f21641o;
        if (str != null) {
            this.f21641o = str;
        }
        if (this.f21646t == -1) {
            this.f21646t = dVar.f21646t;
        }
        if (this.f21647u == -1) {
            this.f21647u = dVar.f21647u;
        }
        if (this.f21652z == null) {
            this.f21652z = dVar.f21652z;
        }
        if (this.f21650x == -1) {
            this.f21650x = dVar.f21650x;
            this.f21651y = dVar.f21651y;
        }
        if (dVar.f21645s) {
            m48513b(dVar.f21644r);
        }
    }

    /* renamed from: a */
    private static int m48522a(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }
}
