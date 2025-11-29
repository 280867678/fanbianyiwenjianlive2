package androidx.room;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import b.k.a.d;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: QueryInterceptorOpenHelperFactory.java */
/* loaded from: classes.dex */
public final class m1 implements d.c {

    /* renamed from: a  reason: collision with root package name */
    private final d.c f1884a;

    /* renamed from: b  reason: collision with root package name */
    private final RoomDatabase.e f1885b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f1886c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m1(@NonNull d.c cVar, @NonNull RoomDatabase.e eVar, @NonNull Executor executor) {
        this.f1884a = cVar;
        this.f1885b = eVar;
        this.f1886c = executor;
    }

    @Override // b.k.a.d.c
    @NonNull
    public d a(@NonNull d.b bVar) {
        return new l1(this.f1884a.a(bVar), this.f1885b, this.f1886c);
    }
}
