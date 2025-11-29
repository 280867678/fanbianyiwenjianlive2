package com.chad.library.adapter.base;

import com.chad.library.adapter.base.entity.node.BaseExpandNode;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.chad.library.adapter.base.entity.node.NodeFooterImp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseNodeAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<BaseNode> {

    /* renamed from: G */
    public final HashSet<Integer> f12401G;

    public BaseNodeAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseNodeAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* renamed from: a */
    public static /* synthetic */ List m32013a(BaseNodeAdapter baseNodeAdapter, Collection collection, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                bool = null;
            }
            return baseNodeAdapter.m32012a(collection, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: j */
    public boolean mo31926j(int i) {
        return super.mo31926j(i) || this.f12401G.contains(Integer.valueOf(i));
    }

    public BaseNodeAdapter(@Nullable List<BaseNode> list) {
        super(null);
        this.f12401G = new HashSet<>();
        if (!(list == null || list.isEmpty())) {
            m31952j().addAll(m32013a(this, list, null, 2, null));
        }
    }

    /* renamed from: a */
    public final List<BaseNode> m32012a(Collection<? extends BaseNode> collection, Boolean bool) {
        BaseNode a;
        ArrayList arrayList = new ArrayList();
        for (BaseNode baseNode : collection) {
            arrayList.add(baseNode);
            boolean z = false;
            if (baseNode instanceof BaseExpandNode) {
                if (Intrinsics.m3933a((Object) bool, (Object) true) || ((BaseExpandNode) baseNode).m31870b()) {
                    List<BaseNode> a2 = baseNode.m31869a();
                    if (a2 == null || a2.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        arrayList.addAll(m32012a(a2, bool));
                    }
                }
                if (bool != null) {
                    ((BaseExpandNode) baseNode).m31871a(bool.booleanValue());
                }
            } else {
                List<BaseNode> a3 = baseNode.m31869a();
                if (a3 == null || a3.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    arrayList.addAll(m32012a(a3, bool));
                }
            }
            if ((baseNode instanceof NodeFooterImp) && (a = ((NodeFooterImp) baseNode).m31868a()) != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }
}
