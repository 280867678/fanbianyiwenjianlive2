package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapterModuleImp;
import com.chad.library.adapter.base.animation.AlphaInAnimation;
import com.chad.library.adapter.base.animation.BaseAnimation;
import com.chad.library.adapter.base.diff.BrvahAsyncDiffer;
import com.chad.library.adapter.base.diff.BrvahAsyncDifferConfig;
import com.chad.library.adapter.base.listener.BaseListenerImp;
import com.chad.library.adapter.base.listener.GridSpanSizeLookup;
import com.chad.library.adapter.base.listener.OnItemChildClickListener;
import com.chad.library.adapter.base.listener.OnItemChildLongClickListener;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.chad.library.adapter.base.listener.OnItemLongClickListener;
import com.chad.library.adapter.base.module.BaseDraggableModule;
import com.chad.library.adapter.base.module.BaseLoadMoreModule;
import com.chad.library.adapter.base.module.BaseUpFetchModule;
import com.chad.library.adapter.base.module.DraggableModule;
import com.chad.library.adapter.base.module.LoadMoreModule;
import com.chad.library.adapter.base.module.UpFetchModule;
import com.chad.library.adapter.base.util.AdapterUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.MalformedParameterizedTypeException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections._Collections;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaseQuickAdapter.kt */
/* loaded from: classes.dex */
public abstract class BaseQuickAdapter<T, VH extends BaseViewHolder> extends RecyclerView.Adapter<VH> implements BaseQuickAdapterModuleImp, BaseListenerImp {

    /* renamed from: c */
    public static final Companion f12410c = new Companion(null);
    @NotNull

    /* renamed from: A */
    public WeakReference<RecyclerView> f12411A;
    @Nullable

    /* renamed from: B */
    public RecyclerView f12412B;

    /* renamed from: C */
    public final LinkedHashSet<Integer> f12413C;

    /* renamed from: D */
    public final LinkedHashSet<Integer> f12414D;

    /* renamed from: E */
    public final int f12415E;
    @NotNull

    /* renamed from: d */
    public List<T> f12416d;

    /* renamed from: e */
    public boolean f12417e;

    /* renamed from: f */
    public boolean f12418f;

    /* renamed from: g */
    public boolean f12419g;

    /* renamed from: h */
    public boolean f12420h;

    /* renamed from: i */
    public boolean f12421i;

    /* renamed from: j */
    public boolean f12422j;

    /* renamed from: k */
    public boolean f12423k;
    @Nullable

    /* renamed from: l */
    public BaseAnimation f12424l;

    /* renamed from: m */
    public BrvahAsyncDiffer<T> f12425m;

    /* renamed from: n */
    public LinearLayout f12426n;

    /* renamed from: o */
    public LinearLayout f12427o;

    /* renamed from: p */
    public FrameLayout f12428p;

    /* renamed from: q */
    public int f12429q;

    /* renamed from: r */
    public GridSpanSizeLookup f12430r;

    /* renamed from: s */
    public OnItemClickListener f12431s;

    /* renamed from: t */
    public OnItemLongClickListener f12432t;

    /* renamed from: u */
    public OnItemChildClickListener f12433u;

    /* renamed from: v */
    public OnItemChildLongClickListener f12434v;

    /* renamed from: w */
    public BaseUpFetchModule f12435w;

    /* renamed from: x */
    public BaseDraggableModule f12436x;
    @Nullable

    /* renamed from: y */
    public BaseLoadMoreModule f12437y;
    @NotNull

    /* renamed from: z */
    public Context f12438z;

    /* compiled from: BaseQuickAdapter.kt */
    /* loaded from: classes.dex */
    public enum AnimationType {
        AlphaIn,
        ScaleIn,
        SlideInBottom,
        SlideInLeft,
        SlideInRight
    }

    /* compiled from: BaseQuickAdapter.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12445a = new int[AnimationType.values().length];

        static {
            f12445a[AnimationType.AlphaIn.ordinal()] = 1;
            f12445a[AnimationType.ScaleIn.ordinal()] = 2;
            f12445a[AnimationType.SlideInBottom.ordinal()] = 3;
            f12445a[AnimationType.SlideInLeft.ordinal()] = 4;
            f12445a[AnimationType.SlideInRight.ordinal()] = 5;
        }
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i) {
        this(i, null, 2, null);
    }

    public /* synthetic */ BaseQuickAdapter(int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : list);
    }

    /* renamed from: a */
    public static final /* synthetic */ FrameLayout m31996a(BaseQuickAdapter baseQuickAdapter) {
        FrameLayout frameLayout = baseQuickAdapter.f12428p;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.m3918f("mEmptyLayout");
        throw null;
    }

    /* renamed from: b */
    public static final /* synthetic */ LinearLayout m31978b(BaseQuickAdapter baseQuickAdapter) {
        LinearLayout linearLayout = baseQuickAdapter.f12427o;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.m3918f("mFooterLayout");
        throw null;
    }

    /* renamed from: c */
    public static final /* synthetic */ LinearLayout m31970c(BaseQuickAdapter baseQuickAdapter) {
        LinearLayout linearLayout = baseQuickAdapter.f12426n;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.m3918f("mHeaderLayout");
        throw null;
    }

    /* renamed from: A */
    public final boolean m32003A() {
        LinearLayout linearLayout = this.f12426n;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout != null) {
            return linearLayout.getChildCount() > 0;
        }
        Intrinsics.m3918f("mHeaderLayout");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public long mo20548a(int i) {
        return i;
    }

    /* renamed from: a */
    public abstract void mo9178a(@NotNull VH vh, T t);

    /* renamed from: a */
    public void mo31989a(@NotNull VH holder, T t, @NotNull List<? extends Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(payloads, "payloads");
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m31974c(@NotNull View view) {
        return m31977b(this, view, 0, 0, 6, null);
    }

    /* renamed from: c */
    public void m31969c(@NotNull VH viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
    }

    @NotNull
    /* renamed from: e */
    public BaseDraggableModule m31964e(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.DefaultImpls.m31933a(this, baseQuickAdapter);
    }

    @NotNull
    /* renamed from: f */
    public BaseLoadMoreModule m31960f(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.DefaultImpls.m31932b(this, baseQuickAdapter);
    }

    @NotNull
    /* renamed from: g */
    public BaseUpFetchModule m31957g(@NotNull BaseQuickAdapter<?, ?> baseQuickAdapter) {
        Intrinsics.m3921d(baseQuickAdapter, "baseQuickAdapter");
        return BaseQuickAdapterModuleImp.DefaultImpls.m31931c(this, baseQuickAdapter);
    }

    /* renamed from: h */
    public T m31955h(@IntRange(from = 0) int i) {
        return this.f12416d.get(i);
    }

    @NotNull
    /* renamed from: i */
    public final Context m31954i() {
        Context context = this.f12438z;
        if (context != null) {
            return context;
        }
        Intrinsics.m3918f("context");
        throw null;
    }

    @NotNull
    /* renamed from: j */
    public final List<T> m31952j() {
        return this.f12416d;
    }

    /* renamed from: j */
    public boolean mo31926j(int i) {
        return i == 268436821 || i == 268435729 || i == 268436275 || i == 268436002;
    }

    /* renamed from: k */
    public int m31951k() {
        return this.f12416d.size();
    }

    /* renamed from: l */
    public final int m31949l() {
        return m31935z() ? 1 : 0;
    }

    /* renamed from: m */
    public final boolean m31948m() {
        return this.f12421i;
    }

    /* renamed from: n */
    public final int m31947n() {
        if (!m31936y()) {
            return m31946o() + this.f12416d.size();
        }
        int i = 1;
        if (this.f12417e && m32003A()) {
            i = 2;
        }
        if (this.f12418f) {
            return i;
        }
        return -1;
    }

    /* renamed from: o */
    public final int m31946o() {
        return m32003A() ? 1 : 0;
    }

    /* renamed from: p */
    public final boolean m31945p() {
        return this.f12420h;
    }

    /* renamed from: q */
    public final int m31944q() {
        return (!m31936y() || this.f12417e) ? 0 : -1;
    }

    @NotNull
    /* renamed from: r */
    public final BaseLoadMoreModule m31943r() {
        BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
        if (baseLoadMoreModule == null) {
            throw new IllegalStateException("Please first implements LoadMoreModule");
        } else if (baseLoadMoreModule != null) {
            return baseLoadMoreModule;
        } else {
            Intrinsics.m3927b();
            throw null;
        }
    }

    @Nullable
    /* renamed from: s */
    public final BaseLoadMoreModule m31942s() {
        return this.f12437y;
    }

    @Nullable
    /* renamed from: t */
    public final RecyclerView m31941t() {
        return this.f12412B;
    }

    @Nullable
    /* renamed from: u */
    public final OnItemChildClickListener m31940u() {
        return this.f12433u;
    }

    @Nullable
    /* renamed from: v */
    public final OnItemChildLongClickListener m31939v() {
        return this.f12434v;
    }

    @Nullable
    /* renamed from: w */
    public final OnItemClickListener m31938w() {
        return this.f12431s;
    }

    @Nullable
    /* renamed from: x */
    public final OnItemLongClickListener m31937x() {
        return this.f12432t;
    }

    /* renamed from: y */
    public final boolean m31936y() {
        FrameLayout frameLayout = this.f12428p;
        if (frameLayout != null) {
            if (frameLayout == null) {
                Intrinsics.m3918f("mEmptyLayout");
                throw null;
            } else if (frameLayout.getChildCount() != 0 && this.f12419g) {
                return this.f12416d.isEmpty();
            } else {
                return false;
            }
        }
        return false;
    }

    /* renamed from: z */
    public final boolean m31935z() {
        LinearLayout linearLayout = this.f12427o;
        if (linearLayout == null) {
            return false;
        }
        if (linearLayout != null) {
            return linearLayout.getChildCount() > 0;
        }
        Intrinsics.m3918f("mFooterLayout");
        throw null;
    }

    @JvmOverloads
    public BaseQuickAdapter(@LayoutRes int i, @Nullable List<T> list) {
        this.f12415E = i;
        this.f12416d = list == null ? new ArrayList<>() : list;
        this.f12419g = true;
        this.f12423k = true;
        this.f12429q = -1;
        m31963f();
        this.f12413C = new LinkedHashSet<>();
        this.f12414D = new LinkedHashSet<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo31930a(RecyclerView.ViewHolder viewHolder, int i, List list) {
        mo31929a((BaseQuickAdapter<T, VH>) ((BaseViewHolder) viewHolder), i, (List<Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo8886b(RecyclerView.ViewHolder viewHolder, int i) {
        mo31927b((BaseQuickAdapter<T, VH>) ((BaseViewHolder) viewHolder), i);
    }

    /* renamed from: c */
    public void m31973c(@NotNull View v, int i) {
        Intrinsics.m3921d(v, "v");
        OnItemClickListener onItemClickListener = this.f12431s;
        if (onItemClickListener != null) {
            onItemClickListener.mo10632a(this, v, i);
        }
    }

    /* renamed from: d */
    public boolean m31968d(@NotNull View v, int i) {
        Intrinsics.m3921d(v, "v");
        OnItemLongClickListener onItemLongClickListener = this.f12432t;
        if (onItemLongClickListener != null) {
            return onItemLongClickListener.m31861a(this, v, i);
        }
        return false;
    }

    /* renamed from: e */
    public final void m31965e(RecyclerView.ViewHolder viewHolder) {
        if (!this.f12422j) {
            return;
        }
        if (!this.f12423k || viewHolder.getLayoutPosition() > this.f12429q) {
            BaseAnimation baseAnimation = this.f12424l;
            if (baseAnimation == null) {
                baseAnimation = new AlphaInAnimation(0.0f, 1, null);
            }
            View view = viewHolder.itemView;
            Intrinsics.m3932a((Object) view, "holder.itemView");
            for (Animator animator : baseAnimation.mo31924a(view)) {
                m32002a(animator, viewHolder.getLayoutPosition());
            }
            this.f12429q = viewHolder.getLayoutPosition();
        }
    }

    /* renamed from: f */
    public final void m31963f() {
        if (this instanceof LoadMoreModule) {
            this.f12437y = m31960f((BaseQuickAdapter<?, ?>) this);
        }
        if (this instanceof UpFetchModule) {
            this.f12435w = m31957g((BaseQuickAdapter<?, ?>) this);
        }
        if (this instanceof DraggableModule) {
            this.f12436x = m31964e((BaseQuickAdapter<?, ?>) this);
        }
    }

    @NotNull
    /* renamed from: g */
    public final LinkedHashSet<Integer> m31959g() {
        return this.f12413C;
    }

    @NotNull
    /* renamed from: h */
    public final LinkedHashSet<Integer> m31956h() {
        return this.f12414D;
    }

    @Nullable
    /* renamed from: i */
    public T m31953i(@IntRange(from = 0) int i) {
        return (T) _Collections.m4185e(this.f12416d, i);
    }

    /* renamed from: k */
    public final void m31950k(int i) {
        RecyclerView recyclerView = this.f12412B;
        if (recyclerView != null) {
            View view = LayoutInflater.from(recyclerView.getContext()).inflate(i, (ViewGroup) recyclerView, false);
            Intrinsics.m3932a((Object) view, "view");
            m31983b(view);
        }
    }

    /* renamed from: a */
    public final void m31985a(@NotNull List<T> list) {
        Intrinsics.m3921d(list, "<set-?>");
        this.f12416d = list;
    }

    @NotNull
    /* renamed from: c */
    public VH m31971c(@NotNull ViewGroup parent, @LayoutRes int i) {
        Intrinsics.m3921d(parent, "parent");
        return m32001a(AdapterUtils.m31787a(parent, i));
    }

    @NotNull
    /* renamed from: d */
    public VH mo31967d(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        return m31971c(parent, this.f12415E);
    }

    /* renamed from: g */
    public int mo31958g(int i) {
        return super.mo20543b(i);
    }

    /* renamed from: a */
    public void mo31929a(@NotNull VH holder, int i, @NotNull List<Object> payloads) {
        Intrinsics.m3921d(holder, "holder");
        Intrinsics.m3921d(payloads, "payloads");
        if (payloads.isEmpty()) {
            mo31927b((BaseQuickAdapter<T, VH>) holder, i);
            return;
        }
        BaseUpFetchModule baseUpFetchModule = this.f12435w;
        if (baseUpFetchModule != null) {
            baseUpFetchModule.m31805a(i);
        }
        BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
        if (baseLoadMoreModule != null) {
            baseLoadMoreModule.m31830a(i);
        }
        switch (holder.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                BaseLoadMoreModule baseLoadMoreModule2 = this.f12437y;
                if (baseLoadMoreModule2 != null) {
                    baseLoadMoreModule2.m31814d().m31854a(holder, i, baseLoadMoreModule2.m31816c());
                    return;
                }
                return;
            default:
                mo31989a((BaseQuickAdapter<T, VH>) holder, (VH) m31955h(i - m31946o()), (List<? extends Object>) payloads);
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public /* bridge */ /* synthetic */ void mo31980b(RecyclerView.ViewHolder viewHolder) {
        mo31991a((BaseQuickAdapter<T, VH>) ((BaseViewHolder) viewHolder));
    }

    @JvmOverloads
    /* renamed from: c */
    public final int m31972c(@NotNull View view, int i, int i2) {
        Intrinsics.m3921d(view, "view");
        LinearLayout linearLayout = this.f12426n;
        if (linearLayout != null) {
            if (linearLayout == null) {
                Intrinsics.m3918f("mHeaderLayout");
                throw null;
            } else if (linearLayout.getChildCount() > i) {
                LinearLayout linearLayout2 = this.f12426n;
                if (linearLayout2 != null) {
                    linearLayout2.removeViewAt(i);
                    LinearLayout linearLayout3 = this.f12426n;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(view, i);
                        return i;
                    }
                    Intrinsics.m3918f("mHeaderLayout");
                    throw null;
                }
                Intrinsics.m3918f("mHeaderLayout");
                throw null;
            }
        }
        return m31981b(view, i, i2);
    }

    /* renamed from: b */
    public final void m31975b(boolean z) {
        this.f12422j = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: b */
    public VH mo8887b(@NotNull ViewGroup parent, int i) {
        Intrinsics.m3921d(parent, "parent");
        switch (i) {
            case 268435729:
                LinearLayout linearLayout = this.f12426n;
                if (linearLayout != null) {
                    ViewParent parent2 = linearLayout.getParent();
                    if (parent2 instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent2;
                        LinearLayout linearLayout2 = this.f12426n;
                        if (linearLayout2 != null) {
                            viewGroup.removeView(linearLayout2);
                        } else {
                            Intrinsics.m3918f("mHeaderLayout");
                            throw null;
                        }
                    }
                    LinearLayout linearLayout3 = this.f12426n;
                    if (linearLayout3 != null) {
                        return m32001a(linearLayout3);
                    }
                    Intrinsics.m3918f("mHeaderLayout");
                    throw null;
                }
                Intrinsics.m3918f("mHeaderLayout");
                throw null;
            case 268436002:
                BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
                if (baseLoadMoreModule != null) {
                    VH a = m32001a(baseLoadMoreModule.m31814d().mo31853a(parent));
                    BaseLoadMoreModule baseLoadMoreModule2 = this.f12437y;
                    if (baseLoadMoreModule2 != null) {
                        baseLoadMoreModule2.m31822a(a);
                        return a;
                    }
                    Intrinsics.m3927b();
                    throw null;
                }
                Intrinsics.m3927b();
                throw null;
            case 268436275:
                LinearLayout linearLayout4 = this.f12427o;
                if (linearLayout4 != null) {
                    ViewParent parent3 = linearLayout4.getParent();
                    if (parent3 instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) parent3;
                        LinearLayout linearLayout5 = this.f12427o;
                        if (linearLayout5 != null) {
                            viewGroup2.removeView(linearLayout5);
                        } else {
                            Intrinsics.m3918f("mFooterLayout");
                            throw null;
                        }
                    }
                    LinearLayout linearLayout6 = this.f12427o;
                    if (linearLayout6 != null) {
                        return m32001a(linearLayout6);
                    }
                    Intrinsics.m3918f("mFooterLayout");
                    throw null;
                }
                Intrinsics.m3918f("mFooterLayout");
                throw null;
            case 268436821:
                FrameLayout frameLayout = this.f12428p;
                if (frameLayout != null) {
                    ViewParent parent4 = frameLayout.getParent();
                    if (parent4 instanceof ViewGroup) {
                        ViewGroup viewGroup3 = (ViewGroup) parent4;
                        FrameLayout frameLayout2 = this.f12428p;
                        if (frameLayout2 != null) {
                            viewGroup3.removeView(frameLayout2);
                        } else {
                            Intrinsics.m3918f("mEmptyLayout");
                            throw null;
                        }
                    }
                    FrameLayout frameLayout3 = this.f12428p;
                    if (frameLayout3 != null) {
                        return m32001a(frameLayout3);
                    }
                    Intrinsics.m3918f("mEmptyLayout");
                    throw null;
                }
                Intrinsics.m3918f("mEmptyLayout");
                throw null;
            default:
                VH d = mo31967d(parent, i);
                mo31990a((BaseQuickAdapter<T, VH>) d, i);
                BaseDraggableModule baseDraggableModule = this.f12436x;
                if (baseDraggableModule != null) {
                    baseDraggableModule.m31842a((BaseViewHolder) d);
                }
                m31969c((BaseQuickAdapter<T, VH>) d, i);
                return d;
        }
    }

    /* renamed from: f */
    public void m31961f(@NotNull RecyclerView.ViewHolder holder) {
        Intrinsics.m3921d(holder, "holder");
        View view = holder.itemView;
        Intrinsics.m3932a((Object) view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).m37042a(true);
        }
    }

    /* renamed from: f */
    public final void m31962f(int i) {
        if (this.f12416d.size() == i) {
            m37425e();
        }
    }

    /* renamed from: a */
    public void mo31991a(@NotNull VH holder) {
        Intrinsics.m3921d(holder, "holder");
        super.mo31980b((BaseQuickAdapter<T, VH>) holder);
        if (mo31926j(holder.getItemViewType())) {
            m31961f(holder);
        } else {
            m31965e(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public void mo31997a(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3921d(recyclerView, "recyclerView");
        super.mo31997a(recyclerView);
        this.f12411A = new WeakReference<>(recyclerView);
        this.f12412B = recyclerView;
        Context context = recyclerView.getContext();
        Intrinsics.m3932a((Object) context, "recyclerView.context");
        this.f12438z = context;
        BaseDraggableModule baseDraggableModule = this.f12436x;
        if (baseDraggableModule != null) {
            baseDraggableModule.m31843a(recyclerView);
        }
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup Z = gridLayoutManager.m37808Z();
            gridLayoutManager.m37805a(new GridLayoutManager.SpanSizeLookup() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$onAttachedToRecyclerView$1
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                /* renamed from: a */
                public int mo31934a(int i) {
                    GridSpanSizeLookup gridSpanSizeLookup;
                    GridSpanSizeLookup gridSpanSizeLookup2;
                    int b = BaseQuickAdapter.this.mo20543b(i);
                    if (b == 268435729 && BaseQuickAdapter.this.m31945p()) {
                        return 1;
                    }
                    if (b == 268436275 && BaseQuickAdapter.this.m31948m()) {
                        return 1;
                    }
                    gridSpanSizeLookup = BaseQuickAdapter.this.f12430r;
                    if (gridSpanSizeLookup == null) {
                        return BaseQuickAdapter.this.mo31926j(b) ? ((GridLayoutManager) layoutManager).m37809Y() : Z.mo31934a(i);
                    }
                    if (BaseQuickAdapter.this.mo31926j(b)) {
                        return ((GridLayoutManager) layoutManager).m37809Y();
                    }
                    gridSpanSizeLookup2 = BaseQuickAdapter.this.f12430r;
                    if (gridSpanSizeLookup2 != null) {
                        return gridSpanSizeLookup2.m31867a((GridLayoutManager) layoutManager, b, i - BaseQuickAdapter.this.m31946o());
                    }
                    Intrinsics.m3927b();
                    throw null;
                }
            });
        }
    }

    /* renamed from: a */
    public final void m31984a(@IdRes @NotNull int... viewIds) {
        Intrinsics.m3921d(viewIds, "viewIds");
        for (int i : viewIds) {
            this.f12413C.add(Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public void mo31990a(@NotNull final VH viewHolder, int i) {
        Intrinsics.m3921d(viewHolder, "viewHolder");
        if (this.f12431s != null) {
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$bindViewClickListener$$inlined$let$lambda$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View v) {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition != -1) {
                        int o = adapterPosition - BaseQuickAdapter.this.m31946o();
                        BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                        Intrinsics.m3932a((Object) v, "v");
                        baseQuickAdapter.m31973c(v, o);
                    }
                }
            });
        }
        if (this.f12432t != null) {
            viewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$bindViewClickListener$$inlined$let$lambda$2
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View v) {
                    int adapterPosition = viewHolder.getAdapterPosition();
                    if (adapterPosition == -1) {
                        return false;
                    }
                    int o = adapterPosition - BaseQuickAdapter.this.m31946o();
                    BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                    Intrinsics.m3932a((Object) v, "v");
                    return baseQuickAdapter.m31968d(v, o);
                }
            });
        }
        if (this.f12433u != null) {
            Iterator<Integer> it = m31959g().iterator();
            while (it.hasNext()) {
                Integer id = it.next();
                View view = viewHolder.itemView;
                Intrinsics.m3932a((Object) id, "id");
                View findViewById = view.findViewById(id.intValue());
                if (findViewById != null) {
                    if (!findViewById.isClickable()) {
                        findViewById.setClickable(true);
                    }
                    findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$bindViewClickListener$$inlined$let$lambda$3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View v) {
                            int adapterPosition = viewHolder.getAdapterPosition();
                            if (adapterPosition != -1) {
                                int o = adapterPosition - BaseQuickAdapter.this.m31946o();
                                BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                                Intrinsics.m3932a((Object) v, "v");
                                baseQuickAdapter.m32000a(v, o);
                            }
                        }
                    });
                }
            }
        }
        if (this.f12434v != null) {
            Iterator<Integer> it2 = m31956h().iterator();
            while (it2.hasNext()) {
                Integer id2 = it2.next();
                View view2 = viewHolder.itemView;
                Intrinsics.m3932a((Object) id2, "id");
                View findViewById2 = view2.findViewById(id2.intValue());
                if (findViewById2 != null) {
                    if (!findViewById2.isLongClickable()) {
                        findViewById2.setLongClickable(true);
                    }
                    findViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chad.library.adapter.base.BaseQuickAdapter$bindViewClickListener$$inlined$let$lambda$4
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View v) {
                            int adapterPosition = viewHolder.getAdapterPosition();
                            if (adapterPosition == -1) {
                                return false;
                            }
                            int o = adapterPosition - BaseQuickAdapter.this.m31946o();
                            BaseQuickAdapter baseQuickAdapter = BaseQuickAdapter.this;
                            Intrinsics.m3932a((Object) v, "v");
                            return baseQuickAdapter.m31982b(v, o);
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        int i = 1;
        if (m31936y()) {
            if (this.f12417e && m32003A()) {
                i = 2;
            }
            return (!this.f12418f || !m31935z()) ? i : i + 1;
        }
        BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
        if (baseLoadMoreModule == null || !baseLoadMoreModule.m31812f()) {
            i = 0;
        }
        return m31946o() + m31951k() + m31949l() + i;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo20543b(int i) {
        if (m31936y()) {
            boolean z = this.f12417e && m32003A();
            if (i == 0) {
                return z ? 268435729 : 268436821;
            }
            if (i != 1) {
                if (i != 2) {
                    return 268436821;
                }
            } else if (z) {
                return 268436821;
            }
            return 268436275;
        }
        boolean A = m32003A();
        if (A && i == 0) {
            return 268435729;
        }
        if (A) {
            i--;
        }
        int size = this.f12416d.size();
        if (i < size) {
            return mo31958g(i);
        }
        return i - size < m31935z() ? 268436275 : 268436002;
    }

    /* renamed from: b */
    public void mo31927b(@NotNull VH holder, int i) {
        Intrinsics.m3921d(holder, "holder");
        BaseUpFetchModule baseUpFetchModule = this.f12435w;
        if (baseUpFetchModule != null) {
            baseUpFetchModule.m31805a(i);
        }
        BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
        if (baseLoadMoreModule != null) {
            baseLoadMoreModule.m31830a(i);
        }
        switch (holder.getItemViewType()) {
            case 268435729:
            case 268436275:
            case 268436821:
                return;
            case 268436002:
                BaseLoadMoreModule baseLoadMoreModule2 = this.f12437y;
                if (baseLoadMoreModule2 != null) {
                    baseLoadMoreModule2.m31814d().m31854a(holder, i, baseLoadMoreModule2.m31816c());
                    return;
                }
                return;
            default:
                mo9178a((BaseQuickAdapter<T, VH>) holder, (VH) m31955h(i - m31946o()));
                return;
        }
    }

    /* renamed from: a */
    public void m32000a(@NotNull View v, int i) {
        Intrinsics.m3921d(v, "v");
        OnItemChildClickListener onItemChildClickListener = this.f12433u;
        if (onItemChildClickListener != null) {
            onItemChildClickListener.mo31866a(this, v, i);
        }
    }

    @NotNull
    /* renamed from: a */
    public VH m32001a(@NotNull View view) {
        VH vh;
        Intrinsics.m3921d(view, "view");
        Class<?> cls = null;
        for (Class<?> cls2 = getClass(); cls == null && cls2 != null; cls2 = cls2.getSuperclass()) {
            cls = m31988a(cls2);
        }
        if (cls == null) {
            vh = (VH) new BaseViewHolder(view);
        } else {
            vh = m31987a(cls, view);
        }
        return vh != null ? vh : (VH) new BaseViewHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public void mo31979b(@NotNull RecyclerView recyclerView) {
        Intrinsics.m3921d(recyclerView, "recyclerView");
        super.mo31979b(recyclerView);
        this.f12412B = null;
    }

    /* renamed from: b */
    public boolean m31982b(@NotNull View v, int i) {
        Intrinsics.m3921d(v, "v");
        OnItemChildLongClickListener onItemChildLongClickListener = this.f12434v;
        if (onItemChildLongClickListener != null) {
            return onItemChildLongClickListener.m31865a(this, v, i);
        }
        return false;
    }

    @JvmOverloads
    /* renamed from: b */
    public final int m31981b(@NotNull View view, int i, int i2) {
        int q;
        RecyclerView.LayoutParams layoutParams;
        Intrinsics.m3921d(view, "view");
        if (this.f12426n == null) {
            this.f12426n = new LinearLayout(view.getContext());
            LinearLayout linearLayout = this.f12426n;
            if (linearLayout != null) {
                linearLayout.setOrientation(i2);
                LinearLayout linearLayout2 = this.f12426n;
                if (linearLayout2 != null) {
                    if (i2 == 1) {
                        layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    } else {
                        layoutParams = new RecyclerView.LayoutParams(-2, -1);
                    }
                    linearLayout2.setLayoutParams(layoutParams);
                } else {
                    Intrinsics.m3918f("mHeaderLayout");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("mHeaderLayout");
                throw null;
            }
        }
        LinearLayout linearLayout3 = this.f12426n;
        if (linearLayout3 != null) {
            int childCount = linearLayout3.getChildCount();
            if (i < 0 || i > childCount) {
                i = childCount;
            }
            LinearLayout linearLayout4 = this.f12426n;
            if (linearLayout4 != null) {
                linearLayout4.addView(view, i);
                LinearLayout linearLayout5 = this.f12426n;
                if (linearLayout5 != null) {
                    if (linearLayout5.getChildCount() == 1 && (q = m31944q()) != -1) {
                        m37427d(q);
                    }
                    return i;
                }
                Intrinsics.m3918f("mHeaderLayout");
                throw null;
            }
            Intrinsics.m3918f("mHeaderLayout");
            throw null;
        }
        Intrinsics.m3918f("mHeaderLayout");
        throw null;
    }

    /* renamed from: a */
    public final Class<?> m31988a(Class<?> cls) {
        try {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (!(genericSuperclass instanceof ParameterizedType)) {
                return null;
            }
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            Intrinsics.m3932a((Object) actualTypeArguments, "type.actualTypeArguments");
            for (Type type : actualTypeArguments) {
                if (type instanceof Class) {
                    if (BaseViewHolder.class.isAssignableFrom((Class) type)) {
                        return (Class) type;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    Intrinsics.m3932a((Object) rawType, "temp.rawType");
                    if ((rawType instanceof Class) && BaseViewHolder.class.isAssignableFrom((Class) rawType)) {
                        return (Class) rawType;
                    }
                } else {
                    continue;
                }
            }
            return null;
        } catch (TypeNotPresentException e) {
            e.printStackTrace();
            return null;
        } catch (GenericSignatureFormatError e2) {
            e2.printStackTrace();
            return null;
        } catch (MalformedParameterizedTypeException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m31977b(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m31972c(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setHeaderView");
    }

    /* renamed from: a */
    public final VH m31987a(Class<?> cls, View view) {
        try {
            if (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(View.class);
                Intrinsics.m3932a((Object) declaredConstructor, "z.getDeclaredConstructor(View::class.java)");
                declaredConstructor.setAccessible(true);
                Object newInstance = declaredConstructor.newInstance(view);
                if (newInstance != null) {
                    return (VH) newInstance;
                }
                throw new TypeCastException("null cannot be cast to non-null type VH");
            }
            Constructor<?> declaredConstructor2 = cls.getDeclaredConstructor(getClass(), View.class);
            Intrinsics.m3932a((Object) declaredConstructor2, "z.getDeclaredConstructor…aClass, View::class.java)");
            declaredConstructor2.setAccessible(true);
            Object newInstance2 = declaredConstructor2.newInstance(this, view);
            if (newInstance2 != null) {
                return (VH) newInstance2;
            }
            throw new TypeCastException("null cannot be cast to non-null type VH");
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return null;
        } catch (InstantiationException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchMethodException e3) {
            e3.printStackTrace();
            return null;
        } catch (InvocationTargetException e4) {
            e4.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public final void m31983b(@NotNull View emptyView) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.m3921d(emptyView, "emptyView");
        int b = mo8888b();
        int i = 0;
        if (this.f12428p == null) {
            this.f12428p = new FrameLayout(emptyView.getContext());
            FrameLayout frameLayout = this.f12428p;
            if (frameLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = emptyView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams = new ViewGroup.LayoutParams(layoutParams2.width, layoutParams2.height);
                } else {
                    layoutParams = new ViewGroup.LayoutParams(-1, -1);
                }
                frameLayout.setLayoutParams(layoutParams);
                z = true;
            } else {
                Intrinsics.m3918f("mEmptyLayout");
                throw null;
            }
        } else {
            ViewGroup.LayoutParams layoutParams3 = emptyView.getLayoutParams();
            if (layoutParams3 != null) {
                FrameLayout frameLayout2 = this.f12428p;
                if (frameLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
                    layoutParams4.width = layoutParams3.width;
                    layoutParams4.height = layoutParams3.height;
                    FrameLayout frameLayout3 = this.f12428p;
                    if (frameLayout3 != null) {
                        frameLayout3.setLayoutParams(layoutParams4);
                    } else {
                        Intrinsics.m3918f("mEmptyLayout");
                        throw null;
                    }
                } else {
                    Intrinsics.m3918f("mEmptyLayout");
                    throw null;
                }
            }
            z = false;
        }
        FrameLayout frameLayout4 = this.f12428p;
        if (frameLayout4 != null) {
            frameLayout4.removeAllViews();
            FrameLayout frameLayout5 = this.f12428p;
            if (frameLayout5 != null) {
                frameLayout5.addView(emptyView);
                this.f12419g = true;
                if (z && m31936y()) {
                    if (this.f12417e && m32003A()) {
                        i = 1;
                    }
                    if (mo8888b() > b) {
                        m37427d(i);
                    } else {
                        m37425e();
                    }
                }
            } else {
                Intrinsics.m3918f("mEmptyLayout");
                throw null;
            }
        } else {
            Intrinsics.m3918f("mEmptyLayout");
            throw null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m31995a(BaseQuickAdapter baseQuickAdapter, View view, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = -1;
            }
            if ((i3 & 4) != 0) {
                i2 = 1;
            }
            return baseQuickAdapter.m31999a(view, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooterView");
    }

    @JvmOverloads
    /* renamed from: a */
    public final int m31999a(@NotNull View view, int i, int i2) {
        int n;
        RecyclerView.LayoutParams layoutParams;
        Intrinsics.m3921d(view, "view");
        if (this.f12427o == null) {
            this.f12427o = new LinearLayout(view.getContext());
            LinearLayout linearLayout = this.f12427o;
            if (linearLayout != null) {
                linearLayout.setOrientation(i2);
                LinearLayout linearLayout2 = this.f12427o;
                if (linearLayout2 != null) {
                    if (i2 == 1) {
                        layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    } else {
                        layoutParams = new RecyclerView.LayoutParams(-2, -1);
                    }
                    linearLayout2.setLayoutParams(layoutParams);
                } else {
                    Intrinsics.m3918f("mFooterLayout");
                    throw null;
                }
            } else {
                Intrinsics.m3918f("mFooterLayout");
                throw null;
            }
        }
        LinearLayout linearLayout3 = this.f12427o;
        if (linearLayout3 != null) {
            int childCount = linearLayout3.getChildCount();
            if (i < 0 || i > childCount) {
                i = childCount;
            }
            LinearLayout linearLayout4 = this.f12427o;
            if (linearLayout4 != null) {
                linearLayout4.addView(view, i);
                LinearLayout linearLayout5 = this.f12427o;
                if (linearLayout5 != null) {
                    if (linearLayout5.getChildCount() == 1 && (n = m31947n()) != -1) {
                        m37427d(n);
                    }
                    return i;
                }
                Intrinsics.m3918f("mFooterLayout");
                throw null;
            }
            Intrinsics.m3918f("mFooterLayout");
            throw null;
        }
        Intrinsics.m3918f("mFooterLayout");
        throw null;
    }

    /* renamed from: b */
    public void m31976b(@Nullable Collection<? extends T> collection) {
        List<T> list = this.f12416d;
        boolean z = false;
        if (collection != list) {
            list.clear();
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                this.f12416d.addAll(collection);
            }
        } else {
            if (collection == null || collection.isEmpty()) {
                z = true;
            }
            if (!z) {
                ArrayList arrayList = new ArrayList(collection);
                this.f12416d.clear();
                this.f12416d.addAll(arrayList);
            } else {
                this.f12416d.clear();
            }
        }
        BaseLoadMoreModule baseLoadMoreModule = this.f12437y;
        if (baseLoadMoreModule != null) {
            baseLoadMoreModule.m31806l();
        }
        this.f12429q = -1;
        m37425e();
        BaseLoadMoreModule baseLoadMoreModule2 = this.f12437y;
        if (baseLoadMoreModule2 != null) {
            baseLoadMoreModule2.m31831a();
        }
    }

    /* renamed from: a */
    public void m32002a(@NotNull Animator anim, int i) {
        Intrinsics.m3921d(anim, "anim");
        anim.start();
    }

    /* renamed from: a */
    public void m31986a(@NonNull @NotNull Collection<? extends T> newData) {
        Intrinsics.m3921d(newData, "newData");
        this.f12416d.addAll(newData);
        m37429c((this.f12416d.size() - newData.size()) + m31946o(), newData.size());
        m31962f(newData.size());
    }

    /* renamed from: a */
    public final void m31998a(@NotNull DiffUtil.ItemCallback<T> diffCallback) {
        Intrinsics.m3921d(diffCallback, "diffCallback");
        m31994a(new BrvahAsyncDifferConfig.Builder(diffCallback).m31890a());
    }

    /* renamed from: a */
    public final void m31994a(@NotNull BrvahAsyncDifferConfig<T> config) {
        Intrinsics.m3921d(config, "config");
        this.f12425m = new BrvahAsyncDiffer<>(this, config);
    }

    /* renamed from: a */
    public void m31992a(@Nullable OnItemClickListener onItemClickListener) {
        this.f12431s = onItemClickListener;
    }

    /* renamed from: a */
    public void m31993a(@Nullable OnItemChildClickListener onItemChildClickListener) {
        this.f12433u = onItemChildClickListener;
    }
}
