package e.j.a.a.r0;

import android.os.Handler;
import android.support.annotation.Nullable;
import e.j.a.a.g0;
import e.j.a.a.j;
import e.j.a.a.v0.a0;
import e.j.a.a.v0.d;
import java.io.IOException;

/* compiled from: MediaSource.java */
/* loaded from: classes.dex */
public interface z {

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Object f10362a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10363b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10364c;

        /* renamed from: d  reason: collision with root package name */
        public final long f10365d;

        /* renamed from: e  reason: collision with root package name */
        public final long f10366e;

        public a(Object obj) {
            this(obj, -1L);
        }

        public a a(Object obj) {
            return this.f10362a.equals(obj) ? this : new a(obj, this.f10363b, this.f10364c, this.f10365d, this.f10366e);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10362a.equals(aVar.f10362a) && this.f10363b == aVar.f10363b && this.f10364c == aVar.f10364c && this.f10365d == aVar.f10365d && this.f10366e == aVar.f10366e;
        }

        public int hashCode() {
            return ((((((((527 + this.f10362a.hashCode()) * 31) + this.f10363b) * 31) + this.f10364c) * 31) + ((int) this.f10365d)) * 31) + ((int) this.f10366e);
        }

        public a(Object obj, long j) {
            this(obj, -1, -1, j, Long.MIN_VALUE);
        }

        public boolean a() {
            return this.f10363b != -1;
        }

        public a(Object obj, long j, long j2) {
            this(obj, -1, -1, j, j2);
        }

        public a(Object obj, int i2, int i3, long j) {
            this(obj, i2, i3, j, Long.MIN_VALUE);
        }

        public a(Object obj, int i2, int i3, long j, long j2) {
            this.f10362a = obj;
            this.f10363b = i2;
            this.f10364c = i3;
            this.f10365d = j;
            this.f10366e = j2;
        }
    }

    /* compiled from: MediaSource.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(z zVar, g0 g0Var, @Nullable Object obj);
    }

    y a(a aVar, d dVar);

    void a() throws IOException;

    void a(Handler handler, a0 a0Var);

    void a(j jVar, boolean z, b bVar, @Nullable a0 a0Var);

    void a(a0 a0Var);

    void a(y yVar);

    void a(b bVar);
}
