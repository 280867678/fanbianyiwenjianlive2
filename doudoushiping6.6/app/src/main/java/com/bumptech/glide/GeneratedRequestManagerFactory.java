package com.bumptech.glide;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.p255hg.android.glide.C7594f;

/* loaded from: classes3.dex */
final class GeneratedRequestManagerFactory implements RequestManagerRetriever.RequestManagerFactory {
    @Override // com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory
    @AbstractC0208af
    public RequestManager build(@AbstractC0208af Glide glide, @AbstractC0208af Lifecycle lifecycle, @AbstractC0208af RequestManagerTreeNode requestManagerTreeNode, @AbstractC0208af Context context) {
        return new C7594f(glide, lifecycle, requestManagerTreeNode, context);
    }
}
