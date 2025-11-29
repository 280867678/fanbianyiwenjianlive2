package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.h;
import java.io.IOException;

/* compiled from: SingleSampleMediaSource.java */
/* loaded from: classes.dex */
public final class c0 extends com.google.android.exoplayer2.source.c {
    public static final int A0 = 3;
    private final DataSpec t0;
    private final h.a u0;
    private final Format v0;
    private final long w0;
    private final int x0;
    private final boolean y0;
    private final a0 z0;

    /* compiled from: SingleSampleMediaSource.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b {
        void a(int i, IOException iOException);
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* loaded from: classes.dex */
    private static final class c extends j {
        private final b o0;
        private final int p0;

        public c(b bVar, int i) {
            this.o0 = (b) com.google.android.exoplayer2.util.a.a(bVar);
            this.p0 = i;
        }

        @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.t
        public void a(int i, @Nullable s.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
            this.o0.a(this.p0, iOException);
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        a(this.z0, (Object) null);
    }

    @Override // com.google.android.exoplayer2.source.c
    public void c() {
    }

    /* compiled from: SingleSampleMediaSource.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final h.a f5087a;

        /* renamed from: b  reason: collision with root package name */
        private int f5088b = 3;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5089c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5090d;
        @Nullable
        private Object e;

        public d(h.a aVar) {
            this.f5087a = (h.a) com.google.android.exoplayer2.util.a.a(aVar);
        }

        public d a(Object obj) {
            com.google.android.exoplayer2.util.a.b(!this.f5090d);
            this.e = obj;
            return this;
        }

        public d a(int i) {
            com.google.android.exoplayer2.util.a.b(!this.f5090d);
            this.f5088b = i;
            return this;
        }

        public d a(boolean z) {
            com.google.android.exoplayer2.util.a.b(!this.f5090d);
            this.f5089c = z;
            return this;
        }

        public c0 a(Uri uri, Format format, long j) {
            this.f5090d = true;
            return new c0(uri, this.f5087a, format, j, this.f5088b, this.f5089c, this.e);
        }

        @Deprecated
        public c0 a(Uri uri, Format format, long j, @Nullable Handler handler, @Nullable t tVar) {
            c0 a2 = a(uri, format, j);
            if (!(handler == null || tVar == null)) {
                a2.a(handler, tVar);
            }
            return a2;
        }
    }

    @Deprecated
    public c0(Uri uri, h.a aVar, Format format, long j) {
        this(uri, aVar, format, j, 3);
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        com.google.android.exoplayer2.util.a.a(aVar.f5281a == 0);
        return new b0(this.t0, this.u0, this.v0, this.w0, this.x0, a(aVar), this.y0);
    }

    @Deprecated
    public c0(Uri uri, h.a aVar, Format format, long j, int i) {
        this(uri, aVar, format, j, i, false, null);
    }

    @Deprecated
    public c0(Uri uri, h.a aVar, Format format, long j, int i, Handler handler, b bVar, int i2, boolean z) {
        this(uri, aVar, format, j, i, z, null);
        if (handler != null && bVar != null) {
            a(handler, new c(bVar, i2));
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        ((b0) rVar).a();
    }

    private c0(Uri uri, h.a aVar, Format format, long j, int i, boolean z, @Nullable Object obj) {
        this.u0 = aVar;
        this.v0 = format;
        this.w0 = j;
        this.x0 = i;
        this.y0 = z;
        this.t0 = new DataSpec(uri);
        this.z0 = new a0(j, true, false, obj);
    }
}
