package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.c */
/* loaded from: classes.dex */
public abstract class DownloadHelper {

    /* compiled from: DownloadHelper.java */
    /* renamed from: com.google.android.exoplayer2.offline.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC2622a {
        /* renamed from: a */
        void m24910a(DownloadHelper cVar);

        /* renamed from: a */
        void m24909a(DownloadHelper cVar, IOException iOException);
    }

    /* renamed from: a */
    public abstract DownloadAction mo24119a(@Nullable byte[] bArr);

    /* renamed from: a */
    public abstract DownloadAction mo24118a(@Nullable byte[] bArr, List<TrackKey> list);

    /* renamed from: a */
    public abstract TrackGroupArray mo24121a(int i);

    /* renamed from: a */
    protected abstract void mo24122a() throws IOException;

    /* renamed from: b */
    public abstract int mo24117b();

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.offline.c$1] */
    /* renamed from: a */
    public void m24911a(final AbstractC2622a aVar) {
        final Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        new Thread() { // from class: com.google.android.exoplayer2.offline.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    DownloadHelper.this.mo24122a();
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m24910a(DownloadHelper.this);
                        }
                    });
                } catch (IOException e) {
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m24909a(DownloadHelper.this, e);
                        }
                    });
                }
            }
        }.start();
    }
}
