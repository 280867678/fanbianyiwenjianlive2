package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.binder.BaseItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseBinderAdapter.kt */
/* loaded from: classes.dex */
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {

    /* renamed from: F */
    public final HashMap<Class<?>, DiffUtil.ItemCallback<Object>> f12389F;

    /* renamed from: G */
    public final HashMap<Class<?>, Integer> f12390G;

    /* renamed from: H */
    public final SparseArray<BaseItemBinder<Object, ?>> f12391H;

    /* compiled from: BaseBinderAdapter.kt */
    /* loaded from: classes.dex */
    private final class ItemCallback extends DiffUtil.ItemCallback<Object> {
        public ItemCallback() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @SuppressLint({"DiffUtilEquals"})
        /* renamed from: a */
        public boolean mo32019a(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            Intrinsics.m3921d(oldItem, "oldItem");
            Intrinsics.m3921d(newItem, "newItem");
            if (!Intrinsics.m3933a(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.f12389F.get(oldItem.getClass())) == null) {
                return true;
            }
            return itemCallback.mo32019a(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        /* renamed from: b */
        public boolean mo32018b(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            Intrinsics.m3921d(oldItem, "oldItem");
            Intrinsics.m3921d(newItem, "newItem");
            if (!Intrinsics.m3933a(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.f12389F.get(oldItem.getClass())) == null) {
                return Intrinsics.m3933a(oldItem, newItem);
            }
            return itemCallback.mo32018b(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        @Nullable
        /* renamed from: c */
        public Object mo32017c(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.ItemCallback itemCallback;
            Intrinsics.m3921d(oldItem, "oldItem");
            Intrinsics.m3921d(newItem, "newItem");
            if (!Intrinsics.m3933a(oldItem.getClass(), newItem.getClass()) || (itemCallback = (DiffUtil.ItemCallback) BaseBinderAdapter.this.f12389F.get(oldItem.getClass())) == null) {
                return null;
            }
            return itemCallback.mo32017c(oldItem, newItem);
        }
    }

    public BaseBinderAdapter() {
        this(null, 1, null);
    }

    public BaseBinderAdapter(@Nullable List<Object> list) {
        super(0, list);
        this.f12389F = new HashMap<>();
        this.f12390G = new HashMap<>();
        this.f12391H = new SparseArray<>();
        m31998a(new ItemCallback());
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: d */
    public BaseViewHolder mo31967d(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        BaseItemBinder<Object, BaseViewHolder> l = m32021l(i);
        l.m31922a(m31954i());
        return l.mo31906a(parent, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: g */
    public int mo31958g(int i) {
        return m32025b(m31952j().get(i).getClass());
    }

    @NotNull
    /* renamed from: l */
    public BaseItemBinder<Object, BaseViewHolder> m32021l(int i) {
        BaseItemBinder baseItemBinder = this.f12391H.get(i);
        if (baseItemBinder != null) {
            return baseItemBinder;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @Nullable
    /* renamed from: m */
    public BaseItemBinder<Object, BaseViewHolder> m32020m(int i) {
        BaseItemBinder baseItemBinder = this.f12391H.get(i);
        if (!(baseItemBinder instanceof BaseItemBinder)) {
            return null;
        }
        return baseItemBinder;
    }

    /* renamed from: b */
    public final int m32025b(@NotNull Class<?> clazz) {
        Intrinsics.m3921d(clazz, "clazz");
        Integer num = this.f12390G.get(clazz);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + clazz + " Not Find!").toString());
    }

    /* renamed from: c */
    public boolean mo32028a(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        BaseItemBinder<Object, BaseViewHolder> m = m32020m(holder.getItemViewType());
        if (m != null) {
            return m.m31921a((BaseItemBinder<Object, BaseViewHolder>) holder);
        }
        return false;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo9178a(@NotNull BaseViewHolder holder, @NotNull Object item) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(item, "item");
        m32021l(holder.getItemViewType()).m31919a((BaseItemBinder<Object, BaseViewHolder>) holder, (BaseViewHolder) item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31989a(@NotNull BaseViewHolder holder, @NotNull Object item, @NotNull List<? extends Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(item, "item");
        Intrinsics.m3921d(payloads, "payloads");
        m32021l(holder.getItemViewType()).m31918a(holder, item, payloads);
    }

    /* renamed from: d */
    public void mo32007c(@NotNull BaseViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        super.mo32007c((BaseBinderAdapter) holder);
        BaseItemBinder<Object, BaseViewHolder> m = m32020m(holder.getItemViewType());
        if (m != null) {
            m.m31913c(holder);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo31990a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        super.mo31990a((BaseBinderAdapter) viewHolder, i);
        m32026b(viewHolder);
        m32022d(viewHolder, i);
    }

    /* renamed from: b */
    public void m32026b(@NotNull final BaseViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (m31938w() == null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseBinderAdapter$bindClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View it) {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition != -1) {
                        int o = adapterPosition - BaseBinderAdapter.this.m31946o();
                        BaseItemBinder<Object, BaseViewHolder> l = BaseBinderAdapter.this.m32021l(viewHolder.getItemViewType());
                        BaseViewHolder baseViewHolder = viewHolder;
                        Intrinsics.m3932a((Object) it, "it");
                        l.m31912c(baseViewHolder, it, BaseBinderAdapter.this.m31952j().get(o), o);
                    }
                }
            });
        }
        if (m31937x() == null) {
            viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseBinderAdapter$bindClick$2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View it) {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition == -1) {
                        return false;
                    }
                    int o = adapterPosition - BaseBinderAdapter.this.m31946o();
                    BaseItemBinder<Object, BaseViewHolder> l = BaseBinderAdapter.this.m32021l(viewHolder.getItemViewType());
                    BaseViewHolder baseViewHolder = viewHolder;
                    Intrinsics.m3932a((Object) it, "it");
                    return l.m31910d(baseViewHolder, it, BaseBinderAdapter.this.m31952j().get(o), o);
                }
            });
        }
    }

    public /* synthetic */ BaseBinderAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* renamed from: d */
    public void m32022d(@NotNull final BaseViewHolder viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (m31940u() == null) {
            final BaseItemBinder<Object, BaseViewHolder> l = m32021l(i);
            for (Number number : l.m31923a()) {
                View findViewById = viewHolder.itemView.findViewById(number.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseBinderAdapter$bindChildClick$$inlined$forEach$lambda$1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View v) {
                            int adapterPosition = viewHolder.getAdapterPosition();
                            if (adapterPosition != -1) {
                                int o = adapterPosition - BaseBinderAdapter.this.m31946o();
                                BaseItemBinder baseItemBinder = l;
                                BaseViewHolder baseViewHolder = viewHolder;
                                Intrinsics.m3932a((Object) v, "v");
                                baseItemBinder.m31920a(baseViewHolder, v, BaseBinderAdapter.this.m31952j().get(o), o);
                            }
                        }
                    });
                }
            }
        }
        if (m31939v() == null) {
            final BaseItemBinder<Object, BaseViewHolder> l2 = m32021l(i);
            for (Number number2 : l2.m31917b()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseBinderAdapter$bindChildClick$$inlined$forEach$lambda$2
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View v) {
                            int adapterPosition = viewHolder.getAdapterPosition();
                            if (adapterPosition == -1) {
                                return false;
                            }
                            int o = adapterPosition - BaseBinderAdapter.this.m31946o();
                            BaseItemBinder baseItemBinder = l2;
                            BaseViewHolder baseViewHolder = viewHolder;
                            Intrinsics.m3932a((Object) v, "v");
                            return baseItemBinder.m31915b(baseViewHolder, v, BaseBinderAdapter.this.m31952j().get(o), o);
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
        super.mo31991a((BaseBinderAdapter) holder);
        BaseItemBinder<Object, BaseViewHolder> m = m32020m(holder.getItemViewType());
        if (m != null) {
            m.m31916b(holder);
        }
    }
}
