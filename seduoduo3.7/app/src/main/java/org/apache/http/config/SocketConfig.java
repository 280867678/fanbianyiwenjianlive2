package org.apache.http.config;

/* loaded from: classes3.dex */
public class SocketConfig implements Cloneable {

    /* renamed from: a */
    public static final SocketConfig f42807a = new Builder().m1865a();

    /* renamed from: b */
    public final int f42808b;

    /* renamed from: c */
    public final boolean f42809c;

    /* renamed from: d */
    public final int f42810d;

    /* renamed from: e */
    public final boolean f42811e;

    /* renamed from: f */
    public final boolean f42812f;

    /* renamed from: g */
    public final int f42813g;

    /* renamed from: h */
    public final int f42814h;

    /* renamed from: i */
    public final int f42815i;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public int f42816a;

        /* renamed from: b */
        public boolean f42817b;

        /* renamed from: d */
        public boolean f42819d;

        /* renamed from: f */
        public int f42821f;

        /* renamed from: g */
        public int f42822g;

        /* renamed from: h */
        public int f42823h;

        /* renamed from: c */
        public int f42818c = -1;

        /* renamed from: e */
        public boolean f42820e = true;

        /* renamed from: a */
        public SocketConfig m1865a() {
            return new SocketConfig(this.f42816a, this.f42817b, this.f42818c, this.f42819d, this.f42820e, this.f42821f, this.f42822g, this.f42823h);
        }
    }

    public SocketConfig(int i, boolean z, int i2, boolean z2, boolean z3, int i3, int i4, int i5) {
        this.f42808b = i;
        this.f42809c = z;
        this.f42810d = i2;
        this.f42811e = z2;
        this.f42812f = z3;
        this.f42813g = i3;
        this.f42814h = i4;
        this.f42815i = i5;
    }

    /* renamed from: a */
    public int m1872a() {
        return this.f42814h;
    }

    /* renamed from: c */
    public int m1871c() {
        return this.f42813g;
    }

    /* renamed from: d */
    public int m1870d() {
        return this.f42810d;
    }

    /* renamed from: e */
    public int m1869e() {
        return this.f42808b;
    }

    /* renamed from: f */
    public boolean m1868f() {
        return this.f42811e;
    }

    /* renamed from: g */
    public boolean m1867g() {
        return this.f42809c;
    }

    /* renamed from: h */
    public boolean m1866h() {
        return this.f42812f;
    }

    public String toString() {
        return "[soTimeout=" + this.f42808b + ", soReuseAddress=" + this.f42809c + ", soLinger=" + this.f42810d + ", soKeepAlive=" + this.f42811e + ", tcpNoDelay=" + this.f42812f + ", sndBufSize=" + this.f42813g + ", rcvBufSize=" + this.f42814h + ", backlogSize=" + this.f42815i + "]";
    }

    public SocketConfig clone() throws CloneNotSupportedException {
        return (SocketConfig) super.clone();
    }
}
