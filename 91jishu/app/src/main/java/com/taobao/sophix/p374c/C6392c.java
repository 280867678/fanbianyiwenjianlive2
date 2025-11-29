package com.taobao.sophix.p374c;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.taobao.sophix.c.c */
/* loaded from: classes.dex */
public class C6392c {

    /* renamed from: j */
    private static String f25680j = UUID.randomUUID().toString();

    /* renamed from: k */
    private static AtomicInteger f25681k = new AtomicInteger(0);

    /* renamed from: a */
    public String f25682a;

    /* renamed from: b */
    public int f25683b;

    /* renamed from: c */
    public String f25684c;

    /* renamed from: d */
    public int f25685d;

    /* renamed from: e */
    public long f25686e;

    /* renamed from: f */
    public int f25687f;

    /* renamed from: g */
    public long f25688g;

    /* renamed from: h */
    public int f25689h;

    /* renamed from: i */
    public int f25690i;

    public C6392c(int i) {
        this.f25686e = -9999L;
        this.f25687f = -9999;
        this.f25688g = -9999L;
        this.f25689h = -9999;
        this.f25690i = -9999;
        this.f25682a = f25680j + "-" + f25681k.incrementAndGet();
        this.f25683b = i;
    }

    public C6392c(C6392c c6392c) {
        this.f25686e = -9999L;
        this.f25687f = -9999;
        this.f25688g = -9999L;
        this.f25689h = -9999;
        this.f25690i = -9999;
        this.f25682a = c6392c.f25682a;
        this.f25683b = c6392c.f25683b;
        this.f25684c = c6392c.f25684c;
        this.f25685d = c6392c.f25685d;
        this.f25686e = c6392c.f25686e;
        this.f25687f = c6392c.f25687f;
        this.f25688g = c6392c.f25688g;
        this.f25689h = c6392c.f25689h;
        this.f25690i = c6392c.f25690i;
    }

    /* renamed from: a */
    public void m4686a() {
        this.f25684c = null;
        this.f25686e = -9999L;
        this.f25690i = -9999;
    }

    /* renamed from: b */
    public String m4685b() {
        StringBuilder sb = new StringBuilder("path");
        sb.append("=");
        sb.append(this.f25683b);
        if (this.f25686e != -9999) {
            sb.append(",");
            sb.append("cost");
            sb.append("=");
            sb.append(this.f25686e);
        }
        if (this.f25688g != -9999) {
            sb.append(",");
            sb.append("dex");
            sb.append("=");
            sb.append(this.f25688g);
        }
        if (this.f25687f != -9999) {
            sb.append(",");
            sb.append("genre");
            sb.append("=");
            sb.append(this.f25687f);
        }
        if (this.f25689h != -9999) {
            sb.append(",");
            sb.append("load");
            sb.append("=");
            sb.append(this.f25689h);
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PatchStat{");
        sb.append("id='");
        sb.append(this.f25682a);
        sb.append('\'');
        sb.append(", path=");
        sb.append(this.f25683b);
        sb.append(", status='");
        sb.append(this.f25684c);
        sb.append('\'');
        sb.append(", version='");
        sb.append(this.f25685d);
        sb.append('\'');
        if (this.f25686e != -9999) {
            sb.append(", cost=");
            sb.append(this.f25686e);
        }
        if (this.f25687f != -9999) {
            sb.append(", genre=");
            sb.append(this.f25687f);
        }
        if (this.f25688g != -9999) {
            sb.append(", dex=");
            sb.append(this.f25688g);
        }
        if (this.f25689h != -9999) {
            sb.append(", load=");
            sb.append(this.f25689h);
        }
        if (this.f25690i != -9999) {
            sb.append(", errorCode=");
            sb.append(this.f25690i);
        }
        sb.append('}');
        return sb.toString();
    }
}
