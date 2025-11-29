package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.p007os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.C0521R;
import androidx.recyclerview.widget.AdapterHelper;
import androidx.recyclerview.widget.ChildHelper;
import androidx.recyclerview.widget.GapWorker;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import androidx.recyclerview.widget.ViewBoundsCheck;
import androidx.recyclerview.widget.ViewInfoStore;
import com.lody.virtual.remote.InstalledAppInfo;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {

    /* renamed from: a */
    public static final int[] f5261a = {16843830};

    /* renamed from: b */
    public static final boolean f5262b;

    /* renamed from: c */
    public static final boolean f5263c;

    /* renamed from: d */
    public static final boolean f5264d;

    /* renamed from: e */
    public static final boolean f5265e;

    /* renamed from: f */
    public static final boolean f5266f;

    /* renamed from: g */
    public static final boolean f5267g;

    /* renamed from: h */
    public static final Class<?>[] f5268h;

    /* renamed from: i */
    public static final Interpolator f5269i;

    /* renamed from: A */
    public boolean f5270A;

    /* renamed from: Aa */
    public NestedScrollingChildHelper f5271Aa;

    /* renamed from: B */
    public boolean f5272B;

    /* renamed from: Ba */
    public final int[] f5273Ba;

    /* renamed from: C */
    public boolean f5274C;

    /* renamed from: Ca */
    public final int[] f5275Ca;
    @VisibleForTesting

    /* renamed from: D */
    public boolean f5276D;

    /* renamed from: Da */
    public final int[] f5277Da;

    /* renamed from: E */
    public int f5278E;
    @VisibleForTesting

    /* renamed from: Ea */
    public final List<ViewHolder> f5279Ea;

    /* renamed from: F */
    public boolean f5280F;

    /* renamed from: Fa */
    public Runnable f5281Fa;

    /* renamed from: G */
    public boolean f5282G;

    /* renamed from: Ga */
    public final ViewInfoStore.ProcessCallback f5283Ga;

    /* renamed from: H */
    public boolean f5284H;

    /* renamed from: I */
    public int f5285I;

    /* renamed from: J */
    public boolean f5286J;

    /* renamed from: K */
    public final AccessibilityManager f5287K;

    /* renamed from: L */
    public List<OnChildAttachStateChangeListener> f5288L;

    /* renamed from: M */
    public boolean f5289M;

    /* renamed from: N */
    public boolean f5290N;

    /* renamed from: O */
    public int f5291O;

    /* renamed from: P */
    public int f5292P;
    @NonNull

    /* renamed from: Q */
    public EdgeEffectFactory f5293Q;

    /* renamed from: R */
    public EdgeEffect f5294R;

    /* renamed from: S */
    public EdgeEffect f5295S;

    /* renamed from: T */
    public EdgeEffect f5296T;

    /* renamed from: U */
    public EdgeEffect f5297U;

    /* renamed from: V */
    public ItemAnimator f5298V;

    /* renamed from: W */
    public int f5299W;

    /* renamed from: aa */
    public int f5300aa;

    /* renamed from: ba */
    public VelocityTracker f5301ba;

    /* renamed from: ca */
    public int f5302ca;

    /* renamed from: da */
    public int f5303da;

    /* renamed from: ea */
    public int f5304ea;

    /* renamed from: fa */
    public int f5305fa;

    /* renamed from: ga */
    public int f5306ga;

    /* renamed from: ha */
    public OnFlingListener f5307ha;

    /* renamed from: ia */
    public final int f5308ia;

    /* renamed from: j */
    public final RecyclerViewDataObserver f5309j;

    /* renamed from: ja */
    public final int f5310ja;

    /* renamed from: k */
    public final Recycler f5311k;

    /* renamed from: ka */
    public float f5312ka;

    /* renamed from: l */
    public SavedState f5313l;

    /* renamed from: la */
    public float f5314la;

    /* renamed from: m */
    public AdapterHelper f5315m;

    /* renamed from: ma */
    public boolean f5316ma;

    /* renamed from: n */
    public ChildHelper f5317n;

    /* renamed from: na */
    public final ViewFlinger f5318na;

    /* renamed from: o */
    public final ViewInfoStore f5319o;

    /* renamed from: oa */
    public GapWorker f5320oa;

    /* renamed from: p */
    public boolean f5321p;

    /* renamed from: pa */
    public GapWorker.LayoutPrefetchRegistryImpl f5322pa;

    /* renamed from: q */
    public final Runnable f5323q;

    /* renamed from: qa */
    public final State f5324qa;

    /* renamed from: r */
    public final Rect f5325r;

    /* renamed from: ra */
    public OnScrollListener f5326ra;

    /* renamed from: s */
    public final Rect f5327s;

    /* renamed from: sa */
    public List<OnScrollListener> f5328sa;

    /* renamed from: t */
    public final RectF f5329t;

    /* renamed from: ta */
    public boolean f5330ta;

    /* renamed from: u */
    public Adapter f5331u;

    /* renamed from: ua */
    public boolean f5332ua;
    @VisibleForTesting

    /* renamed from: v */
    public LayoutManager f5333v;

    /* renamed from: va */
    public ItemAnimator.ItemAnimatorListener f5334va;

    /* renamed from: w */
    public RecyclerListener f5335w;

    /* renamed from: wa */
    public boolean f5336wa;

    /* renamed from: x */
    public final ArrayList<ItemDecoration> f5337x;

    /* renamed from: xa */
    public RecyclerViewAccessibilityDelegate f5338xa;

    /* renamed from: y */
    public final ArrayList<OnItemTouchListener> f5339y;

    /* renamed from: ya */
    public ChildDrawingOrderCallback f5340ya;

    /* renamed from: z */
    public OnItemTouchListener f5341z;

    /* renamed from: za */
    public final int[] f5342za;

    /* loaded from: classes.dex */
    public static abstract class Adapter<VH extends ViewHolder> {

        /* renamed from: a */
        public final AdapterDataObservable f5343a = new AdapterDataObservable();

        /* renamed from: b */
        public boolean f5344b = false;

        /* renamed from: a */
        public long mo20548a(int i) {
            return -1L;
        }

        /* renamed from: a */
        public void mo31930a(@NonNull VH vh, int i, @NonNull List<Object> list) {
            mo8886b((Adapter<VH>) vh, i);
        }

        /* renamed from: a */
        public void mo31997a(@NonNull RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public boolean mo32028a(@NonNull VH vh) {
            return false;
        }

        /* renamed from: b */
        public abstract int mo8888b();

        /* renamed from: b */
        public int mo20543b(int i) {
            return 0;
        }

        @NonNull
        /* renamed from: b */
        public abstract VH mo8887b(@NonNull ViewGroup viewGroup, int i);

        /* renamed from: b */
        public void m37432b(@NonNull AdapterDataObserver adapterDataObserver) {
            this.f5343a.unregisterObserver(adapterDataObserver);
        }

        /* renamed from: b */
        public void mo31980b(@NonNull VH vh) {
        }

        /* renamed from: b */
        public abstract void mo8886b(@NonNull VH vh, int i);

        /* renamed from: b */
        public void mo31979b(@NonNull RecyclerView recyclerView) {
        }

        /* renamed from: c */
        public void mo32007c(@NonNull VH vh) {
        }

        /* renamed from: c */
        public final boolean m37431c() {
            return this.f5343a.m37423a();
        }

        /* renamed from: d */
        public void mo20541d(@NonNull VH vh) {
        }

        /* renamed from: d */
        public final boolean m37428d() {
            return this.f5344b;
        }

        /* renamed from: e */
        public final void m37425e() {
            this.f5343a.m37420b();
        }

        @NonNull
        /* renamed from: a */
        public final VH m37437a(@NonNull ViewGroup viewGroup, int i) {
            try {
                TraceCompat.m39886a("RV CreateView");
                VH b = mo8887b(viewGroup, i);
                if (b.itemView.getParent() == null) {
                    b.mItemViewType = i;
                    return b;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                TraceCompat.m39887a();
            }
        }

        /* renamed from: b */
        public final void m37433b(int i, int i2) {
            this.f5343a.m37419b(i, i2);
        }

        /* renamed from: c */
        public final void m37430c(int i) {
            this.f5343a.m37419b(i, 1);
        }

        /* renamed from: d */
        public final void m37427d(int i) {
            this.f5343a.m37418c(i, 1);
        }

        /* renamed from: e */
        public final void m37424e(int i) {
            this.f5343a.m37417d(i, 1);
        }

        /* renamed from: c */
        public final void m37429c(int i, int i2) {
            this.f5343a.m37418c(i, i2);
        }

        /* renamed from: d */
        public final void m37426d(int i, int i2) {
            this.f5343a.m37417d(i, i2);
        }

        /* renamed from: a */
        public final void m37435a(@NonNull VH vh, int i) {
            vh.mPosition = i;
            if (m37428d()) {
                vh.mItemId = mo20548a(i);
            }
            vh.setFlags(1, 519);
            TraceCompat.m39886a("RV OnBindView");
            mo31930a((Adapter<VH>) vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).f5379c = true;
            }
            TraceCompat.m39887a();
        }

        /* renamed from: a */
        public void m37434a(boolean z) {
            if (!m37431c()) {
                this.f5344b = z;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        /* renamed from: a */
        public void m37436a(@NonNull AdapterDataObserver adapterDataObserver) {
            this.f5343a.registerObserver(adapterDataObserver);
        }

        /* renamed from: a */
        public final void m37438a(int i, int i2, @Nullable Object obj) {
            this.f5343a.m37421a(i, i2, obj);
        }

        /* renamed from: a */
        public final void m37439a(int i, int i2) {
            this.f5343a.m37422a(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        /* renamed from: a */
        public boolean m37423a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m37420b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo8833a();
            }
        }

        /* renamed from: c */
        public void m37418c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo8829b(i, i2);
            }
        }

        /* renamed from: d */
        public void m37417d(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo8828c(i, i2);
            }
        }

        /* renamed from: a */
        public void m37421a(int i, int i2, @Nullable Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo8830a(i, i2, obj);
            }
        }

        /* renamed from: b */
        public void m37419b(int i, int i2) {
            m37421a(i, i2, null);
        }

        /* renamed from: a */
        public void m37422a(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).mo8831a(i, i2, 1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class AdapterDataObserver {
        /* renamed from: a */
        public void mo8833a() {
        }

        /* renamed from: a */
        public void mo8832a(int i, int i2) {
        }

        /* renamed from: a */
        public void mo8831a(int i, int i2, int i3) {
        }

        /* renamed from: a */
        public void mo8830a(int i, int i2, @Nullable Object obj) {
            mo8832a(i, i2);
        }

        /* renamed from: b */
        public void mo8829b(int i, int i2) {
        }

        /* renamed from: c */
        public void mo8828c(int i, int i2) {
        }
    }

    /* loaded from: classes.dex */
    public interface ChildDrawingOrderCallback {
        /* renamed from: a */
        int mo37416a(int i, int i2);
    }

    /* loaded from: classes.dex */
    public static class EdgeEffectFactory {

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface EdgeDirection {
        }

        @NonNull
        /* renamed from: a */
        public EdgeEffect m37415a(@NonNull RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ItemAnimator {

        /* renamed from: a */
        public ItemAnimatorListener f5345a = null;

        /* renamed from: b */
        public ArrayList<ItemAnimatorFinishedListener> f5346b = new ArrayList<>();

        /* renamed from: c */
        public long f5347c = 120;

        /* renamed from: d */
        public long f5348d = 120;

        /* renamed from: e */
        public long f5349e = 250;

        /* renamed from: f */
        public long f5350f = 250;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface AdapterChanges {
        }

        /* loaded from: classes.dex */
        public interface ItemAnimatorFinishedListener {
            /* renamed from: a */
            void m37396a();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface ItemAnimatorListener {
            /* renamed from: a */
            void mo37393a(@NonNull ViewHolder viewHolder);
        }

        /* loaded from: classes.dex */
        public static class ItemHolderInfo {

            /* renamed from: a */
            public int f5351a;

            /* renamed from: b */
            public int f5352b;

            /* renamed from: c */
            public int f5353c;

            /* renamed from: d */
            public int f5354d;

            @NonNull
            /* renamed from: a */
            public ItemHolderInfo m37395a(@NonNull ViewHolder viewHolder) {
                return m37394a(viewHolder, 0);
            }

            @NonNull
            /* renamed from: a */
            public ItemHolderInfo m37394a(@NonNull ViewHolder viewHolder, int i) {
                View view = viewHolder.itemView;
                this.f5351a = view.getLeft();
                this.f5352b = view.getTop();
                this.f5353c = view.getRight();
                this.f5354d = view.getBottom();
                return this;
            }
        }

        /* renamed from: a */
        public void m37412a(ItemAnimatorListener itemAnimatorListener) {
            this.f5345a = itemAnimatorListener;
        }

        /* renamed from: a */
        public abstract boolean mo37179a(@NonNull ViewHolder viewHolder, @Nullable ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        /* renamed from: a */
        public abstract boolean mo37177a(@NonNull ViewHolder viewHolder, @NonNull ViewHolder viewHolder2, @NonNull ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        /* renamed from: b */
        public abstract void mo37407b();

        /* renamed from: b */
        public boolean mo37175b(@NonNull ViewHolder viewHolder) {
            return true;
        }

        /* renamed from: b */
        public abstract boolean mo37174b(@NonNull ViewHolder viewHolder, @NonNull ItemHolderInfo itemHolderInfo, @Nullable ItemHolderInfo itemHolderInfo2);

        /* renamed from: c */
        public long m37406c() {
            return this.f5347c;
        }

        /* renamed from: c */
        public abstract boolean mo37172c(@NonNull ViewHolder viewHolder, @NonNull ItemHolderInfo itemHolderInfo, @NonNull ItemHolderInfo itemHolderInfo2);

        /* renamed from: d */
        public long m37404d() {
            return this.f5350f;
        }

        /* renamed from: d */
        public abstract void mo37403d(@NonNull ViewHolder viewHolder);

        /* renamed from: e */
        public long m37402e() {
            return this.f5349e;
        }

        /* renamed from: e */
        public void m37401e(@NonNull ViewHolder viewHolder) {
        }

        /* renamed from: f */
        public long m37400f() {
            return this.f5348d;
        }

        /* renamed from: g */
        public abstract boolean mo37399g();

        @NonNull
        /* renamed from: h */
        public ItemHolderInfo m37398h() {
            return new ItemHolderInfo();
        }

        /* renamed from: i */
        public abstract void mo37397i();

        @NonNull
        /* renamed from: a */
        public ItemHolderInfo m37410a(@NonNull State state, @NonNull ViewHolder viewHolder, int i, @NonNull List<Object> list) {
            return m37398h().m37395a(viewHolder);
        }

        /* renamed from: c */
        public final void m37405c(@NonNull ViewHolder viewHolder) {
            m37401e(viewHolder);
            ItemAnimatorListener itemAnimatorListener = this.f5345a;
            if (itemAnimatorListener != null) {
                itemAnimatorListener.mo37393a(viewHolder);
            }
        }

        @NonNull
        /* renamed from: a */
        public ItemHolderInfo m37411a(@NonNull State state, @NonNull ViewHolder viewHolder) {
            return m37398h().m37395a(viewHolder);
        }

        /* renamed from: a */
        public static int m37409a(ViewHolder viewHolder) {
            int i = viewHolder.mFlags & 14;
            if (viewHolder.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = viewHolder.getOldPosition();
            int adapterPosition = viewHolder.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | 2048;
        }

        /* renamed from: a */
        public final boolean m37413a(@Nullable ItemAnimatorFinishedListener itemAnimatorFinishedListener) {
            boolean g = mo37399g();
            if (itemAnimatorFinishedListener != null) {
                if (!g) {
                    itemAnimatorFinishedListener.m37396a();
                } else {
                    this.f5346b.add(itemAnimatorFinishedListener);
                }
            }
            return g;
        }

        /* renamed from: a */
        public boolean mo37408a(@NonNull ViewHolder viewHolder, @NonNull List<Object> list) {
            return mo37175b(viewHolder);
        }

        /* renamed from: a */
        public final void m37414a() {
            int size = this.f5346b.size();
            for (int i = 0; i < size; i++) {
                this.f5346b.get(i).m37396a();
            }
            this.f5346b.clear();
        }
    }

    /* loaded from: classes.dex */
    private class ItemAnimatorRestoreListener implements ItemAnimator.ItemAnimatorListener {
        public ItemAnimatorRestoreListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorListener
        /* renamed from: a */
        public void mo37393a(ViewHolder viewHolder) {
            viewHolder.setIsRecyclable(true);
            if (viewHolder.mShadowedHolder != null && viewHolder.mShadowingHolder == null) {
                viewHolder.mShadowedHolder = null;
            }
            viewHolder.mShadowingHolder = null;
            if (!viewHolder.shouldBeKeptAsChild() && !RecyclerView.this.m37472n(viewHolder.itemView) && viewHolder.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(viewHolder.itemView, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ItemDecoration {
        @Deprecated
        /* renamed from: a */
        public void m37392a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public void mo14724a(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull State state) {
            m37392a(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: b */
        public void m37390b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        /* renamed from: b */
        public void mo14722b(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull State state) {
            m37390b(canvas, recyclerView);
        }

        @Deprecated
        /* renamed from: a */
        public void m37391a(@NonNull Rect rect, int i, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* renamed from: a */
        public void mo8803a(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull State state) {
            m37391a(rect, ((LayoutParams) view.getLayoutParams()).m37289a(), recyclerView);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class LayoutManager {

        /* renamed from: a */
        public ChildHelper f5355a;

        /* renamed from: b */
        public RecyclerView f5356b;
        @Nullable

        /* renamed from: g */
        public SmoothScroller f5361g;

        /* renamed from: m */
        public int f5367m;

        /* renamed from: n */
        public boolean f5368n;

        /* renamed from: o */
        public int f5369o;

        /* renamed from: p */
        public int f5370p;

        /* renamed from: q */
        public int f5371q;

        /* renamed from: r */
        public int f5372r;

        /* renamed from: c */
        public final ViewBoundsCheck.Callback f5357c = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.1
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public View mo36977a(int i) {
                return LayoutManager.this.m37330d(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: b */
            public int mo36975b() {
                return LayoutManager.this.m37297r() - LayoutManager.this.m37299p();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public int mo36978a() {
                return LayoutManager.this.m37301o();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: b */
            public int mo36974b(View view) {
                return LayoutManager.this.m37312i(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public int mo36976a(View view) {
                return LayoutManager.this.m37320f(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
            }
        };

        /* renamed from: d */
        public final ViewBoundsCheck.Callback f5358d = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.2
            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public View mo36977a(int i) {
                return LayoutManager.this.m37330d(i);
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: b */
            public int mo36975b() {
                return LayoutManager.this.m37316h() - LayoutManager.this.m37303n();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public int mo36978a() {
                return LayoutManager.this.m37298q();
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: a */
            public int mo36976a(View view) {
                return LayoutManager.this.m37310j(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
            /* renamed from: b */
            public int mo36974b(View view) {
                return LayoutManager.this.m37323e(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
            }
        };

        /* renamed from: e */
        public ViewBoundsCheck f5359e = new ViewBoundsCheck(this.f5357c);

        /* renamed from: f */
        public ViewBoundsCheck f5360f = new ViewBoundsCheck(this.f5358d);

        /* renamed from: h */
        public boolean f5362h = false;

        /* renamed from: i */
        public boolean f5363i = false;

        /* renamed from: j */
        public boolean f5364j = false;

        /* renamed from: k */
        public boolean f5365k = true;

        /* renamed from: l */
        public boolean f5366l = true;

        /* loaded from: classes.dex */
        public interface LayoutPrefetchRegistry {
            /* renamed from: a */
            void mo37290a(int i, int i2);
        }

        /* loaded from: classes.dex */
        public static class Properties {

            /* renamed from: a */
            public int f5373a;

            /* renamed from: b */
            public int f5374b;

            /* renamed from: c */
            public boolean f5375c;

            /* renamed from: d */
            public boolean f5376d;
        }

        /* renamed from: A */
        public void m37389A() {
            this.f5362h = true;
        }

        /* renamed from: B */
        public boolean mo37388B() {
            return false;
        }

        /* renamed from: C */
        public void m37387C() {
            SmoothScroller smoothScroller = this.f5361g;
            if (smoothScroller != null) {
                smoothScroller.m37212h();
            }
        }

        /* renamed from: D */
        public boolean mo37142D() {
            return false;
        }

        /* renamed from: a */
        public int mo31597a(int i, Recycler recycler, State state) {
            return 0;
        }

        /* renamed from: a */
        public int mo37107a(@NonNull State state) {
            return 0;
        }

        @Nullable
        /* renamed from: a */
        public View mo37120a(@NonNull View view, int i, @NonNull Recycler recycler, @NonNull State state) {
            return null;
        }

        /* renamed from: a */
        public void mo37126a(int i, int i2, State state, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        /* renamed from: a */
        public void mo37381a(int i, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        /* renamed from: a */
        public void mo37123a(Rect rect, int i, int i2) {
            m37338c(m37385a(i, rect.width() + m37301o() + m37299p(), m37305m()), m37385a(i2, rect.height() + m37298q() + m37303n(), m37307l()));
        }

        /* renamed from: a */
        public void mo37122a(Parcelable parcelable) {
        }

        /* renamed from: a */
        public void m37364a(@Nullable Adapter adapter, @Nullable Adapter adapter2) {
        }

        /* renamed from: a */
        public void mo37105a(@NonNull RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* renamed from: a */
        public boolean mo37128a() {
            return false;
        }

        /* renamed from: a */
        public boolean mo37114a(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        /* renamed from: a */
        public boolean m37360a(@NonNull Recycler recycler, @NonNull State state, @NonNull View view, int i, @Nullable Bundle bundle) {
            return false;
        }

        /* renamed from: a */
        public boolean m37351a(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        /* renamed from: b */
        public int mo31596b(int i, Recycler recycler, State state) {
            return 0;
        }

        /* renamed from: b */
        public int mo37092b(@NonNull State state) {
            return 0;
        }

        /* renamed from: b */
        public void m37348b(int i, int i2) {
            this.f5371q = View.MeasureSpec.getSize(i);
            this.f5369o = View.MeasureSpec.getMode(i);
            if (this.f5369o == 0 && !RecyclerView.f5263c) {
                this.f5371q = 0;
            }
            this.f5372r = View.MeasureSpec.getSize(i2);
            this.f5370p = View.MeasureSpec.getMode(i2);
            if (this.f5370p == 0 && !RecyclerView.f5263c) {
                this.f5372r = 0;
            }
        }

        @CallSuper
        /* renamed from: b */
        public void m37340b(RecyclerView recyclerView) {
        }

        /* renamed from: b */
        public void mo37090b(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: b */
        public boolean mo37097b() {
            return false;
        }

        /* renamed from: c */
        public int m37333c(@NonNull Recycler recycler, @NonNull State state) {
            return 0;
        }

        /* renamed from: c */
        public int mo37083c(@NonNull State state) {
            return 0;
        }

        @Nullable
        /* renamed from: c */
        public View m37337c(@NonNull View view) {
            View c;
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null || (c = recyclerView.m37512c(view)) == null || this.f5355a.m37888d(c)) {
                return null;
            }
            return c;
        }

        /* renamed from: c */
        public abstract LayoutParams mo37087c();

        @Deprecated
        /* renamed from: c */
        public void m37332c(RecyclerView recyclerView) {
        }

        /* renamed from: c */
        public void mo37081c(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: d */
        public int m37331d() {
            return -1;
        }

        /* renamed from: d */
        public int mo37078d(@NonNull State state) {
            return 0;
        }

        @Nullable
        /* renamed from: d */
        public View m37327d(@NonNull View view, int i) {
            return null;
        }

        /* renamed from: d */
        public void m37329d(int i, int i2) {
            int e = m37324e();
            if (e == 0) {
                this.f5356b.m37514c(i, i2);
                return;
            }
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MIN_VALUE;
            for (int i7 = 0; i7 < e; i7++) {
                View d = m37330d(i7);
                Rect rect = this.f5356b.f5325r;
                m37335c(d, rect);
                int i8 = rect.left;
                if (i8 < i3) {
                    i3 = i8;
                }
                int i9 = rect.right;
                if (i9 > i5) {
                    i5 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i6) {
                    i6 = i11;
                }
            }
            this.f5356b.f5325r.set(i3, i4, i5, i6);
            mo37123a(this.f5356b.f5325r, i, i2);
        }

        /* renamed from: d */
        public void mo37077d(@NonNull RecyclerView recyclerView) {
        }

        /* renamed from: d */
        public void m37325d(@NonNull RecyclerView recyclerView, int i, int i2) {
        }

        /* renamed from: d */
        public boolean m37326d(@NonNull Recycler recycler, @NonNull State state) {
            return false;
        }

        /* renamed from: e */
        public int mo37074e(@NonNull State state) {
            return 0;
        }

        /* renamed from: e */
        public void mo31595e(Recycler recycler, State state) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* renamed from: f */
        public int mo37072f(@NonNull State state) {
            return 0;
        }

        /* renamed from: f */
        public void m37319f(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f5356b = null;
                this.f5355a = null;
                this.f5371q = 0;
                this.f5372r = 0;
            } else {
                this.f5356b = recyclerView;
                this.f5355a = recyclerView.f5317n;
                this.f5371q = recyclerView.getWidth();
                this.f5372r = recyclerView.getHeight();
            }
            this.f5369o = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
            this.f5370p = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
        }

        @Nullable
        /* renamed from: g */
        public View m37318g() {
            View focusedChild;
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f5355a.m37888d(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* renamed from: g */
        public void mo37071g(int i) {
        }

        /* renamed from: g */
        public void mo37070g(State state) {
        }

        /* renamed from: h */
        public void m37315h(int i) {
            if (m37330d(i) != null) {
                this.f5355a.m37885f(i);
            }
        }

        /* renamed from: i */
        public int m37313i() {
            return this.f5370p;
        }

        /* renamed from: i */
        public void mo37068i(int i) {
        }

        /* renamed from: j */
        public int m37311j() {
            RecyclerView recyclerView = this.f5356b;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo8888b();
            }
            return 0;
        }

        /* renamed from: k */
        public int m37309k() {
            return ViewCompat.m39591r(this.f5356b);
        }

        /* renamed from: l */
        public int m37306l(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).m37289a();
        }

        /* renamed from: m */
        public int m37304m(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f5378b.right;
        }

        @AbstractC0070Px
        /* renamed from: n */
        public int m37303n() {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* renamed from: o */
        public void m37300o(View view) {
            this.f5355a.m37886e(view);
        }

        @AbstractC0070Px
        /* renamed from: p */
        public int m37299p() {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        @AbstractC0070Px
        /* renamed from: q */
        public int m37298q() {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        @AbstractC0070Px
        /* renamed from: r */
        public int m37297r() {
            return this.f5371q;
        }

        /* renamed from: s */
        public int m37296s() {
            return this.f5369o;
        }

        /* renamed from: t */
        public boolean m37295t() {
            int e = m37324e();
            for (int i = 0; i < e; i++) {
                ViewGroup.LayoutParams layoutParams = m37330d(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: u */
        public boolean m37294u() {
            return this.f5363i;
        }

        /* renamed from: v */
        public boolean mo37051v() {
            return this.f5364j;
        }

        /* renamed from: w */
        public final boolean m37293w() {
            return this.f5366l;
        }

        /* renamed from: x */
        public boolean m37292x() {
            SmoothScroller smoothScroller = this.f5361g;
            return smoothScroller != null && smoothScroller.m37215e();
        }

        @Nullable
        /* renamed from: y */
        public Parcelable mo37047y() {
            return null;
        }

        /* renamed from: z */
        public void m37291z() {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* renamed from: e */
        public int m37324e() {
            ChildHelper childHelper = this.f5355a;
            if (childHelper != null) {
                return childHelper.m37901a();
            }
            return 0;
        }

        /* renamed from: i */
        public int m37312i(@NonNull View view) {
            return view.getRight() + m37304m(view);
        }

        /* renamed from: k */
        public int m37308k(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f5378b.left;
        }

        @AbstractC0070Px
        /* renamed from: l */
        public int m37307l() {
            return ViewCompat.m39590s(this.f5356b);
        }

        @AbstractC0070Px
        /* renamed from: m */
        public int m37305m() {
            return ViewCompat.m39589t(this.f5356b);
        }

        /* renamed from: n */
        public int m37302n(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f5378b.top;
        }

        @AbstractC0070Px
        /* renamed from: o */
        public int m37301o() {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* renamed from: e */
        public void mo37076e(@AbstractC0070Px int i) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                recyclerView.m37508d(i);
            }
        }

        @AbstractC0070Px
        /* renamed from: h */
        public int m37316h() {
            return this.f5372r;
        }

        /* renamed from: j */
        public int m37310j(@NonNull View view) {
            return view.getTop() - m37302n(view);
        }

        @Nullable
        /* renamed from: c */
        public View mo37339c(int i) {
            int e = m37324e();
            for (int i2 = 0; i2 < e; i2++) {
                View d = m37330d(i2);
                ViewHolder i3 = RecyclerView.m37484i(d);
                if (i3 != null && i3.getLayoutPosition() == i && !i3.shouldIgnore() && (this.f5356b.f5324qa.m37201d() || !i3.isRemoved())) {
                    return d;
                }
            }
            return null;
        }

        /* renamed from: g */
        public int m37317g(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f5378b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* renamed from: h */
        public int m37314h(@NonNull View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f5378b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* renamed from: e */
        public int m37323e(@NonNull View view) {
            return view.getBottom() + m37328d(view);
        }

        /* renamed from: a */
        public static int m37385a(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* renamed from: e */
        public void m37322e(RecyclerView recyclerView) {
            m37348b(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
        }

        @CallSuper
        /* renamed from: b */
        public void mo37089b(RecyclerView recyclerView, Recycler recycler) {
            m37332c(recyclerView);
        }

        /* renamed from: c */
        public void m37336c(@NonNull View view, int i) {
            m37372a(view, i, (LayoutParams) view.getLayoutParams());
        }

        /* renamed from: a */
        public void mo37100a(String str) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                recyclerView.m37532a(str);
            }
        }

        /* renamed from: b */
        public void m37341b(SmoothScroller smoothScroller) {
            SmoothScroller smoothScroller2 = this.f5361g;
            if (!(smoothScroller2 == null || smoothScroller == smoothScroller2 || !smoothScroller2.m37215e())) {
                this.f5361g.m37212h();
            }
            this.f5361g = smoothScroller;
            this.f5361g.m37222a(this.f5356b, this);
        }

        /* renamed from: c */
        public void m37334c(Recycler recycler) {
            int e = recycler.m37244e();
            for (int i = e - 1; i >= 0; i--) {
                View c = recycler.m37251c(i);
                ViewHolder i2 = RecyclerView.m37484i(c);
                if (!i2.shouldIgnore()) {
                    i2.setIsRecyclable(false);
                    if (i2.isTmpDetached()) {
                        this.f5356b.removeDetachedView(c, false);
                    }
                    ItemAnimator itemAnimator = this.f5356b.f5298V;
                    if (itemAnimator != null) {
                        itemAnimator.mo37403d(i2);
                    }
                    i2.setIsRecyclable(true);
                    recycler.m37266a(c);
                }
            }
            recycler.m37252c();
            if (e > 0) {
                this.f5356b.invalidate();
            }
        }

        /* renamed from: f */
        public boolean m37321f() {
            RecyclerView recyclerView = this.f5356b;
            return recyclerView != null && recyclerView.f5321p;
        }

        /* renamed from: a */
        public void m37357a(RecyclerView recyclerView) {
            this.f5363i = true;
            m37340b(recyclerView);
        }

        @Nullable
        /* renamed from: d */
        public View m37330d(int i) {
            ChildHelper childHelper = this.f5355a;
            if (childHelper != null) {
                return childHelper.m37891c(i);
            }
            return null;
        }

        /* renamed from: f */
        public void mo37073f(@AbstractC0070Px int i) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                recyclerView.m37503e(i);
            }
        }

        /* renamed from: d */
        public int m37328d(@NonNull View view) {
            return ((LayoutParams) view.getLayoutParams()).f5378b.bottom;
        }

        /* renamed from: a */
        public void m37353a(RecyclerView recyclerView, Recycler recycler) {
            this.f5363i = false;
            mo37089b(recyclerView, recycler);
        }

        /* renamed from: f */
        public int m37320f(@NonNull View view) {
            return view.getLeft() - m37308k(view);
        }

        /* renamed from: b */
        public void m37346b(View view) {
            m37345b(view, -1);
        }

        /* renamed from: a */
        public boolean m37350a(Runnable runnable) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* renamed from: b */
        public void m37345b(View view, int i) {
            m37371a(view, i, false);
        }

        /* renamed from: b */
        public void m37349b(int i) {
            m37382a(i, m37330d(i));
        }

        /* renamed from: a */
        public LayoutParams mo37117a(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new LayoutParams(layoutParams);
        }

        /* renamed from: b */
        public boolean m37344b(View view, int i, int i2, LayoutParams layoutParams) {
            return !this.f5365k || !m37347b(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) || !m37347b(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height);
        }

        /* renamed from: b */
        public static boolean m37347b(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        /* renamed from: a */
        public LayoutParams mo37124a(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        /* renamed from: b */
        public final int[] m37343b(View view, Rect rect) {
            int[] iArr = new int[2];
            int o = m37301o();
            int q = m37298q();
            int r = m37297r() - m37299p();
            int h = m37316h() - m37303n();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i = left - o;
            int min = Math.min(0, i);
            int i2 = top - q;
            int min2 = Math.min(0, i2);
            int i3 = width - r;
            int max = Math.max(0, i3);
            int max2 = Math.max(0, height - h);
            if (m37309k() != 1) {
                if (min == 0) {
                    min = Math.min(i, max);
                }
                max = min;
            } else if (max == 0) {
                max = Math.max(min, i3);
            }
            if (min2 == 0) {
                min2 = Math.min(i2, max2);
            }
            iArr[0] = max;
            iArr[1] = min2;
            return iArr;
        }

        /* renamed from: c */
        public void m37335c(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.m37524b(view, rect);
        }

        /* renamed from: a */
        public void mo20905a(RecyclerView recyclerView, State state, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* renamed from: c */
        public void m37338c(int i, int i2) {
            this.f5356b.setMeasuredDimension(i, i2);
        }

        /* renamed from: a */
        public void m37378a(View view) {
            m37377a(view, -1);
        }

        /* renamed from: a */
        public void m37377a(View view, int i) {
            m37371a(view, i, true);
        }

        /* renamed from: a */
        public final void m37371a(View view, int i, boolean z) {
            ViewHolder i2 = RecyclerView.m37484i(view);
            if (z || i2.isRemoved()) {
                this.f5356b.f5319o.m36970a(i2);
            } else {
                this.f5356b.f5319o.m36958g(i2);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (i2.wasReturnedFromScrap() || i2.isScrap()) {
                if (i2.isScrap()) {
                    i2.unScrap();
                } else {
                    i2.clearReturnedFromScrapFlag();
                }
                this.f5355a.m37898a(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f5356b) {
                int c = this.f5355a.m37890c(view);
                if (i == -1) {
                    i = this.f5355a.m37901a();
                }
                if (c == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f5356b.indexOfChild(view) + this.f5356b.m37473n());
                } else if (c != i) {
                    this.f5356b.f5333v.m37386a(c, i);
                }
            } else {
                this.f5355a.m37897a(view, i, false);
                layoutParams.f5379c = true;
                SmoothScroller smoothScroller = this.f5361g;
                if (smoothScroller != null && smoothScroller.m37215e()) {
                    this.f5361g.m37219b(view);
                }
            }
            if (layoutParams.f5380d) {
                i2.itemView.invalidate();
                layoutParams.f5380d = false;
            }
        }

        /* renamed from: b */
        public void m37342b(@NonNull Recycler recycler) {
            for (int e = m37324e() - 1; e >= 0; e--) {
                if (!RecyclerView.m37484i(m37330d(e)).shouldIgnore()) {
                    m37380a(e, recycler);
                }
            }
        }

        /* renamed from: b */
        public int mo37094b(@NonNull Recycler recycler, @NonNull State state) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null || recyclerView.f5331u == null || !mo37097b()) {
                return 1;
            }
            return this.f5356b.f5331u.mo8888b();
        }

        /* renamed from: a */
        public final void m37382a(int i, @NonNull View view) {
            this.f5355a.m37900a(i);
        }

        /* renamed from: a */
        public void m37372a(@NonNull View view, int i, LayoutParams layoutParams) {
            ViewHolder i2 = RecyclerView.m37484i(view);
            if (i2.isRemoved()) {
                this.f5356b.f5319o.m36970a(i2);
            } else {
                this.f5356b.f5319o.m36958g(i2);
            }
            this.f5355a.m37898a(view, i, layoutParams, i2.isRemoved());
        }

        /* renamed from: a */
        public void m37386a(int i, int i2) {
            View d = m37330d(i);
            if (d != null) {
                m37349b(i);
                m37336c(d, i2);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f5356b.toString());
        }

        /* renamed from: a */
        public void m37368a(@NonNull View view, @NonNull Recycler recycler) {
            m37300o(view);
            recycler.m37254b(view);
        }

        /* renamed from: a */
        public void m37380a(int i, @NonNull Recycler recycler) {
            View d = m37330d(i);
            m37315h(i);
            recycler.m37254b(d);
        }

        /* renamed from: a */
        public void m37363a(@NonNull Recycler recycler) {
            for (int e = m37324e() - 1; e >= 0; e--) {
                m37362a(recycler, e, m37330d(e));
            }
        }

        /* renamed from: a */
        public final void m37362a(Recycler recycler, int i, View view) {
            ViewHolder i2 = RecyclerView.m37484i(view);
            if (!i2.shouldIgnore()) {
                if (!i2.isInvalid() || i2.isRemoved() || this.f5356b.f5331u.m37428d()) {
                    m37349b(i);
                    recycler.m37249c(view);
                    this.f5356b.f5319o.m36961d(i2);
                    return;
                }
                m37315h(i);
                recycler.m37245d(i2);
            }
        }

        /* renamed from: a */
        public boolean m37374a(View view, int i, int i2, LayoutParams layoutParams) {
            return view.isLayoutRequested() || !this.f5365k || !m37347b(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) || !m37347b(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height);
        }

        /* renamed from: a */
        public void m37376a(@NonNull View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect k = this.f5356b.m37478k(view);
            int i3 = i + k.left + k.right;
            int i4 = i2 + k.top + k.bottom;
            int a = m37384a(m37297r(), m37296s(), m37301o() + m37299p() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, mo37128a());
            int a2 = m37384a(m37316h(), m37313i(), m37298q() + m37303n() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, mo37097b());
            if (m37374a(view, a, a2, layoutParams)) {
                view.measure(a, a2);
            }
        }

        /* renamed from: a */
        public static int m37384a(int i, int i2, int i3, int i4, boolean z) {
            int i5;
            int i6 = i - i3;
            int i7 = 0;
            int max = Math.max(0, i6);
            if (z) {
                if (i4 < 0) {
                    if (i4 == -1) {
                        if (i2 == Integer.MIN_VALUE || (i2 != 0 && i2 == 1073741824)) {
                            i5 = max;
                        } else {
                            i2 = 0;
                            i5 = 0;
                        }
                        i7 = i2;
                        max = i5;
                    }
                    max = 0;
                }
                max = i4;
                i7 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
            } else {
                if (i4 < 0) {
                    if (i4 == -1) {
                        i7 = i2;
                    } else {
                        if (i4 == -2) {
                            if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                                i7 = Integer.MIN_VALUE;
                            }
                        }
                        max = 0;
                    }
                }
                max = i4;
                i7 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
            }
            return View.MeasureSpec.makeMeasureSpec(max, i7);
        }

        /* renamed from: a */
        public void m37375a(@NonNull View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f5378b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        /* renamed from: a */
        public void m37367a(@NonNull View view, boolean z, @NonNull Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f5378b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.f5356b == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.f5356b.f5329t;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* renamed from: a */
        public void m37370a(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m37478k(view));
            }
        }

        /* renamed from: a */
        public boolean m37355a(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z) {
            return mo36139a(recyclerView, view, rect, z, false);
        }

        /* renamed from: a */
        public boolean mo36139a(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            int[] b = m37343b(view, rect);
            int i = b[0];
            int i2 = b[1];
            if ((z2 && !m37356a(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.m37482j(i, i2);
            }
            return true;
        }

        /* renamed from: a */
        public boolean m37366a(@NonNull View view, boolean z, boolean z2) {
            boolean z3 = this.f5359e.m36984a(view, 24579) && this.f5360f.m36984a(view, 24579);
            return z ? z3 : !z3;
        }

        /* renamed from: a */
        public final boolean m37356a(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int o = m37301o();
            int q = m37298q();
            int r = m37297r() - m37299p();
            int h = m37316h() - m37303n();
            Rect rect = this.f5356b.f5325r;
            m37335c(focusedChild, rect);
            return rect.left - i < r && rect.right - i > o && rect.top - i2 < h && rect.bottom - i2 > q;
        }

        @Deprecated
        /* renamed from: a */
        public boolean m37354a(@NonNull RecyclerView recyclerView, @NonNull View view, @Nullable View view2) {
            return m37292x() || recyclerView.m37463w();
        }

        /* renamed from: a */
        public boolean m37352a(@NonNull RecyclerView recyclerView, @NonNull State state, @NonNull View view, @Nullable View view2) {
            return m37354a(recyclerView, view, view2);
        }

        /* renamed from: a */
        public void mo37104a(@NonNull RecyclerView recyclerView, int i, int i2, @Nullable Object obj) {
            m37325d(recyclerView, i, i2);
        }

        /* renamed from: a */
        public void m37361a(@NonNull Recycler recycler, @NonNull State state, int i, int i2) {
            this.f5356b.m37514c(i, i2);
        }

        /* renamed from: a */
        public void m37358a(SmoothScroller smoothScroller) {
            if (this.f5361g == smoothScroller) {
                this.f5361g = null;
            }
        }

        /* renamed from: a */
        public void m37365a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            RecyclerView recyclerView = this.f5356b;
            mo36140a(recyclerView.f5311k, recyclerView.f5324qa, accessibilityNodeInfoCompat);
        }

        /* renamed from: a */
        public void mo36140a(@NonNull Recycler recycler, @NonNull State state, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f5356b.canScrollVertically(-1) || this.f5356b.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.m39432a(8192);
                accessibilityNodeInfoCompat.m39365m(true);
            }
            if (this.f5356b.canScrollVertically(1) || this.f5356b.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.m39432a(4096);
                accessibilityNodeInfoCompat.m39365m(true);
            }
            accessibilityNodeInfoCompat.m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(mo37094b(recycler, state), mo37110a(recycler, state), m37326d(recycler, state), m37333c(recycler, state)));
        }

        /* renamed from: a */
        public void mo37116a(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f5356b;
            m37359a(recyclerView.f5311k, recyclerView.f5324qa, accessibilityEvent);
        }

        /* renamed from: a */
        public void m37359a(@NonNull Recycler recycler, @NonNull State state, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z = true;
                if (!recyclerView.canScrollVertically(1) && !this.f5356b.canScrollVertically(-1) && !this.f5356b.canScrollHorizontally(-1) && !this.f5356b.canScrollHorizontally(1)) {
                    z = false;
                }
                accessibilityEvent.setScrollable(z);
                Adapter adapter = this.f5356b.f5331u;
                if (adapter != null) {
                    accessibilityEvent.setItemCount(adapter.mo8888b());
                }
            }
        }

        /* renamed from: a */
        public void m37369a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            ViewHolder i = RecyclerView.m37484i(view);
            if (i != null && !i.isRemoved() && !this.f5355a.m37888d(i.itemView)) {
                RecyclerView recyclerView = this.f5356b;
                mo37109a(recyclerView.f5311k, recyclerView.f5324qa, view, accessibilityNodeInfoCompat);
            }
        }

        /* renamed from: a */
        public void mo37109a(@NonNull Recycler recycler, @NonNull State state, @NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.m39408b(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m39342a(mo37097b() ? m37306l(view) : 0, 1, mo37128a() ? m37306l(view) : 0, 1, false, false));
        }

        /* renamed from: a */
        public int mo37110a(@NonNull Recycler recycler, @NonNull State state) {
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null || recyclerView.f5331u == null || !mo37128a()) {
                return 1;
            }
            return this.f5356b.f5331u.mo8888b();
        }

        /* renamed from: a */
        public boolean m37383a(int i, @Nullable Bundle bundle) {
            RecyclerView recyclerView = this.f5356b;
            return mo36141a(recyclerView.f5311k, recyclerView.f5324qa, i, bundle);
        }

        /* renamed from: a */
        public boolean mo36141a(@NonNull Recycler recycler, @NonNull State state, int i, @Nullable Bundle bundle) {
            int i2;
            int i3;
            int i4;
            int i5;
            RecyclerView recyclerView = this.f5356b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                i4 = recyclerView.canScrollVertically(1) ? (m37316h() - m37298q()) - m37303n() : 0;
                if (this.f5356b.canScrollHorizontally(1)) {
                    i5 = (m37297r() - m37301o()) - m37299p();
                    i2 = i4;
                    i3 = i5;
                }
                i2 = i4;
                i3 = 0;
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                i4 = recyclerView.canScrollVertically(-1) ? -((m37316h() - m37298q()) - m37303n()) : 0;
                if (this.f5356b.canScrollHorizontally(-1)) {
                    i5 = -((m37297r() - m37301o()) - m37299p());
                    i2 = i4;
                    i3 = i5;
                }
                i2 = i4;
                i3 = 0;
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f5356b.m37565a(i3, i2, (Interpolator) null, Integer.MIN_VALUE, true);
            return true;
        }

        /* renamed from: a */
        public boolean m37373a(@NonNull View view, int i, @Nullable Bundle bundle) {
            RecyclerView recyclerView = this.f5356b;
            return m37360a(recyclerView.f5311k, recyclerView.f5324qa, view, i, bundle);
        }

        /* renamed from: a */
        public static Properties m37379a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
            Properties properties = new Properties();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0521R.styleable.RecyclerView, i, i2);
            properties.f5373a = obtainStyledAttributes.getInt(C0521R.styleable.RecyclerView_android_orientation, 1);
            properties.f5374b = obtainStyledAttributes.getInt(C0521R.styleable.RecyclerView_spanCount, 1);
            properties.f5375c = obtainStyledAttributes.getBoolean(C0521R.styleable.RecyclerView_reverseLayout, false);
            properties.f5376d = obtainStyledAttributes.getBoolean(C0521R.styleable.RecyclerView_stackFromEnd, false);
            obtainStyledAttributes.recycle();
            return properties;
        }
    }

    /* loaded from: classes.dex */
    public interface OnChildAttachStateChangeListener {
        /* renamed from: a */
        void mo36148a(@NonNull View view);

        /* renamed from: b */
        void mo36147b(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static abstract class OnFlingListener {
        /* renamed from: a */
        public abstract boolean mo37154a(int i, int i2);
    }

    /* loaded from: classes.dex */
    public interface OnItemTouchListener {
        /* renamed from: a */
        void mo37231a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        /* renamed from: a */
        void mo37230a(boolean z);

        /* renamed from: b */
        boolean mo37229b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);
    }

    /* loaded from: classes.dex */
    public static abstract class OnScrollListener {
        /* renamed from: a */
        public void mo20989a(@NonNull RecyclerView recyclerView, int i) {
        }

        /* renamed from: a */
        public void mo20988a(@NonNull RecyclerView recyclerView, int i, int i2) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* loaded from: classes.dex */
    public final class Recycler {

        /* renamed from: a */
        public final ArrayList<ViewHolder> f5387a = new ArrayList<>();

        /* renamed from: b */
        public ArrayList<ViewHolder> f5388b = null;

        /* renamed from: c */
        public final ArrayList<ViewHolder> f5389c = new ArrayList<>();

        /* renamed from: d */
        public final List<ViewHolder> f5390d = Collections.unmodifiableList(this.f5387a);

        /* renamed from: e */
        public int f5391e = 2;

        /* renamed from: f */
        public int f5392f = 2;

        /* renamed from: g */
        public RecycledViewPool f5393g;

        /* renamed from: h */
        public ViewCacheExtension f5394h;

        public Recycler() {
        }

        /* renamed from: a */
        public void m37273a() {
            this.f5387a.clear();
            m37236i();
        }

        /* renamed from: b */
        public View m37255b(int i, boolean z) {
            return m37268a(i, z, Long.MAX_VALUE).itemView;
        }

        /* renamed from: c */
        public final void m37248c(ViewHolder viewHolder) {
            View view = viewHolder.itemView;
            if (view instanceof ViewGroup) {
                m37265a((ViewGroup) view, false);
            }
        }

        @NonNull
        /* renamed from: d */
        public View m37246d(int i) {
            return m37255b(i, false);
        }

        /* renamed from: e */
        public void m37243e(int i) {
            m37259a(this.f5389c.get(i), true);
            this.f5389c.remove(i);
        }

        /* renamed from: f */
        public void m37240f(int i) {
            this.f5391e = i;
            m37235j();
        }

        /* renamed from: g */
        public void m37238g() {
            int size = this.f5389c.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) this.f5389c.get(i).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f5379c = true;
                }
            }
        }

        /* renamed from: h */
        public void m37237h() {
            int size = this.f5389c.size();
            for (int i = 0; i < size; i++) {
                ViewHolder viewHolder = this.f5389c.get(i);
                if (viewHolder != null) {
                    viewHolder.addFlags(6);
                    viewHolder.addChangePayload(null);
                }
            }
            Adapter adapter = RecyclerView.this.f5331u;
            if (adapter == null || !adapter.m37428d()) {
                m37236i();
            }
        }

        /* renamed from: i */
        public void m37236i() {
            for (int size = this.f5389c.size() - 1; size >= 0; size--) {
                m37243e(size);
            }
            this.f5389c.clear();
            if (RecyclerView.f5265e) {
                RecyclerView.this.f5322pa.m37817a();
            }
        }

        /* renamed from: j */
        public void m37235j() {
            LayoutManager layoutManager = RecyclerView.this.f5333v;
            this.f5392f = this.f5391e + (layoutManager != null ? layoutManager.f5367m : 0);
            for (int size = this.f5389c.size() - 1; size >= 0 && this.f5389c.size() > this.f5392f; size--) {
                m37243e(size);
            }
        }

        /* renamed from: b */
        public void m37254b(@NonNull View view) {
            ViewHolder i = RecyclerView.m37484i(view);
            if (i.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (i.isScrap()) {
                i.unScrap();
            } else if (i.wasReturnedFromScrap()) {
                i.clearReturnedFromScrapFlag();
            }
            m37245d(i);
            if (RecyclerView.this.f5298V != null && !i.isRecyclable()) {
                RecyclerView.this.f5298V.mo37403d(i);
            }
        }

        /* renamed from: d */
        public void m37245d(ViewHolder viewHolder) {
            boolean z;
            boolean z2 = false;
            if (viewHolder.isScrap() || viewHolder.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(viewHolder.isScrap());
                sb.append(" isAttached:");
                if (viewHolder.itemView.getParent() != null) {
                    z2 = true;
                }
                sb.append(z2);
                sb.append(RecyclerView.this.m37473n());
                throw new IllegalArgumentException(sb.toString());
            } else if (viewHolder.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + viewHolder + RecyclerView.this.m37473n());
            } else if (!viewHolder.shouldIgnore()) {
                boolean doesTransientStatePreventRecycling = viewHolder.doesTransientStatePreventRecycling();
                Adapter adapter = RecyclerView.this.f5331u;
                if ((adapter != null && doesTransientStatePreventRecycling && adapter.mo32028a((Adapter) viewHolder)) || viewHolder.isRecyclable()) {
                    if (this.f5392f <= 0 || viewHolder.hasAnyOfTheFlags(526)) {
                        z = false;
                    } else {
                        int size = this.f5389c.size();
                        if (size >= this.f5392f && size > 0) {
                            m37243e(0);
                            size--;
                        }
                        if (RecyclerView.f5265e && size > 0 && !RecyclerView.this.f5322pa.m37816a(viewHolder.mPosition)) {
                            int i = size - 1;
                            while (i >= 0) {
                                if (!RecyclerView.this.f5322pa.m37816a(this.f5389c.get(i).mPosition)) {
                                    break;
                                }
                                i--;
                            }
                            size = i + 1;
                        }
                        this.f5389c.add(size, viewHolder);
                        z = true;
                    }
                    if (!z) {
                        m37259a(viewHolder, true);
                        z2 = true;
                    }
                } else {
                    z = false;
                }
                RecyclerView.this.f5319o.m36957h(viewHolder);
                if (!z && !z2 && doesTransientStatePreventRecycling) {
                    viewHolder.mOwnerRecyclerView = null;
                }
            } else {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m37473n());
            }
        }

        /* renamed from: a */
        public final boolean m37260a(@NonNull ViewHolder viewHolder, int i, int i2, long j) {
            viewHolder.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = viewHolder.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.f5393g.m37282a(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.f5331u.m37435a((Adapter) viewHolder, i);
            this.f5393g.m37283a(viewHolder.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m37261a(viewHolder);
            if (!RecyclerView.this.f5324qa.m37201d()) {
                return true;
            }
            viewHolder.mPreLayoutPosition = i2;
            return true;
        }

        /* renamed from: c */
        public void m37249c(View view) {
            ViewHolder i = RecyclerView.m37484i(view);
            if (!i.hasAnyOfTheFlags(12) && i.isUpdated() && !RecyclerView.this.m37519b(i)) {
                if (this.f5388b == null) {
                    this.f5388b = new ArrayList<>();
                }
                i.setScrapContainer(this, true);
                this.f5388b.add(i);
            } else if (!i.isInvalid() || i.isRemoved() || RecyclerView.this.f5331u.m37428d()) {
                i.setScrapContainer(this, false);
                this.f5387a.add(i);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m37473n());
            }
        }

        @NonNull
        /* renamed from: f */
        public List<ViewHolder> m37241f() {
            return this.f5390d;
        }

        /* renamed from: e */
        public void m37242e(ViewHolder viewHolder) {
            if (viewHolder.mInChangeScrap) {
                this.f5388b.remove(viewHolder);
            } else {
                this.f5387a.remove(viewHolder);
            }
            viewHolder.mScrapContainer = null;
            viewHolder.mInChangeScrap = false;
            viewHolder.clearReturnedFromScrapFlag();
        }

        /* renamed from: f */
        public boolean m37239f(ViewHolder viewHolder) {
            if (viewHolder.isRemoved()) {
                return RecyclerView.this.f5324qa.m37201d();
            }
            int i = viewHolder.mPosition;
            if (i < 0 || i >= RecyclerView.this.f5331u.mo8888b()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + viewHolder + RecyclerView.this.m37473n());
            } else if (RecyclerView.this.f5324qa.m37201d() || RecyclerView.this.f5331u.mo20543b(viewHolder.mPosition) == viewHolder.getItemViewType()) {
                return !RecyclerView.this.f5331u.m37428d() || viewHolder.getItemId() == RecyclerView.this.f5331u.mo20548a(viewHolder.mPosition);
            } else {
                return false;
            }
        }

        /* renamed from: e */
        public int m37244e() {
            return this.f5387a.size();
        }

        /* renamed from: b */
        public ViewHolder m37257b(int i) {
            int size;
            int c;
            ArrayList<ViewHolder> arrayList = this.f5388b;
            if (!(arrayList == null || (size = arrayList.size()) == 0)) {
                for (int i2 = 0; i2 < size; i2++) {
                    ViewHolder viewHolder = this.f5388b.get(i2);
                    if (!viewHolder.wasReturnedFromScrap() && viewHolder.getLayoutPosition() == i) {
                        viewHolder.addFlags(32);
                        return viewHolder;
                    }
                }
                if (RecyclerView.this.f5331u.m37428d() && (c = RecyclerView.this.f5315m.m37937c(i)) > 0 && c < RecyclerView.this.f5331u.mo8888b()) {
                    long a = RecyclerView.this.f5331u.mo20548a(c);
                    for (int i3 = 0; i3 < size; i3++) {
                        ViewHolder viewHolder2 = this.f5388b.get(i3);
                        if (!viewHolder2.wasReturnedFromScrap() && viewHolder2.getItemId() == a) {
                            viewHolder2.addFlags(32);
                            return viewHolder2;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: a */
        public int m37272a(int i) {
            if (i >= 0 && i < RecyclerView.this.f5324qa.m37206a()) {
                return !RecyclerView.this.f5324qa.m37201d() ? i : RecyclerView.this.f5315m.m37937c(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f5324qa.m37206a() + RecyclerView.this.m37473n());
        }

        /* renamed from: c */
        public View m37251c(int i) {
            return this.f5387a.get(i).itemView;
        }

        /* renamed from: c */
        public void m37252c() {
            this.f5387a.clear();
            ArrayList<ViewHolder> arrayList = this.f5388b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x0227 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0184  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x01a1  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01c4  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01fd  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x020b  */
        @androidx.annotation.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.ViewHolder m37268a(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 614
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.Recycler.m37268a(int, boolean, long):androidx.recyclerview.widget.RecyclerView$ViewHolder");
        }

        /* renamed from: c */
        public void m37250c(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f5389c.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = this.f5389c.get(size);
                if (viewHolder != null && (i3 = viewHolder.mPosition) >= i && i3 < i4) {
                    viewHolder.addFlags(2);
                    m37243e(size);
                }
            }
        }

        /* renamed from: b */
        public void m37253b(@NonNull ViewHolder viewHolder) {
            RecyclerListener recyclerListener = RecyclerView.this.f5335w;
            if (recyclerListener != null) {
                recyclerListener.m37234a(viewHolder);
            }
            Adapter adapter = RecyclerView.this.f5331u;
            if (adapter != null) {
                adapter.mo20541d((Adapter) viewHolder);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f5324qa != null) {
                recyclerView.f5319o.m36957h(viewHolder);
            }
        }

        /* renamed from: b */
        public void m37256b(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i5 = i;
                i4 = i2;
                i3 = -1;
            } else {
                i4 = i;
                i5 = i2;
                i3 = 1;
            }
            int size = this.f5389c.size();
            for (int i7 = 0; i7 < size; i7++) {
                ViewHolder viewHolder = this.f5389c.get(i7);
                if (viewHolder != null && (i6 = viewHolder.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        viewHolder.offsetPosition(i2 - i, false);
                    } else {
                        viewHolder.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* renamed from: d */
        public RecycledViewPool m37247d() {
            if (this.f5393g == null) {
                this.f5393g = new RecycledViewPool();
            }
            return this.f5393g;
        }

        /* renamed from: b */
        public void m37258b() {
            int size = this.f5389c.size();
            for (int i = 0; i < size; i++) {
                this.f5389c.get(i).clearOldPosition();
            }
            int size2 = this.f5387a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f5387a.get(i2).clearOldPosition();
            }
            ArrayList<ViewHolder> arrayList = this.f5388b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f5388b.get(i3).clearOldPosition();
                }
            }
        }

        /* renamed from: a */
        public final void m37261a(ViewHolder viewHolder) {
            if (RecyclerView.this.m37464v()) {
                View view = viewHolder.itemView;
                if (ViewCompat.m39593p(view) == 0) {
                    ViewCompat.m39602h(view, 1);
                }
                RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = RecyclerView.this.f5338xa;
                if (recyclerViewAccessibilityDelegate != null) {
                    AccessibilityDelegateCompat b = recyclerViewAccessibilityDelegate.m37191b();
                    if (b instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                        ((RecyclerViewAccessibilityDelegate.ItemDelegate) b).m37185d(view);
                    }
                    ViewCompat.m39642a(view, b);
                }
            }
        }

        /* renamed from: a */
        public final void m37265a(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m37265a((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        /* renamed from: a */
        public void m37259a(@NonNull ViewHolder viewHolder, boolean z) {
            RecyclerView.m37511c(viewHolder);
            View view = viewHolder.itemView;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = RecyclerView.this.f5338xa;
            if (recyclerViewAccessibilityDelegate != null) {
                AccessibilityDelegateCompat b = recyclerViewAccessibilityDelegate.m37191b();
                ViewCompat.m39642a(view, b instanceof RecyclerViewAccessibilityDelegate.ItemDelegate ? ((RecyclerViewAccessibilityDelegate.ItemDelegate) b).m37186c(view) : null);
            }
            if (z) {
                m37253b(viewHolder);
            }
            viewHolder.mOwnerRecyclerView = null;
            m37247d().m37279a(viewHolder);
        }

        /* renamed from: a */
        public void m37266a(View view) {
            ViewHolder i = RecyclerView.m37484i(view);
            i.mScrapContainer = null;
            i.mInChangeScrap = false;
            i.clearReturnedFromScrapFlag();
            m37245d(i);
        }

        /* renamed from: a */
        public ViewHolder m37269a(int i, boolean z) {
            View b;
            int size = this.f5387a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewHolder viewHolder = this.f5387a.get(i2);
                if (!viewHolder.wasReturnedFromScrap() && viewHolder.getLayoutPosition() == i && !viewHolder.isInvalid() && (RecyclerView.this.f5324qa.f5418h || !viewHolder.isRemoved())) {
                    viewHolder.addFlags(32);
                    return viewHolder;
                }
            }
            if (z || (b = RecyclerView.this.f5317n.m37894b(i)) == null) {
                int size2 = this.f5389c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ViewHolder viewHolder2 = this.f5389c.get(i3);
                    if (!viewHolder2.isInvalid() && viewHolder2.getLayoutPosition() == i && !viewHolder2.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f5389c.remove(i3);
                        }
                        return viewHolder2;
                    }
                }
                return null;
            }
            ViewHolder i4 = RecyclerView.m37484i(b);
            RecyclerView.this.f5317n.m37883g(b);
            int c = RecyclerView.this.f5317n.m37890c(b);
            if (c != -1) {
                RecyclerView.this.f5317n.m37900a(c);
                m37249c(b);
                i4.addFlags(8224);
                return i4;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + i4 + RecyclerView.this.m37473n());
        }

        /* renamed from: a */
        public ViewHolder m37267a(long j, int i, boolean z) {
            for (int size = this.f5387a.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = this.f5387a.get(size);
                if (viewHolder.getItemId() == j && !viewHolder.wasReturnedFromScrap()) {
                    if (i == viewHolder.getItemViewType()) {
                        viewHolder.addFlags(32);
                        if (viewHolder.isRemoved() && !RecyclerView.this.f5324qa.m37201d()) {
                            viewHolder.setFlags(2, 14);
                        }
                        return viewHolder;
                    } else if (!z) {
                        this.f5387a.remove(size);
                        RecyclerView.this.removeDetachedView(viewHolder.itemView, false);
                        m37266a(viewHolder.itemView);
                    }
                }
            }
            int size2 = this.f5389c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                ViewHolder viewHolder2 = this.f5389c.get(size2);
                if (viewHolder2.getItemId() == j && !viewHolder2.isAttachedToTransitionOverlay()) {
                    if (i == viewHolder2.getItemViewType()) {
                        if (!z) {
                            this.f5389c.remove(size2);
                        }
                        return viewHolder2;
                    } else if (!z) {
                        m37243e(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: a */
        public void m37264a(Adapter adapter, Adapter adapter2, boolean z) {
            m37273a();
            m37247d().m37280a(adapter, adapter2, z);
        }

        /* renamed from: a */
        public void m37271a(int i, int i2) {
            int size = this.f5389c.size();
            for (int i3 = 0; i3 < size; i3++) {
                ViewHolder viewHolder = this.f5389c.get(i3);
                if (viewHolder != null && viewHolder.mPosition >= i) {
                    viewHolder.offsetPosition(i2, true);
                }
            }
        }

        /* renamed from: a */
        public void m37270a(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f5389c.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = this.f5389c.get(size);
                if (viewHolder != null) {
                    int i4 = viewHolder.mPosition;
                    if (i4 >= i3) {
                        viewHolder.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        viewHolder.addFlags(8);
                        m37243e(size);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m37262a(ViewCacheExtension viewCacheExtension) {
            this.f5394h = viewCacheExtension;
        }

        /* renamed from: a */
        public void m37263a(RecycledViewPool recycledViewPool) {
            RecycledViewPool recycledViewPool2 = this.f5393g;
            if (recycledViewPool2 != null) {
                recycledViewPool2.m37274c();
            }
            this.f5393g = recycledViewPool;
            if (this.f5393g != null && RecyclerView.this.getAdapter() != null) {
                this.f5393g.m37285a();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface RecyclerListener {
        /* renamed from: a */
        void m37234a(@NonNull ViewHolder viewHolder);
    }

    /* loaded from: classes.dex */
    public static class SimpleOnItemTouchListener implements OnItemTouchListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: a */
        public void mo37231a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: a */
        public void mo37230a(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* renamed from: b */
        public boolean mo37229b(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class SmoothScroller {

        /* renamed from: b */
        public RecyclerView f5397b;

        /* renamed from: c */
        public LayoutManager f5398c;

        /* renamed from: d */
        public boolean f5399d;

        /* renamed from: e */
        public boolean f5400e;

        /* renamed from: f */
        public View f5401f;

        /* renamed from: h */
        public boolean f5403h;

        /* renamed from: a */
        public int f5396a = -1;

        /* renamed from: g */
        public final Action f5402g = new Action(0, 0);

        /* loaded from: classes.dex */
        public static class Action {

            /* renamed from: a */
            public int f5404a;

            /* renamed from: b */
            public int f5405b;

            /* renamed from: c */
            public int f5406c;

            /* renamed from: d */
            public int f5407d;

            /* renamed from: e */
            public Interpolator f5408e;

            /* renamed from: f */
            public boolean f5409f;

            /* renamed from: g */
            public int f5410g;

            public Action(@AbstractC0070Px int i, @AbstractC0070Px int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            /* renamed from: a */
            public void m37210a(int i) {
                this.f5407d = i;
            }

            /* renamed from: b */
            public final void m37207b() {
                if (this.f5408e != null && this.f5406c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else if (this.f5406c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public Action(@AbstractC0070Px int i, @AbstractC0070Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f5407d = -1;
                this.f5409f = false;
                this.f5410g = 0;
                this.f5404a = i;
                this.f5405b = i2;
                this.f5406c = i3;
                this.f5408e = interpolator;
            }

            /* renamed from: a */
            public boolean m37211a() {
                return this.f5407d >= 0;
            }

            /* renamed from: a */
            public void m37208a(RecyclerView recyclerView) {
                int i = this.f5407d;
                if (i >= 0) {
                    this.f5407d = -1;
                    recyclerView.m37515c(i);
                    this.f5409f = false;
                } else if (this.f5409f) {
                    m37207b();
                    recyclerView.f5318na.m37194a(this.f5404a, this.f5405b, this.f5406c, this.f5408e);
                    this.f5410g++;
                    if (this.f5410g > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f5409f = false;
                } else {
                    this.f5410g = 0;
                }
            }

            /* renamed from: a */
            public void m37209a(@AbstractC0070Px int i, @AbstractC0070Px int i2, int i3, @Nullable Interpolator interpolator) {
                this.f5404a = i;
                this.f5405b = i2;
                this.f5406c = i3;
                this.f5408e = interpolator;
                this.f5409f = true;
            }
        }

        /* loaded from: classes.dex */
        public interface ScrollVectorProvider {
            @Nullable
            /* renamed from: a */
            PointF mo37127a(int i);
        }

        /* renamed from: a */
        public abstract void mo37225a(@AbstractC0070Px int i, @AbstractC0070Px int i2, @NonNull State state, @NonNull Action action);

        /* renamed from: a */
        public abstract void mo37144a(@NonNull View view, @NonNull State state, @NonNull Action action);

        /* renamed from: a */
        public void m37222a(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f5318na.m37192c();
            if (this.f5403h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f5397b = recyclerView;
            this.f5398c = layoutManager;
            int i = this.f5396a;
            if (i != -1) {
                this.f5397b.f5324qa.f5411a = i;
                this.f5400e = true;
                this.f5399d = true;
                this.f5401f = m37220b(m37218c());
                mo37214f();
                this.f5397b.f5318na.m37193b();
                this.f5403h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        @Nullable
        /* renamed from: b */
        public LayoutManager m37221b() {
            return this.f5398c;
        }

        /* renamed from: c */
        public void m37217c(int i) {
            this.f5396a = i;
        }

        /* renamed from: d */
        public boolean m37216d() {
            return this.f5399d;
        }

        /* renamed from: e */
        public boolean m37215e() {
            return this.f5400e;
        }

        /* renamed from: f */
        public abstract void mo37214f();

        /* renamed from: g */
        public abstract void mo37213g();

        /* renamed from: h */
        public final void m37212h() {
            if (this.f5400e) {
                this.f5400e = false;
                mo37213g();
                this.f5397b.f5324qa.f5411a = -1;
                this.f5401f = null;
                this.f5396a = -1;
                this.f5399d = false;
                this.f5398c.m37358a(this);
                this.f5398c = null;
                this.f5397b = null;
            }
        }

        /* renamed from: b */
        public View m37220b(int i) {
            return this.f5397b.f5333v.mo37339c(i);
        }

        /* renamed from: c */
        public int m37218c() {
            return this.f5396a;
        }

        /* renamed from: b */
        public void m37219b(View view) {
            if (m37223a(view) == m37218c()) {
                this.f5401f = view;
            }
        }

        @Nullable
        /* renamed from: a */
        public PointF m37227a(int i) {
            LayoutManager b = m37221b();
            if (b instanceof ScrollVectorProvider) {
                return ((ScrollVectorProvider) b).mo37127a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ScrollVectorProvider.class.getCanonicalName());
            return null;
        }

        /* renamed from: a */
        public void m37226a(int i, int i2) {
            PointF a;
            RecyclerView recyclerView = this.f5397b;
            if (this.f5396a == -1 || recyclerView == null) {
                m37212h();
            }
            if (!(!this.f5399d || this.f5401f != null || this.f5398c == null || (a = m37227a(this.f5396a)) == null || (a.x == 0.0f && a.y == 0.0f))) {
                recyclerView.m37562a((int) Math.signum(a.x), (int) Math.signum(a.y), (int[]) null);
            }
            this.f5399d = false;
            View view = this.f5401f;
            if (view != null) {
                if (m37223a(view) == this.f5396a) {
                    mo37144a(this.f5401f, recyclerView.f5324qa, this.f5402g);
                    this.f5402g.m37208a(recyclerView);
                    m37212h();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f5401f = null;
                }
            }
            if (this.f5400e) {
                mo37225a(i, i2, recyclerView.f5324qa, this.f5402g);
                boolean a2 = this.f5402g.m37211a();
                this.f5402g.m37208a(recyclerView);
                if (a2 && this.f5400e) {
                    this.f5399d = true;
                    recyclerView.f5318na.m37193b();
                }
            }
        }

        /* renamed from: a */
        public int m37223a(View view) {
            return this.f5397b.m37492g(view);
        }

        /* renamed from: a */
        public int m37228a() {
            return this.f5397b.f5333v.m37324e();
        }

        /* renamed from: a */
        public void m37224a(@NonNull PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float sqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class ViewCacheExtension {
        @Nullable
        /* renamed from: a */
        public abstract View m37199a(@NonNull Recycler recycler, int i, int i2);
    }

    /* loaded from: classes.dex */
    public static abstract class ViewHolder {
        public static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        public static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        public static final int FLAG_BOUND = 1;
        public static final int FLAG_IGNORE = 128;
        public static final int FLAG_INVALID = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_NOT_RECYCLABLE = 16;
        public static final int FLAG_REMOVED = 8;
        public static final int FLAG_RETURNED_FROM_SCRAP = 32;
        public static final int FLAG_TMP_DETACHED = 256;
        public static final int FLAG_UPDATE = 2;
        public static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        public static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        @NonNull
        public final View itemView;
        public int mFlags;
        public WeakReference<RecyclerView> mNestedRecyclerView;
        public RecyclerView mOwnerRecyclerView;
        public int mPosition = -1;
        public int mOldPosition = -1;
        public long mItemId = -1;
        public int mItemViewType = -1;
        public int mPreLayoutPosition = -1;
        public ViewHolder mShadowedHolder = null;
        public ViewHolder mShadowingHolder = null;
        public List<Object> mPayloads = null;
        public List<Object> mUnmodifiedPayloads = null;
        public int mIsRecyclableCount = 0;
        public Recycler mScrapContainer = null;
        public boolean mInChangeScrap = false;
        public int mWasImportantForAccessibilityBeforeHidden = 0;
        @VisibleForTesting
        public int mPendingAccessibilityState = -1;

        public ViewHolder(@NonNull View view) {
            if (view != null) {
                this.itemView = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                this.mPayloads = new ArrayList();
                this.mUnmodifiedPayloads = Collections.unmodifiableList(this.mPayloads);
            }
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && ViewCompat.m39669H(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m37505d(this);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            if (list == null || list.size() == 0) {
                return FULLUPDATE_PAYLOADS;
            }
            return this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !ViewCompat.m39669H(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).f5379c = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.m39593p(this.itemView);
            }
            recyclerView.m37540a(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.m37540a(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.m37511c(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        public final void setIsRecyclable(boolean z) {
            this.mIsRecyclableCount = z ? this.mIsRecyclableCount - 1 : this.mIsRecyclableCount + 1;
            int i = this.mIsRecyclableCount;
            if (i < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z && i == 1) {
                this.mFlags |= 16;
            } else if (z && this.mIsRecyclableCount == 0) {
                this.mFlags &= -17;
            }
        }

        public void setScrapContainer(Recycler recycler, boolean z) {
            this.mScrapContainer = recycler;
            this.mInChangeScrap = z;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public void unScrap() {
            this.mScrapContainer.m37242e(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f5262b = i == 18 || i == 19 || i == 20;
        f5263c = Build.VERSION.SDK_INT >= 23;
        f5264d = Build.VERSION.SDK_INT >= 16;
        f5265e = Build.VERSION.SDK_INT >= 21;
        f5266f = Build.VERSION.SDK_INT <= 15;
        f5267g = Build.VERSION.SDK_INT <= 15;
        Class<?> cls = Integer.TYPE;
        f5268h = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f5269i = new Interpolator() { // from class: androidx.recyclerview.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.f5271Aa == null) {
            this.f5271Aa = new NestedScrollingChildHelper(this);
        }
        return this.f5271Aa;
    }

    /* renamed from: i */
    public static ViewHolder m37484i(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f5377a;
    }

    /* renamed from: A */
    public void m37589A() {
        m37531a(true);
    }

    /* renamed from: B */
    public void m37588B() {
        if (!this.f5336wa && this.f5270A) {
            ViewCompat.m39631a(this, this.f5281Fa);
            this.f5336wa = true;
        }
    }

    /* renamed from: C */
    public final boolean m37587C() {
        return this.f5298V != null && this.f5333v.mo37142D();
    }

    /* renamed from: D */
    public final void m37586D() {
        if (this.f5289M) {
            this.f5315m.m37928f();
            if (this.f5290N) {
                this.f5333v.mo37077d(this);
            }
        }
        if (m37587C()) {
            this.f5315m.m37930e();
        } else {
            this.f5315m.m37942b();
        }
        boolean z = false;
        boolean z2 = this.f5330ta || this.f5332ua;
        this.f5324qa.f5421k = this.f5276D && this.f5298V != null && (this.f5289M || z2 || this.f5333v.f5362h) && (!this.f5289M || this.f5331u.m37428d());
        State state = this.f5324qa;
        if (state.f5421k && z2 && !this.f5289M && m37587C()) {
            z = true;
        }
        state.f5422l = z;
    }

    /* renamed from: E */
    public final void m37585E() {
        View view;
        if (this.f5316ma && this.f5331u != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (!f5267g || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                        if (!this.f5317n.m37888d(focusedChild)) {
                            return;
                        }
                    } else if (this.f5317n.m37901a() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view2 = null;
                ViewHolder a = (this.f5324qa.f5424n == -1 || !this.f5331u.m37428d()) ? null : m37559a(this.f5324qa.f5424n);
                if (a != null && !this.f5317n.m37888d(a.itemView) && a.itemView.hasFocusable()) {
                    view2 = a.itemView;
                } else if (this.f5317n.m37901a() > 0) {
                    view2 = m37471o();
                }
                if (view2 != null) {
                    int i = this.f5324qa.f5425o;
                    if (i == -1 || (view = view2.findViewById(i)) == null || !view.isFocusable()) {
                        view = view2;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    /* renamed from: F */
    public final void m37584F() {
        boolean z;
        EdgeEffect edgeEffect = this.f5294R;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = this.f5294R.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = this.f5295S;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.f5295S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f5296T;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.f5296T.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f5297U;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z |= this.f5297U.isFinished();
        }
        if (z) {
            ViewCompat.m39662O(this);
        }
    }

    /* renamed from: G */
    public void m37583G() {
        ItemAnimator itemAnimator = this.f5298V;
        if (itemAnimator != null) {
            itemAnimator.mo37407b();
        }
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.m37342b(this.f5311k);
            this.f5333v.m37334c(this.f5311k);
        }
        this.f5311k.m37273a();
    }

    /* renamed from: H */
    public void m37582H() {
        ViewHolder viewHolder;
        int a = this.f5317n.m37901a();
        for (int i = 0; i < a; i++) {
            View c = this.f5317n.m37891c(i);
            ViewHolder h = m37488h(c);
            if (!(h == null || (viewHolder = h.mShadowingHolder) == null)) {
                View view = viewHolder.itemView;
                int left = c.getLeft();
                int top = c.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* renamed from: I */
    public final void m37581I() {
        State state = this.f5324qa;
        state.f5424n = -1L;
        state.f5423m = -1;
        state.f5425o = -1;
    }

    /* renamed from: J */
    public final void m37580J() {
        VelocityTracker velocityTracker = this.f5301ba;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m37486i(0);
        m37584F();
    }

    /* renamed from: K */
    public final void m37579K() {
        int i;
        ViewHolder viewHolder = null;
        View focusedChild = (!this.f5316ma || !hasFocus() || this.f5331u == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            viewHolder = m37506d(focusedChild);
        }
        if (viewHolder == null) {
            m37581I();
            return;
        }
        this.f5324qa.f5424n = this.f5331u.m37428d() ? viewHolder.getItemId() : -1L;
        State state = this.f5324qa;
        if (this.f5289M) {
            i = -1;
        } else {
            i = viewHolder.isRemoved() ? viewHolder.mOldPosition : viewHolder.getAdapterPosition();
        }
        state.f5423m = i;
        this.f5324qa.f5425o = m37481j(viewHolder.itemView);
    }

    /* renamed from: L */
    public void m37578L() {
        int b = this.f5317n.m37895b();
        for (int i = 0; i < b; i++) {
            ViewHolder i2 = m37484i(this.f5317n.m37887e(i));
            if (!i2.shouldIgnore()) {
                i2.saveOldPosition();
            }
        }
    }

    /* renamed from: M */
    public void m37577M() {
        this.f5278E++;
        if (this.f5278E == 1 && !this.f5282G) {
            this.f5280F = false;
        }
    }

    /* renamed from: N */
    public void m37576N() {
        setScrollState(0);
        m37575O();
    }

    /* renamed from: O */
    public final void m37575O() {
        this.f5318na.m37192c();
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.m37387C();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager == null || !layoutManager.m37351a(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    /* renamed from: b */
    public void m37522b(@NonNull OnChildAttachStateChangeListener onChildAttachStateChangeListener) {
        List<OnChildAttachStateChangeListener> list = this.f5288L;
        if (list != null) {
            list.remove(onChildAttachStateChangeListener);
        }
    }

    /* renamed from: c */
    public void m37515c(int i) {
        if (this.f5333v != null) {
            setScrollState(2);
            this.f5333v.mo37068i(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f5333v.mo37114a((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37128a()) {
            return this.f5333v.mo37107a(this.f5324qa);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37128a()) {
            return this.f5333v.mo37092b(this.f5324qa);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37128a()) {
            return this.f5333v.mo37083c(this.f5324qa);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37097b()) {
            return this.f5333v.mo37078d(this.f5324qa);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37097b()) {
            return this.f5333v.mo37074e(this.f5324qa);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && layoutManager.mo37097b()) {
            return this.f5333v.mo37072f(this.f5324qa);
        }
        return 0;
    }

    /* renamed from: d */
    public final void m37509d() {
        int i = this.f5285I;
        this.f5285I = 0;
        if (i != 0 && m37464v()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            AccessibilityEventCompat.m39436a(obtain, i);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m39703a(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m39704a(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m39698a(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m39700a(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        boolean z2;
        super.draw(canvas);
        int size = this.f5337x.size();
        boolean z3 = false;
        for (int i = 0; i < size; i++) {
            this.f5337x.get(i).mo14722b(canvas, this, this.f5324qa);
        }
        EdgeEffect edgeEffect = this.f5294R;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f5321p ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f5294R;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f5295S;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f5321p) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f5295S;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f5296T;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f5321p ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f5296T;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f5297U;
        if (edgeEffect7 == null || edgeEffect7.isFinished()) {
            z2 = z;
        } else {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f5321p) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f5297U;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 = z3 | z;
            canvas.restoreToCount(save4);
        }
        if (!z2 && this.f5298V != null && this.f5337x.size() > 0 && this.f5298V.mo37399g()) {
            z2 = true;
        }
        if (z2) {
            ViewCompat.m39662O(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    /* renamed from: e */
    public void m37504e() {
        if (this.f5331u == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.f5333v == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            State state = this.f5324qa;
            state.f5420j = false;
            if (state.f5415e == 1) {
                m37499f();
                this.f5333v.m37322e(this);
                m37495g();
            } else if (!this.f5315m.m37934d() && this.f5333v.m37297r() == getWidth() && this.f5333v.m37316h() == getHeight()) {
                this.f5333v.m37322e(this);
            } else {
                this.f5333v.m37322e(this);
                m37495g();
            }
            m37491h();
        }
    }

    /* renamed from: f */
    public void m37498f(int i) {
    }

    /* renamed from: f */
    public boolean m37497f(int i, int i2) {
        LayoutManager layoutManager = this.f5333v;
        int i3 = 0;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.f5282G) {
            return false;
        } else {
            boolean a = layoutManager.mo37128a();
            boolean b = this.f5333v.mo37097b();
            if (!a || Math.abs(i) < this.f5308ia) {
                i = 0;
            }
            if (!b || Math.abs(i2) < this.f5308ia) {
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return false;
            }
            float f = i;
            float f2 = i2;
            if (!dispatchNestedPreFling(f, f2)) {
                boolean z = a || b;
                dispatchNestedFling(f, f2, z);
                OnFlingListener onFlingListener = this.f5307ha;
                if (onFlingListener != null && onFlingListener.mo37154a(i, i2)) {
                    return true;
                }
                if (z) {
                    if (a) {
                        i3 = 1;
                    }
                    if (b) {
                        i3 |= 2;
                    }
                    m37479k(i3, 1);
                    int i4 = this.f5310ja;
                    int max = Math.max(-i4, Math.min(i, i4));
                    int i5 = this.f5310ja;
                    this.f5318na.m37196a(max, Math.max(-i5, Math.min(i2, i5)));
                    return true;
                }
            }
            return false;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View view2;
        boolean z;
        View d = this.f5333v.m37327d(view, i);
        if (d != null) {
            return d;
        }
        boolean z2 = this.f5331u != null && this.f5333v != null && !m37463w() && !this.f5282G;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (!z2 || !(i == 2 || i == 1)) {
            View findNextFocus = focusFinder.findNextFocus(this, view, i);
            if (findNextFocus != null || !z2) {
                view2 = findNextFocus;
            } else {
                m37516c();
                if (m37512c(view) == null) {
                    return null;
                }
                m37577M();
                view2 = this.f5333v.mo37120a(view, i, this.f5311k, this.f5324qa);
                m37510c(false);
            }
        } else {
            if (this.f5333v.mo37097b()) {
                int i2 = i == 2 ? 130 : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f5266f) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f5333v.mo37128a()) {
                int i3 = (this.f5333v.m37309k() == 1) ^ (i == 2) ? 66 : 17;
                z = focusFinder.findNextFocus(this, view, i3) == null;
                if (f5266f) {
                    i = i3;
                }
            }
            if (z) {
                m37516c();
                if (m37512c(view) == null) {
                    return null;
                }
                m37577M();
                this.f5333v.mo37120a(view, i, this.f5311k, this.f5324qa);
                m37510c(false);
            }
            view2 = focusFinder.findNextFocus(this, view, i);
        }
        if (view2 == null || view2.hasFocusable()) {
            return m37550a(view, view2, i) ? view2 : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        m37551a(view2, (View) null);
        return view;
    }

    /* renamed from: g */
    public void m37494g(int i) {
        if (!this.f5282G) {
            m37576N();
            LayoutManager layoutManager = this.f5333v;
            if (layoutManager == null) {
                Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            layoutManager.mo37068i(i);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            return layoutManager.mo37087c();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m37473n());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            return layoutManager.mo37124a(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m37473n());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    @Nullable
    public Adapter getAdapter() {
        return this.f5331u;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            return layoutManager.m37331d();
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        ChildDrawingOrderCallback childDrawingOrderCallback = this.f5340ya;
        if (childDrawingOrderCallback == null) {
            return super.getChildDrawingOrder(i, i2);
        }
        return childDrawingOrderCallback.mo37416a(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f5321p;
    }

    @Nullable
    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.f5338xa;
    }

    @NonNull
    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.f5293Q;
    }

    @Nullable
    public ItemAnimator getItemAnimator() {
        return this.f5298V;
    }

    public int getItemDecorationCount() {
        return this.f5337x.size();
    }

    @Nullable
    public LayoutManager getLayoutManager() {
        return this.f5333v;
    }

    public int getMaxFlingVelocity() {
        return this.f5310ja;
    }

    public int getMinFlingVelocity() {
        return this.f5308ia;
    }

    public long getNanoTime() {
        if (f5265e) {
            return System.nanoTime();
        }
        return 0L;
    }

    @Nullable
    public OnFlingListener getOnFlingListener() {
        return this.f5307ha;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f5316ma;
    }

    @NonNull
    public RecycledViewPool getRecycledViewPool() {
        return this.f5311k.m37247d();
    }

    public int getScrollState() {
        return this.f5299W;
    }

    /* renamed from: h */
    public void m37490h(int i) {
        if (!this.f5282G) {
            LayoutManager layoutManager = this.f5333v;
            if (layoutManager == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                layoutManager.mo20905a(this, this.f5324qa, i);
            }
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m39694b();
    }

    /* renamed from: i */
    public void m37485i(@AbstractC0070Px int i, @AbstractC0070Px int i2) {
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f5270A;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f5282G;
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m39691c();
    }

    /* renamed from: j */
    public void m37482j(@AbstractC0070Px int i, @AbstractC0070Px int i2) {
        m37567a(i, i2, (Interpolator) null);
    }

    /* renamed from: k */
    public void m37480k() {
        if (this.f5294R == null) {
            this.f5294R = this.f5293Q.m37415a(this, 0);
            if (this.f5321p) {
                this.f5294R.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.f5294R.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* renamed from: l */
    public void m37477l() {
        if (this.f5296T == null) {
            this.f5296T = this.f5293Q.m37415a(this, 2);
            if (this.f5321p) {
                this.f5296T.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            } else {
                this.f5296T.setSize(getMeasuredHeight(), getMeasuredWidth());
            }
        }
    }

    /* renamed from: l */
    public void m37476l(@NonNull View view) {
    }

    /* renamed from: m */
    public void m37475m() {
        if (this.f5295S == null) {
            this.f5295S = this.f5293Q.m37415a(this, 1);
            if (this.f5321p) {
                this.f5295S.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.f5295S.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* renamed from: m */
    public void m37474m(@NonNull View view) {
    }

    /* renamed from: n */
    public String m37473n() {
        return " " + super.toString() + ", adapter:" + this.f5331u + ", layout:" + this.f5333v + ", context:" + getContext();
    }

    @Nullable
    /* renamed from: o */
    public final View m37471o() {
        ViewHolder b;
        int i = this.f5324qa.f5423m;
        if (i == -1) {
            i = 0;
        }
        int a = this.f5324qa.m37206a();
        for (int i2 = i; i2 < a; i2++) {
            ViewHolder b2 = m37528b(i2);
            if (b2 == null) {
                break;
            } else if (b2.itemView.hasFocusable()) {
                return b2.itemView;
            }
        }
        int min = Math.min(a, i);
        while (true) {
            min--;
            if (min < 0 || (b = m37528b(min)) == null) {
                return null;
            }
            if (b.itemView.hasFocusable()) {
                return b.itemView;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        if (r0 >= 30.0f) goto L20;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            r0 = 0
            r4.f5291O = r0
            r1 = 1
            r4.f5270A = r1
            boolean r2 = r4.f5276D
            if (r2 == 0) goto L14
            boolean r2 = r4.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            r4.f5276D = r1
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r4.f5333v
            if (r1 == 0) goto L1e
            r1.m37357a(r4)
        L1e:
            r4.f5336wa = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.f5265e
            if (r0 == 0) goto L67
            java.lang.ThreadLocal<androidx.recyclerview.widget.GapWorker> r0 = androidx.recyclerview.widget.GapWorker.f5089a
            java.lang.Object r0 = r0.get()
            androidx.recyclerview.widget.GapWorker r0 = (androidx.recyclerview.widget.GapWorker) r0
            r4.f5320oa = r0
            androidx.recyclerview.widget.GapWorker r0 = r4.f5320oa
            if (r0 != 0) goto L62
            androidx.recyclerview.widget.GapWorker r0 = new androidx.recyclerview.widget.GapWorker
            r0.<init>()
            r4.f5320oa = r0
            android.view.Display r0 = androidx.core.view.ViewCompat.m39597l(r4)
            r1 = 1114636288(0x42700000, float:60.0)
            boolean r2 = r4.isInEditMode()
            if (r2 != 0) goto L52
            if (r0 == 0) goto L52
            float r0 = r0.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L52
            goto L54
        L52:
            r0 = 1114636288(0x42700000, float:60.0)
        L54:
            androidx.recyclerview.widget.GapWorker r1 = r4.f5320oa
            r2 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r2 = r2 / r0
            long r2 = (long) r2
            r1.f5093e = r2
            java.lang.ThreadLocal<androidx.recyclerview.widget.GapWorker> r0 = androidx.recyclerview.widget.GapWorker.f5089a
            r0.set(r1)
        L62:
            androidx.recyclerview.widget.GapWorker r0 = r4.f5320oa
            r0.m37825a(r4)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        GapWorker gapWorker;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.f5298V;
        if (itemAnimator != null) {
            itemAnimator.mo37407b();
        }
        m37576N();
        this.f5270A = false;
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.m37353a(this, this.f5311k);
        }
        this.f5279Ea.clear();
        removeCallbacks(this.f5281Fa);
        this.f5319o.m36966b();
        if (f5265e && (gapWorker = this.f5320oa) != null) {
            gapWorker.m37819b(this);
            this.f5320oa = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f5337x.size();
        for (int i = 0; i < size; i++) {
            this.f5337x.get(i).mo14724a(canvas, this, this.f5324qa);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f5333v
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.f5282G
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L77
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3c
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r5.f5333v
            boolean r0 = r0.mo37097b()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = 0
        L2d:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f5333v
            boolean r3 = r3.mo37128a()
            if (r3 == 0) goto L61
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L62
        L3c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L60
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f5333v
            boolean r3 = r3.mo37097b()
            if (r3 == 0) goto L55
            float r0 = -r0
            goto L61
        L55:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r3 = r5.f5333v
            boolean r3 = r3.mo37128a()
            if (r3 == 0) goto L60
            r3 = r0
            r0 = 0
            goto L62
        L60:
            r0 = 0
        L61:
            r3 = 0
        L62:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L77
        L6a:
            float r2 = r5.f5312ka
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f5314la
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.m37568a(r2, r0, r6)
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f5282G) {
            return false;
        }
        this.f5341z = null;
        if (m37526b(motionEvent)) {
            m37574a();
            return true;
        }
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager == null) {
            return false;
        }
        boolean a = layoutManager.mo37128a();
        boolean b = this.f5333v.mo37097b();
        if (this.f5301ba == null) {
            this.f5301ba = VelocityTracker.obtain();
        }
        this.f5301ba.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f5284H) {
                this.f5284H = false;
            }
            this.f5300aa = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f5304ea = x;
            this.f5302ca = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f5305fa = y;
            this.f5303da = y;
            if (this.f5299W == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m37486i(1);
            }
            int[] iArr = this.f5275Ca;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = a ? 1 : 0;
            if (b) {
                i |= 2;
            }
            m37479k(i, 0);
        } else if (actionMasked == 1) {
            this.f5301ba.clear();
            m37486i(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f5300aa);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f5300aa + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f5299W != 1) {
                int i2 = x2 - this.f5302ca;
                int i3 = y2 - this.f5303da;
                if (!a || Math.abs(i2) <= this.f5306ga) {
                    z = false;
                } else {
                    this.f5304ea = x2;
                    z = true;
                }
                if (b && Math.abs(i3) > this.f5306ga) {
                    this.f5305fa = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m37574a();
        } else if (actionMasked == 5) {
            this.f5300aa = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f5304ea = x3;
            this.f5302ca = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f5305fa = y3;
            this.f5303da = y3;
        } else if (actionMasked == 6) {
            m37513c(motionEvent);
        }
        return this.f5299W == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.m39886a("RV OnLayout");
        m37504e();
        TraceCompat.m39887a();
        this.f5276D = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager == null) {
            m37514c(i, i2);
            return;
        }
        boolean z = false;
        if (layoutManager.mo37051v()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f5333v.m37361a(this.f5311k, this.f5324qa, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            if (!z && this.f5331u != null) {
                if (this.f5324qa.f5415e == 1) {
                    m37499f();
                }
                this.f5333v.m37348b(i, i2);
                this.f5324qa.f5420j = true;
                m37495g();
                this.f5333v.m37329d(i, i2);
                if (this.f5333v.mo37388B()) {
                    this.f5333v.m37348b(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE));
                    this.f5324qa.f5420j = true;
                    m37495g();
                    this.f5333v.m37329d(i, i2);
                }
            }
        } else if (this.f5272B) {
            this.f5333v.m37361a(this.f5311k, this.f5324qa, i, i2);
        } else {
            if (this.f5286J) {
                m37577M();
                m37460z();
                m37586D();
                m37589A();
                State state = this.f5324qa;
                if (state.f5422l) {
                    state.f5418h = true;
                } else {
                    this.f5315m.m37942b();
                    this.f5324qa.f5418h = false;
                }
                this.f5286J = false;
                m37510c(false);
            } else if (this.f5324qa.f5422l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            Adapter adapter = this.f5331u;
            if (adapter != null) {
                this.f5324qa.f5416f = adapter.mo8888b();
            } else {
                this.f5324qa.f5416f = 0;
            }
            m37577M();
            this.f5333v.m37361a(this.f5311k, this.f5324qa, i, i2);
            m37510c(false);
            this.f5324qa.f5418h = false;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m37463w()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        this.f5313l = (SavedState) parcelable;
        super.onRestoreInstanceState(this.f5313l.m39150a());
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null && (parcelable2 = this.f5313l.f5395c) != null) {
            layoutManager.mo37122a(parcelable2);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f5313l;
        if (savedState2 != null) {
            savedState.m37232a(savedState2);
        } else {
            LayoutManager layoutManager = this.f5333v;
            if (layoutManager != null) {
                savedState.f5395c = layoutManager.mo37047y();
            } else {
                savedState.f5395c = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3 || i2 != i4) {
            m37465u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public boolean m37470p() {
        return !this.f5276D || this.f5289M || this.f5315m.m37938c();
    }

    /* renamed from: q */
    public final boolean m37469q() {
        int a = this.f5317n.m37901a();
        for (int i = 0; i < a; i++) {
            ViewHolder i2 = m37484i(this.f5317n.m37891c(i));
            if (!(i2 == null || i2.shouldIgnore() || !i2.isUpdated())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r */
    public void m37468r() {
        this.f5315m = new AdapterHelper(new AdapterHelper.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.6
            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: a */
            public ViewHolder mo37448a(int i) {
                ViewHolder a = RecyclerView.this.m37560a(i, true);
                if (a != null && !RecyclerView.this.f5317n.m37888d(a.itemView)) {
                    return a;
                }
                return null;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: b */
            public void mo37444b(int i, int i2) {
                RecyclerView.this.m37563a(i, i2, false);
                RecyclerView.this.f5330ta = true;
            }

            /* renamed from: c */
            public void m37441c(AdapterHelper.UpdateOp updateOp) {
                int i = updateOp.f4936a;
                if (i == 1) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.f5333v.mo37090b(recyclerView, updateOp.f4937b, updateOp.f4939d);
                } else if (i == 2) {
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.f5333v.mo37081c(recyclerView2, updateOp.f4937b, updateOp.f4939d);
                } else if (i == 4) {
                    RecyclerView recyclerView3 = RecyclerView.this;
                    recyclerView3.f5333v.mo37104a(recyclerView3, updateOp.f4937b, updateOp.f4939d, updateOp.f4938c);
                } else if (i == 8) {
                    RecyclerView recyclerView4 = RecyclerView.this;
                    recyclerView4.f5333v.mo37105a(recyclerView4, updateOp.f4937b, updateOp.f4939d, 1);
                }
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: d */
            public void mo37440d(int i, int i2) {
                RecyclerView.this.m37563a(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f5330ta = true;
                recyclerView.f5324qa.f5414d += i2;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: a */
            public void mo37446a(int i, int i2, Object obj) {
                RecyclerView.this.m37564a(i, i2, obj);
                RecyclerView.this.f5332ua = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: b */
            public void mo37443b(AdapterHelper.UpdateOp updateOp) {
                m37441c(updateOp);
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: a */
            public void mo37445a(AdapterHelper.UpdateOp updateOp) {
                m37441c(updateOp);
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: a */
            public void mo37447a(int i, int i2) {
                RecyclerView.this.m37489h(i, i2);
                RecyclerView.this.f5330ta = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* renamed from: c */
            public void mo37442c(int i, int i2) {
                RecyclerView.this.m37493g(i, i2);
                RecyclerView.this.f5330ta = true;
            }
        });
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        ViewHolder i = m37484i(view);
        if (i != null) {
            if (i.isTmpDetached()) {
                i.clearTmpDetachFlag();
            } else if (!i.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + i + m37473n());
            }
        }
        view.clearAnimation();
        m37525b(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f5333v.m37352a(this, this.f5324qa, view, view2) && view2 != null) {
            m37551a(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f5333v.m37355a(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f5339y.size();
        for (int i = 0; i < size; i++) {
            this.f5339y.get(i).mo37230a(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f5278E != 0 || this.f5282G) {
            this.f5280F = true;
        } else {
            super.requestLayout();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s */
    public final void m37467s() {
        if (ViewCompat.m39592q(this) == 0) {
            ViewCompat.m39600i(this, 8);
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f5282G) {
            boolean a = layoutManager.mo37128a();
            boolean b = this.f5333v.mo37097b();
            if (a || b) {
                if (!a) {
                    i = 0;
                }
                if (!b) {
                    i2 = 0;
                }
                m37568a(i, i2, (MotionEvent) null);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m37549a(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public void setAccessibilityDelegateCompat(@Nullable RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
        this.f5338xa = recyclerViewAccessibilityDelegate;
        ViewCompat.m39642a(this, this.f5338xa);
    }

    public void setAdapter(@Nullable Adapter adapter) {
        setLayoutFrozen(false);
        m37548a(adapter, false, true);
        m37517b(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(@Nullable ChildDrawingOrderCallback childDrawingOrderCallback) {
        if (childDrawingOrderCallback != this.f5340ya) {
            this.f5340ya = childDrawingOrderCallback;
            setChildrenDrawingOrderEnabled(this.f5340ya != null);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f5321p) {
            m37465u();
        }
        this.f5321p = z;
        super.setClipToPadding(z);
        if (this.f5276D) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull EdgeEffectFactory edgeEffectFactory) {
        Preconditions.m39784a(edgeEffectFactory);
        this.f5293Q = edgeEffectFactory;
        m37465u();
    }

    public void setHasFixedSize(boolean z) {
        this.f5272B = z;
    }

    public void setItemAnimator(@Nullable ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.f5298V;
        if (itemAnimator2 != null) {
            itemAnimator2.mo37407b();
            this.f5298V.m37412a((ItemAnimator.ItemAnimatorListener) null);
        }
        this.f5298V = itemAnimator;
        ItemAnimator itemAnimator3 = this.f5298V;
        if (itemAnimator3 != null) {
            itemAnimator3.m37412a(this.f5334va);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.f5311k.m37240f(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(@Nullable LayoutManager layoutManager) {
        if (layoutManager != this.f5333v) {
            m37576N();
            if (this.f5333v != null) {
                ItemAnimator itemAnimator = this.f5298V;
                if (itemAnimator != null) {
                    itemAnimator.mo37407b();
                }
                this.f5333v.m37342b(this.f5311k);
                this.f5333v.m37334c(this.f5311k);
                this.f5311k.m37273a();
                if (this.f5270A) {
                    this.f5333v.m37353a(this, this.f5311k);
                }
                this.f5333v.m37319f((RecyclerView) null);
                this.f5333v = null;
            } else {
                this.f5311k.m37273a();
            }
            this.f5317n.m37892c();
            this.f5333v = layoutManager;
            if (layoutManager != null) {
                if (layoutManager.f5356b == null) {
                    this.f5333v.m37319f(this);
                    if (this.f5270A) {
                        this.f5333v.m37357a(this);
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f5356b.m37473n());
                }
            }
            this.f5311k.m37235j();
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m39695a(z);
    }

    public void setOnFlingListener(@Nullable OnFlingListener onFlingListener) {
        this.f5307ha = onFlingListener;
    }

    @Deprecated
    public void setOnScrollListener(@Nullable OnScrollListener onScrollListener) {
        this.f5326ra = onScrollListener;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f5316ma = z;
    }

    public void setRecycledViewPool(@Nullable RecycledViewPool recycledViewPool) {
        this.f5311k.m37263a(recycledViewPool);
    }

    public void setRecyclerListener(@Nullable RecyclerListener recyclerListener) {
        this.f5335w = recyclerListener;
    }

    public void setScrollState(int i) {
        if (i != this.f5299W) {
            this.f5299W = i;
            if (i != 2) {
                m37575O();
            }
            m37571a(i);
        }
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
            } else {
                this.f5306ga = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f5306ga = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(@Nullable ViewCacheExtension viewCacheExtension) {
        this.f5311k.m37262a(viewCacheExtension);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m39690c(i);
    }

    @Override // android.view.View, androidx.core.view.NestedScrollingChild
    public void stopNestedScroll() {
        getScrollingChildHelper().m39689d();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.f5282G) {
            m37532a("Do not suppressLayout in layout or scroll");
            if (!z) {
                this.f5282G = false;
                if (!(!this.f5280F || this.f5333v == null || this.f5331u == null)) {
                    requestLayout();
                }
                this.f5280F = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f5282G = true;
            this.f5284H = true;
            m37576N();
        }
    }

    /* renamed from: t */
    public final void m37466t() {
        this.f5317n = new ChildHelper(new ChildHelper.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.5
            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: a */
            public int mo37459a() {
                return RecyclerView.this.getChildCount();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: b */
            public void mo37454b() {
                int a = mo37459a();
                for (int i = 0; i < a; i++) {
                    View a2 = mo37458a(i);
                    RecyclerView.this.m37525b(a2);
                    a2.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: c */
            public int mo37450c(View view) {
                return RecyclerView.this.indexOfChild(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: d */
            public void mo37449d(View view) {
                ViewHolder i = RecyclerView.m37484i(view);
                if (i != null) {
                    i.onLeftHiddenState(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: a */
            public void mo37456a(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.m37553a(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: c */
            public void mo37451c(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.m37525b(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: a */
            public View mo37458a(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: a */
            public void mo37455a(View view, int i, ViewGroup.LayoutParams layoutParams) {
                ViewHolder i2 = RecyclerView.m37484i(view);
                if (i2 != null) {
                    if (i2.isTmpDetached() || i2.shouldIgnore()) {
                        i2.clearTmpDetachFlag();
                    } else {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + i2 + RecyclerView.this.m37473n());
                    }
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: b */
            public ViewHolder mo37452b(View view) {
                return RecyclerView.m37484i(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: b */
            public void mo37453b(int i) {
                ViewHolder i2;
                View a = mo37458a(i);
                if (!(a == null || (i2 = RecyclerView.m37484i(a)) == null)) {
                    if (!i2.isTmpDetached() || i2.shouldIgnore()) {
                        i2.addFlags(256);
                    } else {
                        throw new IllegalArgumentException("called detach on an already detached child " + i2 + RecyclerView.this.m37473n());
                    }
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* renamed from: a */
            public void mo37457a(View view) {
                ViewHolder i = RecyclerView.m37484i(view);
                if (i != null) {
                    i.onEnteredHiddenState(RecyclerView.this);
                }
            }
        });
    }

    /* renamed from: u */
    public void m37465u() {
        this.f5297U = null;
        this.f5295S = null;
        this.f5296T = null;
        this.f5294R = null;
    }

    /* renamed from: v */
    public boolean m37464v() {
        AccessibilityManager accessibilityManager = this.f5287K;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* renamed from: w */
    public boolean m37463w() {
        return this.f5291O > 0;
    }

    /* renamed from: x */
    public void m37462x() {
        int b = this.f5317n.m37895b();
        for (int i = 0; i < b; i++) {
            ((LayoutParams) this.f5317n.m37887e(i).getLayoutParams()).f5379c = true;
        }
        this.f5311k.m37238g();
    }

    /* renamed from: y */
    public void m37461y() {
        int b = this.f5317n.m37895b();
        for (int i = 0; i < b; i++) {
            ViewHolder i2 = m37484i(this.f5317n.m37887e(i));
            if (i2 != null && !i2.shouldIgnore()) {
                i2.addFlags(6);
            }
        }
        m37462x();
        this.f5311k.m37237h();
    }

    /* renamed from: z */
    public void m37460z() {
        this.f5291O++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ViewFlinger implements Runnable {

        /* renamed from: a */
        public int f5428a;

        /* renamed from: b */
        public int f5429b;

        /* renamed from: c */
        public OverScroller f5430c;

        /* renamed from: d */
        public Interpolator f5431d = RecyclerView.f5269i;

        /* renamed from: e */
        public boolean f5432e = false;

        /* renamed from: f */
        public boolean f5433f = false;

        public ViewFlinger() {
            this.f5430c = new OverScroller(RecyclerView.this.getContext(), RecyclerView.f5269i);
        }

        /* renamed from: a */
        public final void m37198a() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m39631a(RecyclerView.this, this);
        }

        /* renamed from: b */
        public void m37193b() {
            if (this.f5432e) {
                this.f5433f = true;
            } else {
                m37198a();
            }
        }

        /* renamed from: c */
        public void m37192c() {
            RecyclerView.this.removeCallbacks(this);
            this.f5430c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f5333v == null) {
                m37192c();
                return;
            }
            this.f5433f = false;
            this.f5432e = true;
            recyclerView.m37516c();
            OverScroller overScroller = this.f5430c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i3 = currX - this.f5428a;
                int i4 = currY - this.f5429b;
                this.f5428a = currX;
                this.f5429b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f5277Da;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m37561a(i3, i4, iArr, (int[]) null, 1)) {
                    int[] iArr2 = RecyclerView.this.f5277Da;
                    i3 -= iArr2[0];
                    i4 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m37527b(i3, i4);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f5331u != null) {
                    int[] iArr3 = recyclerView3.f5277Da;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m37562a(i3, i4, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f5277Da;
                    i = iArr4[0];
                    i2 = iArr4[1];
                    i3 -= i;
                    i4 -= i2;
                    SmoothScroller smoothScroller = recyclerView4.f5333v.f5361g;
                    if (smoothScroller != null && !smoothScroller.m37216d() && smoothScroller.m37215e()) {
                        int a = RecyclerView.this.f5324qa.m37206a();
                        if (a == 0) {
                            smoothScroller.m37212h();
                        } else if (smoothScroller.m37218c() >= a) {
                            smoothScroller.m37217c(a - 1);
                            smoothScroller.m37226a(i, i2);
                        } else {
                            smoothScroller.m37226a(i, i2);
                        }
                    }
                } else {
                    i2 = 0;
                    i = 0;
                }
                if (!RecyclerView.this.f5337x.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f5277Da;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m37569a(i, i2, i3, i4, null, 1, iArr5);
                int[] iArr6 = RecyclerView.this.f5277Da;
                int i5 = i3 - iArr6[0];
                int i6 = i4 - iArr6[1];
                if (!(i == 0 && i2 == 0)) {
                    RecyclerView.this.m37502e(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i5 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i6 != 0));
                SmoothScroller smoothScroller2 = RecyclerView.this.f5333v.f5361g;
                if ((smoothScroller2 != null && smoothScroller2.m37216d()) || !z) {
                    m37193b();
                    RecyclerView recyclerView6 = RecyclerView.this;
                    GapWorker gapWorker = recyclerView6.f5320oa;
                    if (gapWorker != null) {
                        gapWorker.m37823a(recyclerView6, i, i2);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i7 = i5 < 0 ? -currVelocity : i5 > 0 ? currVelocity : 0;
                        if (i6 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i6 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m37570a(i7, currVelocity);
                    }
                    if (RecyclerView.f5265e) {
                        RecyclerView.this.f5322pa.m37817a();
                    }
                }
            }
            SmoothScroller smoothScroller3 = RecyclerView.this.f5333v.f5361g;
            if (smoothScroller3 != null && smoothScroller3.m37216d()) {
                smoothScroller3.m37226a(0, 0);
            }
            this.f5432e = false;
            if (this.f5433f) {
                m37198a();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.m37486i(1);
        }

        /* renamed from: a */
        public void m37196a(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f5429b = 0;
            this.f5428a = 0;
            Interpolator interpolator = this.f5431d;
            Interpolator interpolator2 = RecyclerView.f5269i;
            if (interpolator != interpolator2) {
                this.f5431d = interpolator2;
                this.f5430c = new OverScroller(RecyclerView.this.getContext(), RecyclerView.f5269i);
            }
            this.f5430c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m37193b();
        }

        /* renamed from: a */
        public void m37194a(int i, int i2, int i3, @Nullable Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = m37195a(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.f5269i;
            }
            if (this.f5431d != interpolator) {
                this.f5431d = interpolator;
                this.f5430c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f5429b = 0;
            this.f5428a = 0;
            RecyclerView.this.setScrollState(2);
            this.f5430c.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.f5430c.computeScrollOffset();
            }
            m37193b();
        }

        /* renamed from: a */
        public final float m37197a(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        /* renamed from: a */
        public final int m37195a(int i, int i2, int i3, int i4) {
            int i5;
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int sqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int sqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            int width = z ? RecyclerView.this.getWidth() : RecyclerView.this.getHeight();
            int i6 = width / 2;
            float f = width;
            float f2 = i6;
            float a = f2 + (m37197a(Math.min(1.0f, (sqrt2 * 1.0f) / f)) * f2);
            if (sqrt > 0) {
                i5 = Math.round(Math.abs(a / sqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    abs = abs2;
                }
                i5 = (int) (((abs / f) + 1.0f) * 300.0f);
            }
            return Math.min(i5, (int) GSYVideoView.CHANGE_DELAY_TIME);
        }
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0521R.attr.recyclerViewStyle);
    }

    /* renamed from: i */
    public void m37487i() {
        int i;
        for (int size = this.f5279Ea.size() - 1; size >= 0; size--) {
            ViewHolder viewHolder = this.f5279Ea.get(size);
            if (viewHolder.itemView.getParent() == this && !viewHolder.shouldIgnore() && (i = viewHolder.mPendingAccessibilityState) != -1) {
                ViewCompat.m39602h(viewHolder.itemView, i);
                viewHolder.mPendingAccessibilityState = -1;
            }
        }
        this.f5279Ea.clear();
    }

    /* renamed from: j */
    public void m37483j() {
        if (this.f5297U == null) {
            this.f5297U = this.f5293Q.m37415a(this, 3);
            if (this.f5321p) {
                this.f5297U.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
            } else {
                this.f5297U.setSize(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class RecycledViewPool {

        /* renamed from: a */
        public SparseArray<ScrapData> f5381a = new SparseArray<>();

        /* renamed from: b */
        public int f5382b = 0;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class ScrapData {

            /* renamed from: a */
            public final ArrayList<ViewHolder> f5383a = new ArrayList<>();

            /* renamed from: b */
            public int f5384b = 5;

            /* renamed from: c */
            public long f5385c = 0;

            /* renamed from: d */
            public long f5386d = 0;
        }

        @Nullable
        /* renamed from: a */
        public ViewHolder m37284a(int i) {
            ScrapData scrapData = this.f5381a.get(i);
            if (scrapData == null || scrapData.f5383a.isEmpty()) {
                return null;
            }
            ArrayList<ViewHolder> arrayList = scrapData.f5383a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: b */
        public void m37278b() {
            for (int i = 0; i < this.f5381a.size(); i++) {
                this.f5381a.valueAt(i).f5383a.clear();
            }
        }

        /* renamed from: c */
        public void m37274c() {
            this.f5382b--;
        }

        /* renamed from: b */
        public void m37276b(int i, long j) {
            ScrapData b = m37277b(i);
            b.f5385c = m37281a(b.f5385c, j);
        }

        /* renamed from: b */
        public boolean m37275b(int i, long j, long j2) {
            long j3 = m37277b(i).f5385c;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: a */
        public void m37279a(ViewHolder viewHolder) {
            int itemViewType = viewHolder.getItemViewType();
            ArrayList<ViewHolder> arrayList = m37277b(itemViewType).f5383a;
            if (this.f5381a.get(itemViewType).f5384b > arrayList.size()) {
                viewHolder.resetInternal();
                arrayList.add(viewHolder);
            }
        }

        /* renamed from: b */
        public final ScrapData m37277b(int i) {
            ScrapData scrapData = this.f5381a.get(i);
            if (scrapData != null) {
                return scrapData;
            }
            ScrapData scrapData2 = new ScrapData();
            this.f5381a.put(i, scrapData2);
            return scrapData2;
        }

        /* renamed from: a */
        public long m37281a(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* renamed from: a */
        public void m37283a(int i, long j) {
            ScrapData b = m37277b(i);
            b.f5386d = m37281a(b.f5386d, j);
        }

        /* renamed from: a */
        public boolean m37282a(int i, long j, long j2) {
            long j3 = m37277b(i).f5386d;
            return j3 == 0 || j + j3 < j2;
        }

        /* renamed from: a */
        public void m37285a() {
            this.f5382b++;
        }

        /* renamed from: a */
        public void m37280a(Adapter adapter, Adapter adapter2, boolean z) {
            if (adapter != null) {
                m37274c();
            }
            if (!z && this.f5382b == 0) {
                m37278b();
            }
            if (adapter2 != null) {
                m37285a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class RecyclerViewDataObserver extends AdapterDataObserver {
        public RecyclerViewDataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8833a() {
            RecyclerView.this.m37532a((String) null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f5324qa.f5417g = true;
            recyclerView.m37517b(true);
            if (!RecyclerView.this.f5315m.m37938c()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: b */
        public void mo8829b(int i, int i2) {
            RecyclerView.this.m37532a((String) null);
            if (RecyclerView.this.f5315m.m37940b(i, i2)) {
                m37233b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: c */
        public void mo8828c(int i, int i2) {
            RecyclerView.this.m37532a((String) null);
            if (RecyclerView.this.f5315m.m37936c(i, i2)) {
                m37233b();
            }
        }

        /* renamed from: b */
        public void m37233b() {
            if (RecyclerView.f5264d) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f5272B && recyclerView.f5270A) {
                    ViewCompat.m39631a(recyclerView, recyclerView.f5323q);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f5286J = true;
            recyclerView2.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8830a(int i, int i2, Object obj) {
            RecyclerView.this.m37532a((String) null);
            if (RecyclerView.this.f5315m.m37945a(i, i2, obj)) {
                m37233b();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8831a(int i, int i2, int i3) {
            RecyclerView.this.m37532a((String) null);
            if (RecyclerView.this.f5315m.m37946a(i, i2, i3)) {
                m37233b();
            }
        }
    }

    public RecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5309j = new RecyclerViewDataObserver();
        this.f5311k = new Recycler();
        this.f5319o = new ViewInfoStore();
        this.f5323q = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f5276D && !recyclerView.isLayoutRequested()) {
                    RecyclerView recyclerView2 = RecyclerView.this;
                    if (!recyclerView2.f5270A) {
                        recyclerView2.requestLayout();
                    } else if (recyclerView2.f5282G) {
                        recyclerView2.f5280F = true;
                    } else {
                        recyclerView2.m37516c();
                    }
                }
            }
        };
        this.f5325r = new Rect();
        this.f5327s = new Rect();
        this.f5329t = new RectF();
        this.f5337x = new ArrayList<>();
        this.f5339y = new ArrayList<>();
        this.f5278E = 0;
        this.f5289M = false;
        this.f5290N = false;
        this.f5291O = 0;
        this.f5292P = 0;
        this.f5293Q = new EdgeEffectFactory();
        this.f5298V = new DefaultItemAnimator();
        this.f5299W = 0;
        this.f5300aa = -1;
        this.f5312ka = Float.MIN_VALUE;
        this.f5314la = Float.MIN_VALUE;
        boolean z = true;
        this.f5316ma = true;
        this.f5318na = new ViewFlinger();
        this.f5322pa = f5265e ? new GapWorker.LayoutPrefetchRegistryImpl() : null;
        this.f5324qa = new State();
        this.f5330ta = false;
        this.f5332ua = false;
        this.f5334va = new ItemAnimatorRestoreListener();
        this.f5336wa = false;
        this.f5342za = new int[2];
        this.f5273Ba = new int[2];
        this.f5275Ca = new int[2];
        this.f5277Da = new int[2];
        this.f5279Ea = new ArrayList();
        this.f5281Fa = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                ItemAnimator itemAnimator = RecyclerView.this.f5298V;
                if (itemAnimator != null) {
                    itemAnimator.mo37397i();
                }
                RecyclerView.this.f5336wa = false;
            }
        };
        this.f5283Ga = new ViewInfoStore.ProcessCallback() { // from class: androidx.recyclerview.widget.RecyclerView.4
            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* renamed from: a */
            public void mo36952a(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                RecyclerView.this.m37538a(viewHolder, itemHolderInfo, itemHolderInfo2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* renamed from: b */
            public void mo36951b(ViewHolder viewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                RecyclerView.this.f5311k.m37242e(viewHolder);
                RecyclerView.this.m37518b(viewHolder, itemHolderInfo, itemHolderInfo2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* renamed from: c */
            public void mo36950c(ViewHolder viewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                viewHolder.setIsRecyclable(false);
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f5289M) {
                    if (recyclerView.f5298V.mo37177a(viewHolder, viewHolder, itemHolderInfo, itemHolderInfo2)) {
                        RecyclerView.this.m37588B();
                    }
                } else if (recyclerView.f5298V.mo37172c(viewHolder, itemHolderInfo, itemHolderInfo2)) {
                    RecyclerView.this.m37588B();
                }
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* renamed from: a */
            public void mo36953a(ViewHolder viewHolder) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f5333v.m37368a(viewHolder.itemView, recyclerView.f5311k);
            }
        };
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5306ga = viewConfiguration.getScaledTouchSlop();
        this.f5312ka = ViewConfigurationCompat.m39548b(viewConfiguration, context);
        this.f5314la = ViewConfigurationCompat.m39547c(viewConfiguration, context);
        this.f5308ia = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5310ja = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f5298V.m37412a(this.f5334va);
        m37468r();
        m37466t();
        m37467s();
        if (ViewCompat.m39593p(this) == 0) {
            ViewCompat.m39602h(this, 1);
        }
        this.f5287K = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0521R.styleable.RecyclerView, i, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, C0521R.styleable.RecyclerView, attributeSet, obtainStyledAttributes, i, 0);
        }
        String string = obtainStyledAttributes.getString(C0521R.styleable.RecyclerView_layoutManager);
        if (obtainStyledAttributes.getInt(C0521R.styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f5321p = obtainStyledAttributes.getBoolean(C0521R.styleable.RecyclerView_android_clipToPadding, true);
        this.f5274C = obtainStyledAttributes.getBoolean(C0521R.styleable.RecyclerView_fastScrollEnabled, false);
        if (this.f5274C) {
            m37555a((StateListDrawable) obtainStyledAttributes.getDrawable(C0521R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), obtainStyledAttributes.getDrawable(C0521R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) obtainStyledAttributes.getDrawable(C0521R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), obtainStyledAttributes.getDrawable(C0521R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        obtainStyledAttributes.recycle();
        m37556a(context, string, attributeSet, i, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f5261a, i, 0);
            if (Build.VERSION.SDK_INT >= 29) {
                saveAttributeDataForStyleable(context, f5261a, attributeSet, obtainStyledAttributes2, i, 0);
            }
            z = obtainStyledAttributes2.getBoolean(0, true);
            obtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z);
    }

    /* renamed from: b */
    public void m37523b(@NonNull ItemDecoration itemDecoration) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.mo37100a("Cannot remove item decoration during a scroll  or layout");
        }
        this.f5337x.remove(itemDecoration);
        if (this.f5337x.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m37462x();
        requestLayout();
    }

    /* renamed from: n */
    public boolean m37472n(View view) {
        m37577M();
        boolean f = this.f5317n.m37884f(view);
        if (f) {
            ViewHolder i = m37484i(view);
            this.f5311k.m37242e(i);
            this.f5311k.m37245d(i);
        }
        m37510c(!f);
        return f;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public ViewHolder f5377a;

        /* renamed from: b */
        public final Rect f5378b = new Rect();

        /* renamed from: c */
        public boolean f5379c = true;

        /* renamed from: d */
        public boolean f5380d = false;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public int m37289a() {
            return this.f5377a.getLayoutPosition();
        }

        /* renamed from: b */
        public boolean m37288b() {
            return this.f5377a.isUpdated();
        }

        /* renamed from: c */
        public boolean m37287c() {
            return this.f5377a.isRemoved();
        }

        /* renamed from: d */
        public boolean m37286d() {
            return this.f5377a.isInvalid();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.recyclerview.widget.RecyclerView.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public Parcelable f5395c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5395c = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        /* renamed from: a */
        public void m37232a(SavedState savedState) {
            this.f5395c = savedState.f5395c;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f5395c, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public static class State {

        /* renamed from: b */
        public SparseArray<Object> f5412b;

        /* renamed from: m */
        public int f5423m;

        /* renamed from: n */
        public long f5424n;

        /* renamed from: o */
        public int f5425o;

        /* renamed from: p */
        public int f5426p;

        /* renamed from: q */
        public int f5427q;

        /* renamed from: a */
        public int f5411a = -1;

        /* renamed from: c */
        public int f5413c = 0;

        /* renamed from: d */
        public int f5414d = 0;

        /* renamed from: e */
        public int f5415e = 1;

        /* renamed from: f */
        public int f5416f = 0;

        /* renamed from: g */
        public boolean f5417g = false;

        /* renamed from: h */
        public boolean f5418h = false;

        /* renamed from: i */
        public boolean f5419i = false;

        /* renamed from: j */
        public boolean f5420j = false;

        /* renamed from: k */
        public boolean f5421k = false;

        /* renamed from: l */
        public boolean f5422l = false;

        /* renamed from: a */
        public void m37205a(int i) {
            if ((this.f5415e & i) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f5415e));
            }
        }

        /* renamed from: b */
        public int m37203b() {
            return this.f5411a;
        }

        /* renamed from: c */
        public boolean m37202c() {
            return this.f5411a != -1;
        }

        /* renamed from: d */
        public boolean m37201d() {
            return this.f5418h;
        }

        /* renamed from: e */
        public boolean m37200e() {
            return this.f5422l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f5411a + ", mData=" + this.f5412b + ", mItemCount=" + this.f5416f + ", mIsMeasuring=" + this.f5420j + ", mPreviousLayoutItemCount=" + this.f5413c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f5414d + ", mStructureChanged=" + this.f5417g + ", mInPreLayout=" + this.f5418h + ", mRunSimpleAnimations=" + this.f5421k + ", mRunPredictiveAnimations=" + this.f5422l + '}';
        }

        /* renamed from: a */
        public void m37204a(Adapter adapter) {
            this.f5415e = 1;
            this.f5416f = adapter.mo8888b();
            this.f5418h = false;
            this.f5419i = false;
            this.f5420j = false;
        }

        /* renamed from: a */
        public int m37206a() {
            return this.f5418h ? this.f5413c - this.f5414d : this.f5416f;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            return layoutManager.mo37117a(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m37473n());
    }

    /* renamed from: a */
    public final void m37556a(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        ClassLoader classLoader;
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String a = m37557a(context, trim);
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(a, false, classLoader).asSubclass(LayoutManager.class);
                    Object[] objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(f5268h);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                    } catch (NoSuchMethodException e) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e2) {
                            e2.initCause(e);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + a, e2);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((LayoutManager) constructor.newInstance(objArr));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + a, e3);
                } catch (ClassNotFoundException e4) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + a, e4);
                } catch (IllegalAccessException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + a, e5);
                } catch (InstantiationException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a, e6);
                } catch (InvocationTargetException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + a, e7);
                }
            }
        }
    }

    /* renamed from: c */
    public void m37516c() {
        if (!this.f5276D || this.f5289M) {
            TraceCompat.m39886a("RV FullInvalidate");
            m37504e();
            TraceCompat.m39887a();
        } else if (this.f5315m.m37938c()) {
            if (this.f5315m.m37933d(4) && !this.f5315m.m37933d(11)) {
                TraceCompat.m39886a("RV PartialInvalidate");
                m37577M();
                m37460z();
                this.f5315m.m37930e();
                if (!this.f5280F) {
                    if (m37469q()) {
                        m37504e();
                    } else {
                        this.f5315m.m37949a();
                    }
                }
                m37510c(true);
                m37589A();
                TraceCompat.m39887a();
            } else if (this.f5315m.m37938c()) {
                TraceCompat.m39886a("RV FullInvalidate");
                m37504e();
                TraceCompat.m39887a();
            }
        }
    }

    /* renamed from: h */
    public final void m37491h() {
        this.f5324qa.m37205a(4);
        m37577M();
        m37460z();
        State state = this.f5324qa;
        state.f5415e = 1;
        if (state.f5421k) {
            for (int a = this.f5317n.m37901a() - 1; a >= 0; a--) {
                ViewHolder i = m37484i(this.f5317n.m37891c(a));
                if (!i.shouldIgnore()) {
                    long e = m37500e(i);
                    ItemAnimator.ItemHolderInfo a2 = this.f5298V.m37411a(this.f5324qa, i);
                    ViewHolder a3 = this.f5319o.m36972a(e);
                    if (a3 == null || a3.shouldIgnore()) {
                        this.f5319o.m36964b(i, a2);
                    } else {
                        boolean b = this.f5319o.m36965b(a3);
                        boolean b2 = this.f5319o.m36965b(i);
                        if (!b || a3 != i) {
                            ItemAnimator.ItemHolderInfo f = this.f5319o.m36959f(a3);
                            this.f5319o.m36964b(i, a2);
                            ItemAnimator.ItemHolderInfo e2 = this.f5319o.m36960e(i);
                            if (f == null) {
                                m37558a(e, i, a3);
                            } else {
                                m37537a(a3, i, f, e2, b, b2);
                            }
                        } else {
                            this.f5319o.m36964b(i, a2);
                        }
                    }
                }
            }
            this.f5319o.m36967a(this.f5283Ga);
        }
        this.f5333v.m37334c(this.f5311k);
        State state2 = this.f5324qa;
        state2.f5413c = state2.f5416f;
        this.f5289M = false;
        this.f5290N = false;
        state2.f5421k = false;
        state2.f5422l = false;
        this.f5333v.f5362h = false;
        ArrayList<ViewHolder> arrayList = this.f5311k.f5388b;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager.f5368n) {
            layoutManager.f5367m = 0;
            layoutManager.f5368n = false;
            this.f5311k.m37235j();
        }
        this.f5333v.mo37070g(this.f5324qa);
        m37589A();
        m37510c(false);
        this.f5319o.m36973a();
        int[] iArr = this.f5342za;
        if (m37507d(iArr[0], iArr[1])) {
            m37502e(0, 0);
        }
        m37585E();
        m37581I();
    }

    /* renamed from: g */
    public final void m37495g() {
        m37577M();
        m37460z();
        this.f5324qa.m37205a(6);
        this.f5315m.m37942b();
        this.f5324qa.f5416f = this.f5331u.mo8888b();
        State state = this.f5324qa;
        state.f5414d = 0;
        state.f5418h = false;
        this.f5333v.mo31595e(this.f5311k, state);
        State state2 = this.f5324qa;
        state2.f5417g = false;
        this.f5313l = null;
        state2.f5421k = state2.f5421k && this.f5298V != null;
        this.f5324qa.f5415e = 4;
        m37589A();
        m37510c(false);
    }

    /* renamed from: d */
    public final boolean m37507d(int i, int i2) {
        m37530a(this.f5342za);
        int[] iArr = this.f5342za;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    /* renamed from: k */
    public Rect m37478k(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f5379c) {
            return layoutParams.f5378b;
        }
        if (this.f5324qa.m37201d() && (layoutParams.m37288b() || layoutParams.m37286d())) {
            return layoutParams.f5378b;
        }
        Rect rect = layoutParams.f5378b;
        rect.set(0, 0, 0, 0);
        int size = this.f5337x.size();
        for (int i = 0; i < size; i++) {
            this.f5325r.set(0, 0, 0, 0);
            this.f5337x.get(i).mo8803a(this.f5325r, view, this, this.f5324qa);
            int i2 = rect.left;
            Rect rect2 = this.f5325r;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f5379c = false;
        return rect;
    }

    /* renamed from: i */
    public void m37486i(int i) {
        getScrollingChildHelper().m39688d(i);
    }

    /* renamed from: j */
    public final int m37481j(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* renamed from: b */
    public void m37520b(@NonNull OnScrollListener onScrollListener) {
        List<OnScrollListener> list = this.f5328sa;
        if (list != null) {
            list.remove(onScrollListener);
        }
    }

    @Nullable
    /* renamed from: d */
    public ViewHolder m37506d(@NonNull View view) {
        View c = m37512c(view);
        if (c == null) {
            return null;
        }
        return m37488h(c);
    }

    /* renamed from: b */
    public void m37527b(int i, int i2) {
        boolean z;
        EdgeEffect edgeEffect = this.f5294R;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            z = false;
        } else {
            this.f5294R.onRelease();
            z = this.f5294R.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f5296T;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f5296T.onRelease();
            z |= this.f5296T.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f5295S;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f5295S.onRelease();
            z |= this.f5295S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f5297U;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f5297U.onRelease();
            z |= this.f5297U.isFinished();
        }
        if (z) {
            ViewCompat.m39662O(this);
        }
    }

    /* renamed from: d */
    public void m37508d(@AbstractC0070Px int i) {
        int a = this.f5317n.m37901a();
        for (int i2 = 0; i2 < a; i2++) {
            this.f5317n.m37891c(i2).offsetLeftAndRight(i);
        }
    }

    /* renamed from: d */
    public int m37505d(ViewHolder viewHolder) {
        if (viewHolder.hasAnyOfTheFlags(524) || !viewHolder.isBound()) {
            return -1;
        }
        return this.f5315m.m37948a(viewHolder.mPosition);
    }

    /* renamed from: f */
    public final void m37499f() {
        boolean z = true;
        this.f5324qa.m37205a(1);
        m37542a(this.f5324qa);
        this.f5324qa.f5420j = false;
        m37577M();
        this.f5319o.m36973a();
        m37460z();
        m37586D();
        m37579K();
        State state = this.f5324qa;
        if (!state.f5421k || !this.f5332ua) {
            z = false;
        }
        state.f5419i = z;
        this.f5332ua = false;
        this.f5330ta = false;
        State state2 = this.f5324qa;
        state2.f5418h = state2.f5422l;
        state2.f5416f = this.f5331u.mo8888b();
        m37530a(this.f5342za);
        if (this.f5324qa.f5421k) {
            int a = this.f5317n.m37901a();
            for (int i = 0; i < a; i++) {
                ViewHolder i2 = m37484i(this.f5317n.m37891c(i));
                if (!i2.shouldIgnore() && (!i2.isInvalid() || this.f5331u.m37428d())) {
                    this.f5319o.m36962c(i2, this.f5298V.m37410a(this.f5324qa, i2, ItemAnimator.m37409a(i2), i2.getUnmodifiedPayloads()));
                    if (this.f5324qa.f5419i && i2.isUpdated() && !i2.isRemoved() && !i2.shouldIgnore() && !i2.isInvalid()) {
                        this.f5319o.m36971a(m37500e(i2), i2);
                    }
                }
            }
        }
        if (this.f5324qa.f5422l) {
            m37578L();
            State state3 = this.f5324qa;
            boolean z2 = state3.f5417g;
            state3.f5417g = false;
            this.f5333v.mo31595e(this.f5311k, state3);
            this.f5324qa.f5417g = z2;
            for (int i3 = 0; i3 < this.f5317n.m37901a(); i3++) {
                ViewHolder i4 = m37484i(this.f5317n.m37891c(i3));
                if (!i4.shouldIgnore() && !this.f5319o.m36963c(i4)) {
                    int a2 = ItemAnimator.m37409a(i4);
                    boolean hasAnyOfTheFlags = i4.hasAnyOfTheFlags(8192);
                    if (!hasAnyOfTheFlags) {
                        a2 |= 4096;
                    }
                    ItemAnimator.ItemHolderInfo a3 = this.f5298V.m37410a(this.f5324qa, i4, a2, i4.getUnmodifiedPayloads());
                    if (hasAnyOfTheFlags) {
                        m37539a(i4, a3);
                    } else {
                        this.f5319o.m36968a(i4, a3);
                    }
                }
            }
            m37529b();
        } else {
            m37529b();
        }
        m37589A();
        m37510c(false);
        this.f5324qa.f5415e = 2;
    }

    /* renamed from: e */
    public long m37500e(ViewHolder viewHolder) {
        return this.f5331u.m37428d() ? viewHolder.getItemId() : viewHolder.mPosition;
    }

    /* renamed from: e */
    public void m37503e(@AbstractC0070Px int i) {
        int a = this.f5317n.m37901a();
        for (int i2 = 0; i2 < a; i2++) {
            this.f5317n.m37891c(i2).offsetTopAndBottom(i);
        }
    }

    /* renamed from: e */
    public void m37502e(int i, int i2) {
        this.f5292P++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        m37485i(i, i2);
        OnScrollListener onScrollListener = this.f5326ra;
        if (onScrollListener != null) {
            onScrollListener.mo20988a(this, i, i2);
        }
        List<OnScrollListener> list = this.f5328sa;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5328sa.get(size).mo20988a(this, i, i2);
            }
        }
        this.f5292P--;
    }

    /* renamed from: g */
    public void m37493g(int i, int i2) {
        int b = this.f5317n.m37895b();
        for (int i3 = 0; i3 < b; i3++) {
            ViewHolder i4 = m37484i(this.f5317n.m37887e(i3));
            if (i4 != null && !i4.shouldIgnore() && i4.mPosition >= i) {
                i4.offsetPosition(i2, false);
                this.f5324qa.f5417g = true;
            }
        }
        this.f5311k.m37271a(i, i2);
        requestLayout();
    }

    /* renamed from: k */
    public boolean m37479k(int i, int i2) {
        return getScrollingChildHelper().m39701a(i, i2);
    }

    /* renamed from: b */
    public void m37521b(@NonNull OnItemTouchListener onItemTouchListener) {
        this.f5339y.remove(onItemTouchListener);
        if (this.f5341z == onItemTouchListener) {
            this.f5341z = null;
        }
    }

    /* renamed from: a */
    public final String m37557a(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    /* renamed from: c */
    public void m37510c(boolean z) {
        if (this.f5278E < 1) {
            this.f5278E = 1;
        }
        if (!z && !this.f5282G) {
            this.f5280F = false;
        }
        if (this.f5278E == 1) {
            if (z && this.f5280F && !this.f5282G && this.f5333v != null && this.f5331u != null) {
                m37504e();
            }
            if (!this.f5282G) {
                this.f5280F = false;
            }
        }
        this.f5278E--;
    }

    /* renamed from: b */
    public final boolean m37526b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f5339y.size();
        for (int i = 0; i < size; i++) {
            OnItemTouchListener onItemTouchListener = this.f5339y.get(i);
            if (onItemTouchListener.mo37229b(this, motionEvent) && action != 3) {
                this.f5341z = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public int m37492g(@NonNull View view) {
        ViewHolder i = m37484i(view);
        if (i != null) {
            return i.getLayoutPosition();
        }
        return -1;
    }

    @Nullable
    /* renamed from: e */
    public static RecyclerView m37501e(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView e = m37501e(viewGroup.getChildAt(i));
            if (e != null) {
                return e;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m37548a(@Nullable Adapter adapter, boolean z, boolean z2) {
        Adapter adapter2 = this.f5331u;
        if (adapter2 != null) {
            adapter2.m37432b(this.f5309j);
            this.f5331u.mo31979b(this);
        }
        if (!z || z2) {
            m37583G();
        }
        this.f5315m.m37928f();
        Adapter adapter3 = this.f5331u;
        this.f5331u = adapter;
        if (adapter != null) {
            adapter.m37436a(this.f5309j);
            adapter.mo31997a(this);
        }
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.m37364a(adapter3, this.f5331u);
        }
        this.f5311k.m37264a(adapter3, this.f5331u, z);
        this.f5324qa.f5417g = true;
    }

    /* renamed from: b */
    public void m37518b(@NonNull ViewHolder viewHolder, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @Nullable ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        m37541a(viewHolder);
        viewHolder.setIsRecyclable(false);
        if (this.f5298V.mo37174b(viewHolder, itemHolderInfo, itemHolderInfo2)) {
            m37588B();
        }
    }

    /* renamed from: b */
    public void m37529b() {
        int b = this.f5317n.m37895b();
        for (int i = 0; i < b; i++) {
            ViewHolder i2 = m37484i(this.f5317n.m37887e(i));
            if (!i2.shouldIgnore()) {
                i2.clearOldPosition();
            }
        }
        this.f5311k.m37258b();
    }

    /* renamed from: c */
    public final void m37513c(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f5300aa) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f5300aa = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f5304ea = x;
            this.f5302ca = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f5305fa = y;
            this.f5303da = y;
        }
    }

    /* renamed from: b */
    public boolean m37519b(ViewHolder viewHolder) {
        ItemAnimator itemAnimator = this.f5298V;
        return itemAnimator == null || itemAnimator.mo37408a(viewHolder, viewHolder.getUnmodifiedPayloads());
    }

    /* renamed from: c */
    public void m37514c(int i, int i2) {
        setMeasuredDimension(LayoutManager.m37385a(i, getPaddingLeft() + getPaddingRight(), ViewCompat.m39589t(this)), LayoutManager.m37385a(i2, getPaddingTop() + getPaddingBottom(), ViewCompat.m39590s(this)));
    }

    /* renamed from: a */
    public void m37545a(@NonNull OnChildAttachStateChangeListener onChildAttachStateChangeListener) {
        if (this.f5288L == null) {
            this.f5288L = new ArrayList();
        }
        this.f5288L.add(onChildAttachStateChangeListener);
    }

    /* renamed from: b */
    public void m37517b(boolean z) {
        this.f5290N = z | this.f5290N;
        this.f5289M = true;
        m37461y();
    }

    /* renamed from: a */
    public final void m37541a(ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        boolean z = view.getParent() == this;
        this.f5311k.m37242e(m37488h(view));
        if (viewHolder.isTmpDetached()) {
            this.f5317n.m37898a(view, -1, view.getLayoutParams(), true);
        } else if (!z) {
            this.f5317n.m37896a(view, true);
        } else {
            this.f5317n.m37899a(view);
        }
    }

    @Nullable
    /* renamed from: b */
    public ViewHolder m37528b(int i) {
        ViewHolder viewHolder = null;
        if (this.f5289M) {
            return null;
        }
        int b = this.f5317n.m37895b();
        for (int i2 = 0; i2 < b; i2++) {
            ViewHolder i3 = m37484i(this.f5317n.m37887e(i2));
            if (i3 != null && !i3.isRemoved() && m37505d(i3) == i) {
                if (!this.f5317n.m37888d(i3.itemView)) {
                    return i3;
                }
                viewHolder = i3;
            }
        }
        return viewHolder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    @androidx.annotation.Nullable
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View m37512c(@androidx.annotation.NonNull android.view.View r3) {
        /*
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
        L4:
            if (r0 == 0) goto L14
            if (r0 == r2) goto L14
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L14
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r0 = r3.getParent()
            goto L4
        L14:
            if (r0 != r2) goto L17
            goto L18
        L17:
            r3 = 0
        L18:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m37512c(android.view.View):android.view.View");
    }

    /* renamed from: h */
    public void m37489h(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int b = this.f5317n.m37895b();
        if (i < i2) {
            i5 = i;
            i4 = i2;
            i3 = -1;
        } else {
            i4 = i;
            i5 = i2;
            i3 = 1;
        }
        for (int i7 = 0; i7 < b; i7++) {
            ViewHolder i8 = m37484i(this.f5317n.m37887e(i7));
            if (i8 != null && (i6 = i8.mPosition) >= i5 && i6 <= i4) {
                if (i6 == i) {
                    i8.offsetPosition(i2 - i, false);
                } else {
                    i8.offsetPosition(i3, false);
                }
                this.f5324qa.f5417g = true;
            }
        }
        this.f5311k.m37256b(i, i2);
        requestLayout();
    }

    /* renamed from: c */
    public static void m37511c(@NonNull ViewHolder viewHolder) {
        WeakReference<RecyclerView> weakReference = viewHolder.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView != viewHolder.itemView) {
                    ViewParent parent = recyclerView.getParent();
                    recyclerView = parent instanceof View ? (View) parent : null;
                } else {
                    return;
                }
            }
            viewHolder.mNestedRecyclerView = null;
        }
    }

    /* renamed from: a */
    public void m37546a(@NonNull ItemDecoration itemDecoration, int i) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.mo37100a("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f5337x.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f5337x.add(itemDecoration);
        } else {
            this.f5337x.add(i, itemDecoration);
        }
        m37462x();
        requestLayout();
    }

    /* renamed from: b */
    public static void m37524b(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f5378b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    /* renamed from: h */
    public ViewHolder m37488h(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m37484i(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: a */
    public void m37547a(@NonNull ItemDecoration itemDecoration) {
        m37546a(itemDecoration, -1);
    }

    /* renamed from: b */
    public void m37525b(View view) {
        ViewHolder i = m37484i(view);
        m37474m(view);
        Adapter adapter = this.f5331u;
        if (!(adapter == null || i == null)) {
            adapter.mo32007c((Adapter) i);
        }
        List<OnChildAttachStateChangeListener> list = this.f5288L;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5288L.get(size).mo36148a(view);
            }
        }
    }

    /* renamed from: a */
    public void m37543a(@NonNull OnScrollListener onScrollListener) {
        if (this.f5328sa == null) {
            this.f5328sa = new ArrayList();
        }
        this.f5328sa.add(onScrollListener);
    }

    /* renamed from: f */
    public int m37496f(@NonNull View view) {
        ViewHolder i = m37484i(view);
        if (i != null) {
            return i.getAdapterPosition();
        }
        return -1;
    }

    /* renamed from: a */
    public void m37562a(int i, int i2, @Nullable int[] iArr) {
        m37577M();
        m37460z();
        TraceCompat.m39886a("RV Scroll");
        m37542a(this.f5324qa);
        int a = i != 0 ? this.f5333v.mo31597a(i, this.f5311k, this.f5324qa) : 0;
        int b = i2 != 0 ? this.f5333v.mo31596b(i2, this.f5311k, this.f5324qa) : 0;
        TraceCompat.m39887a();
        m37582H();
        m37589A();
        m37510c(false);
        if (iArr != null) {
            iArr[0] = a;
            iArr[1] = b;
        }
    }

    /* renamed from: a */
    public boolean m37568a(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        m37516c();
        if (this.f5331u != null) {
            int[] iArr = this.f5277Da;
            iArr[0] = 0;
            iArr[1] = 0;
            m37562a(i, i2, iArr);
            int[] iArr2 = this.f5277Da;
            int i7 = iArr2[0];
            int i8 = iArr2[1];
            i4 = i - i7;
            i3 = i2 - i8;
            i5 = i8;
            i6 = i7;
        } else {
            i6 = 0;
            i5 = 0;
            i4 = 0;
            i3 = 0;
        }
        if (!this.f5337x.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f5277Da;
        iArr3[0] = 0;
        iArr3[1] = 0;
        int i9 = i6;
        m37569a(i6, i5, i4, i3, this.f5273Ba, 0, iArr3);
        int[] iArr4 = this.f5277Da;
        int i10 = i4 - iArr4[0];
        int i11 = i3 - iArr4[1];
        boolean z = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.f5304ea;
        int[] iArr5 = this.f5273Ba;
        this.f5304ea = i12 - iArr5[0];
        this.f5305fa -= iArr5[1];
        int[] iArr6 = this.f5275Ca;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !MotionEventCompat.m39706e(motionEvent, 8194)) {
                m37572a(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            m37527b(i, i2);
        }
        if (!(i9 == 0 && i5 == 0)) {
            m37502e(i9, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i9 == 0 && i5 == 0) ? false : true;
    }

    /* renamed from: a */
    public void m37567a(@AbstractC0070Px int i, @AbstractC0070Px int i2, @Nullable Interpolator interpolator) {
        m37566a(i, i2, interpolator, Integer.MIN_VALUE);
    }

    /* renamed from: a */
    public void m37566a(@AbstractC0070Px int i, @AbstractC0070Px int i2, @Nullable Interpolator interpolator, int i3) {
        m37565a(i, i2, interpolator, i3, false);
    }

    /* renamed from: a */
    public void m37565a(@AbstractC0070Px int i, @AbstractC0070Px int i2, @Nullable Interpolator interpolator, int i3, boolean z) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.f5282G) {
            int i4 = 0;
            if (!layoutManager.mo37128a()) {
                i = 0;
            }
            if (!this.f5333v.mo37097b()) {
                i2 = 0;
            }
            if (i != 0 || i2 != 0) {
                if (i3 == Integer.MIN_VALUE || i3 > 0) {
                    if (z) {
                        if (i != 0) {
                            i4 = 1;
                        }
                        if (i2 != 0) {
                            i4 |= 2;
                        }
                        m37479k(i4, 1);
                    }
                    this.f5318na.m37194a(i, i2, i3, interpolator);
                    return;
                }
                scrollBy(i, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37572a(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L21
            r6.m37480k()
            android.widget.EdgeEffect r3 = r6.f5294R
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
            androidx.core.widget.EdgeEffectCompat.m39260a(r3, r4, r9)
        L1f:
            r9 = 1
            goto L3c
        L21:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L3b
            r6.m37477l()
            android.widget.EdgeEffect r3 = r6.f5296T
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.EdgeEffectCompat.m39260a(r3, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L56
            r6.m37475m()
            android.widget.EdgeEffect r9 = r6.f5295S
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.EdgeEffectCompat.m39260a(r9, r0, r7)
            goto L72
        L56:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L71
            r6.m37483j()
            android.widget.EdgeEffect r9 = r6.f5297U
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.EdgeEffectCompat.m39260a(r9, r3, r0)
            goto L72
        L71:
            r1 = r9
        L72:
            if (r1 != 0) goto L7c
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L7c
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L7f
        L7c:
            androidx.core.view.ViewCompat.m39662O(r6)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m37572a(float, float, float, float):void");
    }

    /* renamed from: a */
    public void m37570a(int i, int i2) {
        if (i < 0) {
            m37480k();
            if (this.f5294R.isFinished()) {
                this.f5294R.onAbsorb(-i);
            }
        } else if (i > 0) {
            m37477l();
            if (this.f5296T.isFinished()) {
                this.f5296T.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            m37475m();
            if (this.f5295S.isFinished()) {
                this.f5295S.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            m37483j();
            if (this.f5297U.isFinished()) {
                this.f5297U.onAbsorb(i2);
            }
        }
        if (i != 0 || i2 != 0) {
            ViewCompat.m39662O(this);
        }
    }

    /* renamed from: a */
    public final boolean m37550a(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || m37512c(view2) == null) {
            return false;
        }
        if (view == null || m37512c(view) == null) {
            return true;
        }
        this.f5325r.set(0, 0, view.getWidth(), view.getHeight());
        this.f5327s.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f5325r);
        offsetDescendantRectToMyCoords(view2, this.f5327s);
        char c = 65535;
        int i3 = this.f5333v.m37309k() == 1 ? -1 : 1;
        Rect rect = this.f5325r;
        int i4 = rect.left;
        int i5 = this.f5327s.left;
        if ((i4 < i5 || rect.right <= i5) && this.f5325r.right < this.f5327s.right) {
            i2 = 1;
        } else {
            Rect rect2 = this.f5325r;
            int i6 = rect2.right;
            int i7 = this.f5327s.right;
            i2 = ((i6 > i7 || rect2.left >= i7) && this.f5325r.left > this.f5327s.left) ? -1 : 0;
        }
        Rect rect3 = this.f5325r;
        int i8 = rect3.top;
        int i9 = this.f5327s.top;
        if ((i8 < i9 || rect3.bottom <= i9) && this.f5325r.bottom < this.f5327s.bottom) {
            c = 1;
        } else {
            Rect rect4 = this.f5325r;
            int i10 = rect4.bottom;
            int i11 = this.f5327s.bottom;
            if ((i10 <= i11 && rect4.top < i11) || this.f5325r.top <= this.f5327s.top) {
                c = 0;
            }
        }
        if (i == 1) {
            return c < 0 || (c == 0 && i2 * i3 <= 0);
        }
        if (i == 2) {
            return c > 0 || (c == 0 && i2 * i3 >= 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return c < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return c > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + m37473n());
    }

    /* renamed from: a */
    public final void m37551a(@NonNull View view, @Nullable View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f5325r.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f5379c) {
                Rect rect = layoutParams2.f5378b;
                Rect rect2 = this.f5325r;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f5325r);
            offsetRectIntoDescendantCoords(view, this.f5325r);
        }
        this.f5333v.mo36139a(this, view, this.f5325r, !this.f5276D, view2 == null);
    }

    /* renamed from: a */
    public void m37532a(String str) {
        if (m37463w()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m37473n());
            }
            throw new IllegalStateException(str);
        } else if (this.f5292P > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m37473n()));
        }
    }

    /* renamed from: a */
    public void m37544a(@NonNull OnItemTouchListener onItemTouchListener) {
        this.f5339y.add(onItemTouchListener);
    }

    /* renamed from: a */
    public final boolean m37554a(MotionEvent motionEvent) {
        OnItemTouchListener onItemTouchListener = this.f5341z;
        if (onItemTouchListener != null) {
            onItemTouchListener.mo37231a(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f5341z = null;
            }
            return true;
        } else if (motionEvent.getAction() == 0) {
            return false;
        } else {
            return m37526b(motionEvent);
        }
    }

    /* renamed from: a */
    public final void m37574a() {
        m37580J();
        setScrollState(0);
    }

    /* renamed from: a */
    public void m37531a(boolean z) {
        this.f5291O--;
        if (this.f5291O < 1) {
            this.f5291O = 0;
            if (z) {
                m37509d();
                m37487i();
            }
        }
    }

    /* renamed from: a */
    public boolean m37549a(AccessibilityEvent accessibilityEvent) {
        if (!m37463w()) {
            return false;
        }
        int a = accessibilityEvent != null ? AccessibilityEventCompat.m39437a(accessibilityEvent) : 0;
        if (a == 0) {
            a = 0;
        }
        this.f5285I = a | this.f5285I;
        return true;
    }

    /* renamed from: a */
    public final void m37542a(State state) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f5318na.f5430c;
            state.f5426p = overScroller.getFinalX() - overScroller.getCurrX();
            state.f5427q = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        state.f5426p = 0;
        state.f5427q = 0;
    }

    /* renamed from: a */
    public final void m37558a(long j, ViewHolder viewHolder, ViewHolder viewHolder2) {
        int a = this.f5317n.m37901a();
        for (int i = 0; i < a; i++) {
            ViewHolder i2 = m37484i(this.f5317n.m37891c(i));
            if (i2 != viewHolder && m37500e(i2) == j) {
                Adapter adapter = this.f5331u;
                if (adapter == null || !adapter.m37428d()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + i2 + " \n View Holder 2:" + viewHolder + m37473n());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + i2 + " \n View Holder 2:" + viewHolder + m37473n());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + viewHolder2 + " cannot be found but it is necessary for " + viewHolder + m37473n());
    }

    /* renamed from: a */
    public void m37539a(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo) {
        viewHolder.setFlags(0, 8192);
        if (this.f5324qa.f5419i && viewHolder.isUpdated() && !viewHolder.isRemoved() && !viewHolder.shouldIgnore()) {
            this.f5319o.m36971a(m37500e(viewHolder), viewHolder);
        }
        this.f5319o.m36962c(viewHolder, itemHolderInfo);
    }

    /* renamed from: a */
    public final void m37530a(int[] iArr) {
        int a = this.f5317n.m37901a();
        if (a == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < a; i3++) {
            ViewHolder i4 = m37484i(this.f5317n.m37891c(i3));
            if (!i4.shouldIgnore()) {
                int layoutPosition = i4.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* renamed from: a */
    public void m37538a(@NonNull ViewHolder viewHolder, @Nullable ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        viewHolder.setIsRecyclable(false);
        if (this.f5298V.mo37179a(viewHolder, itemHolderInfo, itemHolderInfo2)) {
            m37588B();
        }
    }

    /* renamed from: a */
    public final void m37537a(@NonNull ViewHolder viewHolder, @NonNull ViewHolder viewHolder2, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo, @NonNull ItemAnimator.ItemHolderInfo itemHolderInfo2, boolean z, boolean z2) {
        viewHolder.setIsRecyclable(false);
        if (z) {
            m37541a(viewHolder);
        }
        if (viewHolder != viewHolder2) {
            if (z2) {
                m37541a(viewHolder2);
            }
            viewHolder.mShadowedHolder = viewHolder2;
            m37541a(viewHolder);
            this.f5311k.m37242e(viewHolder);
            viewHolder2.setIsRecyclable(false);
            viewHolder2.mShadowingHolder = viewHolder;
        }
        if (this.f5298V.mo37177a(viewHolder, viewHolder2, itemHolderInfo, itemHolderInfo2)) {
            m37588B();
        }
    }

    /* renamed from: a */
    public void m37563a(int i, int i2, boolean z) {
        int i3 = i + i2;
        int b = this.f5317n.m37895b();
        for (int i4 = 0; i4 < b; i4++) {
            ViewHolder i5 = m37484i(this.f5317n.m37887e(i4));
            if (i5 != null && !i5.shouldIgnore()) {
                int i6 = i5.mPosition;
                if (i6 >= i3) {
                    i5.offsetPosition(-i2, z);
                    this.f5324qa.f5417g = true;
                } else if (i6 >= i) {
                    i5.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.f5324qa.f5417g = true;
                }
            }
        }
        this.f5311k.m37270a(i, i2, z);
        requestLayout();
    }

    /* renamed from: a */
    public void m37564a(int i, int i2, Object obj) {
        int i3;
        int b = this.f5317n.m37895b();
        int i4 = i + i2;
        for (int i5 = 0; i5 < b; i5++) {
            View e = this.f5317n.m37887e(i5);
            ViewHolder i6 = m37484i(e);
            if (i6 != null && !i6.shouldIgnore() && (i3 = i6.mPosition) >= i && i3 < i4) {
                i6.addFlags(2);
                i6.addChangePayload(obj);
                ((LayoutParams) e.getLayoutParams()).f5379c = true;
            }
        }
        this.f5311k.m37250c(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[SYNTHETIC] */
    @androidx.annotation.Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.recyclerview.widget.RecyclerView.ViewHolder m37560a(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.ChildHelper r0 = r5.f5317n
            int r0 = r0.m37895b()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.ChildHelper r3 = r5.f5317n
            android.view.View r3 = r3.m37887e(r2)
            androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = m37484i(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.ChildHelper r1 = r5.f5317n
            android.view.View r4 = r3.itemView
            boolean r1 = r1.m37888d(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m37560a(int, boolean):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* renamed from: a */
    public ViewHolder m37559a(long j) {
        Adapter adapter = this.f5331u;
        ViewHolder viewHolder = null;
        if (adapter != null && adapter.m37428d()) {
            int b = this.f5317n.m37895b();
            for (int i = 0; i < b; i++) {
                ViewHolder i2 = m37484i(this.f5317n.m37887e(i));
                if (i2 != null && !i2.isRemoved() && i2.getItemId() == j) {
                    if (!this.f5317n.m37888d(i2.itemView)) {
                        return i2;
                    }
                    viewHolder = i2;
                }
            }
        }
        return viewHolder;
    }

    @Nullable
    /* renamed from: a */
    public View m37573a(float f, float f2) {
        for (int a = this.f5317n.m37901a() - 1; a >= 0; a--) {
            View c = this.f5317n.m37891c(a);
            float translationX = c.getTranslationX();
            float translationY = c.getTranslationY();
            if (f >= c.getLeft() + translationX && f <= c.getRight() + translationX && f2 >= c.getTop() + translationY && f2 <= c.getBottom() + translationY) {
                return c;
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m37552a(@NonNull View view, @NonNull Rect rect) {
        m37524b(view, rect);
    }

    /* renamed from: a */
    public void m37571a(int i) {
        LayoutManager layoutManager = this.f5333v;
        if (layoutManager != null) {
            layoutManager.mo37071g(i);
        }
        m37498f(i);
        OnScrollListener onScrollListener = this.f5326ra;
        if (onScrollListener != null) {
            onScrollListener.mo20989a(this, i);
        }
        List<OnScrollListener> list = this.f5328sa;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5328sa.get(size).mo20989a(this, i);
            }
        }
    }

    /* renamed from: a */
    public void m37553a(View view) {
        ViewHolder i = m37484i(view);
        m37476l(view);
        Adapter adapter = this.f5331u;
        if (!(adapter == null || i == null)) {
            adapter.mo31980b((Adapter) i);
        }
        List<OnChildAttachStateChangeListener> list = this.f5288L;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.f5288L.get(size).mo36147b(view);
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public boolean m37540a(ViewHolder viewHolder, int i) {
        if (m37463w()) {
            viewHolder.mPendingAccessibilityState = i;
            this.f5279Ea.add(viewHolder);
            return false;
        }
        ViewCompat.m39602h(viewHolder.itemView, i);
        return true;
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m37555a(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m37473n());
        }
        Resources resources = getContext().getResources();
        new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C0521R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(C0521R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(C0521R.dimen.fastscroll_margin));
    }

    /* renamed from: a */
    public final void m37569a(int i, int i2, int i3, int i4, int[] iArr, int i5, @NonNull int[] iArr2) {
        getScrollingChildHelper().m39699a(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* renamed from: a */
    public boolean m37561a(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m39697a(i, i2, iArr, iArr2, i3);
    }
}
