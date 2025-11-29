package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes.dex */
public final class C0840b extends ViewPager2.AbstractC0827i {

    /* renamed from: a */
    private final List<ViewPager2.AbstractC0827i> f4187a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0840b(int i) {
        this.f4187a = new ArrayList(i);
    }

    /* renamed from: e */
    private void m4828e(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: a */
    public void mo4976a(int i) {
        try {
            for (ViewPager2.AbstractC0827i abstractC0827i : this.f4187a) {
                abstractC0827i.mo4976a(i);
            }
        } catch (ConcurrentModificationException e) {
            m4828e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: b */
    public void mo4997b(int i, float f, int i2) {
        try {
            for (ViewPager2.AbstractC0827i abstractC0827i : this.f4187a) {
                abstractC0827i.mo4997b(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            m4828e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0827i
    /* renamed from: c */
    public void mo4977c(int i) {
        try {
            for (ViewPager2.AbstractC0827i abstractC0827i : this.f4187a) {
                abstractC0827i.mo4977c(i);
            }
        } catch (ConcurrentModificationException e) {
            m4828e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo5014d(ViewPager2.AbstractC0827i abstractC0827i) {
        this.f4187a.add(abstractC0827i);
    }
}
