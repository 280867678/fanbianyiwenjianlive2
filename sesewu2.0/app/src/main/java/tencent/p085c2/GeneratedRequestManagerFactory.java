package tencent.p085c2;

import android.content.Context;
import tencent.p253hc.GlideRequests;
import tencent.p708w2.AbstractC6041l;
import tencent.p708w2.RequestManagerRetriever;
import tencent.p708w2.RequestManagerTreeNode;

/* renamed from: tencent.c2.a */
/* loaded from: classes.dex */
public final class GeneratedRequestManagerFactory implements RequestManagerRetriever.AbstractC6044b {
    @Override // tencent.p708w2.RequestManagerRetriever.AbstractC6044b
    /* renamed from: a */
    public RequestManager mo1910a(Glide cVar, AbstractC6041l lVar, RequestManagerTreeNode qVar, Context context) {
        return new GlideRequests(cVar, lVar, qVar, context);
    }
}
