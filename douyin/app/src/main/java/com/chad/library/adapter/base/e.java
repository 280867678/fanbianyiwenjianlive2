package com.chad.library.adapter.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseProviderMultiAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001aJ+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0014¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0014J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001e\u0010\"\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010 \u001a\u00020\u0014H$J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006("}, d2 = {"Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", ExifInterface.d5, "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "mItemProviders", "Landroid/util/SparseArray;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "getMItemProviders", "()Landroid/util/SparseArray;", "mItemProviders$delegate", "Lkotlin/Lazy;", "addItemProvider", "", "provider", "bindChildClick", "viewHolder", "viewType", "", "bindClick", "bindViewClickListener", "convert", "holder", "item", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "payloads", "", "", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getDefItemViewType", "position", "getItemProvider", "getItemType", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "com.github.CymChad.brvah"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public abstract class e<T> extends BaseQuickAdapter<T, BaseViewHolder> {
    private final Lazy V0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a implements View.OnClickListener {
        final /* synthetic */ BaseViewHolder p0;
        final /* synthetic */ com.chad.library.adapter.base.c0.a q0;

        a(BaseViewHolder baseViewHolder, com.chad.library.adapter.base.c0.a aVar) {
            this.p0 = baseViewHolder;
            this.q0 = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition != -1) {
                int s = adapterPosition - e.this.s();
                com.chad.library.adapter.base.c0.a aVar = this.q0;
                BaseViewHolder baseViewHolder = this.p0;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                aVar.a(baseViewHolder, v, e.this.getData().get(s), s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    /* loaded from: classes.dex */
    public static final class b implements View.OnLongClickListener {
        final /* synthetic */ BaseViewHolder p0;
        final /* synthetic */ com.chad.library.adapter.base.c0.a q0;

        b(BaseViewHolder baseViewHolder, com.chad.library.adapter.base.c0.a aVar) {
            this.p0 = baseViewHolder;
            this.q0 = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int s = adapterPosition - e.this.s();
            com.chad.library.adapter.base.c0.a aVar = this.q0;
            BaseViewHolder baseViewHolder = this.p0;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return aVar.b(baseViewHolder, v, e.this.getData().get(s), s);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    /* loaded from: classes.dex */
    public static final class c implements View.OnClickListener {
        final /* synthetic */ BaseViewHolder p0;

        c(BaseViewHolder baseViewHolder) {
            this.p0 = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition != -1) {
                int s = adapterPosition - e.this.s();
                int itemViewType = this.p0.getItemViewType();
                BaseViewHolder baseViewHolder = this.p0;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                ((com.chad.library.adapter.base.c0.a) e.this.O().get(itemViewType)).c(baseViewHolder, it, e.this.getData().get(s), s);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    /* loaded from: classes.dex */
    public static final class d implements View.OnLongClickListener {
        final /* synthetic */ BaseViewHolder p0;

        d(BaseViewHolder baseViewHolder) {
            this.p0 = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View it) {
            int adapterPosition = this.p0.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int s = adapterPosition - e.this.s();
            int itemViewType = this.p0.getItemViewType();
            BaseViewHolder baseViewHolder = this.p0;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            return ((com.chad.library.adapter.base.c0.a) e.this.O().get(itemViewType)).d(baseViewHolder, it, e.this.getData().get(s), s);
        }
    }

    /* compiled from: BaseProviderMultiAdapter.kt */
    /* renamed from: com.chad.library.adapter.base.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0166e extends Lambda implements Function0<SparseArray<com.chad.library.adapter.base.c0.a<T>>> {
        public static final C0166e o0 = new C0166e();

        C0166e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SparseArray<com.chad.library.adapter.base.c0.a<T>> invoke() {
            return new SparseArray<>();
        }
    }

    public e() {
        this(null, 1, null);
    }

    public /* synthetic */ e(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SparseArray<com.chad.library.adapter.base.c0.a<T>> O() {
        return (SparseArray) this.V0.getValue();
    }

    protected abstract int a(@NotNull List<? extends T> list, int i);

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    protected BaseViewHolder b(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        com.chad.library.adapter.base.c0.a<T> g = g(i);
        if (g != null) {
            Context context = parent.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
            g.a(context);
            BaseViewHolder a2 = g.a(parent, i);
            g.a(a2, i);
            return a2;
        }
        throw new IllegalStateException(("ViewType: " + i + " no such provider found，please use addItemProvider() first!").toString());
    }

    /* renamed from: c */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        com.chad.library.adapter.base.c0.a<T> g = g(holder.getItemViewType());
        if (g != null) {
            g.b(holder);
        }
    }

    protected void d(@NotNull BaseViewHolder viewHolder, int i) {
        com.chad.library.adapter.base.c0.a<T> g;
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (z() == null) {
            com.chad.library.adapter.base.c0.a<T> g2 = g(i);
            if (g2 != null) {
                for (Number number : g2.b()) {
                    View findViewById = viewHolder.itemView.findViewById(number.intValue());
                    if (findViewById != null) {
                        if (!findViewById.isClickable()) {
                            findViewById.setClickable(true);
                        }
                        findViewById.setOnClickListener(new a(viewHolder, g2));
                    }
                }
            } else {
                return;
            }
        }
        if (A() == null && (g = g(i)) != null) {
            for (Number number2 : g.c()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new b(viewHolder, g));
                }
            }
        }
    }

    @Nullable
    protected com.chad.library.adapter.base.c0.a<T> g(int i) {
        return O().get(i);
    }

    public e(@Nullable List<T> list) {
        super(0, list);
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) C0166e.o0);
        this.V0 = lazy;
    }

    public void a(@NotNull com.chad.library.adapter.base.c0.a<T> provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        provider.a(this);
        O().put(provider.e(), provider);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void a(@NotNull BaseViewHolder holder, T t) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        com.chad.library.adapter.base.c0.a<T> g = g(holder.getItemViewType());
        if (g == null) {
            Intrinsics.throwNpe();
        }
        g.a(holder, (BaseViewHolder) t);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected void a(@NotNull BaseViewHolder holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        com.chad.library.adapter.base.c0.a<T> g = g(holder.getItemViewType());
        if (g == null) {
            Intrinsics.throwNpe();
        }
        g.a(holder, t, payloads);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        super.a((e<T>) viewHolder, i);
        b(viewHolder);
        d(viewHolder, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    protected int b(int i) {
        return a(getData(), i);
    }

    protected void b(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (B() == null) {
            viewHolder.itemView.setOnClickListener(new c(viewHolder));
        }
        if (C() == null) {
            viewHolder.itemView.setOnLongClickListener(new d(viewHolder));
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.a((e<T>) holder);
        com.chad.library.adapter.base.c0.a<T> g = g(holder.getItemViewType());
        if (g != null) {
            g.a(holder);
        }
    }
}
