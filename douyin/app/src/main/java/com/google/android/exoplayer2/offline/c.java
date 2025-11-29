package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.List;

/* compiled from: DownloadHelper.java */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: DownloadHelper.java */
    /* loaded from: classes.dex */
    class a extends Thread {
        final /* synthetic */ Handler o0;
        final /* synthetic */ b p0;

        /* compiled from: DownloadHelper.java */
        /* renamed from: com.google.android.exoplayer2.offline.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0192a implements Runnable {
            RunnableC0192a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.p0.a(c.this);
            }
        }

        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ IOException o0;

            b(IOException iOException) {
                this.o0 = iOException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                aVar.p0.a(c.this, this.o0);
            }
        }

        a(Handler handler, b bVar) {
            this.o0 = handler;
            this.p0 = bVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                c.this.b();
                this.o0.post(new RunnableC0192a());
            } catch (IOException e) {
                this.o0.post(new b(e));
            }
        }
    }

    /* compiled from: DownloadHelper.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(c cVar);

        void a(c cVar, IOException iOException);
    }

    public abstract int a();

    public abstract com.google.android.exoplayer2.offline.b a(@Nullable byte[] bArr);

    public abstract com.google.android.exoplayer2.offline.b a(@Nullable byte[] bArr, List<m> list);

    public abstract TrackGroupArray a(int i);

    public void a(b bVar) {
        new a(new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper()), bVar).start();
    }

    protected abstract void b() throws IOException;
}
