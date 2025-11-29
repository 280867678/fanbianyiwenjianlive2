package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.room.RoomDatabase;
import b.k.a.c;
import b.k.a.d;
import java.util.concurrent.Executor;

/* compiled from: QueryInterceptorOpenHelper.java */
/* loaded from: classes.dex */
final class l1 implements d, c1 {
    private final d o0;
    private final RoomDatabase.e p0;
    private final Executor q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(@NonNull d dVar, @NonNull RoomDatabase.e eVar, @NonNull Executor executor) {
        this.o0 = dVar;
        this.p0 = eVar;
        this.q0 = executor;
    }

    @Override // b.k.a.d
    public c A() {
        return new k1(this.o0.A(), this.p0, this.q0);
    }

    @Override // b.k.a.d
    @Nullable
    public String B() {
        return this.o0.B();
    }

    @Override // b.k.a.d
    @RequiresApi(api = 16)
    public void a(boolean z) {
        this.o0.a(z);
    }

    @Override // b.k.a.d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.o0.close();
    }

    @Override // androidx.room.c1
    @NonNull
    public d getDelegate() {
        return this.o0;
    }

    @Override // b.k.a.d
    public c z() {
        return new k1(this.o0.z(), this.p0, this.q0);
    }
}
