package net.lucode.hackware.magicindicator;

import android.support.v4.view.ViewPager;

/* compiled from: ViewPagerHelper.java */
/* loaded from: classes.dex */
public class f {

    /* compiled from: ViewPagerHelper.java */
    /* loaded from: classes.dex */
    static class a implements ViewPager.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MagicIndicator f13120a;

        a(MagicIndicator magicIndicator) {
            this.f13120a = magicIndicator;
        }

        public void onPageScrollStateChanged(int i2) {
            this.f13120a.a(i2);
        }

        public void onPageScrolled(int i2, float f2, int i3) {
            this.f13120a.a(i2, f2, i3);
        }

        public void onPageSelected(int i2) {
            this.f13120a.b(i2);
        }
    }

    public static void a(MagicIndicator magicIndicator, ViewPager viewPager) {
        viewPager.a(new a(magicIndicator));
    }
}
