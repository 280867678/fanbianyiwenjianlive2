package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.common.api.b */
/* loaded from: classes.dex */
public final class C2934b extends BasePendingResult<C2936c> {

    /* renamed from: b */
    private int f20858b;

    /* renamed from: c */
    private boolean f20859c;

    /* renamed from: d */
    private boolean f20860d;

    /* renamed from: e */
    private final AbstractC3090k<?>[] f20861e;

    /* renamed from: f */
    private final Object f20862f;

    private C2934b(List<AbstractC3090k<?>> list, AbstractC2944i iVar) {
        super(iVar);
        this.f20862f = new Object();
        this.f20858b = list.size();
        this.f20861e = new AbstractC3090k[this.f20858b];
        if (list.isEmpty()) {
            m22353b((C2934b) new C2936c(Status.f20839a, this.f20861e));
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            AbstractC3090k<?> kVar = list.get(i);
            this.f20861e[i] = kVar;
            kVar.mo21924a(new C3104u(this));
        }
    }

    /* renamed from: com.google.android.gms.common.api.b$a */
    /* loaded from: classes.dex */
    public static final class C2935a {

        /* renamed from: a */
        private List<AbstractC3090k<?>> f20863a = new ArrayList();

        /* renamed from: b */
        private AbstractC2944i f20864b;

        public C2935a(AbstractC2944i iVar) {
            this.f20864b = iVar;
        }

        /* renamed from: a */
        public final <R extends AbstractC3099p> C2937d<R> m22407a(AbstractC3090k<R> kVar) {
            C2937d<R> dVar = new C2937d<>(this.f20863a.size());
            this.f20863a.add(kVar);
            return dVar;
        }

        /* renamed from: a */
        public final C2934b m22408a() {
            return new C2934b(this.f20863a, this.f20864b, null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, com.google.android.gms.common.api.AbstractC3090k
    /* renamed from: a */
    public final void mo21926a() {
        super.mo21926a();
        for (AbstractC3090k<?> kVar : this.f20861e) {
            kVar.mo21926a();
        }
    }

    /* renamed from: a */
    public final C2936c mo21609b(Status status) {
        return new C2936c(status, this.f20861e);
    }

    /* synthetic */ C2934b(List list, AbstractC2944i iVar, C3104u uVar) {
        this(list, iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static /* synthetic */ int m22415b(C2934b bVar) {
        int i = bVar.f20858b;
        bVar.f20858b = i - 1;
        return i;
    }
}
