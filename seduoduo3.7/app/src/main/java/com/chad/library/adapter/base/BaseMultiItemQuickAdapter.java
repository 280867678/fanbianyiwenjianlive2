package com.chad.library.adapter.base;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseMultiItemQuickAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {

    /* renamed from: F */
    public final Lazy f12399F;

    public BaseMultiItemQuickAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseMultiItemQuickAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* renamed from: B */
    public final SparseIntArray m32015B() {
        return (SparseIntArray) this.f12399F.getValue();
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: d */
    public VH mo31967d(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        int i2 = m32015B().get(i);
        if (i2 != 0) {
            return m31971c(parent, i2);
        }
        throw new IllegalArgumentException(("ViewType: " + i + " found layoutResId，please use addItemType() first!").toString());
    }

    /* renamed from: e */
    public final void m32014e(int i, @LayoutRes int i2) {
        m32015B().put(i, i2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: g */
    public int mo31958g(int i) {
        return ((MultiItemEntity) m31952j().get(i)).mo11903a();
    }

    public BaseMultiItemQuickAdapter(@Nullable List<T> list) {
        super(0, list);
        this.f12399F = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseMultiItemQuickAdapter$layouts$2.f12400b);
    }
}
