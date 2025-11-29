package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes.dex */
public final class C0866b extends ViewPager2.AbstractC0853i {

    /* renamed from: a */
    private final List<ViewPager2.AbstractC0853i> f4178a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0866b(int i) {
        this.f4178a = new ArrayList(i);
    }

    /* renamed from: e */
    private void m23811e(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: a */
    public void mo23809a(int i) {
        try {
            for (ViewPager2.AbstractC0853i abstractC0853i : this.f4178a) {
                abstractC0853i.mo23809a(i);
            }
        } catch (ConcurrentModificationException e) {
            m23811e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: b */
    public void mo23808b(int i, float f, int i2) {
        try {
            for (ViewPager2.AbstractC0853i abstractC0853i : this.f4178a) {
                abstractC0853i.mo23808b(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            m23811e(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0853i
    /* renamed from: c */
    public void mo23807c(int i) {
        try {
            for (ViewPager2.AbstractC0853i abstractC0853i : this.f4178a) {
                abstractC0853i.mo23807c(i);
            }
        } catch (ConcurrentModificationException e) {
            m23811e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m23812d(ViewPager2.AbstractC0853i abstractC0853i) {
        this.f4178a.add(abstractC0853i);
    }
}
