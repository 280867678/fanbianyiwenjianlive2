package com.chad.library.adapter.base.module;

import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2285R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.p163e.DragAndSwipeCallback;
import com.chad.library.adapter.base.p166g.DraggableListenerImp;
import com.chad.library.adapter.base.p166g.OnItemDragListener;
import com.chad.library.adapter.base.p166g.OnItemSwipeListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DraggableModule.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0016\u0018\u0000 [2\u00020\u0001:\u0001[B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<J\u0010\u0010=\u001a\u0002042\u0006\u0010>\u001a\u00020?H\u0004J\b\u0010@\u001a\u00020\u0006H\u0016J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u000204H\u0002J\b\u0010C\u001a\u00020:H\u0002J\u0015\u0010D\u001a\u00020:2\u0006\u0010E\u001a\u00020FH\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0018\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020?2\u0006\u0010K\u001a\u00020?H\u0016J\u0010\u0010L\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010M\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010N\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010O\u001a\u00020:2\u0006\u0010>\u001a\u00020?H\u0016J4\u0010P\u001a\u00020:2\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u0006H\u0016J\u0012\u0010W\u001a\u00020:2\b\u0010X\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010Y\u001a\u00020:2\b\u0010Z\u001a\u0004\u0018\u00010\"H\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006\\"}, m3940d2 = {"Lcom/chad/library/adapter/base/module/BaseDraggableModule;", "Lcom/chad/library/adapter/base/listener/DraggableListenerImp;", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "(Lcom/chad/library/adapter/base/BaseQuickAdapter;)V", "isDragEnabled", "", "()Z", "setDragEnabled", "(Z)V", "value", "isDragOnLongPressEnabled", "setDragOnLongPressEnabled", "isSwipeEnabled", "setSwipeEnabled", "itemTouchHelper", "Landroidx/recyclerview/widget/ItemTouchHelper;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/ItemTouchHelper;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/ItemTouchHelper;)V", "itemTouchHelperCallback", "Lcom/chad/library/adapter/base/dragswipe/DragAndSwipeCallback;", "getItemTouchHelperCallback", "()Lcom/chad/library/adapter/base/dragswipe/DragAndSwipeCallback;", "setItemTouchHelperCallback", "(Lcom/chad/library/adapter/base/dragswipe/DragAndSwipeCallback;)V", "mOnItemDragListener", "Lcom/chad/library/adapter/base/listener/OnItemDragListener;", "getMOnItemDragListener", "()Lcom/chad/library/adapter/base/listener/OnItemDragListener;", "setMOnItemDragListener", "(Lcom/chad/library/adapter/base/listener/OnItemDragListener;)V", "mOnItemSwipeListener", "Lcom/chad/library/adapter/base/listener/OnItemSwipeListener;", "getMOnItemSwipeListener", "()Lcom/chad/library/adapter/base/listener/OnItemSwipeListener;", "setMOnItemSwipeListener", "(Lcom/chad/library/adapter/base/listener/OnItemSwipeListener;)V", "mOnToggleViewLongClickListener", "Landroid/view/View$OnLongClickListener;", "getMOnToggleViewLongClickListener", "()Landroid/view/View$OnLongClickListener;", "setMOnToggleViewLongClickListener", "(Landroid/view/View$OnLongClickListener;)V", "mOnToggleViewTouchListener", "Landroid/view/View$OnTouchListener;", "getMOnToggleViewTouchListener", "()Landroid/view/View$OnTouchListener;", "setMOnToggleViewTouchListener", "(Landroid/view/View$OnTouchListener;)V", "toggleViewId", "", "getToggleViewId", "()I", "setToggleViewId", "(I)V", "attachToRecyclerView", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getViewHolderPosition", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "hasToggleView", "inRange", "position", "initItemTouch", "initView", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "initView$com_github_CymChad_brvah", "onItemDragEnd", "onItemDragMoving", FirebaseAnalytics.C4375b.f24923K, "target", "onItemDragStart", "onItemSwipeClear", "onItemSwipeStart", "onItemSwiped", "onItemSwiping", "canvas", "Landroid/graphics/Canvas;", "dX", "", "dY", "isCurrentlyActive", "setOnItemDragListener", "onItemDragListener", "setOnItemSwipeListener", "onItemSwipeListener", "Companion", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
/* renamed from: com.chad.library.adapter.base.h.a  reason: from Kotlin metadata and invalid package */
/* loaded from: classes.dex */
public class BaseDraggableModule implements DraggableListenerImp {

    /* renamed from: c */
    public static final C2324a f14514c = new C2324a(null);

    /* renamed from: m */
    private static final int f14515m = 0;
    @NotNull

    /* renamed from: a */
    public ItemTouchHelper f14516a;
    @NotNull

    /* renamed from: b */
    public DragAndSwipeCallback f14517b;

    /* renamed from: d */
    private boolean f14518d;

    /* renamed from: e */
    private boolean f14519e;

    /* renamed from: f */
    private int f14520f;
    @Nullable

    /* renamed from: g */
    private View.OnTouchListener f14521g;
    @Nullable

    /* renamed from: h */
    private View.OnLongClickListener f14522h;
    @Nullable

    /* renamed from: i */
    private OnItemDragListener f14523i;
    @Nullable

    /* renamed from: j */
    private OnItemSwipeListener f14524j;

    /* renamed from: k */
    private boolean f14525k = true;

    /* renamed from: l */
    private final BaseQuickAdapter<?, ?> f14526l;

    public BaseDraggableModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.checkParameterIsNotNull(baseQuickAdapter, "baseQuickAdapter");
        this.f14526l = baseQuickAdapter;
        m26930l();
    }

    /* renamed from: a */
    public final void m26951a(boolean z) {
        this.f14518d = z;
    }

    /* renamed from: a */
    public final boolean m26964a() {
        return this.f14518d;
    }

    /* renamed from: b */
    public final void m26945b(boolean z) {
        this.f14519e = z;
    }

    /* renamed from: b */
    public final boolean m26950b() {
        return this.f14519e;
    }

    /* renamed from: a */
    public final void m26963a(int i) {
        this.f14520f = i;
    }

    /* renamed from: c */
    public final int m26944c() {
        return this.f14520f;
    }

    /* renamed from: a */
    public final void m26956a(@NotNull ItemTouchHelper mVar) {
        Intrinsics.checkParameterIsNotNull(mVar, "<set-?>");
        this.f14516a = mVar;
    }

    @NotNull
    /* renamed from: d */
    public final ItemTouchHelper m26941d() {
        ItemTouchHelper mVar = this.f14516a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelper");
        }
        return mVar;
    }

    /* renamed from: a */
    public final void m26955a(@NotNull DragAndSwipeCallback aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f14517b = aVar;
    }

    @NotNull
    /* renamed from: e */
    public final DragAndSwipeCallback m26939e() {
        DragAndSwipeCallback aVar = this.f14517b;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
        }
        return aVar;
    }

    /* renamed from: a */
    protected final void m26960a(@Nullable View.OnTouchListener onTouchListener) {
        this.f14521g = onTouchListener;
    }

    @Nullable
    /* renamed from: f */
    protected final View.OnTouchListener m26937f() {
        return this.f14521g;
    }

    /* renamed from: a */
    protected final void m26961a(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f14522h = onLongClickListener;
    }

    @Nullable
    /* renamed from: g */
    protected final View.OnLongClickListener m26935g() {
        return this.f14522h;
    }

    /* renamed from: b */
    protected final void m26947b(@Nullable OnItemDragListener hVar) {
        this.f14523i = hVar;
    }

    @Nullable
    /* renamed from: h */
    protected final OnItemDragListener m26934h() {
        return this.f14523i;
    }

    /* renamed from: b */
    protected final void m26946b(@Nullable OnItemSwipeListener jVar) {
        this.f14524j = jVar;
    }

    @Nullable
    /* renamed from: i */
    protected final OnItemSwipeListener m26933i() {
        return this.f14524j;
    }

    /* renamed from: l */
    private final void m26930l() {
        this.f14517b = new DragAndSwipeCallback(this);
        DragAndSwipeCallback aVar = this.f14517b;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelperCallback");
        }
        this.f14516a = new ItemTouchHelper(aVar);
    }

    /* renamed from: a */
    public final void m26952a(@NotNull BaseViewHolder holder) {
        View findViewById;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        if (this.f14518d && m26932j() && (findViewById = holder.itemView.findViewById(this.f14520f)) != null) {
            findViewById.setTag(C2285R.C2287id.BaseQuickAdapter_viewholder_support, holder);
            if (m26931k()) {
                findViewById.setOnLongClickListener(this.f14522h);
            } else {
                findViewById.setOnTouchListener(this.f14521g);
            }
        }
    }

    /* renamed from: a */
    public final void m26957a(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkParameterIsNotNull(recyclerView, "recyclerView");
        ItemTouchHelper mVar = this.f14516a;
        if (mVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemTouchHelper");
        }
        mVar.m36157a(recyclerView);
    }

    /* renamed from: j */
    public boolean m26932j() {
        return this.f14520f != 0;
    }

    /* renamed from: k */
    public boolean m26931k() {
        return this.f14525k;
    }

    /* renamed from: c */
    public void m26942c(boolean z) {
        this.f14525k = z;
        if (z) {
            this.f14521g = null;
            this.f14522h = new View$OnLongClickListenerC2325b();
            return;
        }
        this.f14521g = new View$OnTouchListenerC2326c();
        this.f14522h = null;
    }

    /* compiled from: DraggableModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.a$b */
    /* loaded from: classes.dex */
    static final class View$OnLongClickListenerC2325b implements View.OnLongClickListener {
        View$OnLongClickListenerC2325b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (!BaseDraggableModule.this.m26964a()) {
                return true;
            }
            ItemTouchHelper d = BaseDraggableModule.this.m26941d();
            Object tag = view.getTag(C2285R.C2287id.BaseQuickAdapter_viewholder_support);
            if (tag != null) {
                d.m36152b((RecyclerView.AbstractC0959t) tag);
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        }
    }

    /* compiled from: DraggableModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, m3940d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", NotificationCompat.f4165ai, "Landroid/view/MotionEvent;", "onTouch"}, m3939k = 3, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.a$c */
    /* loaded from: classes.dex */
    static final class View$OnTouchListenerC2326c implements View.OnTouchListener {
        View$OnTouchListenerC2326c() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent event) {
            Intrinsics.checkExpressionValueIsNotNull(event, "event");
            if (event.getAction() != 0 || BaseDraggableModule.this.m26931k()) {
                return false;
            }
            if (BaseDraggableModule.this.m26964a()) {
                ItemTouchHelper d = BaseDraggableModule.this.m26941d();
                Object tag = view.getTag(C2285R.C2287id.BaseQuickAdapter_viewholder_support);
                if (tag != null) {
                    d.m36152b((RecyclerView.AbstractC0959t) tag);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                }
            }
            return true;
        }
    }

    /* renamed from: a */
    protected final int m26959a(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        return viewHolder.getAdapterPosition() - this.f14526l.m27175z();
    }

    /* renamed from: b */
    public void m26948b(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        OnItemDragListener hVar = this.f14523i;
        if (hVar != null) {
            hVar.m26974a(viewHolder, m26959a(viewHolder));
        }
    }

    /* renamed from: a */
    public void m26958a(@NotNull RecyclerView.AbstractC0959t source, @NotNull RecyclerView.AbstractC0959t target) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(target, "target");
        int a = m26959a(source);
        int a2 = m26959a(target);
        if (m26949b(a) && m26949b(a2)) {
            if (a < a2) {
                int i = a;
                while (i < a2) {
                    int i2 = i + 1;
                    Collections.swap(this.f14526l.m27247b(), i, i2);
                    i = i2;
                }
            } else {
                int i3 = a2 + 1;
                if (a >= i3) {
                    int i4 = a;
                    while (true) {
                        Collections.swap(this.f14526l.m27247b(), i4, i4 - 1);
                        if (i4 == i3) {
                            break;
                        }
                        i4--;
                    }
                }
            }
            this.f14526l.notifyItemMoved(source.getAdapterPosition(), target.getAdapterPosition());
        }
        OnItemDragListener hVar = this.f14523i;
        if (hVar != null) {
            hVar.m26973a(source, a, target, a2);
        }
    }

    /* renamed from: c */
    public void m26943c(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        OnItemDragListener hVar = this.f14523i;
        if (hVar != null) {
            hVar.m26972b(viewHolder, m26959a(viewHolder));
        }
    }

    /* renamed from: d */
    public void m26940d(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        OnItemSwipeListener jVar;
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (this.f14519e && (jVar = this.f14524j) != null) {
            jVar.m26969a(viewHolder, m26959a(viewHolder));
        }
    }

    /* renamed from: e */
    public void m26938e(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        OnItemSwipeListener jVar;
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        if (this.f14519e && (jVar = this.f14524j) != null) {
            jVar.m26968b(viewHolder, m26959a(viewHolder));
        }
    }

    /* renamed from: f */
    public void m26936f(@NotNull RecyclerView.AbstractC0959t viewHolder) {
        OnItemSwipeListener jVar;
        Intrinsics.checkParameterIsNotNull(viewHolder, "viewHolder");
        int a = m26959a(viewHolder);
        if (m26949b(a)) {
            this.f14526l.m27247b().remove(a);
            this.f14526l.notifyItemRemoved(viewHolder.getAdapterPosition());
            if (this.f14519e && (jVar = this.f14524j) != null) {
                jVar.m26967c(viewHolder, a);
            }
        }
    }

    /* renamed from: a */
    public void m26962a(@Nullable Canvas canvas, @Nullable RecyclerView.AbstractC0959t tVar, float f, float f2, boolean z) {
        OnItemSwipeListener jVar;
        if (this.f14519e && (jVar = this.f14524j) != null) {
            jVar.m26970a(canvas, tVar, f, f2, z);
        }
    }

    /* renamed from: b */
    private final boolean m26949b(int i) {
        return i >= 0 && i < this.f14526l.m27247b().size();
    }

    @Override // com.chad.library.adapter.base.p166g.DraggableListenerImp
    /* renamed from: a */
    public void mo26954a(@Nullable OnItemDragListener hVar) {
        this.f14523i = hVar;
    }

    @Override // com.chad.library.adapter.base.p166g.DraggableListenerImp
    /* renamed from: a */
    public void mo26953a(@Nullable OnItemSwipeListener jVar) {
        this.f14524j = jVar;
    }

    /* compiled from: DraggableModule.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m3940d2 = {"Lcom/chad/library/adapter/base/module/BaseDraggableModule$Companion;", "", "()V", "NO_TOGGLE_VIEW", "", "com.github.CymChad.brvah"}, m3939k = 1, m3938mv = {1, 1, 16})
    /* renamed from: com.chad.library.adapter.base.h.a$a */
    /* loaded from: classes.dex */
    public static final class C2324a {
        private C2324a() {
        }

        public /* synthetic */ C2324a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
