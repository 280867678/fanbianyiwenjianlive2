package androidx.viewpager2.widget;

import androidx.annotation.AbstractC0070Px;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/* loaded from: classes.dex */
public final class CompositeOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
    @NonNull

    /* renamed from: a */
    public final List<ViewPager2.OnPageChangeCallback> f6459a;

    public CompositeOnPageChangeCallback(int i) {
        this.f6459a = new ArrayList(i);
    }

    /* renamed from: a */
    public void m36186a(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f6459a.add(onPageChangeCallback);
    }

    /* renamed from: b */
    public void m36184b(ViewPager2.OnPageChangeCallback onPageChangeCallback) {
        this.f6459a.remove(onPageChangeCallback);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: a */
    public void mo14719a(int i, float f, @AbstractC0070Px int i2) {
        try {
            for (ViewPager2.OnPageChangeCallback onPageChangeCallback : this.f6459a) {
                onPageChangeCallback.mo14719a(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            m36185a(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: b */
    public void mo9832b(int i) {
        try {
            for (ViewPager2.OnPageChangeCallback onPageChangeCallback : this.f6459a) {
                onPageChangeCallback.mo9832b(i);
            }
        } catch (ConcurrentModificationException e) {
            m36185a(e);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /* renamed from: a */
    public void mo14720a(int i) {
        try {
            for (ViewPager2.OnPageChangeCallback onPageChangeCallback : this.f6459a) {
                onPageChangeCallback.mo14720a(i);
            }
        } catch (ConcurrentModificationException e) {
            m36185a(e);
            throw null;
        }
    }

    /* renamed from: a */
    public final void m36185a(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
