package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import java.io.IOException;

/* compiled from: MediaSource.java */
/* loaded from: classes.dex */
public interface s {

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f5281a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5282b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5283c;

        /* renamed from: d  reason: collision with root package name */
        public final long f5284d;

        public a(int i) {
            this(i, -1L);
        }

        public a a(int i) {
            return this.f5281a == i ? this : new a(i, this.f5282b, this.f5283c, this.f5284d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5281a == aVar.f5281a && this.f5282b == aVar.f5282b && this.f5283c == aVar.f5283c && this.f5284d == aVar.f5284d;
        }

        public int hashCode() {
            return ((((((527 + this.f5281a) * 31) + this.f5282b) * 31) + this.f5283c) * 31) + ((int) this.f5284d);
        }

        public a(int i, long j) {
            this(i, -1, -1, j);
        }

        public boolean a() {
            return this.f5282b != -1;
        }

        public a(int i, int i2, int i3, long j) {
            this.f5281a = i;
            this.f5282b = i2;
            this.f5283c = i3;
            this.f5284d = j;
        }
    }

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(s sVar, a0 a0Var, @Nullable Object obj);
    }

    r a(a aVar, com.google.android.exoplayer2.upstream.b bVar);

    void a() throws IOException;

    void a(Handler handler, t tVar);

    void a(g gVar, boolean z, b bVar);

    void a(r rVar);

    void a(b bVar);

    void a(t tVar);
}
