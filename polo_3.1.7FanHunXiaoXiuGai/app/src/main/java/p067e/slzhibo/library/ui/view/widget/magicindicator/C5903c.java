package p067e.slzhibo.library.ui.view.widget.magicindicator;

import android.support.p001v4.view.ViewPager;
import com.slzhibo.library.ui.view.widget.magicindicator.MagicIndicator;

/* compiled from: ViewPagerHelper.java */
/* renamed from: e.t.a.h.f.k.u.c */
/* loaded from: classes2.dex */
public class C5903c {

    /* compiled from: ViewPagerHelper.java */
    /* renamed from: e.t.a.h.f.k.u.c$a */
    /* loaded from: classes2.dex */
    public static class C5904a implements ViewPager.OnPageChangeListener {

        /* renamed from: b */
        public final /* synthetic */ MagicIndicator f19682b;

        public C5904a(MagicIndicator magicIndicator) {
            this.f19682b = magicIndicator;
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.f19682b.m13847a(i);
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            this.f19682b.m13846a(i, f, i2);
        }

        @Override // android.support.p001v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            this.f19682b.m13845b(i);
        }
    }

    /* renamed from: a */
    public static void m2079a(MagicIndicator magicIndicator, ViewPager viewPager) {
        viewPager.addOnPageChangeListener(new C5904a(magicIndicator));
    }
}
