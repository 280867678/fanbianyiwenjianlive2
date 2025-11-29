package com.chad.library.adapter.base;

import androidx.annotation.IntRange;
import androidx.recyclerview.widget.i;
import com.chad.library.adapter.base.z.d.a;
import com.chad.library.adapter.base.z.d.b;
import com.chad.library.adapter.base.z.d.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseNodeAdapter.kt */
/* loaded from: classes.dex */
public abstract class d extends e<b> {
    private final HashSet<Integer> W0;

    public d() {
        this(null, 1, null);
    }

    public /* synthetic */ d(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    private final int o(int i) {
        if (i >= getData().size()) {
            return 0;
        }
        b bVar = getData().get(i);
        List<b> a2 = bVar.a();
        if (a2 == null || a2.isEmpty()) {
            return 0;
        }
        if (!(bVar instanceof a)) {
            List<b> a3 = bVar.a();
            if (a3 == null) {
                Intrinsics.throwNpe();
            }
            List a4 = a(this, a3, (Boolean) null, 2, (Object) null);
            getData().removeAll(a4);
            return a4.size();
        } else if (!((a) bVar).b()) {
            return 0;
        } else {
            List<b> a5 = bVar.a();
            if (a5 == null) {
                Intrinsics.throwNpe();
            }
            List a6 = a(this, a5, (Boolean) null, 2, (Object) null);
            getData().removeAll(a6);
            return a6.size();
        }
    }

    private final int p(int i) {
        if (i >= getData().size()) {
            return 0;
        }
        int o = o(i);
        getData().remove(i);
        int i2 = o + 1;
        b bVar = getData().get(i);
        if (!(bVar instanceof c) || ((c) bVar).a() == null) {
            return i2;
        }
        getData().remove(i);
        return i2 + 1;
    }

    @JvmOverloads
    public final int a(@IntRange(from = 0) int i, boolean z) {
        return a(this, i, z, false, (Object) null, 12, (Object) null);
    }

    @JvmOverloads
    public final int a(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return a(this, i, z, z2, (Object) null, 8, (Object) null);
    }

    @JvmOverloads
    public final void a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3) {
        a(this, i, z, z2, z3, false, null, null, 112, null);
    }

    @JvmOverloads
    public final void a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4) {
        a(this, i, z, z2, z3, z4, null, null, 96, null);
    }

    @JvmOverloads
    public final void a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Object obj) {
        a(this, i, z, z2, z3, z4, obj, null, 64, null);
    }

    @JvmOverloads
    public final int b(@IntRange(from = 0) int i, boolean z) {
        return b(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    public final int b(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return b(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    public final int c(@IntRange(from = 0) int i, boolean z) {
        return c(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    public final int c(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return c(this, i, z, z2, null, 8, null);
    }

    public final void c(@NotNull com.chad.library.adapter.base.c0.b provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        a((com.chad.library.adapter.base.c0.a<b>) provider);
    }

    @JvmOverloads
    public final int d(@IntRange(from = 0) int i, boolean z) {
        return d(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    public final int d(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return d(this, i, z, z2, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean d(int i) {
        return super.d(i) || this.W0.contains(Integer.valueOf(i));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void e(int i) {
        notifyItemRangeRemoved(i + s(), p(i));
        a(0);
    }

    @JvmOverloads
    public final void e(@IntRange(from = 0) int i, boolean z) {
        a(this, i, z, false, false, false, null, null, 124, null);
    }

    @JvmOverloads
    public final void e(@IntRange(from = 0) int i, boolean z, boolean z2) {
        a(this, i, z, z2, false, false, null, null, 120, null);
    }

    @JvmOverloads
    public final int f(@IntRange(from = 0) int i, boolean z) {
        return e(this, i, z, false, null, 12, null);
    }

    @JvmOverloads
    public final int f(@IntRange(from = 0) int i, boolean z, boolean z2) {
        return e(this, i, z, z2, null, 8, null);
    }

    @JvmOverloads
    public final int h(@IntRange(from = 0) int i) {
        return a(this, i, false, false, (Object) null, 14, (Object) null);
    }

    @JvmOverloads
    public final int i(@IntRange(from = 0) int i) {
        return b(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    public final int j(@IntRange(from = 0) int i) {
        return c(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    public final int k(@IntRange(from = 0) int i) {
        return d(this, i, false, false, null, 14, null);
    }

    @JvmOverloads
    public final void l(@IntRange(from = 0) int i) {
        a(this, i, false, false, false, false, null, null, 126, null);
    }

    @JvmOverloads
    public final int m(@IntRange(from = 0) int i) {
        return e(this, i, false, false, null, 14, null);
    }

    public final int n(@IntRange(from = 0) int i) {
        if (i == 0) {
            return -1;
        }
        b bVar = getData().get(i);
        for (int i2 = i - 1; i2 >= 0; i2--) {
            List<b> a2 = getData().get(i2).a();
            if (a2 != null && a2.contains(bVar)) {
                return i2;
            }
        }
        return -1;
    }

    public d(@Nullable List<b> list) {
        super(null);
        this.W0 = new HashSet<>();
        if (!(list == null || list.isEmpty())) {
            getData().addAll(a(this, list, (Boolean) null, 2, (Object) null));
        }
    }

    public final void b(@NotNull com.chad.library.adapter.base.c0.b provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        this.W0.add(Integer.valueOf(provider.e()));
        a((com.chad.library.adapter.base.c0.a<b>) provider);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void c(@Nullable Collection<? extends b> collection) {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        super.c((Collection) a(this, collection, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void d(@Nullable List<b> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        super.d(a(this, list, (Boolean) null, 2, (Object) null));
    }

    public static /* synthetic */ int c(d dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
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
            return dVar.c(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
    }

    public static /* synthetic */ int d(d dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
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
            return dVar.d(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndChild");
    }

    public final void a(@NotNull com.chad.library.adapter.base.c0.b provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        b(provider);
    }

    public static /* synthetic */ int e(d dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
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
            return dVar.e(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandOrCollapse");
    }

    @Override // com.chad.library.adapter.base.e
    public void a(@NotNull com.chad.library.adapter.base.c0.a<b> provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        if (provider instanceof com.chad.library.adapter.base.c0.b) {
            super.a((com.chad.library.adapter.base.c0.a) provider);
            return;
        }
        throw new IllegalStateException("Please add BaseNodeProvider, no BaseItemProvider!");
    }

    public void b(int i, @NotNull b data) {
        ArrayList arrayListOf;
        Intrinsics.checkParameterIsNotNull(data, "data");
        int p = p(i);
        arrayListOf = CollectionsKt__CollectionsKt.arrayListOf(data);
        List a2 = a(this, arrayListOf, (Boolean) null, 2, (Object) null);
        getData().addAll(i, a2);
        if (p == a2.size()) {
            notifyItemRangeChanged(i + s(), p);
            return;
        }
        notifyItemRangeRemoved(s() + i, p);
        notifyItemRangeInserted(i + s(), a2.size());
    }

    @JvmOverloads
    public final int c(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return b(i, false, z, z2, obj);
    }

    @JvmOverloads
    public final int d(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return b(i, true, z, z2, obj);
    }

    @JvmOverloads
    public final int e(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        b bVar = getData().get(i);
        if (!(bVar instanceof a)) {
            return 0;
        }
        if (((a) bVar).b()) {
            return a(i, false, z, z2, obj);
        }
        return b(i, false, z, z2, obj);
    }

    public void a(int i, @NotNull b data) {
        ArrayList arrayListOf;
        Intrinsics.checkParameterIsNotNull(data, "data");
        arrayListOf = CollectionsKt__CollectionsKt.arrayListOf(data);
        a(i, (Collection<? extends b>) arrayListOf);
    }

    public void a(@NotNull b data) {
        ArrayList arrayListOf;
        Intrinsics.checkParameterIsNotNull(data, "data");
        arrayListOf = CollectionsKt__CollectionsKt.arrayListOf(data);
        a((Collection<? extends b>) arrayListOf);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(int i, @NotNull Collection<? extends b> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        super.a(i, (Collection) a(this, newData, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(@NotNull Collection<? extends b> newData) {
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        super.a((Collection) a(this, newData, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void b(@Nullable List<b> list) {
        if (G()) {
            d(list);
            return;
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        super.b(a(this, list, (Boolean) null, 2, (Object) null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(@NotNull i.e diffResult, @NotNull List<b> list) {
        Intrinsics.checkParameterIsNotNull(diffResult, "diffResult");
        Intrinsics.checkParameterIsNotNull(list, "list");
        if (G()) {
            d(list);
        } else {
            super.a(diffResult, a(this, list, (Boolean) null, 2, (Object) null));
        }
    }

    public final void b(@NotNull b parentNode, @NotNull b childNode) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(childNode, "childNode");
        List<b> a2 = parentNode.a();
        if (a2 == null) {
            return;
        }
        if (!(parentNode instanceof a) || ((a) parentNode).b()) {
            remove((d) childNode);
            a2.remove(childNode);
            return;
        }
        a2.remove(childNode);
    }

    public final void a(@NotNull b parentNode, @NotNull b data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<b> a2 = parentNode.a();
        if (a2 != null) {
            a2.add(data);
            if (!(parentNode instanceof a) || ((a) parentNode).b()) {
                a(getData().indexOf(parentNode) + a2.size(), data);
            }
        }
    }

    public final void b(@NotNull b parentNode, int i, @NotNull b data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<b> a2 = parentNode.a();
        if (a2 != null && i < a2.size()) {
            if (!(parentNode instanceof a) || ((a) parentNode).b()) {
                b(getData().indexOf(parentNode) + 1 + i, data);
                a2.set(i, data);
                return;
            }
            a2.set(i, data);
        }
    }

    public final void a(@NotNull b parentNode, int i, @NotNull b data) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(data, "data");
        List<b> a2 = parentNode.a();
        if (a2 != null) {
            a2.add(i, data);
            if (!(parentNode instanceof a) || ((a) parentNode).b()) {
                a(getData().indexOf(parentNode) + 1 + i, data);
            }
        }
    }

    static /* synthetic */ int b(d dVar, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            boolean z4 = (i2 & 2) != 0 ? false : z;
            boolean z5 = (i2 & 4) != 0 ? true : z2;
            boolean z6 = (i2 & 8) != 0 ? true : z3;
            if ((i2 & 16) != 0) {
                obj = null;
            }
            return dVar.b(i, z4, z5, z6, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
    }

    public final void a(@NotNull b parentNode, int i, @NotNull Collection<? extends b> newData) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        List<b> a2 = parentNode.a();
        if (a2 != null) {
            a2.addAll(i, newData);
            if (!(parentNode instanceof a) || ((a) parentNode).b()) {
                a(getData().indexOf(parentNode) + 1 + i, newData);
            }
        }
    }

    private final int b(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        b bVar = getData().get(i);
        if (bVar instanceof a) {
            a aVar = (a) bVar;
            if (!aVar.b()) {
                int s = s() + i;
                aVar.a(true);
                List<b> a2 = bVar.a();
                if (a2 == null || a2.isEmpty()) {
                    notifyItemChanged(s, obj);
                    return 0;
                }
                List<b> a3 = bVar.a();
                if (a3 == null) {
                    Intrinsics.throwNpe();
                }
                List<b> a4 = a(a3, z ? true : null);
                int size = a4.size();
                getData().addAll(i + 1, a4);
                if (z3) {
                    if (z2) {
                        notifyItemChanged(s, obj);
                        notifyItemRangeInserted(s + 1, size);
                    } else {
                        notifyDataSetChanged();
                    }
                }
                return size;
            }
        }
        return 0;
    }

    public final void a(@NotNull b parentNode, int i) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        List<b> a2 = parentNode.a();
        if (a2 != null && i < a2.size()) {
            if (!(parentNode instanceof a) || ((a) parentNode).b()) {
                remove(getData().indexOf(parentNode) + 1 + i);
                a2.remove(i);
                return;
            }
            a2.remove(i);
        }
    }

    public final void a(@NotNull b parentNode, @NotNull Collection<? extends b> newData) {
        Intrinsics.checkParameterIsNotNull(parentNode, "parentNode");
        Intrinsics.checkParameterIsNotNull(newData, "newData");
        List<b> a2 = parentNode.a();
        if (a2 == null) {
            return;
        }
        if (!(parentNode instanceof a) || ((a) parentNode).b()) {
            int indexOf = getData().indexOf(parentNode);
            int o = o(indexOf);
            a2.clear();
            a2.addAll(newData);
            List a3 = a(this, newData, (Boolean) null, 2, (Object) null);
            int i = indexOf + 1;
            getData().addAll(i, a3);
            int s = i + s();
            if (o == a3.size()) {
                notifyItemRangeChanged(s, o);
                return;
            }
            notifyItemRangeRemoved(s, o);
            notifyItemRangeInserted(s, a3.size());
            return;
        }
        a2.clear();
        a2.addAll(newData);
    }

    public static /* synthetic */ int b(d dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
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
            return dVar.b(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapseAndChild");
    }

    @JvmOverloads
    public final int b(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return a(i, true, z, z2, obj);
    }

    public final int b(@NotNull b node) {
        Intrinsics.checkParameterIsNotNull(node, "node");
        int indexOf = getData().indexOf(node);
        if (!(indexOf == -1 || indexOf == 0)) {
            for (int i = indexOf - 1; i >= 0; i--) {
                List<b> a2 = getData().get(i).a();
                if (a2 != null && a2.contains(node)) {
                    return i;
                }
            }
        }
        return -1;
    }

    static /* synthetic */ List a(d dVar, Collection collection, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                bool = null;
            }
            return dVar.a(collection, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
    }

    private final List<b> a(Collection<? extends b> collection, Boolean bool) {
        b a2;
        ArrayList arrayList = new ArrayList();
        for (b bVar : collection) {
            arrayList.add(bVar);
            boolean z = false;
            if (bVar instanceof a) {
                if (Intrinsics.areEqual((Object) bool, (Object) true) || ((a) bVar).b()) {
                    List<b> a3 = bVar.a();
                    if (a3 == null || a3.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        arrayList.addAll(a(a3, bool));
                    }
                }
                if (bool != null) {
                    ((a) bVar).a(bool.booleanValue());
                }
            } else {
                List<b> a4 = bVar.a();
                if (a4 == null || a4.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    arrayList.addAll(a(a4, bool));
                }
            }
            if ((bVar instanceof c) && (a2 = ((c) bVar).a()) != null) {
                arrayList.add(a2);
            }
        }
        return arrayList;
    }

    static /* synthetic */ int a(d dVar, int i, boolean z, boolean z2, boolean z3, Object obj, int i2, Object obj2) {
        if (obj2 == null) {
            boolean z4 = (i2 & 2) != 0 ? false : z;
            boolean z5 = (i2 & 4) != 0 ? true : z2;
            boolean z6 = (i2 & 8) != 0 ? true : z3;
            if ((i2 & 16) != 0) {
                obj = null;
            }
            return dVar.a(i, z4, z5, z6, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
    }

    private final int a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, Object obj) {
        b bVar = getData().get(i);
        if (bVar instanceof a) {
            a aVar = (a) bVar;
            if (aVar.b()) {
                int s = i + s();
                aVar.a(false);
                List<b> a2 = bVar.a();
                if (a2 == null || a2.isEmpty()) {
                    notifyItemChanged(s, obj);
                    return 0;
                }
                List<b> a3 = bVar.a();
                if (a3 == null) {
                    Intrinsics.throwNpe();
                }
                List<b> a4 = a(a3, z ? false : null);
                int size = a4.size();
                getData().removeAll(a4);
                if (z3) {
                    if (z2) {
                        notifyItemChanged(s, obj);
                        notifyItemRangeRemoved(s + 1, size);
                    } else {
                        notifyDataSetChanged();
                    }
                }
                return size;
            }
        }
        return 0;
    }

    public static /* synthetic */ int a(d dVar, int i, boolean z, boolean z2, Object obj, int i2, Object obj2) {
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
            return dVar.a(i, z, z2, obj);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
    }

    @JvmOverloads
    public final int a(@IntRange(from = 0) int i, boolean z, boolean z2, @Nullable Object obj) {
        return a(i, false, z, z2, obj);
    }

    public static /* synthetic */ void a(d dVar, int i, boolean z, boolean z2, boolean z3, boolean z4, Object obj, Object obj2, int i2, Object obj3) {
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
            dVar.a(i, z5, z7, z8, z6, obj5, obj4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndCollapseOther");
    }

    @JvmOverloads
    public final void a(@IntRange(from = 0) int i, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Object obj, @Nullable Object obj2) {
        int i2;
        int i3;
        int b2 = b(i, z, z3, z4, obj);
        if (b2 != 0) {
            int n = n(i);
            int i4 = 0;
            int i5 = n == -1 ? 0 : n + 1;
            if (i - i5 > 0) {
                i2 = i;
                do {
                    int a2 = a(i5, z2, z3, z4, obj2);
                    i5++;
                    i2 -= a2;
                } while (i5 < i2);
            } else {
                i2 = i;
            }
            if (n == -1) {
                i3 = getData().size() - 1;
            } else {
                List<b> a3 = getData().get(n).a();
                if (a3 != null) {
                    i4 = a3.size();
                }
                i3 = n + i4 + b2;
            }
            int i6 = i2 + b2;
            if (i6 < i3) {
                int i7 = i6 + 1;
                while (i7 <= i3) {
                    int a4 = a(i7, z2, z3, z4, obj2);
                    i7++;
                    i3 -= a4;
                }
            }
        }
    }
}
