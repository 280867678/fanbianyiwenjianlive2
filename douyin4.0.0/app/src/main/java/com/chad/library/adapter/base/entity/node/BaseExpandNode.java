package com.chad.library.adapter.base.entity.node;

import kotlin.Metadata;

/* compiled from: BaseExpandNode.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m3940d2 = {"Lcom/chad/library/adapter/base/entity/node/BaseExpandNode;", "Lcom/chad/library/adapter/base/entity/node/BaseNode;", "()V", "isExpanded", "", "()Z", "setExpanded", "(Z)V", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.f.a.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public abstract class BaseExpandNode extends BaseNode {

    /* renamed from: a */
    private boolean f14507a = true;

    /* renamed from: a */
    public final void m26988a(boolean z) {
        this.f14507a = z;
    }

    /* renamed from: a */
    public final boolean m26989a() {
        return this.f14507a;
    }
}
