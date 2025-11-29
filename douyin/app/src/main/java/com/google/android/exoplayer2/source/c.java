package com.google.android.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.t;
import com.google.android.exoplayer2.util.a;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: BaseMediaSource.java */
/* loaded from: classes.dex */
public abstract class c implements s {
    private final ArrayList<s.b> o0 = new ArrayList<>(1);
    private final t.a p0 = new t.a();
    private g q0;
    private a0 r0;
    private Object s0;

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(a0 a0Var, @Nullable Object obj) {
        this.r0 = a0Var;
        this.s0 = obj;
        Iterator<s.b> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().a(this, a0Var, obj);
        }
    }

    protected abstract void a(g gVar, boolean z);

    protected abstract void c();

    /* JADX INFO: Access modifiers changed from: protected */
    public final t.a a(@Nullable s.a aVar) {
        return this.p0.a(0, aVar, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final t.a a(s.a aVar, long j) {
        a.a(aVar != null);
        return this.p0.a(0, aVar, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final t.a a(int i, @Nullable s.a aVar, long j) {
        return this.p0.a(i, aVar, j);
    }

    @Override // com.google.android.exoplayer2.source.s
    public final void a(Handler handler, t tVar) {
        this.p0.a(handler, tVar);
    }

    @Override // com.google.android.exoplayer2.source.s
    public final void a(t tVar) {
        this.p0.a(tVar);
    }

    @Override // com.google.android.exoplayer2.source.s
    public final void a(g gVar, boolean z, s.b bVar) {
        g gVar2 = this.q0;
        a.a(gVar2 == null || gVar2 == gVar);
        this.o0.add(bVar);
        if (this.q0 == null) {
            this.q0 = gVar;
            a(gVar, z);
            return;
        }
        a0 a0Var = this.r0;
        if (a0Var != null) {
            bVar.a(this, a0Var, this.s0);
        }
    }

    @Override // com.google.android.exoplayer2.source.s
    public final void a(s.b bVar) {
        this.o0.remove(bVar);
        if (this.o0.isEmpty()) {
            this.q0 = null;
            this.r0 = null;
            this.s0 = null;
            c();
        }
    }
}
