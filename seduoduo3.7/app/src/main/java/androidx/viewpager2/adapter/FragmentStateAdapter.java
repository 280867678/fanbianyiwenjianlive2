package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {

    /* renamed from: c */
    public final Lifecycle f6437c;

    /* renamed from: d */
    public final FragmentManager f6438d;

    /* renamed from: e */
    public final LongSparseArray<Fragment> f6439e;

    /* renamed from: f */
    public final LongSparseArray<Fragment.SavedState> f6440f;

    /* renamed from: g */
    public final LongSparseArray<Integer> f6441g;

    /* renamed from: h */
    public FragmentMaxLifecycleEnforcer f6442h;

    /* renamed from: i */
    public boolean f6443i;

    /* renamed from: j */
    public boolean f6444j;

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

    public FragmentStateAdapter(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: a */
    public long mo20548a(int i) {
        return i;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final boolean mo32028a(@NonNull FragmentViewHolder fragmentViewHolder) {
        return true;
    }

    /* renamed from: c */
    public final void mo20541d(@NonNull FragmentViewHolder fragmentViewHolder) {
        Long h = m36202h(fragmentViewHolder.m36195a().getId());
        if (h != null) {
            m36209c(h.longValue());
            this.f6441g.m41458d(h.longValue());
        }
    }

    @NonNull
    /* renamed from: f */
    public abstract Fragment mo9246f(int i);

    /* renamed from: f */
    public void m36206f() {
        if (this.f6444j && !m36203h()) {
            ArraySet<Long> arraySet = new ArraySet();
            for (int i = 0; i < this.f6439e.m41457e(); i++) {
                long a = this.f6439e.m41469a(i);
                if (!m36219a(a)) {
                    arraySet.add(Long.valueOf(a));
                    this.f6441g.m41458d(a);
                }
            }
            if (!this.f6443i) {
                this.f6444j = false;
                for (int i2 = 0; i2 < this.f6439e.m41457e(); i2++) {
                    long a2 = this.f6439e.m41469a(i2);
                    if (!m36212b(a2)) {
                        arraySet.add(Long.valueOf(a2));
                    }
                }
            }
            for (Long l : arraySet) {
                m36209c(l.longValue());
            }
        }
    }

    /* renamed from: g */
    public final void m36204g(int i) {
        long a = mo20548a(i);
        if (!this.f6439e.m41468a(a)) {
            Fragment f = mo9246f(i);
            f.m38765a(this.f6440f.m41465b(a));
            this.f6439e.m41460c(a, f);
        }
    }

    /* renamed from: h */
    public final Long m36202h(int i) {
        Long l = null;
        for (int i2 = 0; i2 < this.f6441g.m41457e(); i2++) {
            if (this.f6441g.m41462c(i2).intValue() == i) {
                if (l == null) {
                    l = Long.valueOf(this.f6441g.m41469a(i2));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l;
    }

    public FragmentStateAdapter(@NonNull Fragment fragment) {
        this(fragment.m38711k(), fragment.getLifecycle());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @CallSuper
    /* renamed from: a */
    public void mo31997a(@NonNull RecyclerView recyclerView) {
        Preconditions.m39782a(this.f6442h == null);
        this.f6442h = new FragmentMaxLifecycleEnforcer();
        this.f6442h.m36198b(recyclerView);
    }

    /* renamed from: d  reason: avoid collision after fix types in other method */
    public void m36207d(@NonNull final FragmentViewHolder fragmentViewHolder) {
        Fragment b = this.f6439e.m41465b(fragmentViewHolder.getItemId());
        if (b != null) {
            FrameLayout a = fragmentViewHolder.m36195a();
            View R = b.m38794R();
            if (!b.m38790V() && R != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (b.m38790V() && R == null) {
                m36217a(b, a);
            } else if (!b.m38790V() || R.getParent() == null) {
                if (b.m38790V()) {
                    m36218a(R, a);
                } else if (!m36203h()) {
                    m36217a(b, a);
                    FragmentTransaction b2 = this.f6438d.m38549b();
                    b2.m38378a(b, "f" + fragmentViewHolder.getItemId()).mo38379a(b, Lifecycle.State.STARTED).mo38370c();
                    this.f6442h.m36199a(false);
                } else if (!this.f6438d.m38599I()) {
                    this.f6437c.mo38242a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.2
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        /* renamed from: a */
                        public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                            if (!FragmentStateAdapter.this.m36203h()) {
                                lifecycleOwner.getLifecycle().mo38237b(this);
                                if (ViewCompat.m39667J(fragmentViewHolder.m36195a())) {
                                    FragmentStateAdapter.this.m36207d(fragmentViewHolder);
                                }
                            }
                        }
                    });
                }
            } else if (R.getParent() != a) {
                m36218a(R, a);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    public FragmentStateAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        this.f6439e = new LongSparseArray<>();
        this.f6440f = new LongSparseArray<>();
        this.f6441g = new LongSparseArray<>();
        this.f6443i = false;
        this.f6444j = false;
        this.f6438d = fragmentManager;
        this.f6437c = lifecycle;
        super.m37434a(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @CallSuper
    /* renamed from: b */
    public void mo31979b(@NonNull RecyclerView recyclerView) {
        this.f6442h.m36197c(recyclerView);
        this.f6442h = null;
    }

    /* renamed from: a */
    public final void mo8886b(@NonNull final FragmentViewHolder fragmentViewHolder, int i) {
        long itemId = fragmentViewHolder.getItemId();
        int id = fragmentViewHolder.m36195a().getId();
        Long h = m36202h(id);
        if (!(h == null || h.longValue() == itemId)) {
            m36209c(h.longValue());
            this.f6441g.m41458d(h.longValue());
        }
        this.f6441g.m41460c(itemId, Integer.valueOf(id));
        m36204g(i);
        final FrameLayout a = fragmentViewHolder.m36195a();
        if (ViewCompat.m39667J(a)) {
            if (a.getParent() == null) {
                a.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        if (a.getParent() != null) {
                            a.removeOnLayoutChangeListener(this);
                            FragmentStateAdapter.this.m36207d(fragmentViewHolder);
                        }
                    }
                });
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        m36206f();
    }

    /* renamed from: c */
    public final void m36209c(long j) {
        ViewParent parent;
        Fragment b = this.f6439e.m41465b(j);
        if (b != null) {
            if (!(b.m38794R() == null || (parent = b.m38794R().getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!m36219a(j)) {
                this.f6440f.m41458d(j);
            }
            if (!b.m38790V()) {
                this.f6439e.m41458d(j);
            } else if (m36203h()) {
                this.f6444j = true;
            } else {
                if (b.m38790V() && m36219a(j)) {
                    this.f6440f.m41460c(j, this.f6438d.m38486w(b));
                }
                this.f6438d.m38549b().mo38369c(b).mo38370c();
                this.f6439e.m41458d(j);
            }
        }
    }

    /* renamed from: h */
    public boolean m36203h() {
        return this.f6438d.m38598J();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public final FragmentViewHolder mo8887b(@NonNull ViewGroup viewGroup, int i) {
        return FragmentViewHolder.m36194a(viewGroup);
    }

    /* renamed from: g */
    public final void m36205g() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // java.lang.Runnable
            public void run() {
                FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
                fragmentStateAdapter.f6443i = false;
                fragmentStateAdapter.m36206f();
            }
        };
        this.f6437c.mo38242a(new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.5
            @Override // androidx.lifecycle.LifecycleEventObserver
            /* renamed from: a */
            public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    lifecycleOwner.getLifecycle().mo38237b(this);
                }
            }
        });
        handler.postDelayed(runnable, 10000L);
    }

    /* renamed from: b */
    public final boolean m36212b(long j) {
        View R;
        if (this.f6441g.m41468a(j)) {
            return true;
        }
        Fragment b = this.f6439e.m41465b(j);
        return (b == null || (R = b.m38794R()) == null || R.getParent() == null) ? false : true;
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    public final void mo31980b(@NonNull FragmentViewHolder fragmentViewHolder) {
        m36207d(fragmentViewHolder);
        m36206f();
    }

    /* renamed from: b */
    public static long m36210b(@NonNull String str, @NonNull String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    /* renamed from: a */
    public final void m36217a(final Fragment fragment, @NonNull final FrameLayout frameLayout) {
        this.f6438d.m38564a(new FragmentManager.FragmentLifecycleCallbacks() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.3
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            /* renamed from: a */
            public void mo36201a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment2, @NonNull View view, @Nullable Bundle bundle) {
                if (fragment2 == fragment) {
                    fragmentManager.m38565a(this);
                    FragmentStateAdapter.this.m36218a(view, frameLayout);
                }
            }
        }, false);
    }

    /* renamed from: a */
    public void m36218a(@NonNull View view, @NonNull FrameLayout frameLayout) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class FragmentMaxLifecycleEnforcer {

        /* renamed from: a */
        public ViewPager2.OnPageChangeCallback f6452a;

        /* renamed from: b */
        public RecyclerView.AdapterDataObserver f6453b;

        /* renamed from: c */
        public LifecycleEventObserver f6454c;

        /* renamed from: d */
        public ViewPager2 f6455d;

        /* renamed from: e */
        public long f6456e = -1;

        public FragmentMaxLifecycleEnforcer() {
        }

        /* renamed from: a */
        public void m36199a(boolean z) {
            int currentItem;
            Fragment b;
            if (!FragmentStateAdapter.this.m36203h() && this.f6455d.getScrollState() == 0 && !FragmentStateAdapter.this.f6439e.m41459d() && FragmentStateAdapter.this.mo8888b() != 0 && (currentItem = this.f6455d.getCurrentItem()) < FragmentStateAdapter.this.mo8888b()) {
                long a = FragmentStateAdapter.this.mo20548a(currentItem);
                if ((a != this.f6456e || z) && (b = FragmentStateAdapter.this.f6439e.m41465b(a)) != null && b.m38790V()) {
                    this.f6456e = a;
                    FragmentTransaction b2 = FragmentStateAdapter.this.f6438d.m38549b();
                    Fragment fragment = null;
                    for (int i = 0; i < FragmentStateAdapter.this.f6439e.m41457e(); i++) {
                        long a2 = FragmentStateAdapter.this.f6439e.m41469a(i);
                        Fragment c = FragmentStateAdapter.this.f6439e.m41462c(i);
                        if (c.m38790V()) {
                            if (a2 != this.f6456e) {
                                b2.mo38379a(c, Lifecycle.State.STARTED);
                            } else {
                                fragment = c;
                            }
                            c.m38712j(a2 == this.f6456e);
                        }
                    }
                    if (fragment != null) {
                        b2.mo38379a(fragment, Lifecycle.State.RESUMED);
                    }
                    if (!b2.mo38366f()) {
                        b2.mo38370c();
                    }
                }
            }
        }

        /* renamed from: b */
        public void m36198b(@NonNull RecyclerView recyclerView) {
            this.f6455d = m36200a(recyclerView);
            this.f6452a = new ViewPager2.OnPageChangeCallback() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: a */
                public void mo14720a(int i) {
                    FragmentMaxLifecycleEnforcer.this.m36199a(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                /* renamed from: b */
                public void mo9832b(int i) {
                    FragmentMaxLifecycleEnforcer.this.m36199a(false);
                }
            };
            this.f6455d.m36159a(this.f6452a);
            this.f6453b = new DataSetChangeObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.2
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                /* renamed from: a */
                public void mo8833a() {
                    FragmentMaxLifecycleEnforcer.this.m36199a(true);
                }
            };
            FragmentStateAdapter.this.m37436a(this.f6453b);
            this.f6454c = new LifecycleEventObserver() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    FragmentMaxLifecycleEnforcer.this.m36199a(false);
                }
            };
            FragmentStateAdapter.this.f6437c.mo38242a(this.f6454c);
        }

        /* renamed from: c */
        public void m36197c(@NonNull RecyclerView recyclerView) {
            m36200a(recyclerView).m36154b(this.f6452a);
            FragmentStateAdapter.this.m37432b(this.f6453b);
            FragmentStateAdapter.this.f6437c.mo38237b(this.f6454c);
            this.f6455d = null;
        }

        @NonNull
        /* renamed from: a */
        public final ViewPager2 m36200a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }
    }

    /* renamed from: a */
    public boolean m36219a(long j) {
        return j >= 0 && j < ((long) mo8888b());
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    @NonNull
    /* renamed from: a */
    public final Parcelable mo36193a() {
        Bundle bundle = new Bundle(this.f6439e.m41457e() + this.f6440f.m41457e());
        for (int i = 0; i < this.f6439e.m41457e(); i++) {
            long a = this.f6439e.m41469a(i);
            Fragment b = this.f6439e.m41465b(a);
            if (b != null && b.m38790V()) {
                this.f6438d.m38583a(bundle, m36214a("f#", a), b);
            }
        }
        for (int i2 = 0; i2 < this.f6440f.m41457e(); i2++) {
            long a2 = this.f6440f.m41469a(i2);
            if (m36219a(a2)) {
                bundle.putParcelable(m36214a("s#", a2), this.f6440f.m41465b(a2));
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager2.adapter.StatefulAdapter
    /* renamed from: a */
    public final void mo36192a(@NonNull Parcelable parcelable) {
        if (!this.f6440f.m41459d() || !this.f6439e.m41459d()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (m36213a(str, "f#")) {
                this.f6439e.m41460c(m36210b(str, "f#"), this.f6438d.m38584a(bundle, str));
            } else if (m36213a(str, "s#")) {
                long b = m36210b(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (m36219a(b)) {
                    this.f6440f.m41460c(b, savedState);
                }
            } else {
                throw new IllegalArgumentException("Unexpected key in savedState: " + str);
            }
        }
        if (!this.f6439e.m41459d()) {
            this.f6444j = true;
            this.f6443i = true;
            m36206f();
            m36205g();
        }
    }

    @NonNull
    /* renamed from: a */
    public static String m36214a(@NonNull String str, long j) {
        return str + j;
    }

    /* renamed from: a */
    public static boolean m36213a(@NonNull String str, @NonNull String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }
}
