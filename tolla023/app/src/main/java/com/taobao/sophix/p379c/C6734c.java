package com.taobao.sophix.p379c;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.c.c */
/* loaded from: classes.dex */
public class C6734c {

    /* renamed from: j */
    private static String f26438j = UUID.randomUUID().toString();

    /* renamed from: k */
    private static AtomicInteger f26439k = new AtomicInteger(0);

    /* renamed from: a */
    public String f26440a;

    /* renamed from: b */
    public int f26441b;

    /* renamed from: c */
    public String f26442c;

    /* renamed from: d */
    public int f26443d;

    /* renamed from: e */
    public long f26444e;

    /* renamed from: f */
    public int f26445f;

    /* renamed from: g */
    public long f26446g;

    /* renamed from: h */
    public int f26447h;

    /* renamed from: i */
    public int f26448i;

    public C6734c(int i) {
        this.f26444e = -9999L;
        this.f26445f = -9999;
        this.f26446g = -9999L;
        this.f26447h = -9999;
        this.f26448i = -9999;
        this.f26440a = f26438j + "-" + f26439k.incrementAndGet();
        this.f26441b = i;
    }

    public C6734c(C6734c c6734c) {
        this.f26444e = -9999L;
        this.f26445f = -9999;
        this.f26446g = -9999L;
        this.f26447h = -9999;
        this.f26448i = -9999;
        this.f26440a = c6734c.f26440a;
        this.f26441b = c6734c.f26441b;
        this.f26442c = c6734c.f26442c;
        this.f26443d = c6734c.f26443d;
        this.f26444e = c6734c.f26444e;
        this.f26445f = c6734c.f26445f;
        this.f26446g = c6734c.f26446g;
        this.f26447h = c6734c.f26447h;
        this.f26448i = c6734c.f26448i;
    }

    /* renamed from: a */
    public void m4815a() {
        this.f26442c = null;
        this.f26444e = -9999L;
        this.f26448i = -9999;
    }

    /* renamed from: b */
    public String m4814b() {
        StringBuilder sb = new StringBuilder("path");
        sb.append("=");
        sb.append(this.f26441b);
        if (this.f26444e != -9999) {
            sb.append(",");
            sb.append("cost");
            sb.append("=");
            sb.append(this.f26444e);
        }
        if (this.f26446g != -9999) {
            sb.append(",");
            sb.append("dex");
            sb.append("=");
            sb.append(this.f26446g);
        }
        if (this.f26445f != -9999) {
            sb.append(",");
            sb.append("genre");
            sb.append("=");
            sb.append(this.f26445f);
        }
        if (this.f26447h != -9999) {
            sb.append(",");
            sb.append("load");
            sb.append("=");
            sb.append(this.f26447h);
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PatchStat{");
        sb.append("id='");
        sb.append(this.f26440a);
        sb.append('\'');
        sb.append(", path=");
        sb.append(this.f26441b);
        sb.append(", status='");
        sb.append(this.f26442c);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.f26443d);
        sb.append('\'');
        if (this.f26444e != -9999) {
            sb.append(", cost=");
            sb.append(this.f26444e);
        }
        if (this.f26445f != -9999) {
            sb.append(", genre=");
            sb.append(this.f26445f);
        }
        if (this.f26446g != -9999) {
            sb.append(", dex=");
            sb.append(this.f26446g);
        }
        if (this.f26447h != -9999) {
            sb.append(", load=");
            sb.append(this.f26447h);
        }
        if (this.f26448i != -9999) {
            sb.append(", errorCode=");
            sb.append(this.f26448i);
        }
        sb.append('}');
        return sb.toString();
    }
}
