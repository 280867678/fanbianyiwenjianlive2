package p067e.p130f.p131a.p135d;

import android.os.Handler;

/* renamed from: e.f.a.d.o */
/* loaded from: classes.dex */
public class ExtractFrameWorkThread extends Thread {

    /* renamed from: b */
    public String f13203b;

    /* renamed from: c */
    public String f13204c;

    /* renamed from: d */
    public long f13205d;

    /* renamed from: e */
    public long f13206e;

    /* renamed from: f */
    public int f13207f;

    /* renamed from: g */
    public VideoExtractFrameAsyncUtils f13208g;

    public ExtractFrameWorkThread(int i, int i2, Handler handler, String str, String str2, long j, long j2, int i3) {
        this.f13203b = str;
        this.f13204c = str2;
        this.f13205d = j;
        this.f13206e = j2;
        this.f13207f = i3;
        this.f13208g = new VideoExtractFrameAsyncUtils(i, i2, handler);
    }

    /* renamed from: a */
    public void m9096a() {
        VideoExtractFrameAsyncUtils o0Var = this.f13208g;
        if (o0Var != null) {
            o0Var.m9095a();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        this.f13208g.m9092a(this.f13203b, this.f13204c, this.f13205d, this.f13206e, this.f13207f);
    }
}
