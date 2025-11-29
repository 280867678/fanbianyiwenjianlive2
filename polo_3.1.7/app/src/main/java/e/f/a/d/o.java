package e.f.a.d;

import android.os.Handler;

/* compiled from: ExtractFrameWorkThread.java */
/* loaded from: classes.dex */
public class o extends Thread {

    /* renamed from: b  reason: collision with root package name */
    public String f8729b;

    /* renamed from: c  reason: collision with root package name */
    public String f8730c;

    /* renamed from: d  reason: collision with root package name */
    public long f8731d;

    /* renamed from: e  reason: collision with root package name */
    public long f8732e;

    /* renamed from: f  reason: collision with root package name */
    public int f8733f;

    /* renamed from: g  reason: collision with root package name */
    public o0 f8734g;

    public o(int i2, int i3, Handler handler, String str, String str2, long j, long j2, int i4) {
        this.f8729b = str;
        this.f8730c = str2;
        this.f8731d = j;
        this.f8732e = j2;
        this.f8733f = i4;
        this.f8734g = new o0(i2, i3, handler);
    }

    public void a() {
        o0 o0Var = this.f8734g;
        if (o0Var != null) {
            o0Var.a();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        this.f8734g.a(this.f8729b, this.f8730c, this.f8731d, this.f8732e, this.f8733f);
    }
}
