package com.chad.library.adapter.base.module;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.C2887R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.dragswipe.DragAndSwipeCallback;
import com.chad.library.adapter.base.listener.DraggableListenerImp;
import com.chad.library.adapter.base.listener.OnItemDragListener;
import com.chad.library.adapter.base.listener.OnItemSwipeListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.Collections;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DraggableModule.kt */
/* loaded from: classes.dex */
public class BaseDraggableModule implements DraggableListenerImp {

    /* renamed from: a */
    public static final Companion f12500a = new Companion(null);

    /* renamed from: b */
    public boolean f12501b;

    /* renamed from: c */
    public boolean f12502c;

    /* renamed from: d */
    public int f12503d;
    @NotNull

    /* renamed from: e */
    public ItemTouchHelper f12504e;
    @NotNull

    /* renamed from: f */
    public DragAndSwipeCallback f12505f;
    @Nullable

    /* renamed from: g */
    public View.OnTouchListener f12506g;
    @Nullable

    /* renamed from: h */
    public View.OnLongClickListener f12507h;
    @Nullable

    /* renamed from: i */
    public OnItemDragListener f12508i;
    @Nullable

    /* renamed from: j */
    public OnItemSwipeListener f12509j;

    /* renamed from: k */
    public boolean f12510k = true;

    /* renamed from: l */
    public final BaseQuickAdapter<?, ?> f12511l;

    /* compiled from: DraggableModule.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BaseDraggableModule(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        this.f12511l = baseQuickAdapter;
        m31839c();
    }

    @NotNull
    /* renamed from: a */
    public final ItemTouchHelper m31848a() {
        ItemTouchHelper itemTouchHelper = this.f12504e;
        if (itemTouchHelper != null) {
            return itemTouchHelper;
        }
        Intrinsics.m3918f("itemTouchHelper");
        throw null;
    }

    /* renamed from: b */
    public boolean m31841b() {
        return this.f12503d != 0;
    }

    /* renamed from: c */
    public final void m31839c() {
        this.f12505f = new DragAndSwipeCallback(this);
        DragAndSwipeCallback dragAndSwipeCallback = this.f12505f;
        if (dragAndSwipeCallback != null) {
            this.f12504e = new ItemTouchHelper(dragAndSwipeCallback);
        } else {
            Intrinsics.m3918f("itemTouchHelperCallback");
            throw null;
        }
    }

    /* renamed from: d */
    public final boolean m31837d() {
        return this.f12501b;
    }

    /* renamed from: e */
    public boolean m31835e() {
        return this.f12510k;
    }

    /* renamed from: f */
    public final boolean m31833f() {
        return this.f12502c;
    }

    /* renamed from: a */
    public final void m31842a(@NotNull BaseViewHolder holder) {
        View findViewById;
        Intrinsics.m3921d(holder, "holder");
        if (this.f12501b && m31841b() && (findViewById = holder.itemView.findViewById(this.f12503d)) != null) {
            findViewById.setTag(C2887R.C2891id.BaseQuickAdapter_viewholder_support, holder);
            if (m31835e()) {
                findViewById.setOnLongClickListener(this.f12507h);
            } else {
                findViewById.setOnTouchListener(this.f12506g);
            }
        }
    }

    /* renamed from: b */
    public void m31840b(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        OnItemDragListener onItemDragListener = this.f12508i;
        if (onItemDragListener != null) {
            onItemDragListener.m31864a(viewHolder, m31845a(viewHolder));
        }
    }

    /* renamed from: d */
    public void m31836d(@NotNull RecyclerView.ViewHolder viewHolder) {
        OnItemSwipeListener onItemSwipeListener;
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (this.f12502c && (onItemSwipeListener = this.f12509j) != null) {
            onItemSwipeListener.m31857c(viewHolder, m31845a(viewHolder));
        }
    }

    /* renamed from: e */
    public void m31834e(@NotNull RecyclerView.ViewHolder viewHolder) {
        OnItemSwipeListener onItemSwipeListener;
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (this.f12502c && (onItemSwipeListener = this.f12509j) != null) {
            onItemSwipeListener.m31859a(viewHolder, m31845a(viewHolder));
        }
    }

    /* renamed from: f */
    public void m31832f(@NotNull RecyclerView.ViewHolder viewHolder) {
        OnItemSwipeListener onItemSwipeListener;
        Intrinsics.m3921d(viewHolder, "viewHolder");
        int a = m31845a(viewHolder);
        if (m31847a(a)) {
            this.f12511l.m31952j().remove(a);
            this.f12511l.m37424e(viewHolder.getAdapterPosition());
            if (this.f12502c && (onItemSwipeListener = this.f12509j) != null) {
                onItemSwipeListener.m31858b(viewHolder, a);
            }
        }
    }

    /* renamed from: c */
    public void m31838c(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        OnItemDragListener onItemDragListener = this.f12508i;
        if (onItemDragListener != null) {
            onItemDragListener.m31862b(viewHolder, m31845a(viewHolder));
        }
    }

    /* renamed from: a */
    public final void m31843a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3921d(recyclerView, "recyclerView");
        ItemTouchHelper itemTouchHelper = this.f12504e;
        if (itemTouchHelper != null) {
            itemTouchHelper.m37773a(recyclerView);
        } else {
            Intrinsics.m3918f("itemTouchHelper");
            throw null;
        }
    }

    /* renamed from: a */
    public final int m31845a(@NotNull RecyclerView.ViewHolder viewHolder) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        return viewHolder.getAdapterPosition() - this.f12511l.m31946o();
    }

    /* renamed from: a */
    public void m31844a(@NotNull RecyclerView.ViewHolder source, @NotNull RecyclerView.ViewHolder target) {
        Intrinsics.m3921d(source, "source");
        Intrinsics.m3921d(target, "target");
        int a = m31845a(source);
        int a2 = m31845a(target);
        if (m31847a(a) && m31847a(a2)) {
            if (a < a2) {
                int i = a;
                while (i < a2) {
                    int i2 = i + 1;
                    Collections.swap(this.f12511l.m31952j(), i, i2);
                    i = i2;
                }
            } else {
                int i3 = a2 + 1;
                if (a >= i3) {
                    int i4 = a;
                    while (true) {
                        Collections.swap(this.f12511l.m31952j(), i4, i4 - 1);
                        if (i4 == i3) {
                            break;
                        }
                        i4--;
                    }
                }
            }
            this.f12511l.m37439a(source.getAdapterPosition(), target.getAdapterPosition());
        }
        OnItemDragListener onItemDragListener = this.f12508i;
        if (onItemDragListener != null) {
            onItemDragListener.m31863a(source, a, target, a2);
        }
    }

    /* renamed from: a */
    public void m31846a(@Nullable Canvas canvas, @Nullable RecyclerView.ViewHolder viewHolder, float f, float f2, boolean z) {
        OnItemSwipeListener onItemSwipeListener;
        if (this.f12502c && (onItemSwipeListener = this.f12509j) != null) {
            onItemSwipeListener.m31860a(canvas, viewHolder, f, f2, z);
        }
    }

    /* renamed from: a */
    public final boolean m31847a(int i) {
        return i >= 0 && i < this.f12511l.m31952j().size();
    }
}
