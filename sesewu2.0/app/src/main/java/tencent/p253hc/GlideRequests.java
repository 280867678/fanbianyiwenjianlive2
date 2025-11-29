package tencent.p253hc;

import android.content.Context;
import android.graphics.drawable.Drawable;
import tencent.p085c2.C1236i;
import tencent.p085c2.Glide;
import tencent.p085c2.RequestManager;
import tencent.p708w2.AbstractC6041l;
import tencent.p708w2.RequestManagerTreeNode;
import tencent.p801z2.RequestOptions;

/* renamed from: tencent.hc.c */
/* loaded from: classes.dex */
public class GlideRequests extends RequestManager {
    public GlideRequests(Glide cVar, AbstractC6041l lVar, RequestManagerTreeNode qVar, Context context) {
        super(cVar, lVar, qVar, context);
    }

    @Override // tencent.p085c2.RequestManager
    /* renamed from: l */
    public C1236i mo8289l(Class cls) {
        return new GlideRequest(this.f6484a, this, cls, this.f6485b);
    }

    @Override // tencent.p085c2.RequestManager
    /* renamed from: m */
    public C1236i mo8288m() {
        return (GlideRequest) super.mo8288m();
    }

    @Override // tencent.p085c2.RequestManager
    /* renamed from: n */
    public C1236i mo8287n() {
        return (GlideRequest) mo8289l(Drawable.class);
    }

    @Override // tencent.p085c2.RequestManager
    /* renamed from: p */
    public C1236i mo8286p(String str) {
        return (GlideRequest) mo8287n().mo8291I(str);
    }

    @Override // tencent.p085c2.RequestManager
    /* renamed from: s */
    public void mo8285s(RequestOptions fVar) {
        if (fVar instanceof GlideOptions) {
            super.mo8285s(fVar);
        } else {
            super.mo8285s(new GlideOptions().m8296A(fVar));
        }
    }
}
