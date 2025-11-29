package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: com.google.android.exoplayer2.source.e */
/* loaded from: classes4.dex */
public abstract class AbstractC6461e<T> extends AbstractC6402c {

    /* renamed from: a */
    private final HashMap<T, C6464b> f20353a = new HashMap<>();

    /* renamed from: b */
    private AbstractC6242i f20354b;

    /* renamed from: c */
    private Handler f20355c;

    /* renamed from: a */
    protected int mo49253a(@AbstractC0209ag T t, int i) {
        return i;
    }

    /* renamed from: a */
    protected long mo49274a(@AbstractC0209ag T t, long j) {
        return j;
    }

    @AbstractC0209ag
    /* renamed from: a */
    protected AbstractC6541s.C6542a mo49252a(@AbstractC0209ag T t, AbstractC6541s.C6542a aVar) {
        return aVar;
    }

    /* renamed from: a */
    protected abstract void mo48989a(@AbstractC0209ag T t, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj);

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    @AbstractC0235i
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        this.f20354b = iVar;
        this.f20355c = new Handler();
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    @AbstractC0235i
    /* renamed from: b */
    public void mo48923b() throws IOException {
        for (C6464b bVar : this.f20353a.values()) {
            bVar.f20361a.mo48923b();
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    @AbstractC0235i
    /* renamed from: a */
    public void mo48931a() {
        for (C6464b bVar : this.f20353a.values()) {
            bVar.f20361a.mo48974a(bVar.f20362b);
            bVar.f20361a.mo48973a(bVar.f20363c);
        }
        this.f20353a.clear();
        this.f20354b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m49273a(@AbstractC0209ag final T t, AbstractC6541s sVar) {
        C6808a.m47824a(!this.f20353a.containsKey(t));
        AbstractC6541s.AbstractC6543b bVar = new AbstractC6541s.AbstractC6543b() { // from class: com.google.android.exoplayer2.source.e.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.exoplayer2.source.AbstractC6541s.AbstractC6543b
            /* renamed from: a */
            public void mo48970a(AbstractC6541s sVar2, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
                AbstractC6461e.this.mo48989a(t, sVar2, afVar, obj);
            }
        };
        C6463a aVar = new C6463a(t);
        this.f20353a.put(t, new C6464b(sVar, bVar, aVar));
        sVar.mo48976a(this.f20355c, aVar);
        sVar.mo48975a(this.f20354b, false, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m49275a(@AbstractC0209ag T t) {
        C6464b remove = this.f20353a.remove(t);
        remove.f20361a.mo48974a(remove.f20362b);
        remove.f20361a.mo48973a(remove.f20363c);
    }

    /* renamed from: com.google.android.exoplayer2.source.e$b */
    /* loaded from: classes4.dex */
    private static final class C6464b {

        /* renamed from: a */
        public final AbstractC6541s f20361a;

        /* renamed from: b */
        public final AbstractC6541s.AbstractC6543b f20362b;

        /* renamed from: c */
        public final AbstractC6568t f20363c;

        public C6464b(AbstractC6541s sVar, AbstractC6541s.AbstractC6543b bVar, AbstractC6568t tVar) {
            this.f20361a = sVar;
            this.f20362b = bVar;
            this.f20363c = tVar;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.e$a */
    /* loaded from: classes4.dex */
    private final class C6463a implements AbstractC6568t {
        @AbstractC0209ag

        /* renamed from: b */
        private final T f20359b;

        /* renamed from: c */
        private AbstractC6568t.C6569a f20360c;

        public C6463a(T t) {
            this.f20360c = AbstractC6461e.this.m49515a((AbstractC6541s.C6542a) null);
            this.f20359b = t;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onMediaPeriodCreated(int i, AbstractC6541s.C6542a aVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48876a();
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onMediaPeriodReleased(int i, AbstractC6541s.C6542a aVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48859b();
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadStarted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48869a(bVar, m49271a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadCompleted(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48858b(bVar, m49271a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadCanceled(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48853c(bVar, m49271a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48868a(bVar, m49271a(cVar), iOException, z);
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onReadingStarted(int i, AbstractC6541s.C6542a aVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48854c();
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onUpstreamDiscarded(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48867a(m49271a(cVar));
            }
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6568t
        public void onDownstreamFormatChanged(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6581c cVar) {
            if (m49272a(i, aVar)) {
                this.f20360c.m48857b(m49271a(cVar));
            }
        }

        /* renamed from: a */
        private boolean m49272a(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar) {
            AbstractC6541s.C6542a aVar2;
            if (aVar != null) {
                aVar2 = AbstractC6461e.this.mo49252a((AbstractC6461e) this.f20359b, aVar);
                if (aVar2 == null) {
                    return false;
                }
            } else {
                aVar2 = null;
            }
            int a = AbstractC6461e.this.mo49253a((AbstractC6461e) this.f20359b, i);
            if (this.f20360c.f20986a == a && C6812ad.m47778a(this.f20360c.f20987b, aVar2)) {
                return true;
            }
            this.f20360c = AbstractC6461e.this.m49517a(a, aVar2, 0L);
            return true;
        }

        /* renamed from: a */
        private AbstractC6568t.C6581c m49271a(AbstractC6568t.C6581c cVar) {
            long a = AbstractC6461e.this.mo49274a((AbstractC6461e) this.f20359b, cVar.f21031f);
            long a2 = AbstractC6461e.this.mo49274a((AbstractC6461e) this.f20359b, cVar.f21032g);
            return (a == cVar.f21031f && a2 == cVar.f21032g) ? cVar : new AbstractC6568t.C6581c(cVar.f21026a, cVar.f21027b, cVar.f21028c, cVar.f21029d, cVar.f21030e, a, a2);
        }
    }
}
