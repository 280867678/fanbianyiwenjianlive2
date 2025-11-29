package com.google.android.exoplayer2.text.p214f;

import android.text.Layout;
import com.google.android.exoplayer2.util.C6808a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.text.f.e */
/* loaded from: classes4.dex */
final class C6642e {

    /* renamed from: a */
    public static final int f21550a = -1;

    /* renamed from: b */
    public static final int f21551b = 0;

    /* renamed from: c */
    public static final int f21552c = 1;

    /* renamed from: d */
    public static final int f21553d = 2;

    /* renamed from: e */
    public static final int f21554e = 3;

    /* renamed from: f */
    public static final int f21555f = 1;

    /* renamed from: g */
    public static final int f21556g = 2;

    /* renamed from: h */
    public static final int f21557h = 3;

    /* renamed from: i */
    private static final int f21558i = 0;

    /* renamed from: j */
    private static final int f21559j = 1;

    /* renamed from: k */
    private String f21560k;

    /* renamed from: l */
    private int f21561l;

    /* renamed from: m */
    private boolean f21562m;

    /* renamed from: n */
    private int f21563n;

    /* renamed from: o */
    private boolean f21564o;

    /* renamed from: p */
    private int f21565p = -1;

    /* renamed from: q */
    private int f21566q = -1;

    /* renamed from: r */
    private int f21567r = -1;

    /* renamed from: s */
    private int f21568s = -1;

    /* renamed from: t */
    private int f21569t = -1;

    /* renamed from: u */
    private float f21570u;

    /* renamed from: v */
    private String f21571v;

    /* renamed from: w */
    private C6642e f21572w;

    /* renamed from: x */
    private Layout.Alignment f21573x;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.f.e$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6643a {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.text.f.e$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6644b {
    }

    /* renamed from: a */
    public int m48577a() {
        if (this.f21567r == -1 && this.f21568s == -1) {
            return -1;
        }
        int i = 0;
        int i2 = this.f21567r == 1 ? 1 : 0;
        if (this.f21568s == 1) {
            i = 2;
        }
        return i2 | i;
    }

    /* renamed from: b */
    public boolean m48569b() {
        return this.f21565p == 1;
    }

    /* renamed from: a */
    public C6642e m48570a(boolean z) {
        C6808a.m47822b(this.f21572w == null);
        this.f21565p = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public boolean m48564c() {
        return this.f21566q == 1;
    }

    /* renamed from: b */
    public C6642e m48565b(boolean z) {
        C6808a.m47822b(this.f21572w == null);
        this.f21566q = z ? 1 : 0;
        return this;
    }

    /* renamed from: c */
    public C6642e m48562c(boolean z) {
        C6808a.m47822b(this.f21572w == null);
        this.f21567r = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public C6642e m48560d(boolean z) {
        C6808a.m47822b(this.f21572w == null);
        this.f21568s = z ? 1 : 0;
        return this;
    }

    /* renamed from: d */
    public String m48561d() {
        return this.f21560k;
    }

    /* renamed from: a */
    public C6642e m48571a(String str) {
        C6808a.m47822b(this.f21572w == null);
        this.f21560k = str;
        return this;
    }

    /* renamed from: e */
    public int m48559e() {
        if (this.f21562m) {
            return this.f21561l;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    /* renamed from: a */
    public C6642e m48575a(int i) {
        C6808a.m47822b(this.f21572w == null);
        this.f21561l = i;
        this.f21562m = true;
        return this;
    }

    /* renamed from: f */
    public boolean m48558f() {
        return this.f21562m;
    }

    /* renamed from: g */
    public int m48557g() {
        if (this.f21564o) {
            return this.f21563n;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    /* renamed from: b */
    public C6642e m48568b(int i) {
        this.f21563n = i;
        this.f21564o = true;
        return this;
    }

    /* renamed from: h */
    public boolean m48556h() {
        return this.f21564o;
    }

    /* renamed from: a */
    public C6642e m48573a(C6642e eVar) {
        return m48572a(eVar, false);
    }

    /* renamed from: b */
    public C6642e m48567b(C6642e eVar) {
        return m48572a(eVar, true);
    }

    /* renamed from: a */
    private C6642e m48572a(C6642e eVar, boolean z) {
        if (eVar != null) {
            if (!this.f21562m && eVar.f21562m) {
                m48575a(eVar.f21561l);
            }
            if (this.f21567r == -1) {
                this.f21567r = eVar.f21567r;
            }
            if (this.f21568s == -1) {
                this.f21568s = eVar.f21568s;
            }
            if (this.f21560k == null) {
                this.f21560k = eVar.f21560k;
            }
            if (this.f21565p == -1) {
                this.f21565p = eVar.f21565p;
            }
            if (this.f21566q == -1) {
                this.f21566q = eVar.f21566q;
            }
            if (this.f21573x == null) {
                this.f21573x = eVar.f21573x;
            }
            if (this.f21569t == -1) {
                this.f21569t = eVar.f21569t;
                this.f21570u = eVar.f21570u;
            }
            if (z && !this.f21564o && eVar.f21564o) {
                m48568b(eVar.f21563n);
            }
        }
        return this;
    }

    /* renamed from: b */
    public C6642e m48566b(String str) {
        this.f21571v = str;
        return this;
    }

    /* renamed from: i */
    public String m48555i() {
        return this.f21571v;
    }

    /* renamed from: j */
    public Layout.Alignment m48554j() {
        return this.f21573x;
    }

    /* renamed from: a */
    public C6642e m48574a(Layout.Alignment alignment) {
        this.f21573x = alignment;
        return this;
    }

    /* renamed from: a */
    public C6642e m48576a(float f) {
        this.f21570u = f;
        return this;
    }

    /* renamed from: c */
    public C6642e m48563c(int i) {
        this.f21569t = i;
        return this;
    }

    /* renamed from: k */
    public int m48553k() {
        return this.f21569t;
    }

    /* renamed from: l */
    public float m48552l() {
        return this.f21570u;
    }
}
