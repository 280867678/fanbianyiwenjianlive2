package d.c.c.c.k;

import android.os.Handler;

/* compiled from: BaseTask.java */
/* loaded from: classes.dex */
public abstract class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Handler f7627a;

    /* renamed from: b  reason: collision with root package name */
    private final long f7628b;

    /* renamed from: c  reason: collision with root package name */
    private final long f7629c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Handler handler, long j2, long j3) {
        this.f7627a = handler;
        this.f7628b = j2;
        this.f7629c = j3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (b() > 0) {
            this.f7627a.postDelayed(this, b());
        } else {
            this.f7627a.post(this);
        }
    }

    long b() {
        return this.f7628b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return this.f7629c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        if (j2 > 0) {
            this.f7627a.postDelayed(this, j2);
        } else {
            this.f7627a.post(this);
        }
    }
}
