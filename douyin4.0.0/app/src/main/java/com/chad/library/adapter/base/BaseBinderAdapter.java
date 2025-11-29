package com.chad.library.adapter.base;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import com.chad.library.adapter.base.binder.BaseItemBinder;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001-B\u0017\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J9\u0010\u0011\u001a\u00020\u0000\"\n\b\u0000\u0010\u0012\u0018\u0001*\u00020\u00022\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0086\bJF\u0010\u0011\u001a\u00020\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00022\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00120\t2\u0010\u0010\u0013\u001a\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0002\b\u00030\u000e2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\nH\u0007J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0003H\u0014J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0018\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0014J&\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0014J\u0014\u0010!\u001a\u00020\u00102\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\tH\u0004J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0010H\u0014J\u001c\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u001e\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J\u0018\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u0010H\u0014J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0003H\u0016RB\u0010\u0007\u001a6\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n0\bj\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u000f\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00100\bj\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0010`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "list", "", "(Ljava/util/List;)V", "classDiffMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lkotlin/collections/HashMap;", "mBinderArray", "Landroid/util/SparseArray;", "Lcom/chad/library/adapter/base/binder/BaseItemBinder;", "mTypeMap", "", "addItemBinder", ExifInterface.f6164ex, "baseItemBinder", "callback", "clazz", "bindChildClick", "", "viewHolder", "viewType", "bindClick", "bindViewClickListener", "convert", "holder", "item", "payloads", "", "findViewType", "getDefItemViewType", "position", "getItemBinder", "getItemBinderOrNull", "onCreateDefViewHolder", "parent", "Landroid/view/ViewGroup;", "onFailedToRecycleView", "", "onViewAttachedToWindow", "onViewDetachedFromWindow", "ItemCallback", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.a  reason: from Kotlin metadata */
/* loaded from: classes.dex */
public class BaseBinderAdapter extends BaseQuickAdapter<Object, BaseViewHolder> {

    /* renamed from: g */
    private final HashMap<Class<?>, DiffUtil.AbstractC1018e<Object>> f14428g;

    /* renamed from: h */
    private final HashMap<Class<?>, Integer> f14429h;

    /* renamed from: i */
    private final SparseArray<BaseItemBinder<Object, ?>> f14430i;

    public BaseBinderAdapter() {
        this(null, 1, null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final <T> BaseBinderAdapter m27168a(@NotNull Class<? extends T> cls, @NotNull BaseItemBinder<T, ?> aVar) {
        return m27171a(this, cls, aVar, (DiffUtil.AbstractC1018e) null, 4, (Object) null);
    }

    public BaseBinderAdapter(@Nullable List<Object> list) {
        super(0, list);
        this.f14428g = new HashMap<>();
        this.f14429h = new HashMap<>();
        this.f14430i = new SparseArray<>();
        m27261a((DiffUtil.AbstractC1018e) new C2296a());
    }

    public /* synthetic */ BaseBinderAdapter(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list);
    }

    /* renamed from: a */
    public static /* synthetic */ BaseBinderAdapter m27171a(BaseBinderAdapter aVar, Class cls, BaseItemBinder aVar2, DiffUtil.AbstractC1018e eVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                eVar = null;
            }
            return aVar.m27167a(cls, aVar2, eVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final <T> BaseBinderAdapter m27167a(@NotNull Class<? extends T> clazz, @NotNull BaseItemBinder<T, ?> baseItemBinder, @Nullable DiffUtil.AbstractC1018e<T> eVar) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
        int size = this.f14429h.size() + 1;
        this.f14429h.put(clazz, Integer.valueOf(size));
        this.f14430i.append(size, baseItemBinder);
        baseItemBinder.m27153a(this);
        if (eVar != null) {
            HashMap<Class<?>, DiffUtil.AbstractC1018e<Object>> hashMap = this.f14428g;
            if (eVar != null) {
                hashMap.put(clazz, eVar);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<kotlin.Any>");
            }
        }
        return this;
    }

    /* renamed from: a */
    public static /* synthetic */ BaseBinderAdapter m27172a(BaseBinderAdapter aVar, BaseItemBinder baseItemBinder, DiffUtil.AbstractC1018e eVar, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                eVar = null;
            }
            Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
            Intrinsics.reifiedOperationMarker(4, ExifInterface.f6164ex);
            aVar.m27167a(Object.class, baseItemBinder, eVar);
            return aVar;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItemBinder");
    }

    @NotNull
    /* renamed from: a */
    public final /* synthetic */ <T> BaseBinderAdapter m27170a(@NotNull BaseItemBinder<T, ?> baseItemBinder, @Nullable DiffUtil.AbstractC1018e<T> eVar) {
        Intrinsics.checkParameterIsNotNull(baseItemBinder, "baseItemBinder");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.f6164ex);
        m27167a(Object.class, baseItemBinder, eVar);
        return this;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    @NotNull
    /* renamed from: a */
    protected BaseViewHolder mo27019a(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        BaseItemBinder<Object, BaseViewHolder> a = m27174a(i);
        a.m27154a(m27188o());
        return a.mo27130a(parent, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    protected void mo27014a(@NotNull BaseViewHolder holder, @NotNull Object item) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        m27174a(holder.getItemViewType()).mo6125a((BaseItemBinder<Object, BaseViewHolder>) holder, (BaseViewHolder) item);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    protected void mo27013a(@NotNull BaseViewHolder holder, @NotNull Object item, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(item, "item");
        Intrinsics.checkParameterIsNotNull(payloads, "payloads");
        m27174a(holder.getItemViewType()).m27151a(holder, item, payloads);
    }

    @NotNull
    /* renamed from: a */
    public BaseItemBinder<Object, BaseViewHolder> m27174a(int i) {
        BaseItemBinder aVar = this.f14430i.get(i);
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("getItemBinder: viewType '" + i + "' no such Binder found，please use addItemBinder() first!").toString());
    }

    @Nullable
    /* renamed from: b */
    public BaseItemBinder<Object, BaseViewHolder> m27166b(int i) {
        BaseItemBinder aVar = this.f14430i.get(i);
        if (!(aVar instanceof BaseItemBinder)) {
            return null;
        }
        return aVar;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: c */
    protected int mo27009c(int i) {
        return m27169a(m27247b().get(i).getClass());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void mo27015a(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        super.mo27015a((BaseBinderAdapter) viewHolder, i);
        m27162d(viewHolder);
        m27164b(viewHolder, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.mo27016a((BaseBinderAdapter) holder);
        BaseItemBinder<Object, BaseViewHolder> b = m27166b(holder.getItemViewType());
        if (b != null) {
            b.m27148b((BaseItemBinder<Object, BaseViewHolder>) holder);
        }
    }

    /* renamed from: b */
    public void onViewDetachedFromWindow(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        BaseItemBinder<Object, BaseViewHolder> b = m27166b(holder.getItemViewType());
        if (b != null) {
            b.m27144c(holder);
        }
    }

    /* renamed from: c */
    public boolean onFailedToRecycleView(@NotNull BaseViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        BaseItemBinder<Object, BaseViewHolder> b = m27166b(holder.getItemViewType());
        if (b != null) {
            return b.m27152a((BaseItemBinder<Object, BaseViewHolder>) holder);
        }
        return false;
    }

    /* renamed from: a */
    protected final int m27169a(@NotNull Class<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        Integer num = this.f14429h.get(clazz);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException(("findViewType: ViewType: " + clazz + " Not Find!").toString());
    }

    /* renamed from: d */
    protected void m27162d(@NotNull BaseViewHolder viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m27272L() == null) {
            viewHolder.itemView.setOnClickListener(new View$OnClickListenerC2299d(viewHolder));
        }
        if (m27271M() == null) {
            viewHolder.itemView.setOnLongClickListener(new View$OnLongClickListenerC2300e(viewHolder));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.a$d */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2299d implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14439b;

        View$OnClickListenerC2299d(BaseViewHolder baseViewHolder) {
            this.f14439b = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            int adapterPosition = this.f14439b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseBinderAdapter.this.m27175z();
                BaseItemBinder<Object, BaseViewHolder> a = BaseBinderAdapter.this.m27174a(this.f14439b.getItemViewType());
                BaseViewHolder baseViewHolder = this.f14439b;
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                a.mo7866a(baseViewHolder, it, BaseBinderAdapter.this.m27247b().get(z), z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.a$e */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2300e implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14441b;

        View$OnLongClickListenerC2300e(BaseViewHolder baseViewHolder) {
            this.f14441b = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View it) {
            int adapterPosition = this.f14441b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseBinderAdapter.this.m27175z();
            BaseItemBinder<Object, BaseViewHolder> a = BaseBinderAdapter.this.m27174a(this.f14441b.getItemViewType());
            BaseViewHolder baseViewHolder = this.f14441b;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            return a.m27147b(baseViewHolder, it, BaseBinderAdapter.this.m27247b().get(z), z);
        }
    }

    /* renamed from: b */
    protected void m27164b(@NotNull BaseViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m27270N() == null) {
            BaseItemBinder<Object, BaseViewHolder> a = m27174a(i);
            for (Number number : a.m27140f()) {
                View findViewById = viewHolder.itemView.findViewById(number.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new View$OnClickListenerC2297b(viewHolder, a));
                }
            }
        }
        if (m27269O() == null) {
            BaseItemBinder<Object, BaseViewHolder> a2 = m27174a(i);
            for (Number number2 : a2.m27139g()) {
                View findViewById2 = viewHolder.itemView.findViewById(number2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View$OnLongClickListenerC2298c(viewHolder, a2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/chad/library/adapter/base/BaseBinderAdapter$bindChildClick$1$1$1", "com/chad/library/adapter/base/BaseBinderAdapter$$special$$inlined$let$lambda$1"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.a$b */
    /* loaded from: classes.dex */
    public static final class View$OnClickListenerC2297b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14433b;

        /* renamed from: c */
        final /* synthetic */ BaseItemBinder f14434c;

        View$OnClickListenerC2297b(BaseViewHolder baseViewHolder, BaseItemBinder aVar) {
            this.f14433b = baseViewHolder;
            this.f14434c = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            int adapterPosition = this.f14433b.getAdapterPosition();
            if (adapterPosition != -1) {
                int z = adapterPosition - BaseBinderAdapter.this.m27175z();
                BaseItemBinder aVar = this.f14434c;
                BaseViewHolder baseViewHolder = this.f14433b;
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                aVar.mo6121c(baseViewHolder, v, BaseBinderAdapter.this.m27247b().get(z), z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseBinderAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick", "com/chad/library/adapter/base/BaseBinderAdapter$bindChildClick$2$1$1", "com/chad/library/adapter/base/BaseBinderAdapter$$special$$inlined$let$lambda$2"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.a$c */
    /* loaded from: classes.dex */
    public static final class View$OnLongClickListenerC2298c implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ BaseViewHolder f14436b;

        /* renamed from: c */
        final /* synthetic */ BaseItemBinder f14437c;

        View$OnLongClickListenerC2298c(BaseViewHolder baseViewHolder, BaseItemBinder aVar) {
            this.f14436b = baseViewHolder;
            this.f14437c = aVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            int adapterPosition = this.f14436b.getAdapterPosition();
            if (adapterPosition == -1) {
                return false;
            }
            int z = adapterPosition - BaseBinderAdapter.this.m27175z();
            BaseItemBinder aVar = this.f14437c;
            BaseViewHolder baseViewHolder = this.f14436b;
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return aVar.m27142d(baseViewHolder, v, BaseBinderAdapter.this.m27247b().get(z), z);
        }
    }

    /* compiled from: BaseBinderAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0017J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\n"}, m3940d2 = {"Lcom/chad/library/adapter/base/BaseBinderAdapter$ItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "getChangePayload", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.a$a */
    /* loaded from: classes.dex */
    private final class C2296a extends DiffUtil.AbstractC1018e<Object> {
        public C2296a() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1018e
        /* renamed from: a */
        public boolean mo27161a(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.AbstractC1018e eVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (eVar = (DiffUtil.AbstractC1018e) BaseBinderAdapter.this.f14428g.get(oldItem.getClass())) == null) {
                return Intrinsics.areEqual(oldItem, newItem);
            }
            return eVar.mo27161a(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1018e
        @SuppressLint({"DiffUtilEquals"})
        /* renamed from: b */
        public boolean mo27160b(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.AbstractC1018e eVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (eVar = (DiffUtil.AbstractC1018e) BaseBinderAdapter.this.f14428g.get(oldItem.getClass())) == null) {
                return true;
            }
            return eVar.mo27160b(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.AbstractC1018e
        @Nullable
        /* renamed from: c */
        public Object mo27159c(@NotNull Object oldItem, @NotNull Object newItem) {
            DiffUtil.AbstractC1018e eVar;
            Intrinsics.checkParameterIsNotNull(oldItem, "oldItem");
            Intrinsics.checkParameterIsNotNull(newItem, "newItem");
            if (!Intrinsics.areEqual(oldItem.getClass(), newItem.getClass()) || (eVar = (DiffUtil.AbstractC1018e) BaseBinderAdapter.this.f14428g.get(oldItem.getClass())) == null) {
                return null;
            }
            return eVar.mo27159c(oldItem, newItem);
        }
    }
}
