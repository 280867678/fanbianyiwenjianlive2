package com.taobao.sophix.p375c;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.c.c */
/* loaded from: classes.dex */
public class C6365c {

    /* renamed from: j */
    private static String f23523j = UUID.randomUUID().toString();

    /* renamed from: k */
    private static AtomicInteger f23524k = new AtomicInteger(0);

    /* renamed from: a */
    public String f23525a;

    /* renamed from: b */
    public int f23526b;

    /* renamed from: c */
    public String f23527c;

    /* renamed from: d */
    public int f23528d;

    /* renamed from: e */
    public long f23529e;

    /* renamed from: f */
    public int f23530f;

    /* renamed from: g */
    public long f23531g;

    /* renamed from: h */
    public int f23532h;

    /* renamed from: i */
    public int f23533i;

    public C6365c(int i) {
        this.f23529e = -9999L;
        this.f23530f = -9999;
        this.f23531g = -9999L;
        this.f23532h = -9999;
        this.f23533i = -9999;
        this.f23525a = f23523j + "-" + f23524k.incrementAndGet();
        this.f23526b = i;
    }

    public C6365c(C6365c c6365c) {
        this.f23529e = -9999L;
        this.f23530f = -9999;
        this.f23531g = -9999L;
        this.f23532h = -9999;
        this.f23533i = -9999;
        this.f23525a = c6365c.f23525a;
        this.f23526b = c6365c.f23526b;
        this.f23527c = c6365c.f23527c;
        this.f23528d = c6365c.f23528d;
        this.f23529e = c6365c.f23529e;
        this.f23530f = c6365c.f23530f;
        this.f23531g = c6365c.f23531g;
        this.f23532h = c6365c.f23532h;
        this.f23533i = c6365c.f23533i;
    }

    /* renamed from: a */
    public void mo23331a() {
        this.f23527c = null;
        this.f23529e = -9999L;
        this.f23533i = -9999;
    }

    /* renamed from: b */
    public String mo23332b() {
        StringBuilder sb = new StringBuilder("path");
        sb.append("=");
        sb.append(this.f23526b);
        if (this.f23529e != -9999) {
            sb.append(",");
            sb.append("cost");
            sb.append("=");
            sb.append(this.f23529e);
        }
        if (this.f23531g != -9999) {
            sb.append(",");
            sb.append("dex");
            sb.append("=");
            sb.append(this.f23531g);
        }
        if (this.f23530f != -9999) {
            sb.append(",");
            sb.append("genre");
            sb.append("=");
            sb.append(this.f23530f);
        }
        if (this.f23532h != -9999) {
            sb.append(",");
            sb.append("load");
            sb.append("=");
            sb.append(this.f23532h);
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PatchStat{");
        sb.append("id='");
        sb.append(this.f23525a);
        sb.append('\'');
        sb.append(", path=");
        sb.append(this.f23526b);
        sb.append(", status='");
        sb.append(this.f23527c);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.f23528d);
        sb.append('\'');
        if (this.f23529e != -9999) {
            sb.append(", cost=");
            sb.append(this.f23529e);
        }
        if (this.f23530f != -9999) {
            sb.append(", genre=");
            sb.append(this.f23530f);
        }
        if (this.f23531g != -9999) {
            sb.append(", dex=");
            sb.append(this.f23531g);
        }
        if (this.f23532h != -9999) {
            sb.append(", load=");
            sb.append(this.f23532h);
        }
        if (this.f23533i != -9999) {
            sb.append(", errorCode=");
            sb.append(this.f23533i);
        }
        sb.append('}');
        return sb.toString();
    }
}
