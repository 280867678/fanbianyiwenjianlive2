package p477jc.glide.manager;

import android.support.annotation.AbstractC0208af;
import java.util.Collections;
import java.util.Set;
import p477jc.glide.RequestManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.glide.manager.EmptyRequestManagerTreeNode */
/* loaded from: classes.dex */
public final class EmptyRequestManagerTreeNode implements RequestManagerTreeNode {
    @Override // p477jc.glide.manager.RequestManagerTreeNode
    @AbstractC0208af
    public Set<RequestManager> getDescendants() {
        return Collections.emptySet();
    }
}
