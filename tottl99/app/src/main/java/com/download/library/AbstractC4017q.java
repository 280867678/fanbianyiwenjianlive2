package com.download.library;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.download.library.q */
/* loaded from: classes.dex */
public abstract class AbstractC4017q implements Serializable, Cloneable {

    /* renamed from: g */
    protected String f15094g;

    /* renamed from: h */
    protected String f15095h;

    /* renamed from: i */
    protected long f15096i;

    /* renamed from: j */
    protected String f15097j;

    /* renamed from: l */
    protected HashMap<String, String> f15099l;

    /* renamed from: a */
    protected boolean f15088a = false;

    /* renamed from: b */
    protected boolean f15089b = true;

    /* renamed from: c */
    protected int f15090c = 17301633;

    /* renamed from: d */
    protected int f15091d = 17301634;

    /* renamed from: e */
    protected boolean f15092e = true;

    /* renamed from: f */
    protected boolean f15093f = true;

    /* renamed from: k */
    protected String f15098k = "";

    /* renamed from: m */
    protected boolean f15100m = false;

    /* renamed from: n */
    protected long f15101n = Long.MAX_VALUE;

    /* renamed from: o */
    protected long f15102o = 10000;

    /* renamed from: p */
    protected long f15103p = 600000;

    /* renamed from: q */
    protected boolean f15104q = false;

    /* renamed from: r */
    protected String f15105r = "";

    /* renamed from: s */
    protected String f15106s = "";

    /* renamed from: t */
    protected int f15107t = 3;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC4017q mo14321a(AbstractC4017q abstractC4017q) {
        abstractC4017q.f15088a = this.f15088a;
        abstractC4017q.f15089b = this.f15089b;
        abstractC4017q.f15090c = this.f15090c;
        abstractC4017q.f15091d = this.f15091d;
        abstractC4017q.f15092e = this.f15092e;
        abstractC4017q.f15093f = this.f15093f;
        abstractC4017q.f15094g = this.f15094g;
        abstractC4017q.f15095h = this.f15095h;
        abstractC4017q.f15096i = this.f15096i;
        abstractC4017q.f15097j = this.f15097j;
        abstractC4017q.f15098k = this.f15098k;
        HashMap<String, String> hashMap = this.f15099l;
        if (hashMap != null) {
            try {
                abstractC4017q.f15099l = (HashMap) hashMap.clone();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } else {
            abstractC4017q.f15099l = null;
        }
        abstractC4017q.f15100m = this.f15100m;
        abstractC4017q.f15101n = this.f15101n;
        abstractC4017q.f15102o = this.f15102o;
        abstractC4017q.f15103p = this.f15103p;
        abstractC4017q.f15104q = this.f15104q;
        abstractC4017q.f15105r = this.f15105r;
        abstractC4017q.f15106s = this.f15106s;
        return abstractC4017q;
    }

    /* renamed from: b */
    public long mo14322b() {
        return this.f15103p;
    }

    /* renamed from: c */
    public long mo14323c() {
        return this.f15102o;
    }

    /* renamed from: d */
    public String mo14324d() {
        return this.f15095h;
    }

    /* renamed from: e */
    public int mo14325e() {
        return this.f15091d;
    }

    /* renamed from: f */
    public int mo14326f() {
        return this.f15090c;
    }

    /* renamed from: g */
    public long mo14327g() {
        return this.f15101n;
    }

    /* renamed from: h */
    public String mo14280h() {
        return this.f15106s;
    }

    /* renamed from: i */
    public Map<String, String> mo14328i() {
        return this.f15099l;
    }

    /* renamed from: j */
    public String mo14329j() {
        return this.f15097j;
    }

    /* renamed from: k */
    public String mo14330k() {
        String str = this.f15105r;
        return str == null ? "" : str;
    }

    /* renamed from: m */
    public String mo14331m() {
        return this.f15094g;
    }

    /* renamed from: n */
    public String mo14332n() {
        return this.f15098k;
    }

    /* renamed from: o */
    public boolean mo14333o() {
        return this.f15100m;
    }

    /* renamed from: p */
    public boolean mo14334p() {
        return this.f15093f;
    }

    /* renamed from: q */
    public boolean mo14335q() {
        return this.f15089b;
    }

    /* renamed from: r */
    public boolean mo14336r() {
        return this.f15088a;
    }

    /* renamed from: s */
    public boolean mo14337s() {
        return this.f15092e;
    }

    /* renamed from: t */
    public boolean mo14338t() {
        return this.f15104q;
    }
}
