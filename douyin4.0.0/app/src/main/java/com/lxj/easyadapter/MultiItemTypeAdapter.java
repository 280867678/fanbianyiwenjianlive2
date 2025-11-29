package com.lxj.easyadapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.p013b.SparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.ViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MultiItemTypeAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 D*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003DEFB\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0012J\u000e\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0012J\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(J\"\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010)\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(J\u001b\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00028\u0000¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u000bH\u0016J\u0010\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000bH\u0016J\u0010\u00101\u001a\u0002022\u0006\u0010)\u001a\u00020\u000bH\u0004J\u0010\u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u000bH\u0002J\u0010\u00104\u001a\u0002022\u0006\u00100\u001a\u00020\u000bH\u0002J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u000207H\u0016J\u0018\u00108\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u000bH\u0016J\u0018\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;2\u0006\u0010)\u001a\u00020\u000bH\u0016J\u0010\u0010<\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0003H\u0016J\u0016\u0010=\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0012J \u0010?\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000bH\u0004J\u000e\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020\u001bJ\b\u0010C\u001a\u000202H\u0004R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\r¨\u0006G"}, m3940d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter;", ExifInterface.f6164ex, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lxj/easyadapter/ViewHolder;", "data", "", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "footersCount", "", "getFootersCount", "()I", "headersCount", "getHeadersCount", "mFootViews", "Landroidx/collection/SparseArrayCompat;", "Landroid/view/View;", "mHeaderViews", "mItemDelegateManager", "Lcom/lxj/easyadapter/ItemDelegateManager;", "getMItemDelegateManager", "()Lcom/lxj/easyadapter/ItemDelegateManager;", "setMItemDelegateManager", "(Lcom/lxj/easyadapter/ItemDelegateManager;)V", "mOnItemClickListener", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "getMOnItemClickListener", "()Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "setMOnItemClickListener", "(Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;)V", "realItemCount", "getRealItemCount", "addFootView", "", "view", "addHeaderView", "addItemDelegate", "itemViewDelegate", "Lcom/lxj/easyadapter/ItemDelegate;", "viewType", "convert", "holder", "t", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;)V", "getItemCount", "getItemViewType", "position", "isEnabled", "", "isFooterViewPos", "isHeaderViewPos", "onAttachedToRecyclerView", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onBindViewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewHolderCreated", "itemView", "setListener", "viewHolder", "setOnItemClickListener", "onItemClickListener", "useItemDelegateManager", "Companion", "OnItemClickListener", "SimpleOnItemClickListener", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a */
    public static final C4866a f27679a = new C4866a(null);

    /* renamed from: g */
    private static final int f27680g = 100000;

    /* renamed from: h */
    private static final int f27681h = 200000;

    /* renamed from: b */
    private final SparseArrayCompat<View> f27682b = new SparseArrayCompat<>();

    /* renamed from: c */
    private final SparseArrayCompat<View> f27683c = new SparseArrayCompat<>();
    @NotNull

    /* renamed from: d */
    private ItemDelegateManager<T> f27684d = new ItemDelegateManager<>();
    @Nullable

    /* renamed from: e */
    private AbstractC4867b f27685e;
    @NotNull

    /* renamed from: f */
    private List<? extends T> f27686f;

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, m3940d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "", "onItemClick", "", "view", "Landroid/view/View;", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "", "onItemLongClick", "", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4867b {
        /* renamed from: a */
        void mo12967a(@NotNull View view, @NotNull RecyclerView.AbstractC0959t tVar, int i);

        /* renamed from: b */
        boolean mo13260b(@NotNull View view, @NotNull RecyclerView.AbstractC0959t tVar, int i);
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, m3940d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$SimpleOnItemClickListener;", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "()V", "onItemClick", "", "view", "Landroid/view/View;", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "", "onItemLongClick", "", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$c */
    /* loaded from: classes2.dex */
    public static class C4868c implements AbstractC4867b {
        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4867b
        /* renamed from: a */
        public void mo12967a(@NotNull View view, @NotNull RecyclerView.AbstractC0959t holder, int i) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(holder, "holder");
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4867b
        /* renamed from: b */
        public boolean mo13260b(@NotNull View view, @NotNull RecyclerView.AbstractC0959t holder, int i) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            return false;
        }
    }

    /* renamed from: a */
    public final void m13274a(@NotNull ViewHolder holder, @NotNull View itemView) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
    }

    /* renamed from: b */
    protected final boolean m13270b(int i) {
        return true;
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\n¢\u0006\u0002\b\b"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "oldLookup", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "position", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$d */
    /* loaded from: classes2.dex */
    static final class C4869d extends Lambda implements Function3<GridLayoutManager, GridLayoutManager.AbstractC0916b, Integer, Integer> {
        C4869d() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* synthetic */ Integer invoke(GridLayoutManager gridLayoutManager, GridLayoutManager.AbstractC0916b bVar, Integer num) {
            return Integer.valueOf(m13259a(gridLayoutManager, bVar, num.intValue()));
        }

        /* renamed from: a */
        public final int m13259a(@NotNull GridLayoutManager layoutManager, @NotNull GridLayoutManager.AbstractC0916b oldLookup, int i) {
            Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
            Intrinsics.checkParameterIsNotNull(oldLookup, "oldLookup");
            int itemViewType = MultiItemTypeAdapter.this.getItemViewType(i);
            if (MultiItemTypeAdapter.this.f27682b.m42196a(itemViewType) == null && MultiItemTypeAdapter.this.f27683c.m42196a(itemViewType) == null) {
                return oldLookup.mo7704a(i);
            }
            return layoutManager.m36804b();
        }
    }

    public MultiItemTypeAdapter(@NotNull List<? extends T> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f27686f = data;
    }

    /* renamed from: a */
    public final void m13272a(@NotNull List<? extends T> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f27686f = list;
    }

    @NotNull
    /* renamed from: g */
    public final List<T> m13261g() {
        return (List<? extends T>) this.f27686f;
    }

    /* renamed from: a */
    protected final void m13279a(@NotNull ItemDelegateManager<T> dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f27684d = dVar;
    }

    @NotNull
    /* renamed from: b */
    protected final ItemDelegateManager<T> m13271b() {
        return this.f27684d;
    }

    /* renamed from: a */
    protected final void m13278a(@Nullable AbstractC4867b bVar) {
        this.f27685e = bVar;
    }

    @Nullable
    /* renamed from: c */
    protected final AbstractC4867b m13266c() {
        return this.f27685e;
    }

    /* renamed from: a */
    private final int m13286a() {
        return (getItemCount() - m13264d()) - m13263e();
    }

    /* renamed from: d */
    public final int m13264d() {
        return this.f27682b.m42190b();
    }

    /* renamed from: e */
    public final int m13263e() {
        return this.f27683c.m42190b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (m13285a(i)) {
            return this.f27682b.m42179e(i);
        }
        if (m13265c(i)) {
            return this.f27683c.m42179e((i - m13264d()) - m13286a());
        }
        return !m13262f() ? super.getItemViewType(i) : this.f27684d.m13291a((ItemDelegateManager<T>) this.f27686f.get(i - m13264d()), i - m13264d());
    }

    @NotNull
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        if (this.f27682b.m42196a(i) != null) {
            ViewHolder.C4872a aVar = ViewHolder.f27691a;
            View a = this.f27682b.m42196a(i);
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return aVar.m13253a(a);
        } else if (this.f27683c.m42196a(i) != null) {
            ViewHolder.C4872a aVar2 = ViewHolder.f27691a;
            View a2 = this.f27683c.m42196a(i);
            if (a2 == null) {
                Intrinsics.throwNpe();
            }
            return aVar2.m13253a(a2);
        } else {
            int a3 = this.f27684d.m13290b(i).mo13299a();
            ViewHolder.C4872a aVar3 = ViewHolder.f27691a;
            Context context = parent.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
            ViewHolder a4 = aVar3.m13254a(context, parent, a3);
            m13274a(a4, a4.m13258a());
            m13281a(parent, a4, i);
            return a4;
        }
    }

    /* renamed from: a */
    public final void m13273a(@NotNull ViewHolder holder, T t) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        this.f27684d.m13292a(holder, t, holder.getAdapterPosition() - m13264d());
    }

    /* renamed from: a */
    protected final void m13281a(@NotNull ViewGroup parent, @NotNull ViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m13270b(i)) {
            viewHolder.m13258a().setOnClickListener(new View$OnClickListenerC4870e(viewHolder));
            viewHolder.m13258a().setOnLongClickListener(new View$OnLongClickListenerC4871f(viewHolder));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$e */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC4870e implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewHolder f27688b;

        View$OnClickListenerC4870e(ViewHolder fVar) {
            this.f27688b = fVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            if (MultiItemTypeAdapter.this.m13266c() != null) {
                int adapterPosition = this.f27688b.getAdapterPosition() - MultiItemTypeAdapter.this.m13264d();
                AbstractC4867b c = MultiItemTypeAdapter.this.m13266c();
                if (c == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                c.mo12967a(v, this.f27688b, adapterPosition);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", ExifInterface.f6164ex, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$f */
    /* loaded from: classes2.dex */
    public static final class View$OnLongClickListenerC4871f implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewHolder f27690b;

        View$OnLongClickListenerC4871f(ViewHolder fVar) {
            this.f27690b = fVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            if (MultiItemTypeAdapter.this.m13266c() == null) {
                return false;
            }
            int adapterPosition = this.f27690b.getAdapterPosition() - MultiItemTypeAdapter.this.m13264d();
            AbstractC4867b c = MultiItemTypeAdapter.this.m13266c();
            if (c == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return c.mo13260b(v, this.f27690b, adapterPosition);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void onBindViewHolder(@NotNull ViewHolder holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (!m13285a(i) && !m13265c(i)) {
            m13273a(holder, (ViewHolder) this.f27686f.get(i - m13264d()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        WrapperUtils.f27694a.m13251a(recyclerView, new C4869d());
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull ViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        ViewHolder fVar = holder;
        super.onViewAttachedToWindow(fVar);
        int layoutPosition = holder.getLayoutPosition();
        if (m13285a(layoutPosition) || m13265c(layoutPosition)) {
            WrapperUtils.f27694a.m13252a(fVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return m13264d() + m13263e() + this.f27686f.size();
    }

    /* renamed from: a */
    private final boolean m13285a(int i) {
        return i < m13264d();
    }

    /* renamed from: c */
    private final boolean m13265c(int i) {
        return i >= m13264d() + m13286a();
    }

    /* renamed from: a */
    public final void m13283a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        SparseArrayCompat<View> jVar = this.f27682b;
        jVar.m42181d(jVar.m42190b() + 100000, view);
    }

    /* renamed from: b */
    public final void m13269b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        SparseArrayCompat<View> jVar = this.f27683c;
        jVar.m42181d(jVar.m42190b() + f27681h, view);
    }

    @NotNull
    /* renamed from: a */
    public final MultiItemTypeAdapter<T> m13280a(@NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        this.f27684d.m13293a(itemViewDelegate);
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MultiItemTypeAdapter<T> m13284a(int i, @NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        this.f27684d.m13294a(i, itemViewDelegate);
        return this;
    }

    /* renamed from: f */
    protected final boolean m13262f() {
        return this.f27684d.m13296a() > 0;
    }

    /* renamed from: b */
    public final void m13268b(@NotNull AbstractC4867b onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f27685e = onItemClickListener;
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3940d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$Companion;", "", "()V", "BASE_ITEM_TYPE_FOOTER", "", "BASE_ITEM_TYPE_HEADER", "easy-adapter_release"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$a */
    /* loaded from: classes2.dex */
    public static final class C4866a {
        private C4866a() {
        }

        public /* synthetic */ C4866a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
