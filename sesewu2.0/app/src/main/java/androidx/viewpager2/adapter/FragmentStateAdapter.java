package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p458o0.ViewCompat;
import tencent.p583s1.outline;
import tencent.p643u.C5537c;
import tencent.p643u.LongSparseArray;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.BackStackRecord;
import tencent.p768y0.Fragment;
import tencent.p768y0.FragmentLifecycleCallbacksDispatcher;
import tencent.p768y0.FragmentManager;
import tencent.p768y0.FragmentStateManager;

/* loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.AbstractC0158g<FragmentViewHolder> implements StatefulAdapter {
    private static final long GRACE_WINDOW_TIME_MS = 10000;
    private static final String KEY_PREFIX_FRAGMENT = "f#";
    private static final String KEY_PREFIX_STATE = "s#";
    public final FragmentManager mFragmentManager;
    private FragmentMaxLifecycleEnforcer mFragmentMaxLifecycleEnforcer;
    public final LongSparseArray<Fragment> mFragments;
    private boolean mHasStaleFragments;
    public boolean mIsInGracePeriod;
    private final LongSparseArray<Integer> mItemIdToViewHolder;
    public final Lifecycle mLifecycle;
    private final LongSparseArray<Fragment.C6897f> mSavedStates;

    /* loaded from: classes.dex */
    public static abstract class DataSetChangeObserver extends RecyclerView.AbstractC0160i {
        private DataSetChangeObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public final void onItemRangeChanged(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public final void onItemRangeInserted(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public final void onItemRangeMoved(int i, int i2, int i3) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public final void onItemRangeRemoved(int i, int i2) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0160i
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            onChanged();
        }
    }

    /* loaded from: classes.dex */
    public class FragmentMaxLifecycleEnforcer {
        private RecyclerView.AbstractC0160i mDataObserver;
        private LifecycleEventObserver mLifecycleObserver;
        private ViewPager2.OnPageChangeCallback mPageChangeCallback;
        private long mPrimaryItemId = -1;
        private ViewPager2 mViewPager;

        public FragmentMaxLifecycleEnforcer() {
        }

        private ViewPager2 inferViewPager(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void register(RecyclerView recyclerView) {
            this.mViewPager = inferViewPager(recyclerView);
            ViewPager2.OnPageChangeCallback onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageScrollStateChanged(int i) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }
            };
            this.mPageChangeCallback = onPageChangeCallback;
            this.mViewPager.registerOnPageChangeCallback(onPageChangeCallback);
            DataSetChangeObserver dataSetChangeObserver = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
                @Override // androidx.viewpager2.adapter.FragmentStateAdapter.DataSetChangeObserver, androidx.recyclerview.widget.RecyclerView.AbstractC0160i
                public void onChanged() {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(true);
                }
            };
            this.mDataObserver = dataSetChangeObserver;
            FragmentStateAdapter.this.registerAdapterDataObserver(dataSetChangeObserver);
            LifecycleEventObserver eVar = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // tencent.p052b1.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                    FragmentMaxLifecycleEnforcer.this.updateFragmentMaxLifecycle(false);
                }
            };
            this.mLifecycleObserver = eVar;
            FragmentStateAdapter.this.mLifecycle.mo9812a(eVar);
        }

        public void unregister(RecyclerView recyclerView) {
            inferViewPager(recyclerView).unregisterOnPageChangeCallback(this.mPageChangeCallback);
            FragmentStateAdapter.this.unregisterAdapterDataObserver(this.mDataObserver);
            FragmentStateAdapter.this.mLifecycle.mo9811b(this.mLifecycleObserver);
            this.mViewPager = null;
        }

        public void updateFragmentMaxLifecycle(boolean z) {
            int currentItem;
            Fragment e;
            if (!FragmentStateAdapter.this.shouldDelayFragmentTransactions() && this.mViewPager.getScrollState() == 0 && !FragmentStateAdapter.this.mFragments.m3260g() && FragmentStateAdapter.this.getItemCount() != 0 && (currentItem = this.mViewPager.getCurrentItem()) < FragmentStateAdapter.this.getItemCount()) {
                long itemId = FragmentStateAdapter.this.getItemId(currentItem);
                if ((itemId != this.mPrimaryItemId || z) && (e = FragmentStateAdapter.this.mFragments.m3262e(itemId)) != null && e.m929V()) {
                    this.mPrimaryItemId = itemId;
                    BackStackRecord aVar = new BackStackRecord(FragmentStateAdapter.this.mFragmentManager);
                    Fragment mVar = null;
                    for (int i = 0; i < FragmentStateAdapter.this.mFragments.m3256k(); i++) {
                        long h = FragmentStateAdapter.this.mFragments.m3259h(i);
                        Fragment l = FragmentStateAdapter.this.mFragments.m3255l(i);
                        if (l.m929V()) {
                            if (h != this.mPrimaryItemId) {
                                aVar.m1106n(l, Lifecycle.EnumC0984b.STARTED);
                            } else {
                                mVar = l;
                            }
                            boolean z2 = h == this.mPrimaryItemId;
                            if (l.f25991C != z2) {
                                l.f25991C = z2;
                                if (l.f25990B && l.m929V() && !l.f26032y) {
                                    l.f26026s.mo810l();
                                }
                            }
                        }
                    }
                    if (mVar != null) {
                        aVar.m1106n(mVar, Lifecycle.EnumC0984b.RESUMED);
                    }
                    if (!aVar.f25943a.isEmpty()) {
                        aVar.mo976d();
                    }
                }
            }
        }
    }

    public FragmentStateAdapter(ActivityC6903p pVar) {
        this(pVar.m892p(), pVar.f42c);
    }

    private static String createKey(String str, long j) {
        return outline.m3665A(str, j);
    }

    private void ensureFragment(int i) {
        Bundle bundle;
        long itemId = getItemId(i);
        if (!this.mFragments.m3264c(itemId)) {
            Fragment createFragment = createFragment(i);
            Fragment.C6897f e = this.mSavedStates.m3262e(itemId);
            if (createFragment.f26025r == null) {
                if (e == null || (bundle = e.f26051a) == null) {
                    bundle = null;
                }
                createFragment.f26007b = bundle;
                this.mFragments.m3258i(itemId, createFragment);
                return;
            }
            throw new IllegalStateException("Fragment already added");
        }
    }

    private boolean isFragmentViewBound(long j) {
        View view;
        if (this.mItemIdToViewHolder.m3264c(j)) {
            return true;
        }
        Fragment f = this.mFragments.m3261f(j, null);
        return (f == null || (view = f.f25994P) == null || view.getParent() == null) ? false : true;
    }

    private static boolean isValidKey(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private Long itemForViewHolder(int i) {
        Long l = null;
        for (int i2 = 0; i2 < this.mItemIdToViewHolder.m3256k(); i2++) {
            if (this.mItemIdToViewHolder.m3255l(i2).intValue() == i) {
                if (l == null) {
                    l = Long.valueOf(this.mItemIdToViewHolder.m3259h(i2));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l;
    }

    private static long parseIdFromKey(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    private void removeFragment(long j) {
        Bundle o;
        ViewParent parent;
        Fragment.C6897f fVar = null;
        Fragment f = this.mFragments.m3261f(j, null);
        if (f != null) {
            View view = f.f25994P;
            if (!(view == null || (parent = view.getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!containsItem(j)) {
                this.mSavedStates.m3257j(j);
            }
            if (!f.m929V()) {
                this.mFragments.m3257j(j);
            } else if (shouldDelayFragmentTransactions()) {
                this.mHasStaleFragments = true;
            } else {
                if (f.m929V() && containsItem(j)) {
                    LongSparseArray<Fragment.C6897f> eVar = this.mSavedStates;
                    FragmentManager b0Var = this.mFragmentManager;
                    FragmentStateManager h = b0Var.f25844c.m983h(f.f26012e);
                    if (h == null || !h.f25932c.equals(f)) {
                        b0Var.m1044k0(new IllegalStateException(outline.m3663C("Fragment ", f, " is not currently in the FragmentManager")));
                        throw null;
                    }
                    if (h.f25932c.f26005a > -1 && (o = h.m994o()) != null) {
                        fVar = new Fragment.C6897f(o);
                    }
                    eVar.m3258i(j, fVar);
                }
                BackStackRecord aVar = new BackStackRecord(this.mFragmentManager);
                aVar.m1107m(f);
                aVar.mo976d();
                this.mFragments.m3257j(j);
            }
        }
    }

    private void scheduleGracePeriodEnd() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                fragmentStateAdapter.mIsInGracePeriod = false;
                fragmentStateAdapter.gcFragments();
            }
        };
        this.mLifecycle.mo9812a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // tencent.p052b1.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
                if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    LifecycleRegistry hVar = (LifecycleRegistry) gVar.mo839e();
                    hVar.m9809d("removeObserver");
                    hVar.f5702a.mo4463j(this);
                }
            }
        });
        handler.postDelayed(runnable, GRACE_WINDOW_TIME_MS);
    }

    private void scheduleViewAttach(final Fragment mVar, final FrameLayout frameLayout) {
        this.mFragmentManager.f25855n.f25813a.add(new FragmentLifecycleCallbacksDispatcher.C6850a(new FragmentManager.AbstractC6862k() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // tencent.p768y0.FragmentManager.AbstractC6862k
            public void onFragmentViewCreated(FragmentManager b0Var, Fragment mVar2, View view, Bundle bundle) {
                if (mVar2 == mVar) {
                    FragmentLifecycleCallbacksDispatcher a0Var = b0Var.f25855n;
                    synchronized (a0Var.f25813a) {
                        int i = 0;
                        int size = a0Var.f25813a.size();
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (a0Var.f25813a.get(i).f25815a == this) {
                                a0Var.f25813a.remove(i);
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    FragmentStateAdapter.this.addViewToContainer(view, frameLayout);
                }
            }
        }, false));
    }

    public void addViewToContainer(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public boolean containsItem(long j) {
        return j >= 0 && j < ((long) getItemCount());
    }

    public abstract Fragment createFragment(int i);

    public void gcFragments() {
        if (this.mHasStaleFragments && !shouldDelayFragmentTransactions()) {
            C5537c cVar = new C5537c(0);
            for (int i = 0; i < this.mFragments.m3256k(); i++) {
                long h = this.mFragments.m3259h(i);
                if (!containsItem(h)) {
                    cVar.add(Long.valueOf(h));
                    this.mItemIdToViewHolder.m3257j(h);
                }
            }
            if (!this.mIsInGracePeriod) {
                this.mHasStaleFragments = false;
                for (int i2 = 0; i2 < this.mFragments.m3256k(); i2++) {
                    long h2 = this.mFragments.m3259h(i2);
                    if (!isFragmentViewBound(h2)) {
                        cVar.add(Long.valueOf(h2));
                    }
                }
            }
            Iterator it = cVar.iterator();
            while (it.hasNext()) {
                removeFragment(((Long) it.next()).longValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (this.mFragmentMaxLifecycleEnforcer == null) {
            FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
            this.mFragmentMaxLifecycleEnforcer = fragmentMaxLifecycleEnforcer;
            fragmentMaxLifecycleEnforcer.register(recyclerView);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.mFragmentMaxLifecycleEnforcer.unregister(recyclerView);
        this.mFragmentMaxLifecycleEnforcer = null;
    }

    public final boolean onFailedToRecycleView(FragmentViewHolder fragmentViewHolder) {
        return true;
    }

    public void placeFragmentInViewHolder(final FragmentViewHolder fragmentViewHolder) {
        Fragment e = this.mFragments.m3262e(fragmentViewHolder.getItemId());
        if (e != null) {
            FrameLayout container = fragmentViewHolder.getContainer();
            View view = e.f25994P;
            if (!e.m929V() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (e.m929V() && view == null) {
                scheduleViewAttach(e, container);
            } else if (!e.m929V() || view.getParent() == null) {
                if (e.m929V()) {
                    addViewToContainer(view, container);
                } else if (!shouldDelayFragmentTransactions()) {
                    scheduleViewAttach(e, container);
                    BackStackRecord aVar = new BackStackRecord(this.mFragmentManager);
                    StringBuilder T = outline.m3646T("f");
                    T.append(fragmentViewHolder.getItemId());
                    aVar.m1113g(0, e, T.toString(), 1);
                    aVar.m1106n(e, Lifecycle.EnumC0984b.STARTED);
                    aVar.mo976d();
                    this.mFragmentMaxLifecycleEnforcer.updateFragmentMaxLifecycle(false);
                } else if (!this.mFragmentManager.f25834D) {
                    this.mLifecycle.mo9812a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                        @Override // tencent.p052b1.LifecycleEventObserver
                        public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar2) {
                            if (!FragmentStateAdapter.this.shouldDelayFragmentTransactions()) {
                                LifecycleRegistry hVar = (LifecycleRegistry) gVar.mo839e();
                                hVar.m9809d("removeObserver");
                                hVar.f5702a.mo4463j(this);
                                FrameLayout container2 = fragmentViewHolder.getContainer();
                                AtomicInteger atomicInteger = ViewCompat.f15283a;
                                if (container2.isAttachedToWindow()) {
                                    FragmentStateAdapter.this.placeFragmentInViewHolder(fragmentViewHolder);
                                }
                            }
                        }
                    });
                }
            } else if (view.getParent() != container) {
                addViewToContainer(view, container);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final void restoreState(Parcelable parcelable) {
        if (!this.mSavedStates.m3260g() || !this.mFragments.m3260g()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (isValidKey(str, KEY_PREFIX_FRAGMENT)) {
                long parseIdFromKey = parseIdFromKey(str, KEY_PREFIX_FRAGMENT);
                FragmentManager b0Var = this.mFragmentManager;
                Objects.requireNonNull(b0Var);
                String string = bundle.getString(str);
                Fragment mVar = null;
                if (string != null) {
                    Fragment d = b0Var.f25844c.m987d(string);
                    if (d != null) {
                        mVar = d;
                    } else {
                        b0Var.m1044k0(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
                        throw null;
                    }
                }
                this.mFragments.m3258i(parseIdFromKey, mVar);
            } else if (isValidKey(str, KEY_PREFIX_STATE)) {
                long parseIdFromKey2 = parseIdFromKey(str, KEY_PREFIX_STATE);
                Fragment.C6897f fVar = (Fragment.C6897f) bundle.getParcelable(str);
                if (containsItem(parseIdFromKey2)) {
                    this.mSavedStates.m3258i(parseIdFromKey2, fVar);
                }
            } else {
                throw new IllegalArgumentException(outline.m3662D("Unexpected key in savedState: ", str));
            }
        }
        if (!this.mFragments.m3260g()) {
            this.mHasStaleFragments = true;
            this.mIsInGracePeriod = true;
            gcFragments();
            scheduleGracePeriodEnd();
        }
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    public final Parcelable saveState() {
        Bundle bundle = new Bundle(this.mSavedStates.m3256k() + this.mFragments.m3256k());
        for (int i = 0; i < this.mFragments.m3256k(); i++) {
            long h = this.mFragments.m3259h(i);
            Fragment e = this.mFragments.m3262e(h);
            if (e != null && e.m929V()) {
                String createKey = createKey(KEY_PREFIX_FRAGMENT, h);
                FragmentManager b0Var = this.mFragmentManager;
                Objects.requireNonNull(b0Var);
                if (e.f26025r == b0Var) {
                    bundle.putString(createKey, e.f26012e);
                } else {
                    b0Var.m1044k0(new IllegalStateException(outline.m3663C("Fragment ", e, " is not currently in the FragmentManager")));
                    throw null;
                }
            }
        }
        for (int i2 = 0; i2 < this.mSavedStates.m3256k(); i2++) {
            long h2 = this.mSavedStates.m3259h(i2);
            if (containsItem(h2)) {
                bundle.putParcelable(createKey(KEY_PREFIX_STATE, h2), this.mSavedStates.m3262e(h2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public boolean shouldDelayFragmentTransactions() {
        return this.mFragmentManager.m1072T();
    }

    public final void onBindViewHolder(final FragmentViewHolder fragmentViewHolder, int i) {
        long itemId = fragmentViewHolder.getItemId();
        int id = fragmentViewHolder.getContainer().getId();
        Long itemForViewHolder = itemForViewHolder(id);
        if (!(itemForViewHolder == null || itemForViewHolder.longValue() == itemId)) {
            removeFragment(itemForViewHolder.longValue());
            this.mItemIdToViewHolder.m3257j(itemForViewHolder.longValue());
        }
        this.mItemIdToViewHolder.m3258i(itemId, Integer.valueOf(id));
        ensureFragment(i);
        final FrameLayout container = fragmentViewHolder.getContainer();
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        if (container.isAttachedToWindow()) {
            if (container.getParent() == null) {
                container.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        if (container.getParent() != null) {
                            container.removeOnLayoutChangeListener(this);
                            FragmentStateAdapter.this.placeFragmentInViewHolder(fragmentViewHolder);
                        }
                    }
                });
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        gcFragments();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public final FragmentViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return FragmentViewHolder.create(viewGroup);
    }

    public final void onViewAttachedToWindow(FragmentViewHolder fragmentViewHolder) {
        placeFragmentInViewHolder(fragmentViewHolder);
        gcFragments();
    }

    public final void onViewRecycled(FragmentViewHolder fragmentViewHolder) {
        Long itemForViewHolder = itemForViewHolder(fragmentViewHolder.getContainer().getId());
        if (itemForViewHolder != null) {
            removeFragment(itemForViewHolder.longValue());
            this.mItemIdToViewHolder.m3257j(itemForViewHolder.longValue());
        }
    }

    public FragmentStateAdapter(Fragment mVar) {
        this(mVar.m970A(), mVar.f26003Y);
    }

    public FragmentStateAdapter(FragmentManager b0Var, Lifecycle dVar) {
        this.mFragments = new LongSparseArray<>();
        this.mSavedStates = new LongSparseArray<>();
        this.mItemIdToViewHolder = new LongSparseArray<>();
        this.mIsInGracePeriod = false;
        this.mHasStaleFragments = false;
        this.mFragmentManager = b0Var;
        this.mLifecycle = dVar;
        super.setHasStableIds(true);
    }
}
