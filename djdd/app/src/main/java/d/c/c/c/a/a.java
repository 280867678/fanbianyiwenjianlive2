package d.c.c.c.a;

import android.os.FileObserver;
import android.os.SystemClock;
import android.text.TextUtils;
import com.github.mjdev.libaums.g.c;

/* compiled from: ANRFileObserver.java */
/* loaded from: classes.dex */
public class a extends FileObserver {

    /* renamed from: a  reason: collision with root package name */
    private final c f7491a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7492b = c.TRANSFER_TIMEOUT;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f7493c = true;

    /* compiled from: ANRFileObserver.java */
    /* renamed from: d.c.c.c.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private final class C0193a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private int f7494a;

        C0193a(int i2) {
            this.f7494a = i2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(this.f7494a);
            a.this.f7493c = true;
        }
    }

    public a(c cVar, String str, int i2) {
        super(str, i2);
        if (cVar == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("params is not right path is null or ANRManager is null");
        }
        this.f7491a = cVar;
    }

    @Override // android.os.FileObserver
    public void onEvent(int i2, String str) {
        c cVar;
        if (this.f7493c && i2 == 8 && !TextUtils.isEmpty(str) && str.contains("trace") && (cVar = this.f7491a) != null) {
            this.f7493c = false;
            cVar.a(200, "/data/anr/" + str, 80);
            new C0193a(c.TRANSFER_TIMEOUT).start();
        }
    }
}
