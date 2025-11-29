package com.chad.library.adapter.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseProviderMultiAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001aJ+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00028\u00002\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0014¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u0014H\u0014J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u001e\u0010\"\u001a\u00020\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010 \u001a\u00020\u0014H$J\u0018\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016R'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006("}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", ExifInterface.f6164ex, "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "", "(Ljava/util/List;)V", "mItemProviders", "Landroid/util/SparseArray;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", "getMItemProviders", "()Landroid/util/SparseArray;", "mItemProviders$delegate", "Lkotlin/Lazy;", "addItemProvider", "", "provider", "bindChildClick", "viewHolder", "viewType", "", "bindClick", "bindViewClickListener", "convert", "holder", "item", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;)V", "payloads", "", "", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Ljava/lang/Object;Ljava/util/List;)V", "getDefItemViewType", "position", "getItemProvider", "getItemType", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewDetachedFromWindow", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.e  reason: from Kotlin metadata */
/* loaded from: classes.dex */
public abstract class BaseProviderMultiAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {

    /* renamed from: g */
    private final Lazy f14489g;

    public BaseProviderMultiAdapter() {
        this(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final SparseArray<BaseItemProvider<T>> m27020a() {
        return (SparseArray) this.f14489g.getValue();
    }

    /* renamed from: a */
    protected abstract int m27012a(@NotNull List<? extends T> list, int i);

    public /* synthetic */ BaseProviderMultiAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    public BaseProviderMultiAdapter(@Nullable List<T> list) {
        super(0, list);
        this.f14489g = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Functions) C2318e.f14500a);
    }

    /* compiled from: BaseProviderMultiAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "Landroid/util/SparseArray;", "Lcom/chad/library/adapter/base/provider/BaseItemProvider;", ExifInterface.f6164ex, "invoke"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.e$e */
    /* loaded from: classes.dex */
    static final class C2318e extends Lambda implements Functions<SparseArray<BaseItemProvider<T>>> {

        /* renamed from: a */
        public static final C2318e f14500a = new C2318e();

        C2318e() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final SparseArray<BaseItemProvider<T>> invoke() {
            return new SparseArray<>();
        }
    }

    /* renamed from: a */
    public void mo27017a(@NotNull BaseItemProvider<T> provider) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        provider.m26875a(this);
        m27020a().put(provider.m26865c(), provider);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: a */
    protected BaseViewHolder mo27019a(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        BaseItemProvider<T> k = m27007k(i);
        if (k != null) {
            Context context = parent.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
            k.m26877a(context);
            BaseViewHolder a = k.m26876a(parent, i);
            k.m26873a(a, i);
            return a;
        }
        throw new IllegalStateException(("ViewType: " + i + " no such provider found，please use addItemProvider() first!").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    protected int mo27009c(int i) {
        return m27012a(m27247b(), i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    protected void mo27014a(@NotNull BaseViewHolder holder, T t) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        BaseItemProvider<T> k = m27007k(holder.getItemViewType());
        if (k == null) {
            Intrinsics.throwNpe();
        }
        k.m26871a(holder, (BaseViewHolder) t);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    protected void mo27013a(@NotNull BaseViewHolder holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        BaseItemProvider<T> k = m27007k(holder.getItemViewType());
        if (k == null) {
            Intrinsics.throwNpe();
        }
        k.m26870a(holder, t, payloads);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27015a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        super.mo27015a((BaseProviderMultiAdapter<T>) viewHolder, i);
        m27008c(viewHolder);
        m27010b(viewHolder, i);
    }

    @Nullable
    /* renamed from: k */
    protected BaseItemProvider<T> m27007k(int i) {
        return m27020a().get(i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.mo27016a((BaseProviderMultiAdapter<T>) holder);
        BaseItemProvider<T> k = m27007k(holder.getItemViewType());
        if (k != null) {
            k.m26874a(holder);
        }
    }

    /* renamed from: b */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        BaseItemProvider<T> k = m27007k(holder.getItemViewType());
        if (k != null) {
            k.m26868b(holder);
        }
    }

    /* renamed from: c */
    protected void m27008c(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m27272L() == null) {
            viewHolder.itemView.setOnClickListener(new View$OnClickListenerC2316c(viewHolder));
        }
        if (m27271M() == null) {
            viewHolder.itemView.setOnLongClickListener(new View$OnLongClickListenerC2317d(viewHolder));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.e$c */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2316c implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14497b;

        View$OnClickListenerC2316c(BaseViewHolder baseViewHolder) {
            this.f14497b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            int adapterPosition = this.f14497b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseProviderMultiAdapter.this.m27175z();
                int itemViewType = this.f14497b.getItemViewType();
                BaseViewHolder baseViewHolder = this.f14497b;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                ((BaseItemProvider) BaseProviderMultiAdapter.this.m27020a().get(itemViewType)).m26872a(baseViewHolder, it, BaseProviderMultiAdapter.this.m27247b().get(z), z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.e$d */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2317d implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14499b;

        View$OnLongClickListenerC2317d(BaseViewHolder baseViewHolder) {
            this.f14499b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View it) {
            int adapterPosition = this.f14499b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseProviderMultiAdapter.this.m27175z();
            int itemViewType = this.f14499b.getItemViewType();
            BaseViewHolder baseViewHolder = this.f14499b;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            return ((BaseItemProvider) BaseProviderMultiAdapter.this.m27020a().get(itemViewType)).m26867b(baseViewHolder, it, BaseProviderMultiAdapter.this.m27247b().get(z), z);
        }
    }

    /* renamed from: b */
    protected void m27010b(@NotNull BaseViewHolder viewHolder, int i) {
        BaseItemProvider<T> k;
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m27270N() == null) {
            BaseItemProvider<T> k2 = m27007k(i);
            if (k2 != null) {
                for (Number number : k2.m26861e()) {
                    View findViewById = viewHolder.itemView.findViewById(number.intValue());
                    if (findViewById != null) {
                        if (!findViewById.isClickable()) {
                            findViewById.setClickable(true);
                        }
                        findViewById.setOnClickListener(new View$OnClickListenerC2314a(viewHolder, k2));
                    }
                }
            } else {
                return;
            }
        }
        if (m27269O() == null && (k = m27007k(i)) != null) {
            for (Number number2 : k.m26860f()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View$OnLongClickListenerC2315b(viewHolder, k));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/chad/library/adapter/base/BaseProviderMultiAdapter$bindChildClick$1$1$1", "com/chad/library/adapter/base/BaseProviderMultiAdapter$$special$$inlined$let$lambda$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.e$a */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2314a implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14491b;

        /* renamed from: c */
        final /* synthetic */ BaseItemProvider f14492c;

        View$OnClickListenerC2314a(BaseViewHolder baseViewHolder, BaseItemProvider aVar) {
            this.f14491b = baseViewHolder;
            this.f14492c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.f14491b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseProviderMultiAdapter.this.m27175z();
                BaseItemProvider aVar = this.f14492c;
                BaseViewHolder baseViewHolder = this.f14491b;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                aVar.m26864c(baseViewHolder, v, BaseProviderMultiAdapter.this.m27247b().get(z), z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseProviderMultiAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006¨\u0006\b"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/chad/library/adapter/base/BaseProviderMultiAdapter$bindChildClick$2$1$1", "com/chad/library/adapter/base/BaseProviderMultiAdapter$$special$$inlined$let$lambda$2"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.e$b */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2315b implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14494b;

        /* renamed from: c */
        final /* synthetic */ BaseItemProvider f14495c;

        View$OnLongClickListenerC2315b(BaseViewHolder baseViewHolder, BaseItemProvider aVar) {
            this.f14494b = baseViewHolder;
            this.f14495c = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.f14494b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseProviderMultiAdapter.this.m27175z();
            BaseItemProvider aVar = this.f14495c;
            BaseViewHolder baseViewHolder = this.f14494b;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return aVar.m26862d(baseViewHolder, v, BaseProviderMultiAdapter.this.m27247b().get(z), z);
        }
    }
}
