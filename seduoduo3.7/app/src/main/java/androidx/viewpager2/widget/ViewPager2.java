package androidx.viewpager2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.C0715R;
import androidx.viewpager2.adapter.StatefulAdapter;
import com.lody.virtual.remote.VParceledListSlice;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: a */
    public static boolean f6483a = true;

    /* renamed from: e */
    public int f6487e;

    /* renamed from: h */
    public LinearLayoutManager f6490h;

    /* renamed from: j */
    public Parcelable f6492j;

    /* renamed from: k */
    public RecyclerView f6493k;

    /* renamed from: l */
    public PagerSnapHelper f6494l;

    /* renamed from: m */
    public ScrollEventAdapter f6495m;

    /* renamed from: n */
    public CompositeOnPageChangeCallback f6496n;

    /* renamed from: o */
    public FakeDrag f6497o;

    /* renamed from: p */
    public PageTransformerAdapter f6498p;

    /* renamed from: u */
    public AccessibilityProvider f6503u;

    /* renamed from: b */
    public final Rect f6484b = new Rect();

    /* renamed from: c */
    public final Rect f6485c = new Rect();

    /* renamed from: d */
    public CompositeOnPageChangeCallback f6486d = new CompositeOnPageChangeCallback(3);

    /* renamed from: f */
    public boolean f6488f = false;

    /* renamed from: g */
    public RecyclerView.AdapterDataObserver f6489g = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.1
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8833a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f6488f = true;
            viewPager2.f6495m.m36167g();
        }
    };

    /* renamed from: i */
    public int f6491i = -1;

    /* renamed from: q */
    public RecyclerView.ItemAnimator f6499q = null;

    /* renamed from: r */
    public boolean f6500r = false;

    /* renamed from: s */
    public boolean f6501s = true;

    /* renamed from: t */
    public int f6502t = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class AccessibilityProvider {
        public AccessibilityProvider() {
        }

        /* renamed from: a */
        public void mo36136a(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: a */
        public void mo36135a(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: a */
        public void mo36145a(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        /* renamed from: a */
        public void mo36134a(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        /* renamed from: a */
        public void mo36133a(@NonNull CompositeOnPageChangeCallback compositeOnPageChangeCallback, @NonNull RecyclerView recyclerView) {
        }

        /* renamed from: a */
        public boolean mo36138a() {
            return false;
        }

        /* renamed from: a */
        public boolean mo36146a(int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo36137a(int i, Bundle bundle) {
            return false;
        }

        /* renamed from: b */
        public void mo36130b(@Nullable RecyclerView.Adapter<?> adapter) {
        }

        /* renamed from: b */
        public boolean mo36144b() {
            return false;
        }

        /* renamed from: b */
        public boolean mo36132b(int i, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: c */
        public String mo36129c() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: d */
        public void mo36126d() {
        }

        /* renamed from: e */
        public CharSequence mo36142e() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: f */
        public void mo36125f() {
        }

        /* renamed from: g */
        public void mo36124g() {
        }

        /* renamed from: h */
        public void mo36123h() {
        }

        /* renamed from: i */
        public void mo36122i() {
        }

        /* renamed from: b */
        public boolean mo36143b(int i) {
            throw new IllegalStateException("Not implemented.");
        }
    }

    /* loaded from: classes.dex */
    private static abstract class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
        public DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public final void mo8832a(int i, int i2) {
            mo8833a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: b */
        public final void mo8829b(int i, int i2) {
            mo8833a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: c */
        public final void mo8828c(int i, int i2) {
            mo8833a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public final void mo8830a(int i, int i2, @Nullable Object obj) {
            mo8833a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public final void mo8831a(int i, int i2, int i3) {
            mo8833a();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface OffscreenPageLimit {
    }

    /* loaded from: classes.dex */
    public static abstract class OnPageChangeCallback {
        /* renamed from: a */
        public void mo14720a(int i) {
        }

        /* renamed from: a */
        public void mo14719a(int i, float f, @AbstractC0070Px int i2) {
        }

        /* renamed from: b */
        public void mo9832b(int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Orientation {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class PageAwareAccessibilityProvider extends AccessibilityProvider {

        /* renamed from: a */
        public final AccessibilityViewCommand f6504a = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.1
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* renamed from: a */
            public boolean mo21443a(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                PageAwareAccessibilityProvider.this.m36128c(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        };

        /* renamed from: b */
        public final AccessibilityViewCommand f6505b = new AccessibilityViewCommand() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.2
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* renamed from: a */
            public boolean mo21443a(@NonNull View view, @Nullable AccessibilityViewCommand.CommandArguments commandArguments) {
                PageAwareAccessibilityProvider.this.m36128c(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        };

        /* renamed from: c */
        public RecyclerView.AdapterDataObserver f6506c;

        public PageAwareAccessibilityProvider() {
            super();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public void mo36133a(@NonNull CompositeOnPageChangeCallback compositeOnPageChangeCallback, @NonNull RecyclerView recyclerView) {
            ViewCompat.m39602h(recyclerView, 2);
            this.f6506c = new DataSetChangeObserver() { // from class: androidx.viewpager2.widget.ViewPager2.PageAwareAccessibilityProvider.3
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                /* renamed from: a */
                public void mo8833a() {
                    PageAwareAccessibilityProvider.this.m36121j();
                }
            };
            if (ViewCompat.m39593p(ViewPager2.this) == 0) {
                ViewCompat.m39602h(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public boolean mo36138a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public boolean mo36137a(int i, Bundle bundle) {
            return i == 8192 || i == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: b */
        public void mo36130b(@Nullable RecyclerView.Adapter<?> adapter) {
            if (adapter != null) {
                adapter.m37432b(this.f6506c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: c */
        public String mo36129c() {
            if (mo36138a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: d */
        public void mo36126d() {
            m36121j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: f */
        public void mo36125f() {
            m36121j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: g */
        public void mo36124g() {
            m36121j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: h */
        public void mo36123h() {
            m36121j();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: i */
        public void mo36122i() {
            m36121j();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(2048);
            }
        }

        /* renamed from: j */
        public void m36121j() {
            int b;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i = 16908360;
            ViewCompat.m39606f(viewPager2, 16908360);
            ViewCompat.m39606f(viewPager2, 16908361);
            ViewCompat.m39606f(viewPager2, 16908358);
            ViewCompat.m39606f(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() != null && (b = ViewPager2.this.getAdapter().mo8888b()) != 0 && ViewPager2.this.m36152d()) {
                if (ViewPager2.this.getOrientation() == 0) {
                    boolean c = ViewPager2.this.m36153c();
                    int i2 = c ? 16908360 : 16908361;
                    if (c) {
                        i = 16908361;
                    }
                    if (ViewPager2.this.f6487e < b - 1) {
                        ViewCompat.m39635a(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i2, null), null, this.f6504a);
                    }
                    if (ViewPager2.this.f6487e > 0) {
                        ViewCompat.m39635a(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i, null), null, this.f6505b);
                        return;
                    }
                    return;
                }
                if (ViewPager2.this.f6487e < b - 1) {
                    ViewCompat.m39635a(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908359, null), null, this.f6504a);
                }
                if (ViewPager2.this.f6487e > 0) {
                    ViewCompat.m39635a(viewPager2, new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16908358, null), null, this.f6505b);
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: b */
        public boolean mo36132b(int i, Bundle bundle) {
            int i2;
            if (mo36137a(i, bundle)) {
                if (i == 8192) {
                    i2 = ViewPager2.this.getCurrentItem() - 1;
                } else {
                    i2 = ViewPager2.this.getCurrentItem() + 1;
                }
                m36128c(i2);
                return true;
            }
            throw new IllegalStateException();
        }

        /* renamed from: c */
        public void m36128c(int i) {
            if (ViewPager2.this.m36152d()) {
                ViewPager2.this.m36157b(i, true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public void mo36134a(@Nullable RecyclerView.Adapter<?> adapter) {
            m36121j();
            if (adapter != null) {
                adapter.m37436a(this.f6506c);
            }
        }

        /* renamed from: c */
        public final void m36127c(AccessibilityNodeInfo accessibilityNodeInfo) {
            int b;
            RecyclerView.Adapter adapter = ViewPager2.this.getAdapter();
            if (adapter != null && (b = adapter.mo8888b()) != 0 && ViewPager2.this.m36152d()) {
                if (ViewPager2.this.f6487e > 0) {
                    accessibilityNodeInfo.addAction(8192);
                }
                if (ViewPager2.this.f6487e < b - 1) {
                    accessibilityNodeInfo.addAction(4096);
                }
                accessibilityNodeInfo.setScrollable(true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public void mo36135a(AccessibilityNodeInfo accessibilityNodeInfo) {
            m36131b(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                m36127c(accessibilityNodeInfo);
            }
        }

        /* renamed from: b */
        public final void m36131b(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i;
            int i2;
            if (ViewPager2.this.getAdapter() == null) {
                i2 = 0;
            } else if (ViewPager2.this.getOrientation() == 1) {
                i2 = ViewPager2.this.getAdapter().mo8888b();
            } else {
                i = ViewPager2.this.getAdapter().mo8888b();
                i2 = 0;
                AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(i2, i, false, 0));
            }
            i = 0;
            AccessibilityNodeInfoCompat.m39424a(accessibilityNodeInfo).m39418a(AccessibilityNodeInfoCompat.CollectionInfoCompat.m39343a(i2, i, false, 0));
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public void mo36136a(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo36129c());
        }
    }

    /* loaded from: classes.dex */
    public interface PageTransformer {
        /* renamed from: a */
        void mo36120a(@NonNull View view, float f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class PagerSnapHelperImpl extends PagerSnapHelper {
        public PagerSnapHelperImpl() {
        }

        @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
        @Nullable
        /* renamed from: c */
        public View mo36119c(RecyclerView.LayoutManager layoutManager) {
            if (ViewPager2.this.m36158b()) {
                return null;
            }
            return super.mo36119c(layoutManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class RecyclerViewImpl extends RecyclerView {
        public RecyclerViewImpl(@NonNull Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (ViewPager2.this.f6503u.mo36144b()) {
                return ViewPager2.this.f6503u.mo36142e();
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f6487e);
            accessibilityEvent.setToIndex(ViewPager2.this.f6487e);
            ViewPager2.this.f6503u.mo36136a(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m36152d() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m36152d() && super.onTouchEvent(motionEvent);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ScrollState {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class SmoothScrollToPosition implements Runnable {

        /* renamed from: a */
        public final int f6510a;

        /* renamed from: b */
        public final RecyclerView f6511b;

        public SmoothScrollToPosition(int i, RecyclerView recyclerView) {
            this.f6510a = i;
            this.f6511b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6511b.m37490h(this.f6510a);
        }
    }

    public ViewPager2(@NonNull Context context) {
        super(context);
        m36161a(context, (AttributeSet) null);
    }

    /* renamed from: a */
    public final void m36161a(Context context, AttributeSet attributeSet) {
        this.f6503u = f6483a ? new PageAwareAccessibilityProvider() : new BasicAccessibilityProvider();
        this.f6493k = new RecyclerViewImpl(context);
        this.f6493k.setId(ViewCompat.m39627b());
        this.f6493k.setDescendantFocusability(VParceledListSlice.MAX_FIRST_IPC_SIZE);
        this.f6490h = new LinearLayoutManagerImpl(context);
        this.f6493k.setLayoutManager(this.f6490h);
        this.f6493k.setScrollingTouchSlop(1);
        m36156b(context, attributeSet);
        this.f6493k.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f6493k.m37545a(m36163a());
        this.f6495m = new ScrollEventAdapter(this);
        this.f6497o = new FakeDrag(this, this.f6495m, this.f6493k);
        this.f6494l = new PagerSnapHelperImpl();
        this.f6494l.m37150a(this.f6493k);
        this.f6493k.m37543a(this.f6495m);
        this.f6496n = new CompositeOnPageChangeCallback(3);
        this.f6495m.m36175a(this.f6496n);
        OnPageChangeCallback onPageChangeCallback = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.2
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: a */
            public void mo14720a(int i) {
                if (i == 0) {
                    ViewPager2.this.m36149g();
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: b */
            public void mo9832b(int i) {
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f6487e != i) {
                    viewPager2.f6487e = i;
                    viewPager2.f6503u.mo36124g();
                }
            }
        };
        OnPageChangeCallback onPageChangeCallback2 = new OnPageChangeCallback() { // from class: androidx.viewpager2.widget.ViewPager2.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: b */
            public void mo9832b(int i) {
                ViewPager2.this.clearFocus();
                if (ViewPager2.this.hasFocus()) {
                    ViewPager2.this.f6493k.requestFocus(2);
                }
            }
        };
        this.f6496n.m36186a(onPageChangeCallback);
        this.f6496n.m36186a(onPageChangeCallback2);
        this.f6503u.mo36133a(this.f6496n, this.f6493k);
        this.f6496n.m36186a(this.f6486d);
        this.f6498p = new PageTransformerAdapter(this.f6490h);
        this.f6496n.m36186a(this.f6498p);
        RecyclerView recyclerView = this.f6493k;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: b */
    public final void m36156b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0715R.styleable.ViewPager2);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, C0715R.styleable.ViewPager2, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(C0715R.styleable.ViewPager2_android_orientation, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: c */
    public boolean m36153c() {
        return this.f6490h.m37309k() == 1;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        return this.f6493k.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.f6493k.canScrollVertically(i);
    }

    /* renamed from: d */
    public boolean m36152d() {
        return this.f6501s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).f6507a;
            sparseArray.put(this.f6493k.getId(), sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m36150f();
    }

    /* renamed from: e */
    public void m36151e() {
        if (this.f6498p.m36181a() != null) {
            double b = this.f6495m.m36173b();
            int i = (int) b;
            float f = (float) (b - i);
            this.f6498p.mo14719a(i, f, Math.round(getPageSize() * f));
        }
    }

    /* renamed from: f */
    public final void m36150f() {
        RecyclerView.Adapter adapter;
        if (this.f6491i != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.f6492j;
            if (parcelable != null) {
                if (adapter instanceof StatefulAdapter) {
                    ((StatefulAdapter) adapter).mo36192a(parcelable);
                }
                this.f6492j = null;
            }
            this.f6487e = Math.max(0, Math.min(this.f6491i, adapter.mo8888b() - 1));
            this.f6491i = -1;
            this.f6493k.m37494g(this.f6487e);
            this.f6503u.mo36126d();
        }
    }

    /* renamed from: g */
    public void m36149g() {
        PagerSnapHelper pagerSnapHelper = this.f6494l;
        if (pagerSnapHelper != null) {
            View c = pagerSnapHelper.mo36119c(this.f6490h);
            if (c != null) {
                int l = this.f6490h.m37306l(c);
                if (l != this.f6487e && getScrollState() == 0) {
                    this.f6496n.mo9832b(l);
                }
                this.f6488f = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (this.f6503u.mo36138a()) {
            return this.f6503u.mo36129c();
        }
        return super.getAccessibilityClassName();
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.f6493k.getAdapter();
    }

    public int getCurrentItem() {
        return this.f6487e;
    }

    public int getItemDecorationCount() {
        return this.f6493k.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f6502t;
    }

    public int getOrientation() {
        return this.f6490h.m37711Q();
    }

    public int getPageSize() {
        int i;
        int i2;
        RecyclerView recyclerView = this.f6493k;
        if (getOrientation() == 0) {
            i = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            i2 = recyclerView.getPaddingRight();
        } else {
            i = recyclerView.getHeight() - recyclerView.getPaddingTop();
            i2 = recyclerView.getPaddingBottom();
        }
        return i - i2;
    }

    public int getScrollState() {
        return this.f6495m.m36171c();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f6503u.mo36135a(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f6493k.getMeasuredWidth();
        int measuredHeight = this.f6493k.getMeasuredHeight();
        this.f6484b.left = getPaddingLeft();
        this.f6484b.right = (i3 - i) - getPaddingRight();
        this.f6484b.top = getPaddingTop();
        this.f6484b.bottom = (i4 - i2) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f6484b, this.f6485c);
        RecyclerView recyclerView = this.f6493k;
        Rect rect = this.f6485c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f6488f) {
            m36149g();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        measureChild(this.f6493k, i, i2);
        int measuredWidth = this.f6493k.getMeasuredWidth();
        int measuredHeight = this.f6493k.getMeasuredHeight();
        int measuredState = this.f6493k.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f6491i = savedState.f6508b;
        this.f6492j = savedState.f6509c;
    }

    @Override // android.view.View
    @Nullable
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6507a = this.f6493k.getId();
        int i = this.f6491i;
        if (i == -1) {
            i = this.f6487e;
        }
        savedState.f6508b = i;
        Parcelable parcelable = this.f6492j;
        if (parcelable != null) {
            savedState.f6509c = parcelable;
        } else {
            RecyclerView.Adapter adapter = this.f6493k.getAdapter();
            if (adapter instanceof StatefulAdapter) {
                savedState.f6509c = ((StatefulAdapter) adapter).mo36193a();
            }
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (this.f6503u.mo36137a(i, bundle)) {
            return this.f6503u.mo36132b(i, bundle);
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        RecyclerView.Adapter adapter2 = this.f6493k.getAdapter();
        this.f6503u.mo36130b(adapter2);
        m36155b(adapter2);
        this.f6493k.setAdapter(adapter);
        this.f6487e = 0;
        m36150f();
        this.f6503u.mo36134a(adapter);
        m36160a(adapter);
    }

    public void setCurrentItem(int i) {
        m36162a(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f6503u.mo36125f();
    }

    public void setOffscreenPageLimit(int i) {
        if (i >= 1 || i == -1) {
            this.f6502t = i;
            this.f6493k.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i) {
        this.f6490h.m37669k(i);
        this.f6503u.mo36123h();
    }

    public void setPageTransformer(@Nullable PageTransformer pageTransformer) {
        if (pageTransformer != null) {
            if (!this.f6500r) {
                this.f6499q = this.f6493k.getItemAnimator();
                this.f6500r = true;
            }
            this.f6493k.setItemAnimator(null);
        } else if (this.f6500r) {
            this.f6493k.setItemAnimator(this.f6499q);
            this.f6499q = null;
            this.f6500r = false;
        }
        if (pageTransformer != this.f6498p.m36181a()) {
            this.f6498p.m36180a(pageTransformer);
            m36151e();
        }
    }

    public void setUserInputEnabled(boolean z) {
        this.f6501s = z;
        this.f6503u.mo36122i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class BasicAccessibilityProvider extends AccessibilityProvider {
        public BasicAccessibilityProvider() {
            super();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public boolean mo36146a(int i) {
            return (i == 8192 || i == 4096) && !ViewPager2.this.m36152d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: b */
        public boolean mo36144b() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: b */
        public boolean mo36143b(int i) {
            if (mo36146a(i)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: e */
        public CharSequence mo36142e() {
            if (mo36144b()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AccessibilityProvider
        /* renamed from: a */
        public void mo36145a(@NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (!ViewPager2.this.m36152d()) {
                accessibilityNodeInfoCompat.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3731n);
                accessibilityNodeInfoCompat.m39410b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f3730m);
                accessibilityNodeInfoCompat.m39365m(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager2.widget.ViewPager2.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new SavedState(parcel, classLoader) : new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, (ClassLoader) null);
            }
        };

        /* renamed from: a */
        public int f6507a;

        /* renamed from: b */
        public int f6508b;

        /* renamed from: c */
        public Parcelable f6509c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m36118a(parcel, classLoader);
        }

        /* renamed from: a */
        public final void m36118a(Parcel parcel, ClassLoader classLoader) {
            this.f6507a = parcel.readInt();
            this.f6508b = parcel.readInt();
            this.f6509c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f6507a);
            parcel.writeInt(this.f6508b);
            parcel.writeParcelable(this.f6509c, i);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            m36118a(parcel, null);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LinearLayoutManagerImpl extends LinearLayoutManager {
        public LinearLayoutManagerImpl(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: a */
        public boolean mo36141a(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, int i, @Nullable Bundle bundle) {
            if (ViewPager2.this.f6503u.mo36146a(i)) {
                return ViewPager2.this.f6503u.mo36143b(i);
            }
            return super.mo36141a(recycler, state, i, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: a */
        public boolean mo36139a(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z, boolean z2) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
        /* renamed from: a */
        public void mo36140a(@NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo36140a(recycler, state, accessibilityNodeInfoCompat);
            ViewPager2.this.f6503u.mo36145a(accessibilityNodeInfoCompat);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* renamed from: a */
        public void mo20990a(@NonNull RecyclerView.State state, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo20990a(state, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }
    }

    /* renamed from: b */
    public final void m36155b(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.m37432b(this.f6489g);
        }
    }

    /* renamed from: b */
    public void m36157b(int i, boolean z) {
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter == null) {
            if (this.f6491i != -1) {
                this.f6491i = Math.max(i, 0);
            }
        } else if (adapter.mo8888b() > 0) {
            int min = Math.min(Math.max(i, 0), adapter.mo8888b() - 1);
            if (min == this.f6487e && this.f6495m.m36169e()) {
                return;
            }
            if (min != this.f6487e || !z) {
                double d = this.f6487e;
                this.f6487e = min;
                this.f6503u.mo36124g();
                if (!this.f6495m.m36169e()) {
                    d = this.f6495m.m36173b();
                }
                this.f6495m.m36176a(min, z);
                if (!z) {
                    this.f6493k.m37494g(min);
                    return;
                }
                double d2 = min;
                if (Math.abs(d2 - d) > 3.0d) {
                    this.f6493k.m37494g(d2 > d ? min - 3 : min + 3);
                    RecyclerView recyclerView = this.f6493k;
                    recyclerView.post(new SmoothScrollToPosition(min, recyclerView));
                    return;
                }
                this.f6493k.m37490h(min);
            }
        }
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m36161a(context, attributeSet);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m36161a(context, attributeSet);
    }

    /* renamed from: a */
    public final RecyclerView.OnChildAttachStateChangeListener m36163a() {
        return new RecyclerView.OnChildAttachStateChangeListener() { // from class: androidx.viewpager2.widget.ViewPager2.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            /* renamed from: a */
            public void mo36148a(@NonNull View view) {
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            /* renamed from: b */
            public void mo36147b(@NonNull View view) {
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) layoutParams).width != -1 || ((ViewGroup.MarginLayoutParams) layoutParams).height != -1) {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        };
    }

    /* renamed from: a */
    public final void m36160a(@Nullable RecyclerView.Adapter<?> adapter) {
        if (adapter != null) {
            adapter.m37436a(this.f6489g);
        }
    }

    /* renamed from: a */
    public void m36162a(int i, boolean z) {
        if (!m36158b()) {
            m36157b(i, z);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    /* renamed from: b */
    public boolean m36158b() {
        return this.f6497o.m36183a();
    }

    /* renamed from: b */
    public void m36154b(@NonNull OnPageChangeCallback onPageChangeCallback) {
        this.f6486d.m36184b(onPageChangeCallback);
    }

    /* renamed from: a */
    public void m36159a(@NonNull OnPageChangeCallback onPageChangeCallback) {
        this.f6486d.m36186a(onPageChangeCallback);
    }

    public ViewPager2(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m36161a(context, attributeSet);
    }
}
