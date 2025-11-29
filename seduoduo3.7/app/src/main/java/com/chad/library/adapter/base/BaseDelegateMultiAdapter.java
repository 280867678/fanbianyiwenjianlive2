package com.chad.library.adapter.base;

import android.view.ViewGroup;
import com.chad.library.adapter.base.delegate.BaseMultiTypeDelegate;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseDelegateMultiAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseDelegateMultiAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {

    /* renamed from: F */
    public BaseMultiTypeDelegate<T> f12398F;

    public BaseDelegateMultiAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseDelegateMultiAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    @Nullable
    /* renamed from: B */
    public final BaseMultiTypeDelegate<T> m32016B() {
        return this.f12398F;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: d */
    public VH mo31967d(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        BaseMultiTypeDelegate<T> B = m32016B();
        if (B != null) {
            return m31971c(parent, B.m31905a(i));
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: g */
    public int mo31958g(int i) {
        BaseMultiTypeDelegate<T> B = m32016B();
        if (B != null) {
            return B.m31904a(m31952j(), i);
        }
        throw new IllegalStateException("Please use setMultiTypeDelegate first!");
    }

    public BaseDelegateMultiAdapter(@Nullable List<T> list) {
        super(0, list);
    }
}
