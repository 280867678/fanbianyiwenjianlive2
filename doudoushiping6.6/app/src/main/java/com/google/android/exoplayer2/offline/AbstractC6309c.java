package com.google.android.exoplayer2.offline;

import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.source.TrackGroupArray;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.offline.c */
/* loaded from: classes3.dex */
public abstract class AbstractC6309c {

    /* renamed from: com.google.android.exoplayer2.offline.c$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6313a {
        /* renamed from: a */
        void m49811a(AbstractC6309c cVar);

        /* renamed from: a */
        void m49810a(AbstractC6309c cVar, IOException iOException);
    }

    /* renamed from: a */
    public abstract AbstractC6307b mo48959a(@AbstractC0209ag byte[] bArr);

    /* renamed from: a */
    public abstract AbstractC6307b mo48958a(@AbstractC0209ag byte[] bArr, List<C6338n> list);

    /* renamed from: a */
    public abstract TrackGroupArray mo48961a(int i);

    /* renamed from: a */
    protected abstract void mo48962a() throws IOException;

    /* renamed from: b */
    public abstract int mo48957b();

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.exoplayer2.offline.c$1] */
    /* renamed from: a */
    public void m49812a(final AbstractC6313a aVar) {
        final Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        new Thread() { // from class: com.google.android.exoplayer2.offline.c.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    AbstractC6309c.this.mo48962a();
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m49811a(AbstractC6309c.this);
                        }
                    });
                } catch (IOException e) {
                    handler.post(new Runnable() { // from class: com.google.android.exoplayer2.offline.c.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.m49810a(AbstractC6309c.this, e);
                        }
                    });
                }
            }
        }.start();
    }
}
