package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.c0;
import com.google.android.exoplayer2.h;
import java.io.IOException;

/* compiled from: MediaSource.java */
/* loaded from: classes.dex */
public interface j {

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final long d;

        public a(int i) {
            this(i, -1L);
        }

        public a a(int i) {
            return this.a == i ? this : new a(i, this.b, this.c, this.d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d;
        }

        public int hashCode() {
            return ((((((527 + this.a) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d);
        }

        public a(int i, long j) {
            this(i, -1, -1, j);
        }

        public boolean a() {
            return this.b != -1;
        }

        public a(int i, int i2, int i3, long j) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = j;
        }
    }

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(j jVar, c0 c0Var, @Nullable Object obj);
    }

    i a(a aVar, com.google.android.exoplayer2.upstream.b bVar);

    void a() throws IOException;

    void a(Handler handler, k kVar);

    void a(h hVar, boolean z, b bVar);

    void a(i iVar);

    void a(b bVar);

    void a(k kVar);
}
