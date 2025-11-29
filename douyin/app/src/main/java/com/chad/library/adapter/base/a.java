package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.i;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseBinderAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0011\u001a\u00020\u0000\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020\u00022\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0086\bJF\u0010\u0011\u001a\u00020\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00120\t2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003H\u0014J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0014J&\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0014J\u0014\u0010!\u001a\u00020\u00102\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\tH\u0004J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0010H\u0014J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016RB\u0010\u0007\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n0\bj\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u000f\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00100\bj\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0010`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "", "(Ljava/util/List;)V", "classDiffMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lkotlin/collections/HashMap;", "mBinderArray", "Landroid/util/SparseArray;", "Lcom/chad/library/adapter/base/binder/BaseItemBinder;", "mTypeMap", "", "addItemBinder", ExifInterface.d5, "baseItemBinder", "callback", "clazz", "bindChildClick", "", "viewHolder", "viewType", "bindClick", "bindViewClickListener", "convert", "holder", "item", "payloads", "", "findViewType", "getDefItemViewType", "position", "getItemBinder", "getItemBinderOrNull", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onFailedToRecycleView", "", "onViewAttachedToWindow", "onViewDetachedFromWindow", "ItemCallback", "com.github.CymChad.brvah"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public class a extends BaseQuickAdapter<Object, BaseViewHolder> {
    private final HashMap<Class<?>, i.f<Object>> V0;
    private final HashMap<Class<?>, Integer> W0;
    private final SparseArray<com.chad.library.adapter.base.v.a<Object, ?>> X0;

    /* compiled from: BaseBinderAdapter.kt */
    /* renamed from: com.chad.library.adapter.base.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private final class C0162a extends i.f<Object> {
        public C0162a() {
        }

        @Override // androidx.recyclerview.widget.i.f
        @SuppressLint({"DiffUtilEquals"})
        public boolean a(@NotNull Object oldItem, @NotNull Object newItem) {
            i.f fVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (fVar = (i.f) a.this.V0.get(oldItem.getClass())) == null) {
                return true;
            }
            return fVar.a(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.i.f
        public boolean b(@NotNull Object oldItem, @NotNull Object newItem) {
            i.f fVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (fVar = (i.f) a.this.V0.get(oldItem.getClass())) == null) {
                return Intrinsics.areEqual(oldItem, newItem);
            }
            return fVar.b(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.i.f
        @Nullable
        public Object c(@NotNull Object oldItem, @NotNull Object newItem) {
            i.f fVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (fVar = (i.f) a.this.V0.get(oldItem.getClass())) == null) {
                return null;
            }
            return fVar.c(oldItem, newItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    /* loaded from: classes.dex */
    public static final class b implements View.OnClickListener {
        final /* synthetic */ BaseViewHolder p0;
        final /* synthetic */ com.chad.library.adapter.base.v.a q0;

        b(BaseViewHolder baseViewHolder, com.chad.library.adapter.base.v.a aVar) {
            this.p0 = baseViewHolder;
            this.q0 = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition != -1) {
                int s = adapterPosition - a.this.s();
                com.chad.library.adapter.base.v.a aVar = this.q0;
                BaseViewHolder baseViewHolder = this.p0;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                aVar.a(baseViewHolder, v, a.this.getData().get(s), s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    /* loaded from: classes.dex */
    public static final class c implements View.OnLongClickListener {
        final /* synthetic */ BaseViewHolder p0;
        final /* synthetic */ com.chad.library.adapter.base.v.a q0;

        c(BaseViewHolder baseViewHolder, com.chad.library.adapter.base.v.a aVar) {
            this.p0 = baseViewHolder;
            this.q0 = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int s = adapterPosition - a.this.s();
            com.chad.library.adapter.base.v.a aVar = this.q0;
            BaseViewHolder baseViewHolder = this.p0;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return aVar.b(baseViewHolder, v, a.this.getData().get(s), s);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    /* loaded from: classes.dex */
    public static final class d implements View.OnClickListener {
        final /* synthetic */ BaseViewHolder p0;

        d(BaseViewHolder baseViewHolder) {
            this.p0 = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition != -1) {
                int s = adapterPosition - a.this.s();
                com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g = a.this.g(this.p0.getItemViewType());
                BaseViewHolder baseViewHolder = this.p0;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                g.c(baseViewHolder, it, a.this.getData().get(s), s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    /* loaded from: classes.dex */
    public static final class e implements View.OnLongClickListener {
        final /* synthetic */ BaseViewHolder p0;

        e(BaseViewHolder baseViewHolder) {
            this.p0 = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View it) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int s = adapterPosition - a.this.s();
            com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g = a.this.g(this.p0.getItemViewType());
            BaseViewHolder baseViewHolder = this.p0;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            return g.d(baseViewHolder, it, a.this.getData().get(s), s);
        }
    }

    public a() {
        this(null, 1, null);
    }

    public a(@Nullable List<Object> list) {
        super(0, list);
        this.V0 = new HashMap<>();
        this.W0 = new HashMap<>();
        this.X0 = new SparseArray<>();
        a((i.f) new C0162a());
    }

    @JvmOverloads
    @NotNull
    public final <T> a a(@NotNull Class<? extends T> cls, @NotNull com.chad.library.adapter.base.v.a<T, ?> aVar) {
        return a(this, cls, aVar, (i.f) null, 4, (Object) null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    protected BaseViewHolder b(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g = g(i);
        g.a(getContext());
        return g.a(parent, i);
    }

    /* renamed from: c */
    public boolean onFailedToRecycleView(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        com.chad.library.adapter.base.v.a<Object, BaseViewHolder> h = h(holder.getItemViewType());
        if (h != null) {
            return h.a((com.chad.library.adapter.base.v.a<Object, BaseViewHolder>) holder);
        }
        return false;
    }

    /* renamed from: d */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        com.chad.library.adapter.base.v.a<Object, BaseViewHolder> h = h(holder.getItemViewType());
        if (h != null) {
            h.c(holder);
        }
    }

    @NotNull
    public com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g(int i) {
        com.chad.library.adapter.base.v.a aVar = this.X0.get(i);
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @Nullable
    public com.chad.library.adapter.base.v.a<Object, BaseViewHolder> h(int i) {
        com.chad.library.adapter.base.v.a aVar = this.X0.get(i);
        if (!(aVar instanceof com.chad.library.adapter.base.v.a)) {
            return null;
        }
        return aVar;
    }

    public static /* synthetic */ a a(a aVar, Class cls, com.chad.library.adapter.base.v.a aVar2, i.f fVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                fVar = null;
            }
            return aVar.a(cls, aVar2, fVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    protected void d(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (z() == null) {
            com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g = g(i);
            for (Number number : g.b()) {
                View findViewById = viewHolder.itemView.findViewById(number.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new b(viewHolder, g));
                }
            }
        }
        if (A() == null) {
            com.chad.library.adapter.base.v.a<Object, BaseViewHolder> g2 = g(i);
            for (Number number2 : g2.c()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new c(viewHolder, g2));
                }
            }
        }
    }

    @JvmOverloads
    @NotNull
    public final <T> a a(@NotNull Class<? extends T> clazz, @NotNull com.chad.library.adapter.base.v.a<T, ?> baseItemBinder, @Nullable i.f<T> fVar) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
        int size = this.W0.size() + 1;
        this.W0.put(clazz, Integer.valueOf(size));
        this.X0.append(size, baseItemBinder);
        baseItemBinder.a(this);
        if (fVar != null) {
            HashMap<Class<?>, i.f<Object>> hashMap = this.V0;
            if (fVar != null) {
                hashMap.put(clazz, fVar);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<kotlin.Any>");
            }
        }
        return this;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int b(int i) {
        return a(getData().get(i).getClass());
    }

    protected void b(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (B() == null) {
            viewHolder.itemView.setOnClickListener(new d(viewHolder));
        }
        if (C() == null) {
            viewHolder.itemView.setOnLongClickListener(new e(viewHolder));
        }
    }

    public /* synthetic */ a(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public static /* synthetic */ a a(a aVar, com.chad.library.adapter.base.v.a baseItemBinder, i.f fVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                fVar = null;
            }
            Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.d5);
            aVar.a(Object.class, baseItemBinder, fVar);
            return aVar;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    @NotNull
    public final /* synthetic */ <T> a a(@NotNull com.chad.library.adapter.base.v.a<T, ?> baseItemBinder, @Nullable i.f<T> fVar) {
        Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.d5);
        a(Object.class, baseItemBinder, fVar);
        return this;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void a(@NotNull BaseViewHolder holder, @NotNull Object item) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        g(holder.getItemViewType()).a((com.chad.library.adapter.base.v.a<Object, BaseViewHolder>) holder, (BaseViewHolder) item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void a(@NotNull BaseViewHolder holder, @NotNull Object item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        g(holder.getItemViewType()).a(holder, item, payloads);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        super.a((a) viewHolder, i);
        b(viewHolder);
        d(viewHolder, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.a((a) holder);
        com.chad.library.adapter.base.v.a<Object, BaseViewHolder> h = h(holder.getItemViewType());
        if (h != null) {
            h.b((com.chad.library.adapter.base.v.a<Object, BaseViewHolder>) holder);
        }
    }

    protected final int a(@NotNull Class<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Integer num = this.W0.get(clazz);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + clazz + " Not Find!").toString());
    }
}
