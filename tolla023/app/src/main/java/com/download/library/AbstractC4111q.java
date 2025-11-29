package com.download.library;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.download.library.q */
/* loaded from: classes.dex */
public abstract class AbstractC4111q implements Serializable, Cloneable {

    /* renamed from: g */
    protected String f15278g;

    /* renamed from: h */
    protected String f15279h;

    /* renamed from: i */
    protected long f15280i;

    /* renamed from: j */
    protected String f15281j;

    /* renamed from: l */
    protected HashMap<String, String> f15283l;

    /* renamed from: a */
    protected boolean f15272a = false;

    /* renamed from: b */
    protected boolean f15273b = true;

    /* renamed from: c */
    protected int f15274c = 17301633;

    /* renamed from: d */
    protected int f15275d = 17301634;

    /* renamed from: e */
    protected boolean f15276e = true;

    /* renamed from: f */
    protected boolean f15277f = true;

    /* renamed from: k */
    protected String f15282k = "";

    /* renamed from: m */
    protected boolean f15284m = false;

    /* renamed from: n */
    protected long f15285n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15286o = 10000;

    /* renamed from: p */
    protected long f15287p = 600000;

    /* renamed from: q */
    protected boolean f15288q = false;

    /* renamed from: r */
    protected String f15289r = "";

    /* renamed from: s */
    protected String f15290s = "";

    /* renamed from: t */
    protected int f15291t = 3;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC4111q m13672a(AbstractC4111q abstractC4111q) {
        abstractC4111q.f15272a = this.f15272a;
        abstractC4111q.f15273b = this.f15273b;
        abstractC4111q.f15274c = this.f15274c;
        abstractC4111q.f15275d = this.f15275d;
        abstractC4111q.f15276e = this.f15276e;
        abstractC4111q.f15277f = this.f15277f;
        abstractC4111q.f15278g = this.f15278g;
        abstractC4111q.f15279h = this.f15279h;
        abstractC4111q.f15280i = this.f15280i;
        abstractC4111q.f15281j = this.f15281j;
        abstractC4111q.f15282k = this.f15282k;
        HashMap<String, String> hashMap = this.f15283l;
        if (hashMap != null) {
            try {
                abstractC4111q.f15283l = (HashMap) hashMap.clone();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            abstractC4111q.f15283l = null;
        }
        abstractC4111q.f15284m = this.f15284m;
        abstractC4111q.f15285n = this.f15285n;
        abstractC4111q.f15286o = this.f15286o;
        abstractC4111q.f15287p = this.f15287p;
        abstractC4111q.f15288q = this.f15288q;
        abstractC4111q.f15289r = this.f15289r;
        abstractC4111q.f15290s = this.f15290s;
        return abstractC4111q;
    }

    /* renamed from: b */
    public long m13671b() {
        return this.f15287p;
    }

    /* renamed from: c */
    public long m13670c() {
        return this.f15286o;
    }

    /* renamed from: d */
    public String m13669d() {
        return this.f15279h;
    }

    /* renamed from: e */
    public int m13668e() {
        return this.f15275d;
    }

    /* renamed from: f */
    public int m13667f() {
        return this.f15274c;
    }

    /* renamed from: g */
    public long m13666g() {
        return this.f15285n;
    }

    /* renamed from: h */
    public String mo13665h() {
        return this.f15290s;
    }

    /* renamed from: i */
    public Map<String, String> m13664i() {
        return this.f15283l;
    }

    /* renamed from: j */
    public String m13663j() {
        return this.f15281j;
    }

    /* renamed from: k */
    public String m13662k() {
        String str = this.f15289r;
        return str == null ? "" : str;
    }

    /* renamed from: l */
    public String m13661l() {
        return this.f15278g;
    }

    /* renamed from: m */
    public String m13660m() {
        return this.f15282k;
    }

    /* renamed from: o */
    public boolean m13659o() {
        return this.f15284m;
    }

    /* renamed from: p */
    public boolean m13658p() {
        return this.f15277f;
    }

    /* renamed from: q */
    public boolean m13657q() {
        return this.f15273b;
    }

    /* renamed from: r */
    public boolean m13656r() {
        return this.f15272a;
    }

    /* renamed from: s */
    public boolean m13655s() {
        return this.f15276e;
    }

    /* renamed from: t */
    public boolean m13654t() {
        return this.f15288q;
    }
}
