package com.google.android.exoplayer2.audio;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* compiled from: AudioRendererEventListener.java */
/* loaded from: classes.dex */
public interface d {

    /* compiled from: AudioRendererEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Handler f4487a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final d f4488b;

        /* compiled from: AudioRendererEventListener.java */
        /* renamed from: com.google.android.exoplayer2.audio.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0177a implements Runnable {
            final /* synthetic */ com.google.android.exoplayer2.decoder.d o0;

            RunnableC0177a(com.google.android.exoplayer2.decoder.d dVar) {
                this.o0 = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f4488b.b(this.o0);
            }
        }

        /* compiled from: AudioRendererEventListener.java */
        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ String o0;
            final /* synthetic */ long p0;
            final /* synthetic */ long q0;

            b(String str, long j, long j2) {
                this.o0 = str;
                this.p0 = j;
                this.q0 = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f4488b.b(this.o0, this.p0, this.q0);
            }
        }

        /* compiled from: AudioRendererEventListener.java */
        /* loaded from: classes.dex */
        class c implements Runnable {
            final /* synthetic */ Format o0;

            c(Format format) {
                this.o0 = format;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f4488b.b(this.o0);
            }
        }

        /* compiled from: AudioRendererEventListener.java */
        /* renamed from: com.google.android.exoplayer2.audio.d$a$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0178d implements Runnable {
            final /* synthetic */ int o0;
            final /* synthetic */ long p0;
            final /* synthetic */ long q0;

            RunnableC0178d(int i, long j, long j2) {
                this.o0 = i;
                this.p0 = j;
                this.q0 = j2;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f4488b.a(this.o0, this.p0, this.q0);
            }
        }

        /* compiled from: AudioRendererEventListener.java */
        /* loaded from: classes.dex */
        class e implements Runnable {
            final /* synthetic */ com.google.android.exoplayer2.decoder.d o0;

            e(com.google.android.exoplayer2.decoder.d dVar) {
                this.o0 = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.a();
                a.this.f4488b.a(this.o0);
            }
        }

        /* compiled from: AudioRendererEventListener.java */
        /* loaded from: classes.dex */
        class f implements Runnable {
            final /* synthetic */ int o0;

            f(int i) {
                this.o0 = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f4488b.a(this.o0);
            }
        }

        public a(@Nullable Handler handler, @Nullable d dVar) {
            this.f4487a = dVar != null ? (Handler) com.google.android.exoplayer2.util.a.a(handler) : null;
            this.f4488b = dVar;
        }

        public void b(com.google.android.exoplayer2.decoder.d dVar) {
            if (this.f4488b != null) {
                this.f4487a.post(new RunnableC0177a(dVar));
            }
        }

        public void a(String str, long j, long j2) {
            if (this.f4488b != null) {
                this.f4487a.post(new b(str, j, j2));
            }
        }

        public void a(Format format) {
            if (this.f4488b != null) {
                this.f4487a.post(new c(format));
            }
        }

        public void a(int i, long j, long j2) {
            if (this.f4488b != null) {
                this.f4487a.post(new RunnableC0178d(i, j, j2));
            }
        }

        public void a(com.google.android.exoplayer2.decoder.d dVar) {
            if (this.f4488b != null) {
                this.f4487a.post(new e(dVar));
            }
        }

        public void a(int i) {
            if (this.f4488b != null) {
                this.f4487a.post(new f(i));
            }
        }
    }

    void a(int i);

    void a(int i, long j, long j2);

    void a(com.google.android.exoplayer2.decoder.d dVar);

    void b(Format format);

    void b(com.google.android.exoplayer2.decoder.d dVar);

    void b(String str, long j, long j2);
}
