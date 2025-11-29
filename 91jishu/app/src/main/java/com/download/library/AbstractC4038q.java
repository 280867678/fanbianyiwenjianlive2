package com.download.library;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.download.library.q */
/* loaded from: classes.dex */
public abstract class AbstractC4038q implements Serializable, Cloneable {

    /* renamed from: g */
    protected String f15105g;

    /* renamed from: h */
    protected String f15106h;

    /* renamed from: i */
    protected long f15107i;

    /* renamed from: j */
    protected String f15108j;

    /* renamed from: l */
    protected HashMap<String, String> f15110l;

    /* renamed from: a */
    protected boolean f15099a = false;

    /* renamed from: b */
    protected boolean f15100b = true;

    /* renamed from: c */
    protected int f15101c = 17301633;

    /* renamed from: d */
    protected int f15102d = 17301634;

    /* renamed from: e */
    protected boolean f15103e = true;

    /* renamed from: f */
    protected boolean f15104f = true;

    /* renamed from: k */
    protected String f15109k = "";

    /* renamed from: m */
    protected boolean f15111m = false;

    /* renamed from: n */
    protected long f15112n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15113o = 10000;

    /* renamed from: p */
    protected long f15114p = 600000;

    /* renamed from: q */
    protected boolean f15115q = false;

    /* renamed from: r */
    protected String f15116r = "";

    /* renamed from: s */
    protected String f15117s = "";

    /* renamed from: t */
    protected int f15118t = 3;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC4038q m12761a(AbstractC4038q abstractC4038q) {
        abstractC4038q.f15099a = this.f15099a;
        abstractC4038q.f15100b = this.f15100b;
        abstractC4038q.f15101c = this.f15101c;
        abstractC4038q.f15102d = this.f15102d;
        abstractC4038q.f15103e = this.f15103e;
        abstractC4038q.f15104f = this.f15104f;
        abstractC4038q.f15105g = this.f15105g;
        abstractC4038q.f15106h = this.f15106h;
        abstractC4038q.f15107i = this.f15107i;
        abstractC4038q.f15108j = this.f15108j;
        abstractC4038q.f15109k = this.f15109k;
        HashMap<String, String> hashMap = this.f15110l;
        if (hashMap != null) {
            try {
                abstractC4038q.f15110l = (HashMap) hashMap.clone();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            abstractC4038q.f15110l = null;
        }
        abstractC4038q.f15111m = this.f15111m;
        abstractC4038q.f15112n = this.f15112n;
        abstractC4038q.f15113o = this.f15113o;
        abstractC4038q.f15114p = this.f15114p;
        abstractC4038q.f15115q = this.f15115q;
        abstractC4038q.f15116r = this.f15116r;
        abstractC4038q.f15117s = this.f15117s;
        return abstractC4038q;
    }

    /* renamed from: b */
    public long m12760b() {
        return this.f15114p;
    }

    /* renamed from: c */
    public long m12759c() {
        return this.f15113o;
    }

    /* renamed from: d */
    public String m12758d() {
        return this.f15106h;
    }

    /* renamed from: e */
    public int m12757e() {
        return this.f15102d;
    }

    /* renamed from: f */
    public int m12756f() {
        return this.f15101c;
    }

    /* renamed from: g */
    public long m12755g() {
        return this.f15112n;
    }

    /* renamed from: h */
    public String mo12754h() {
        return this.f15117s;
    }

    /* renamed from: i */
    public Map<String, String> m12753i() {
        return this.f15110l;
    }

    /* renamed from: j */
    public String m12752j() {
        return this.f15108j;
    }

    /* renamed from: k */
    public String m12751k() {
        String str = this.f15116r;
        return str == null ? "" : str;
    }

    /* renamed from: m */
    public String m12750m() {
        return this.f15105g;
    }

    /* renamed from: n */
    public String m12749n() {
        return this.f15109k;
    }

    /* renamed from: o */
    public boolean m12748o() {
        return this.f15111m;
    }

    /* renamed from: p */
    public boolean m12747p() {
        return this.f15104f;
    }

    /* renamed from: q */
    public boolean m12746q() {
        return this.f15100b;
    }

    /* renamed from: r */
    public boolean m12745r() {
        return this.f15099a;
    }

    /* renamed from: s */
    public boolean m12744s() {
        return this.f15103e;
    }

    /* renamed from: t */
    public boolean m12743t() {
        return this.f15115q;
    }
}
