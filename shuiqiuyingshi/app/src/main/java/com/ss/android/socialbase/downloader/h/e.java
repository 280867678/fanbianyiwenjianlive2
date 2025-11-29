package com.ss.android.socialbase.downloader.h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* compiled from: DownloadWatchDog.java */
/* loaded from: classes6.dex */
public final class e implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    private volatile Handler f4700a = new Handler(a.f4701a, this);

    /* compiled from: DownloadWatchDog.java */
    /* loaded from: classes6.dex */
    public interface b {
        long a();
    }

    /* compiled from: DownloadWatchDog.java */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Looper f4701a;

        static {
            HandlerThread handlerThread = new HandlerThread("DownloadWatchDog");
            handlerThread.start();
            f4701a = handlerThread.getLooper();
        }
    }

    public static Looper a() {
        return a.f4701a;
    }

    public void a(b bVar, long j) {
        Handler handler = this.f4700a;
        if (handler == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 0;
        obtain.obj = bVar;
        handler.sendMessageDelayed(obtain, j);
    }

    public void b() {
        Handler handler = this.f4700a;
        if (handler == null) {
            return;
        }
        this.f4700a = null;
        handler.removeCallbacksAndMessages(null);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            return true;
        }
        try {
            b bVar = (b) message.obj;
            long a2 = bVar.a();
            if (a2 <= 0) {
                return true;
            }
            a(bVar, a2);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }
}
