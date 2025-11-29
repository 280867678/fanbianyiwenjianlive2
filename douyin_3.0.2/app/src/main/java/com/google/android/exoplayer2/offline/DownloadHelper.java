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
    public interface AbstractC2260a {
        /* renamed from: a */
        void m22325a(DownloadHelper cVar);

        /* renamed from: a */
        void m22324a(DownloadHelper cVar, IOException iOException);
    }

    /* renamed from: a */
    public abstract DownloadAction mo21534a(@Nullable byte[] bArr);

    /* renamed from: a */
    public abstract DownloadAction mo21533a(@Nullable byte[] bArr, List<TrackKey> list);

    /* renamed from: a */
    public abstract TrackGroupArray mo21536a(int i);

    /* renamed from: a */
    protected abstract void mo21537a() throws IOException;

    /* renamed from: b */
    public abstract int mo21532b();

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.offline.c$1] */
    /* renamed from: a */
    public void m22326a(final AbstractC2260a aVar) {
        final Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        new Thread() { // from class: com.google.android.exoplayer2.offline.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    DownloadHelper.this.mo21537a();
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m22325a(DownloadHelper.this);
                        }
                    });
                } catch (IOException e) {
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m22324a(DownloadHelper.this, e);
                        }
                    });
                }
            }
        }.start();
    }
}
