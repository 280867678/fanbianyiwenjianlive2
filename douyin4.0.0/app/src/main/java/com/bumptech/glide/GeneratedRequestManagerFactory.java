package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.niming.framework.image.GlideRequests;

/* renamed from: com.bumptech.glide.a */
/* loaded from: classes.dex */
final class GeneratedRequestManagerFactory implements RequestManagerRetriever.AbstractC2245a {
    @Override // com.bumptech.glide.manager.RequestManagerRetriever.AbstractC2245a
    @NonNull
    /* renamed from: a */
    public RequestManager mo27614a(@NonNull Glide cVar, @NonNull Lifecycle hVar, @NonNull RequestManagerTreeNode lVar, @NonNull Context context) {
        return new GlideRequests(cVar, hVar, lVar, context);
    }
}
