package com.chad.library.adapter.base;

import androidx.annotation.IntRange;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.entity.node.BaseExpandNode;
import com.chad.library.adapter.base.entity.node.BaseNode;
import com.chad.library.adapter.base.entity.node.NodeFooterImp;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.provider.BaseNodeProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseNodeAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J2\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J<\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J2\u0010\u001e\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J2\u0010\u001f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J<\u0010\u001f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J2\u0010!\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007JR\u0010\"\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001cH\u0007J2\u0010'\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u000e\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0002J\u0010\u0010(\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\bJ-\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\bH\u0014J\u0016\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002J\u001e\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002J$\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u0016\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0002J\u0016\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\bJ\u001c\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u001e\u00106\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002J\u0010\u00107\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u001e\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010<\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016J\u0018\u0010?\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fH\u0016J\u0018\u0010@\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseNodeAdapter;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/chad/library/adapter/base/entity/node/BaseNode;", "nodeList", "", "(Ljava/util/List;)V", "fullSpanNodeTypeSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "addData", "", "data", "position", "newData", "", "addFooterNodeProvider", "provider", "Lcom/chad/library/adapter/base/provider/BaseNodeProvider;", "addFullSpanNodeProvider", "addItemProvider", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "addNodeProvider", "collapse", "animate", "", "notify", "parentPayload", "", "isChangeChildCollapse", "collapseAndChild", "expand", "isChangeChildExpand", "expandAndChild", "expandAndCollapseOther", "isExpandedChild", "isCollapseChild", "expandPayload", "collapsePayload", "expandOrCollapse", "findParentNode", "node", "flatData", "list", "isExpanded", "(Ljava/util/Collection;Ljava/lang/Boolean;)Ljava/util/List;", "isFixedViewType", "type", "nodeAddData", "parentNode", "childIndex", "nodeRemoveData", "childNode", "nodeReplaceChildData", "nodeSetData", "removeAt", "removeChildAt", "removeNodesAt", "setData", FirebaseAnalytics.C4375b.f24937Y, "setDiffNewData", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "setList", "setNewInstance", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.d  reason: from Kotlin metadata */
/* loaded from: classes.dex */
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<BaseNode> {

    /* renamed from: g */
    private final HashSet<Integer> f14462g;

    public BaseNodeAdapter() {
        this(null, 1, null);
    }

    @JvmOverloads
    /* renamed from: a */
    public final int m27115a(@IntRange(from = 0) int i, boolean z) {
        return m27106a(this, i, z, false, (Object) null, 12, (Object) null);
    }

    @JvmOverloads
    /* renamed from: a */
    public final int m27114a(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return m27106a(this, i, z, z2, (Object) null, 8, (Object) null);
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m27112a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3) {
        m27104a(this, i, z, z2, z3, false, null, null, 112, null);
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m27110a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4) {
        m27104a(this, i, z, z2, z3, z4, null, null, 96, null);
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m27109a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Object obj) {
        m27104a(this, i, z, z2, z3, z4, obj, null, 64, null);
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m27089b(@IntRange(from = 0) int i, boolean z) {
        return m27085b(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m27088b(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return m27085b(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m27076c(@IntRange(from = 0) int i, boolean z) {
        return m27073c(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m27075c(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return m27073c(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    /* renamed from: d */
    public final int m27071d(@IntRange(from = 0) int i) {
        return m27106a(this, i, false, false, (Object) null, 14, (Object) null);
    }

    @JvmOverloads
    /* renamed from: d */
    public final int m27070d(@IntRange(from = 0) int i, boolean z) {
        return m27067d(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    /* renamed from: d */
    public final int m27069d(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return m27067d(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27066e(@IntRange(from = 0) int i) {
        return m27085b(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27065e(@IntRange(from = 0) int i, boolean z) {
        return m27062e(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27064e(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return m27062e(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    /* renamed from: f */
    public final int m27061f(@IntRange(from = 0) int i) {
        return m27073c(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    /* renamed from: f */
    public final void m27060f(@IntRange(from = 0) int i, boolean z) {
        m27104a(this, i, z, false, false, false, null, null, 124, null);
    }

    @JvmOverloads
    /* renamed from: f */
    public final void m27059f(@IntRange(from = 0) int i, boolean z, boolean z2) {
        m27104a(this, i, z, z2, false, false, null, null, 120, null);
    }

    @JvmOverloads
    /* renamed from: g */
    public final int m27058g(@IntRange(from = 0) int i) {
        return m27067d(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    /* renamed from: h */
    public final int m27057h(@IntRange(from = 0) int i) {
        return m27062e(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    /* renamed from: i */
    public final void m27056i(@IntRange(from = 0) int i) {
        m27104a(this, i, false, false, false, false, null, null, 126, null);
    }

    public /* synthetic */ BaseNodeAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public BaseNodeAdapter(@Nullable List<BaseNode> list) {
        super(null);
        this.f14462g = new HashSet<>();
        List<BaseNode> list2 = list;
        if (!(list2 == null || list2.isEmpty())) {
            m27247b().addAll(m27103a(this, list2, (Boolean) null, 2, (Object) null));
        }
    }

    /* renamed from: a */
    public final void m27096a(@NotNull BaseNodeProvider provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        mo27017a((BaseItemProvider<BaseNode>) provider);
    }

    /* renamed from: b */
    public final void m27080b(@NotNull BaseNodeProvider provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        this.f14462g.add(Integer.valueOf(provider.m26865c()));
        mo27017a((BaseItemProvider<BaseNode>) provider);
    }

    /* renamed from: c */
    public final void m27072c(@NotNull BaseNodeProvider provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        m27080b(provider);
    }

    @Override // com.chad.library.adapter.base.BaseProviderMultiAdapter
    /* renamed from: a */
    public void mo27017a(@NotNull BaseItemProvider<BaseNode> provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        if (provider instanceof BaseNodeProvider) {
            super.mo27017a((BaseItemProvider) provider);
            return;
        }
        throw new IllegalStateException("Please add BaseNodeProvider, no BaseItemProvider!");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a_ */
    public boolean mo26836a_(int i) {
        return super.mo26836a_(i) || this.f14462g.contains(Integer.valueOf(i));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27092a(@Nullable List<BaseNode> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        super.mo27092a(m27103a(this, list, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27094a(@Nullable Collection<? extends BaseNode> collection) {
        if (collection == null) {
            collection = new ArrayList();
        }
        super.mo27094a((Collection) m27103a(this, collection, (Boolean) null, 2, (Object) null));
    }

    /* renamed from: a */
    public void mo27117a(int i, @NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        mo27116a(i, (Collection<? extends BaseNode>) CollectionsKt.arrayListOf(data));
    }

    /* renamed from: a */
    public void mo27095a(@NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        mo27079b((Collection<? extends BaseNode>) CollectionsKt.arrayListOf(data));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27116a(int i, @NotNull Collection<? extends BaseNode> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        super.mo27116a(i, (Collection) m27103a(this, newData, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void mo27079b(@NotNull Collection<? extends BaseNode> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        super.mo27079b((Collection) m27103a(this, newData, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b_ */
    public void mo27077b_(int i) {
        notifyItemRangeRemoved(i + m27175z(), m27054q(i));
        m27185p(0);
    }

    /* renamed from: b */
    public void mo27090b(int i, @NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        int q = m27054q(i);
        List a = m27103a(this, CollectionsKt.arrayListOf(data), (Boolean) null, 2, (Object) null);
        m27247b().addAll(i, a);
        if (q == a.size()) {
            notifyItemRangeChanged(i + m27175z(), q);
            return;
        }
        notifyItemRangeRemoved(m27175z() + i, q);
        notifyItemRangeInserted(i + m27175z(), a.size());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: b */
    public void mo27078b(@Nullable List<BaseNode> list) {
        if (m27276H()) {
            mo27092a(list);
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        super.mo27078b(m27103a(this, list, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27107a(@NotNull DiffUtil.C1017d diffResult, @NotNull List<BaseNode> list) {
        Intrinsics.checkParameterIsNotNull(diffResult, "diffResult");
        Intrinsics.checkParameterIsNotNull(list, "list");
        if (m27276H()) {
            mo27092a(list);
        } else {
            super.mo27107a(diffResult, m27103a(this, list, (Boolean) null, 2, (Object) null));
        }
    }

    /* renamed from: q */
    private final int m27054q(int i) {
        if (i >= m27247b().size()) {
            return 0;
        }
        int r = m27053r(i);
        m27247b().remove(i);
        int i2 = r + 1;
        BaseNode bVar = m27247b().get(i);
        if (!(bVar instanceof NodeFooterImp) || ((NodeFooterImp) bVar).m26986a() == null) {
            return i2;
        }
        m27247b().remove(i);
        return i2 + 1;
    }

    /* renamed from: r */
    private final int m27053r(int i) {
        if (i >= m27247b().size()) {
            return 0;
        }
        BaseNode bVar = m27247b().get(i);
        List<BaseNode> b = bVar.m26987b();
        if (b == null || b.isEmpty()) {
            return 0;
        }
        if (!(bVar instanceof BaseExpandNode)) {
            List<BaseNode> b2 = bVar.m26987b();
            if (b2 == null) {
                Intrinsics.throwNpe();
            }
            List a = m27103a(this, b2, (Boolean) null, 2, (Object) null);
            m27247b().removeAll(a);
            return a.size();
        } else if (!((BaseExpandNode) bVar).m26989a()) {
            return 0;
        } else {
            List<BaseNode> b3 = bVar.m26987b();
            if (b3 == null) {
                Intrinsics.throwNpe();
            }
            List a2 = m27103a(this, b3, (Boolean) null, 2, (Object) null);
            m27247b().removeAll(a2);
            return a2.size();
        }
    }

    /* renamed from: a */
    public final void m27098a(@NotNull BaseNode parentNode, @NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<BaseNode> b = parentNode.m26987b();
        if (b != null) {
            b.add(data);
            if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
                mo27117a(m27247b().indexOf(parentNode) + b.size(), data);
            }
        }
    }

    /* renamed from: a */
    public final void m27100a(@NotNull BaseNode parentNode, int i, @NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<BaseNode> b = parentNode.m26987b();
        if (b != null) {
            b.add(i, data);
            if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
                mo27117a(m27247b().indexOf(parentNode) + 1 + i, data);
            }
        }
    }

    /* renamed from: a */
    public final void m27099a(@NotNull BaseNode parentNode, int i, @NotNull Collection<? extends BaseNode> newData) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        List<BaseNode> b = parentNode.m26987b();
        if (b != null) {
            b.addAll(i, newData);
            if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
                mo27116a(m27247b().indexOf(parentNode) + 1 + i, newData);
            }
        }
    }

    /* renamed from: a */
    public final void m27101a(@NotNull BaseNode parentNode, int i) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        List<BaseNode> b = parentNode.m26987b();
        if (b != null && i < b.size()) {
            if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
                m27187o(m27247b().indexOf(parentNode) + 1 + i);
                b.remove(i);
                return;
            }
            b.remove(i);
        }
    }

    /* renamed from: b */
    public final void m27081b(@NotNull BaseNode parentNode, @NotNull BaseNode childNode) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(childNode, "childNode");
        List<BaseNode> b = parentNode.m26987b();
        if (b == null) {
            return;
        }
        if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
            m27228c((BaseNodeAdapter) childNode);
            b.remove(childNode);
            return;
        }
        b.remove(childNode);
    }

    /* renamed from: b */
    public final void m27082b(@NotNull BaseNode parentNode, int i, @NotNull BaseNode data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<BaseNode> b = parentNode.m26987b();
        if (b != null && i < b.size()) {
            if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
                mo27090b(m27247b().indexOf(parentNode) + 1 + i, data);
                b.set(i, data);
                return;
            }
            b.set(i, data);
        }
    }

    /* renamed from: a */
    public final void m27097a(@NotNull BaseNode parentNode, @NotNull Collection<? extends BaseNode> newData) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        List<BaseNode> b = parentNode.m26987b();
        if (b == null) {
            return;
        }
        if (!(parentNode instanceof BaseExpandNode) || ((BaseExpandNode) parentNode).m26989a()) {
            int indexOf = m27247b().indexOf(parentNode);
            int r = m27053r(indexOf);
            b.clear();
            b.addAll(newData);
            List a = m27103a(this, newData, (Boolean) null, 2, (Object) null);
            int i = indexOf + 1;
            m27247b().addAll(i, a);
            int z = i + m27175z();
            if (r == a.size()) {
                notifyItemRangeChanged(z, r);
                return;
            }
            notifyItemRangeRemoved(z, r);
            notifyItemRangeInserted(z, a.size());
            return;
        }
        b.clear();
        b.addAll(newData);
    }

    /* renamed from: a */
    static /* synthetic */ List m27103a(BaseNodeAdapter dVar, Collection collection, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                bool = null;
            }
            return dVar.m27093a(collection, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
    }

    /* renamed from: a */
    private final List<BaseNode> m27093a(Collection<? extends BaseNode> collection, Boolean bool) {
        BaseNode a;
        ArrayList arrayList = new ArrayList();
        for (BaseNode bVar : collection) {
            arrayList.add(bVar);
            boolean z = false;
            if (bVar instanceof BaseExpandNode) {
                if (Intrinsics.areEqual((Object) bool, (Object) true) || ((BaseExpandNode) bVar).m26989a()) {
                    List<BaseNode> b = bVar.m26987b();
                    if (b == null || b.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        arrayList.addAll(m27093a(b, bool));
                    }
                }
                if (bool != null) {
                    ((BaseExpandNode) bVar).m26988a(bool.booleanValue());
                }
            } else {
                List<BaseNode> b2 = bVar.m26987b();
                if (b2 == null || b2.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    arrayList.addAll(m27093a(b2, bool));
                }
            }
            if ((bVar instanceof NodeFooterImp) && (a = ((NodeFooterImp) bVar).m26986a()) != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    static /* synthetic */ int m27105a(BaseNodeAdapter dVar, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            return dVar.m27111a(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? true : z3, (i2 & 16) != 0 ? null : obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
    }

    /* renamed from: a */
    private final int m27111a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        BaseNode bVar = m27247b().get(i);
        if (bVar instanceof BaseExpandNode) {
            BaseExpandNode aVar = (BaseExpandNode) bVar;
            if (aVar.m26989a()) {
                int z4 = i + m27175z();
                aVar.m26988a(false);
                List<BaseNode> b = bVar.m26987b();
                if (b == null || b.isEmpty()) {
                    notifyItemChanged(z4, obj);
                    return 0;
                }
                List<BaseNode> b2 = bVar.m26987b();
                if (b2 == null) {
                    Intrinsics.throwNpe();
                }
                List<BaseNode> a = m27093a(b2, z ? false : null);
                int size = a.size();
                m27247b().removeAll(a);
                if (z3) {
                    if (z2) {
                        notifyItemChanged(z4, obj);
                        notifyItemRangeRemoved(z4 + 1, size);
                    } else {
                        notifyDataSetChanged();
                    }
                }
                return size;
            }
        }
        return 0;
    }

    /* renamed from: b */
    static /* synthetic */ int m27084b(BaseNodeAdapter dVar, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            return dVar.m27086b(i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? true : z3, (i2 & 16) != 0 ? null : obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
    }

    /* renamed from: b */
    private final int m27086b(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        BaseNode bVar = m27247b().get(i);
        if (bVar instanceof BaseExpandNode) {
            BaseExpandNode aVar = (BaseExpandNode) bVar;
            if (!aVar.m26989a()) {
                int z4 = m27175z() + i;
                aVar.m26988a(true);
                List<BaseNode> b = bVar.m26987b();
                if (b == null || b.isEmpty()) {
                    notifyItemChanged(z4, obj);
                    return 0;
                }
                List<BaseNode> b2 = bVar.m26987b();
                if (b2 == null) {
                    Intrinsics.throwNpe();
                }
                List<BaseNode> a = m27093a(b2, z ? true : null);
                int size = a.size();
                m27247b().addAll(i + 1, a);
                if (z3) {
                    if (z2) {
                        notifyItemChanged(z4, obj);
                        notifyItemRangeInserted(z4 + 1, size);
                    } else {
                        notifyDataSetChanged();
                    }
                }
                return size;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static /* synthetic */ int m27106a(BaseNodeAdapter dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return dVar.m27113a(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
    }

    @JvmOverloads
    /* renamed from: a */
    public final int m27113a(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return m27111a(i, false, z, z2, obj);
    }

    /* renamed from: b */
    public static /* synthetic */ int m27085b(BaseNodeAdapter dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return dVar.m27087b(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m27087b(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return m27086b(i, false, z, z2, obj);
    }

    /* renamed from: c */
    public static /* synthetic */ int m27073c(BaseNodeAdapter dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return dVar.m27074c(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandOrCollapse");
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m27074c(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        BaseNode bVar = m27247b().get(i);
        if (!(bVar instanceof BaseExpandNode)) {
            return 0;
        }
        if (((BaseExpandNode) bVar).m26989a()) {
            return m27111a(i, false, z, z2, obj);
        }
        return m27086b(i, false, z, z2, obj);
    }

    /* renamed from: d */
    public static /* synthetic */ int m27067d(BaseNodeAdapter dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return dVar.m27068d(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndChild");
    }

    @JvmOverloads
    /* renamed from: d */
    public final int m27068d(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return m27086b(i, true, z, z2, obj);
    }

    /* renamed from: e */
    public static /* synthetic */ int m27062e(BaseNodeAdapter dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                obj = null;
            }
            return dVar.m27063e(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapseAndChild");
    }

    @JvmOverloads
    /* renamed from: e */
    public final int m27063e(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return m27111a(i, true, z, z2, obj);
    }

    /* renamed from: a */
    public static /* synthetic */ void m27104a(BaseNodeAdapter dVar, int i, boolean z, boolean z2, boolean z3, boolean z4, Object obj, Object obj2, int i2, Object obj3) {
        if (obj3 == null) {
            boolean z5 = (i2 & 2) != 0 ? false : z;
            boolean z6 = true;
            boolean z7 = (i2 & 4) != 0 ? true : z2;
            boolean z8 = (i2 & 8) != 0 ? true : z3;
            if ((i2 & 16) == 0) {
                z6 = z4;
            }
            Object obj4 = null;
            Object obj5 = (i2 & 32) != 0 ? null : obj;
            if ((i2 & 64) == 0) {
                obj4 = obj2;
            }
            dVar.m27108a(i, z5, z7, z8, z6, obj5, obj4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndCollapseOther");
    }

    @JvmOverloads
    /* renamed from: a */
    public final void m27108a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Object obj, @Nullable Object obj2) {
        int i2;
        int i3;
        int b = m27086b(i, z, z3, z4, obj);
        if (b != 0) {
            int j = m27055j(i);
            int i4 = 0;
            int i5 = j == -1 ? 0 : j + 1;
            if (i - i5 > 0) {
                i2 = i;
                do {
                    int a = m27111a(i5, z2, z3, z4, obj2);
                    i5++;
                    i2 -= a;
                } while (i5 < i2);
            } else {
                i2 = i;
            }
            if (j == -1) {
                i3 = m27247b().size() - 1;
            } else {
                List<BaseNode> b2 = m27247b().get(j).m26987b();
                if (b2 != null) {
                    i4 = b2.size();
                }
                i3 = j + i4 + b;
            }
            int i6 = i2 + b;
            if (i6 < i3) {
                int i7 = i6 + 1;
                while (i7 <= i3) {
                    int a2 = m27111a(i7, z2, z3, z4, obj2);
                    i7++;
                    i3 -= a2;
                }
            }
        }
    }

    /* renamed from: b */
    public final int m27083b(@NotNull BaseNode node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        int indexOf = m27247b().indexOf(node);
        if (indexOf == -1 || indexOf == 0) {
            return -1;
        }
        for (int i = indexOf - 1; i >= 0; i--) {
            List<BaseNode> b = m27247b().get(i).m26987b();
            if (b != null && b.contains(node)) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public final int m27055j(@IntRange(from = 0) int i) {
        if (i == 0) {
            return -1;
        }
        BaseNode bVar = m27247b().get(i);
        for (int i2 = i - 1; i2 >= 0; i2--) {
            List<BaseNode> b = m27247b().get(i2).m26987b();
            if (b != null && b.contains(bVar)) {
                return i2;
            }
        }
        return -1;
    }
}
