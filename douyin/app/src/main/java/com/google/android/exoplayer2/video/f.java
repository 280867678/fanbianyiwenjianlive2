package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.d;

/* compiled from: VideoRendererEventListener.java */
/* loaded from: classes.dex */
public interface f {

    /* compiled from: VideoRendererEventListener.java */
    /* loaded from: classes.dex */
    public static final class a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Handler f5718a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final f f5719b;

        /* compiled from: VideoRendererEventListener.java */
        /* renamed from: com.google.android.exoplayer2.video.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0211a implements Runnable {
            final /* synthetic */ com.google.android.exoplayer2.decoder.d o0;

            RunnableC0211a(com.google.android.exoplayer2.decoder.d dVar) {
                this.o0 = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f5719b.c(this.o0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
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
                a.this.f5719b.a(this.o0, this.p0, this.q0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
        /* loaded from: classes.dex */
        class c implements Runnable {
            final /* synthetic */ Format o0;

            c(Format format) {
                this.o0 = format;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f5719b.a(this.o0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
        /* loaded from: classes.dex */
        class d implements Runnable {
            final /* synthetic */ int o0;
            final /* synthetic */ long p0;

            d(int i, long j) {
                this.o0 = i;
                this.p0 = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f5719b.a(this.o0, this.p0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
        /* loaded from: classes.dex */
        class e implements Runnable {
            final /* synthetic */ int o0;
            final /* synthetic */ int p0;
            final /* synthetic */ int q0;
            final /* synthetic */ float r0;

            e(int i, int i2, int i3, float f) {
                this.o0 = i;
                this.p0 = i2;
                this.q0 = i3;
                this.r0 = f;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f5719b.a(this.o0, this.p0, this.q0, this.r0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
        /* renamed from: com.google.android.exoplayer2.video.f$a$f  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0212f implements Runnable {
            final /* synthetic */ Surface o0;

            RunnableC0212f(Surface surface) {
                this.o0 = surface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f5719b.a(this.o0);
            }
        }

        /* compiled from: VideoRendererEventListener.java */
        /* loaded from: classes.dex */
        class g implements Runnable {
            final /* synthetic */ com.google.android.exoplayer2.decoder.d o0;

            g(com.google.android.exoplayer2.decoder.d dVar) {
                this.o0 = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.a();
                a.this.f5719b.d(this.o0);
            }
        }

        public a(@Nullable Handler handler, @Nullable f fVar) {
            this.f5718a = fVar != null ? (Handler) com.google.android.exoplayer2.util.a.a(handler) : null;
            this.f5719b = fVar;
        }

        public void b(com.google.android.exoplayer2.decoder.d dVar) {
            if (this.f5719b != null) {
                this.f5718a.post(new RunnableC0211a(dVar));
            }
        }

        public void a(String str, long j, long j2) {
            if (this.f5719b != null) {
                this.f5718a.post(new b(str, j, j2));
            }
        }

        public void a(Format format) {
            if (this.f5719b != null) {
                this.f5718a.post(new c(format));
            }
        }

        public void a(int i, long j) {
            if (this.f5719b != null) {
                this.f5718a.post(new d(i, j));
            }
        }

        public void a(int i, int i2, int i3, float f) {
            if (this.f5719b != null) {
                this.f5718a.post(new e(i, i2, i3, f));
            }
        }

        public void a(Surface surface) {
            if (this.f5719b != null) {
                this.f5718a.post(new RunnableC0212f(surface));
            }
        }

        public void a(com.google.android.exoplayer2.decoder.d dVar) {
            if (this.f5719b != null) {
                this.f5718a.post(new g(dVar));
            }
        }
    }

    void a(int i, int i2, int i3, float f);

    void a(int i, long j);

    void a(Surface surface);

    void a(Format format);

    void a(String str, long j, long j2);

    void c(d dVar);

    void d(d dVar);
}
