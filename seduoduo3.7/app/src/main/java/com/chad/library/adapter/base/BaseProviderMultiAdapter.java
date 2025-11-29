package com.chad.library.adapter.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyJVM;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseProviderMultiAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {

    /* renamed from: F */
    public final Lazy f12402F;

    public BaseProviderMultiAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseProviderMultiAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* renamed from: B */
    public final SparseArray<BaseItemProvider<T>> m32011B() {
        return (SparseArray) this.f12402F.getValue();
    }

    /* renamed from: a */
    public abstract int m32009a(@NotNull List<? extends T> list, int i);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: d */
    public BaseViewHolder mo31967d(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        BaseItemProvider<T> l = m32004l(i);
        if (l != null) {
            Context context = parent.getContext();
            Intrinsics.m3932a((Object) context, "parent.context");
            l.m31802a(context);
            BaseViewHolder a = l.m31801a(parent, i);
            l.m31799a(a, i);
            return a;
        }
        throw new IllegalStateException(("ViewType: " + i + " no such provider found，please use addItemProvider() first!").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: g */
    public int mo31958g(int i) {
        return m32009a(m31952j(), i);
    }

    @Nullable
    /* renamed from: l */
    public BaseItemProvider<T> m32004l(int i) {
        return m32011B().get(i);
    }

    public BaseProviderMultiAdapter(@Nullable List<T> list) {
        super(0, list);
        this.f12402F = LazyJVM.m4424a(LazyThreadSafetyMode.NONE, BaseProviderMultiAdapter$mItemProviders$2.f12409b);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo9178a(@NotNull BaseViewHolder holder, T t) {
        Intrinsics.m3921d(holder, "holder");
        BaseItemProvider<T> l = m32004l(holder.getItemViewType());
        if (l != null) {
            l.m31797a(holder, (BaseViewHolder) t);
        } else {
            Intrinsics.m3927b();
            throw null;
        }
    }

    /* renamed from: b */
    public void m32008b(@NotNull final BaseViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (m31938w() == null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseProviderMultiAdapter$bindClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View it) {
                    SparseArray B;
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition != -1) {
                        int o = adapterPosition - BaseProviderMultiAdapter.this.m31946o();
                        int itemViewType = viewHolder.getItemViewType();
                        B = BaseProviderMultiAdapter.this.m32011B();
                        BaseViewHolder baseViewHolder = viewHolder;
                        Intrinsics.m3932a((Object) it, "it");
                        ((BaseItemProvider) B.get(itemViewType)).m31791c(baseViewHolder, it, BaseProviderMultiAdapter.this.m31952j().get(o), o);
                    }
                }
            });
        }
        if (m31937x() == null) {
            viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseProviderMultiAdapter$bindClick$2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View it) {
                    SparseArray B;
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition == -1) {
                        return false;
                    }
                    int o = adapterPosition - BaseProviderMultiAdapter.this.m31946o();
                    int itemViewType = viewHolder.getItemViewType();
                    B = BaseProviderMultiAdapter.this.m32011B();
                    BaseViewHolder baseViewHolder = viewHolder;
                    Intrinsics.m3932a((Object) it, "it");
                    return ((BaseItemProvider) B.get(itemViewType)).m31789d(baseViewHolder, it, BaseProviderMultiAdapter.this.m31952j().get(o), o);
                }
            });
        }
    }

    /* renamed from: c */
    public void mo32007c(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        super.mo32007c((BaseProviderMultiAdapter<T>) holder);
        BaseItemProvider<T> l = m32004l(holder.getItemViewType());
        if (l != null) {
            l.m31794b(holder);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31989a(@NotNull BaseViewHolder holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(payloads, "payloads");
        BaseItemProvider<T> l = m32004l(holder.getItemViewType());
        if (l != null) {
            l.m31796a(holder, t, payloads);
        } else {
            Intrinsics.m3927b();
            throw null;
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31990a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        super.mo31990a((BaseProviderMultiAdapter<T>) viewHolder, i);
        m32008b(viewHolder);
        m32005d(viewHolder, i);
    }

    /* renamed from: d */
    public void m32005d(@NotNull final BaseViewHolder viewHolder, int i) {
        final BaseItemProvider<T> l;
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (m31940u() == null) {
            final BaseItemProvider<T> l2 = m32004l(i);
            if (l2 != null) {
                for (Number number : l2.m31803a()) {
                    View findViewById = viewHolder.itemView.findViewById(number.intValue());
                    if (findViewById != null) {
                        if (!findViewById.isClickable()) {
                            findViewById.setClickable(true);
                        }
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseProviderMultiAdapter$bindChildClick$$inlined$forEach$lambda$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View v) {
                                int adapterPosition = viewHolder.getAdapterPosition();
                                if (adapterPosition != -1) {
                                    int o = adapterPosition - BaseProviderMultiAdapter.this.m31946o();
                                    BaseItemProvider baseItemProvider = l2;
                                    BaseViewHolder baseViewHolder = viewHolder;
                                    Intrinsics.m3932a((Object) v, "v");
                                    baseItemProvider.m31798a(baseViewHolder, v, BaseProviderMultiAdapter.this.m31952j().get(o), o);
                                }
                            }
                        });
                    }
                }
            } else {
                return;
            }
        }
        if (m31939v() == null && (l = m32004l(i)) != null) {
            for (Number number2 : l.m31795b()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseProviderMultiAdapter$bindChildClick$$inlined$forEach$lambda$2
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View v) {
                            int adapterPosition = viewHolder.getAdapterPosition();
                            if (adapterPosition == -1) {
                                return false;
                            }
                            int o = adapterPosition - BaseProviderMultiAdapter.this.m31946o();
                            BaseItemProvider baseItemProvider = l;
                            BaseViewHolder baseViewHolder = viewHolder;
                            Intrinsics.m3932a((Object) v, "v");
                            return baseItemProvider.m31793b(baseViewHolder, v, BaseProviderMultiAdapter.this.m31952j().get(o), o);
                        }
                    });
                }
            }
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31980b(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        super.mo31991a((BaseProviderMultiAdapter<T>) holder);
        BaseItemProvider<T> l = m32004l(holder.getItemViewType());
        if (l != null) {
            l.m31800a(holder);
        }
    }
}
