package com.bumptech.glide.manager;

import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes3.dex */
final class EmptyRequestManagerTreeNode implements RequestManagerTreeNode {
    @Override // com.bumptech.glide.manager.RequestManagerTreeNode
    @AbstractC0208af
    public Set<RequestManager> getDescendants() {
        return Collections.emptySet();
    }
}
