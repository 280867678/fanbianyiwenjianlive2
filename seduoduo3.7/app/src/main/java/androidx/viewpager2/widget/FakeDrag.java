package androidx.viewpager2.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class FakeDrag {

    /* renamed from: a */
    public final ViewPager2 f6461a;

    /* renamed from: b */
    public final ScrollEventAdapter f6462b;

    /* renamed from: c */
    public final RecyclerView f6463c;

    public FakeDrag(ViewPager2 viewPager2, ScrollEventAdapter scrollEventAdapter, RecyclerView recyclerView) {
        this.f6461a = viewPager2;
        this.f6462b = scrollEventAdapter;
        this.f6463c = recyclerView;
    }

    /* renamed from: a */
    public boolean m36183a() {
        return this.f6462b.m36170d();
    }
}
