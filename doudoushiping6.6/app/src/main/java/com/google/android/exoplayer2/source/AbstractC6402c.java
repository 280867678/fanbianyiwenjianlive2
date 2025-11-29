package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.util.C6808a;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.source.c */
/* loaded from: classes4.dex */
public abstract class AbstractC6402c implements AbstractC6541s {

    /* renamed from: a */
    private final ArrayList<AbstractC6541s.AbstractC6543b> f20089a = new ArrayList<>(1);

    /* renamed from: b */
    private final AbstractC6568t.C6569a f20090b = new AbstractC6568t.C6569a();

    /* renamed from: c */
    private AbstractC6242i f20091c;

    /* renamed from: d */
    private AbstractC5959af f20092d;

    /* renamed from: e */
    private Object f20093e;

    /* renamed from: a */
    protected abstract void mo48931a();

    /* renamed from: a */
    protected abstract void mo48930a(AbstractC6242i iVar, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m49516a(AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        this.f20092d = afVar;
        this.f20093e = obj;
        Iterator<AbstractC6541s.AbstractC6543b> it2 = this.f20089a.iterator();
        while (it2.hasNext()) {
            it2.next().mo48970a(this, afVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC6568t.C6569a m49515a(@AbstractC0209ag AbstractC6541s.C6542a aVar) {
        return this.f20090b.m48873a(0, aVar, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC6568t.C6569a m49514a(AbstractC6541s.C6542a aVar, long j) {
        C6808a.m47824a(aVar != null);
        return this.f20090b.m48873a(0, aVar, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC6568t.C6569a m49517a(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, long j) {
        return this.f20090b.m48873a(i, aVar, j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final void mo48976a(Handler handler, AbstractC6568t tVar) {
        this.f20090b.m48871a(handler, tVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final void mo48973a(AbstractC6568t tVar) {
        this.f20090b.m48866a(tVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final void mo48975a(AbstractC6242i iVar, boolean z, AbstractC6541s.AbstractC6543b bVar) {
        AbstractC6242i iVar2 = this.f20091c;
        C6808a.m47824a(iVar2 == null || iVar2 == iVar);
        this.f20089a.add(bVar);
        if (this.f20091c == null) {
            this.f20091c = iVar;
            mo48930a(iVar, z);
            return;
        }
        AbstractC5959af afVar = this.f20092d;
        if (afVar != null) {
            bVar.mo48970a(this, afVar, this.f20093e);
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public final void mo48974a(AbstractC6541s.AbstractC6543b bVar) {
        this.f20089a.remove(bVar);
        if (this.f20089a.isEmpty()) {
            this.f20091c = null;
            this.f20092d = null;
            this.f20093e = null;
            mo48931a();
        }
    }
}
