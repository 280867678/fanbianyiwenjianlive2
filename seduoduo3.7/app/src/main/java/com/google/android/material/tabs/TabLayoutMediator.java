package com.google.android.material.tabs;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class TabLayoutMediator {
    @NonNull

    /* renamed from: a */
    public final TabLayout f23711a;
    @NonNull

    /* renamed from: b */
    public final ViewPager2 f23712b;

    /* renamed from: c */
    public final boolean f23713c;

    /* renamed from: d */
    public final boolean f23714d;

    /* renamed from: e */
    public final TabConfigurationStrategy f23715e;
    @Nullable

    /* renamed from: f */
    public RecyclerView.Adapter<?> f23716f;

    /* renamed from: g */
    public boolean f23717g;
    @Nullable

    /* renamed from: h */
    public TabLayoutOnPageChangeCallback f23718h;
    @Nullable

    /* renamed from: i */
    public TabLayout.OnTabSelectedListener f23719i;
    @Nullable

    /* renamed from: j */
    public RecyclerView.AdapterDataObserver f23720j;

    /* loaded from: classes.dex */
    private class PagerAdapterObserver extends RecyclerView.AdapterDataObserver {
        public PagerAdapterObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8833a() {
            TabLayoutMediator.this.m19730b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: b */
        public void mo8829b(int i, int i2) {
            TabLayoutMediator.this.m19730b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: c */
        public void mo8828c(int i, int i2) {
            TabLayoutMediator.this.m19730b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8832a(int i, int i2) {
            TabLayoutMediator.this.m19730b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8830a(int i, int i2, @Nullable Object obj) {
            TabLayoutMediator.this.m19730b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        /* renamed from: a */
        public void mo8831a(int i, int i2, int i3) {
            TabLayoutMediator.this.m19730b();
        }
    }

    /* loaded from: classes.dex */
    public interface TabConfigurationStrategy {
        /* renamed from: a */
        void mo19729a(@NonNull TabLayout.Tab tab, int i);
    }

    /* loaded from: classes.dex */
    private static class ViewPagerOnTabSelectedListener implements TabLayout.OnTabSelectedListener {

        /* renamed from: a */
        public final ViewPager2 f23724a;

        /* renamed from: b */
        public final boolean f23725b;

        public ViewPagerOnTabSelectedListener(ViewPager2 viewPager2, boolean z) {
            this.f23724a = viewPager2;
            this.f23725b = z;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: a */
        public void mo19727a(@NonNull TabLayout.Tab tab) {
            this.f23724a.m36162a(tab.m19764c(), this.f23725b);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: b */
        public void mo19726b(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* renamed from: c */
        public void mo19725c(TabLayout.Tab tab) {
        }
    }

    public TabLayoutMediator(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, @NonNull TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, true, tabConfigurationStrategy);
    }

    /* renamed from: a */
    public void m19731a() {
        if (!this.f23717g) {
            this.f23716f = this.f23712b.getAdapter();
            if (this.f23716f != null) {
                this.f23717g = true;
                this.f23718h = new TabLayoutOnPageChangeCallback(this.f23711a);
                this.f23712b.m36159a(this.f23718h);
                this.f23719i = new ViewPagerOnTabSelectedListener(this.f23712b, this.f23714d);
                this.f23711a.m19812a(this.f23719i);
                if (this.f23713c) {
                    this.f23720j = new PagerAdapterObserver();
                    this.f23716f.m37436a(this.f23720j);
                }
                m19730b();
                this.f23711a.m19822a(this.f23712b.getCurrentItem(), 0.0f, true);
                return;
            }
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        throw new IllegalStateException("TabLayoutMediator is already attached");
    }

    /* renamed from: b */
    public void m19730b() {
        this.f23711a.m19787h();
        RecyclerView.Adapter<?> adapter = this.f23716f;
        if (adapter != null) {
            int b = adapter.mo8888b();
            for (int i = 0; i < b; i++) {
                TabLayout.Tab f = this.f23711a.m19791f();
                this.f23715e.mo19729a(f, i);
                this.f23711a.m19808a(f, false);
            }
            if (b > 0) {
                int min = Math.min(this.f23712b.getCurrentItem(), this.f23711a.getTabCount() - 1);
                if (min != this.f23711a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f23711a;
                    tabLayout.m19786h(tabLayout.m19798c(min));
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private static class TabLayoutOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        @NonNull

        /* renamed from: a */
        public final WeakReference<TabLayout> f23721a;

        /* renamed from: b */
        public int f23722b;

        /* renamed from: c */
        public int f23723c;

        public TabLayoutOnPageChangeCallback(TabLayout tabLayout) {
            this.f23721a = new WeakReference<>(tabLayout);
            m19728a();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* renamed from: a */
        public void mo14720a(int i) {
            this.f23722b = this.f23723c;
            this.f23723c = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* renamed from: b */
        public void mo9832b(int i) {
            TabLayout tabLayout = this.f23721a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i && i < tabLayout.getTabCount()) {
                int i2 = this.f23723c;
                tabLayout.m19801b(tabLayout.m19798c(i), i2 == 0 || (i2 == 2 && this.f23722b == 0));
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        /* renamed from: a */
        public void mo14719a(int i, float f, int i2) {
            TabLayout tabLayout = this.f23721a.get();
            if (tabLayout != null) {
                boolean z = false;
                boolean z2 = this.f23723c != 2 || this.f23722b == 1;
                if (!(this.f23723c == 2 && this.f23722b == 0)) {
                    z = true;
                }
                tabLayout.m19821a(i, f, z2, z);
            }
        }

        /* renamed from: a */
        public void m19728a() {
            this.f23723c = 0;
            this.f23722b = 0;
        }
    }

    public TabLayoutMediator(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z, @NonNull TabConfigurationStrategy tabConfigurationStrategy) {
        this(tabLayout, viewPager2, z, true, tabConfigurationStrategy);
    }

    public TabLayoutMediator(@NonNull TabLayout tabLayout, @NonNull ViewPager2 viewPager2, boolean z, boolean z2, @NonNull TabConfigurationStrategy tabConfigurationStrategy) {
        this.f23711a = tabLayout;
        this.f23712b = viewPager2;
        this.f23713c = z;
        this.f23714d = z2;
        this.f23715e = tabConfigurationStrategy;
    }
}
