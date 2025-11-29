package androidx.room;

import androidx.annotation.NonNull;
import b.k.a.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoClosingRoomOpenHelperFactory.java */
/* loaded from: classes.dex */
public final class a1 implements d.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final d.c f1801a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final y0 f1802b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(@NonNull d.c cVar, @NonNull y0 y0Var) {
        this.f1801a = cVar;
        this.f1802b = y0Var;
    }

    @Override // b.k.a.d.c
    @NonNull
    public z0 a(@NonNull d.b bVar) {
        return new z0(this.f1801a.a(bVar), this.f1802b);
    }
}
