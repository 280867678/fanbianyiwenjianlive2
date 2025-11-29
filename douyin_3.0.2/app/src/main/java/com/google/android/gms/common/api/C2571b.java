package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.common.api.b */
/* loaded from: classes.dex */
public final class C2571b extends BasePendingResult<C2573c> {

    /* renamed from: b */
    private int f18832b;

    /* renamed from: c */
    private boolean f18833c;

    /* renamed from: d */
    private boolean f18834d;

    /* renamed from: e */
    private final AbstractC2727k<?>[] f18835e;

    /* renamed from: f */
    private final Object f18836f;

    private C2571b(List<AbstractC2727k<?>> list, AbstractC2581i iVar) {
        super(iVar);
        this.f18836f = new Object();
        this.f18832b = list.size();
        this.f18835e = new AbstractC2727k[this.f18832b];
        if (list.isEmpty()) {
            m19768b((C2571b) new C2573c(Status.f18813a, this.f18835e));
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            AbstractC2727k<?> kVar = list.get(i);
            this.f18835e[i] = kVar;
            kVar.mo19339a(new C2741u(this));
        }
    }

    /* renamed from: com.google.android.gms.common.api.b$a */
    /* loaded from: classes.dex */
    public static final class C2572a {

        /* renamed from: a */
        private List<AbstractC2727k<?>> f18837a = new ArrayList();

        /* renamed from: b */
        private AbstractC2581i f18838b;

        public C2572a(AbstractC2581i iVar) {
            this.f18838b = iVar;
        }

        /* renamed from: a */
        public final <R extends AbstractC2736p> C2574d<R> m19822a(AbstractC2727k<R> kVar) {
            C2574d<R> dVar = new C2574d<>(this.f18837a.size());
            this.f18837a.add(kVar);
            return dVar;
        }

        /* renamed from: a */
        public final C2571b m19823a() {
            return new C2571b(this.f18837a, this.f18838b, null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.AbstractC2727k
    /* renamed from: a */
    public final void mo19341a() {
        super.mo19341a();
        for (AbstractC2727k<?> kVar : this.f18835e) {
            kVar.mo19341a();
        }
    }

    /* renamed from: a */
    public final C2573c mo19024b(Status status) {
        return new C2573c(status, this.f18835e);
    }

    /* synthetic */ C2571b(List list, AbstractC2581i iVar, C2741u uVar) {
        this(list, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ int m19830b(C2571b bVar) {
        int i = bVar.f18832b;
        bVar.f18832b = i - 1;
        return i;
    }
}
