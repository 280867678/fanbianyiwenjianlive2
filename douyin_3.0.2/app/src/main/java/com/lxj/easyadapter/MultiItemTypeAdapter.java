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
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 D*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003DEFB\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0012J\u000e\u0010%\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0012J\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(J\"\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010)\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(J\u001b\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010,\u001a\u00028\u0000¢\u0006\u0002\u0010-J\b\u0010.\u001a\u00020\u000bH\u0016J\u0010\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000bH\u0016J\u0010\u00101\u001a\u0002022\u0006\u0010)\u001a\u00020\u000bH\u0004J\u0010\u00103\u001a\u0002022\u0006\u00100\u001a\u00020\u000bH\u0002J\u0010\u00104\u001a\u0002022\u0006\u00100\u001a\u00020\u000bH\u0002J\u0010\u00105\u001a\u00020#2\u0006\u00106\u001a\u000207H\u0016J\u0018\u00108\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u000bH\u0016J\u0018\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;2\u0006\u0010)\u001a\u00020\u000bH\u0016J\u0010\u0010<\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0003H\u0016J\u0016\u0010=\u001a\u00020#2\u0006\u0010+\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\u0012J \u0010?\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u000bH\u0004J\u000e\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020\u001bJ\b\u0010C\u001a\u000202H\u0004R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\r¨\u0006G"}, m3936d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter;", ExifInterface.f4753er, "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lxj/easyadapter/ViewHolder;", "data", "", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "setData", "footersCount", "", "getFootersCount", "()I", "headersCount", "getHeadersCount", "mFootViews", "Landroidx/collection/SparseArrayCompat;", "Landroid/view/View;", "mHeaderViews", "mItemDelegateManager", "Lcom/lxj/easyadapter/ItemDelegateManager;", "getMItemDelegateManager", "()Lcom/lxj/easyadapter/ItemDelegateManager;", "setMItemDelegateManager", "(Lcom/lxj/easyadapter/ItemDelegateManager;)V", "mOnItemClickListener", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "getMOnItemClickListener", "()Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "setMOnItemClickListener", "(Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;)V", "realItemCount", "getRealItemCount", "addFootView", "", "view", "addHeaderView", "addItemDelegate", "itemViewDelegate", "Lcom/lxj/easyadapter/ItemDelegate;", "viewType", "convert", "holder", "t", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;)V", "getItemCount", "getItemViewType", "position", "isEnabled", "", "isFooterViewPos", "isHeaderViewPos", "onAttachedToRecyclerView", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onBindViewHolder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onViewAttachedToWindow", "onViewHolderCreated", "itemView", "setListener", "viewHolder", "setOnItemClickListener", "onItemClickListener", "useItemDelegateManager", "Companion", "OnItemClickListener", "SimpleOnItemClickListener", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.lxj.easyadapter.e  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class MultiItemTypeAdapter<T> extends RecyclerView.AbstractC0805a<ViewHolder> {

    /* renamed from: a */
    public static final C4477a f25495a = new C4477a(null);

    /* renamed from: g */
    private static final int f25496g = 100000;

    /* renamed from: h */
    private static final int f25497h = 200000;

    /* renamed from: b */
    private final SparseArrayCompat<View> f25498b = new SparseArrayCompat<>();

    /* renamed from: c */
    private final SparseArrayCompat<View> f25499c = new SparseArrayCompat<>();
    @NotNull

    /* renamed from: d */
    private ItemDelegateManager<T> f25500d = new ItemDelegateManager<>();
    @Nullable

    /* renamed from: e */
    private AbstractC4478b f25501e;
    @NotNull

    /* renamed from: f */
    private List<? extends T> f25502f;

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J \u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\f"}, m3936d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "", "onItemClick", "", "view", "Landroid/view/View;", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "", "onItemLongClick", "", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4478b {
        /* renamed from: a */
        void mo10555a(@NotNull View view, @NotNull RecyclerView.AbstractC0832u uVar, int i);

        /* renamed from: b */
        boolean mo10858b(@NotNull View view, @NotNull RecyclerView.AbstractC0832u uVar, int i);
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, m3936d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$SimpleOnItemClickListener;", "Lcom/lxj/easyadapter/MultiItemTypeAdapter$OnItemClickListener;", "()V", "onItemClick", "", "view", "Landroid/view/View;", "holder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "position", "", "onItemLongClick", "", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$c */
    /* loaded from: classes2.dex */
    public static class C4479c implements AbstractC4478b {
        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4478b
        /* renamed from: a */
        public void mo10555a(@NotNull View view, @NotNull RecyclerView.AbstractC0832u holder, int i) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(holder, "holder");
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4478b
        /* renamed from: b */
        public boolean mo10858b(@NotNull View view, @NotNull RecyclerView.AbstractC0832u holder, int i) {
            Intrinsics.checkParameterIsNotNull(view, "view");
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            return false;
        }
    }

    /* renamed from: a */
    public final void m10872a(@NotNull ViewHolder holder, @NotNull View itemView) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(itemView, "itemView");
    }

    /* renamed from: b */
    protected final boolean m10868b(int i) {
        return true;
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\n¢\u0006\u0002\b\b"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "oldLookup", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "position", "invoke"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$d */
    /* loaded from: classes2.dex */
    static final class C4480d extends Lambda implements Function3<GridLayoutManager, GridLayoutManager.AbstractC0790b, Integer, Integer> {
        C4480d() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* synthetic */ Integer invoke(GridLayoutManager gridLayoutManager, GridLayoutManager.AbstractC0790b bVar, Integer num) {
            return Integer.valueOf(m10857a(gridLayoutManager, bVar, num.intValue()));
        }

        /* renamed from: a */
        public final int m10857a(@NotNull GridLayoutManager layoutManager, @NotNull GridLayoutManager.AbstractC0790b oldLookup, int i) {
            Intrinsics.checkParameterIsNotNull(layoutManager, "layoutManager");
            Intrinsics.checkParameterIsNotNull(oldLookup, "oldLookup");
            int itemViewType = MultiItemTypeAdapter.this.getItemViewType(i);
            if (MultiItemTypeAdapter.this.f25498b.m37274a(itemViewType) == null && MultiItemTypeAdapter.this.f25499c.m37274a(itemViewType) == null) {
                return oldLookup.mo9814a(i);
            }
            return layoutManager.m33103c();
        }
    }

    public MultiItemTypeAdapter(@NotNull List<? extends T> data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f25502f = data;
    }

    /* renamed from: a */
    public final void m10870a(@NotNull List<? extends T> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f25502f = list;
    }

    @NotNull
    /* renamed from: g */
    public final List<T> m10859g() {
        return (List<? extends T>) this.f25502f;
    }

    /* renamed from: a */
    protected final void m10877a(@NotNull ItemDelegateManager<T> dVar) {
        Intrinsics.checkParameterIsNotNull(dVar, "<set-?>");
        this.f25500d = dVar;
    }

    @NotNull
    /* renamed from: b */
    protected final ItemDelegateManager<T> m10869b() {
        return this.f25500d;
    }

    /* renamed from: a */
    protected final void m10876a(@Nullable AbstractC4478b bVar) {
        this.f25501e = bVar;
    }

    @Nullable
    /* renamed from: c */
    protected final AbstractC4478b m10864c() {
        return this.f25501e;
    }

    /* renamed from: a */
    private final int m10884a() {
        return (getItemCount() - m10862d()) - m10861e();
    }

    /* renamed from: d */
    public final int m10862d() {
        return this.f25498b.m37268b();
    }

    /* renamed from: e */
    public final int m10861e() {
        return this.f25499c.m37268b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        if (m10883a(i)) {
            return this.f25498b.m37257e(i);
        }
        if (m10863c(i)) {
            return this.f25499c.m37257e((i - m10862d()) - m10884a());
        }
        return !m10860f() ? super.getItemViewType(i) : this.f25500d.m10889a((ItemDelegateManager<T>) this.f25502f.get(i - m10862d()), i - m10862d());
    }

    @NotNull
    /* renamed from: a */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        if (this.f25498b.m37274a(i) != null) {
            ViewHolder.C4483a aVar = ViewHolder.f25507F;
            View a = this.f25498b.m37274a(i);
            if (a == null) {
                Intrinsics.throwNpe();
            }
            return aVar.m10851a(a);
        } else if (this.f25499c.m37274a(i) != null) {
            ViewHolder.C4483a aVar2 = ViewHolder.f25507F;
            View a2 = this.f25499c.m37274a(i);
            if (a2 == null) {
                Intrinsics.throwNpe();
            }
            return aVar2.m10851a(a2);
        } else {
            int a3 = this.f25500d.m10888b(i).mo10897a();
            ViewHolder.C4483a aVar3 = ViewHolder.f25507F;
            Context context = parent.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "parent.context");
            ViewHolder a4 = aVar3.m10852a(context, parent, a3);
            m10872a(a4, a4.m10856C());
            m10879a(parent, a4, i);
            return a4;
        }
    }

    /* renamed from: a */
    public final void m10871a(@NotNull ViewHolder holder, T t) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        this.f25500d.m10890a(holder, t, holder.m32579f() - m10862d());
    }

    /* renamed from: a */
    protected final void m10879a(@NotNull ViewGroup parent, @NotNull ViewHolder viewHolder, int i) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (m10868b(i)) {
            viewHolder.m10856C().setOnClickListener(new View$OnClickListenerC4481e(viewHolder));
            viewHolder.m10856C().setOnLongClickListener(new View$OnLongClickListenerC4482f(viewHolder));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$e */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC4481e implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewHolder f25504b;

        View$OnClickListenerC4481e(ViewHolder fVar) {
            this.f25504b = fVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            if (MultiItemTypeAdapter.this.m10864c() != null) {
                int f = this.f25504b.m32579f() - MultiItemTypeAdapter.this.m10862d();
                AbstractC4478b c = MultiItemTypeAdapter.this.m10864c();
                if (c == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(v, "v");
                c.mo10555a(v, this.f25504b, f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$f */
    /* loaded from: classes2.dex */
    public static final class View$OnLongClickListenerC4482f implements View.OnLongClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewHolder f25506b;

        View$OnLongClickListenerC4482f(ViewHolder fVar) {
            this.f25506b = fVar;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v) {
            if (MultiItemTypeAdapter.this.m10864c() == null) {
                return false;
            }
            int f = this.f25506b.m32579f() - MultiItemTypeAdapter.this.m10862d();
            AbstractC4478b c = MultiItemTypeAdapter.this.m10864c();
            if (c == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            return c.mo10858b(v, this.f25506b, f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void onBindViewHolder(@NotNull ViewHolder holder, int i) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (!m10883a(i) && !m10863c(i)) {
            m10871a(holder, (ViewHolder) this.f25502f.get(i - m10862d()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        WrapperUtils.f25510a.m10849a(recyclerView, new C4480d());
    }

    /* renamed from: a */
    public void onViewAttachedToWindow(@NotNull ViewHolder holder) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        ViewHolder fVar = holder;
        super.onViewAttachedToWindow(fVar);
        int e = holder.m32580e();
        if (m10883a(e) || m10863c(e)) {
            WrapperUtils.f25510a.m10850a(fVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return m10862d() + m10861e() + this.f25502f.size();
    }

    /* renamed from: a */
    private final boolean m10883a(int i) {
        return i < m10862d();
    }

    /* renamed from: c */
    private final boolean m10863c(int i) {
        return i >= m10862d() + m10884a();
    }

    /* renamed from: a */
    public final void m10881a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        SparseArrayCompat<View> jVar = this.f25498b;
        jVar.m37259d(jVar.m37268b() + 100000, view);
    }

    /* renamed from: b */
    public final void m10867b(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        SparseArrayCompat<View> jVar = this.f25499c;
        jVar.m37259d(jVar.m37268b() + f25497h, view);
    }

    @NotNull
    /* renamed from: a */
    public final MultiItemTypeAdapter<T> m10878a(@NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        this.f25500d.m10891a(itemViewDelegate);
        return this;
    }

    @NotNull
    /* renamed from: a */
    public final MultiItemTypeAdapter<T> m10882a(int i, @NotNull ItemDelegate<T> itemViewDelegate) {
        Intrinsics.checkParameterIsNotNull(itemViewDelegate, "itemViewDelegate");
        this.f25500d.m10892a(i, itemViewDelegate);
        return this;
    }

    /* renamed from: f */
    protected final boolean m10860f() {
        return this.f25500d.m10894a() > 0;
    }

    /* renamed from: b */
    public final void m10866b(@NotNull AbstractC4478b onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f25501e = onItemClickListener;
    }

    /* compiled from: MultiItemTypeAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m3936d2 = {"Lcom/lxj/easyadapter/MultiItemTypeAdapter$Companion;", "", "()V", "BASE_ITEM_TYPE_FOOTER", "", "BASE_ITEM_TYPE_HEADER", "easy-adapter_release"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.lxj.easyadapter.e$a */
    /* loaded from: classes2.dex */
    public static final class C4477a {
        private C4477a() {
        }

        public /* synthetic */ C4477a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
