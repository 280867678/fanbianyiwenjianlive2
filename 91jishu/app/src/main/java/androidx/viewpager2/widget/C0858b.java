package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes.dex */
public final class C0858b extends ViewPager2.AbstractC0845i {

    /* renamed from: a */
    private final List<ViewPager2.AbstractC0845i> f4193a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0858b(int i) {
        this.f4193a = new ArrayList(i);
    }

    /* renamed from: e */
    private void m22766e(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: a */
    public void mo22764a(int i) {
        try {
            for (ViewPager2.AbstractC0845i abstractC0845i : this.f4193a) {
                abstractC0845i.mo22764a(i);
            }
        } catch (ConcurrentModificationException e) {
            m22766e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: b */
    public void mo22763b(int i, float f, int i2) {
        try {
            for (ViewPager2.AbstractC0845i abstractC0845i : this.f4193a) {
                abstractC0845i.mo22763b(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            m22766e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0845i
    /* renamed from: c */
    public void mo22762c(int i) {
        try {
            for (ViewPager2.AbstractC0845i abstractC0845i : this.f4193a) {
                abstractC0845i.mo22762c(i);
            }
        } catch (ConcurrentModificationException e) {
            m22766e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m22767d(ViewPager2.AbstractC0845i abstractC0845i) {
        this.f4193a.add(abstractC0845i);
    }
}
