package net.lucode.hackware.magicindicator;

import android.support.p019v4.view.ViewPager;

/* renamed from: net.lucode.hackware.magicindicator.e */
/* loaded from: classes.dex */
public class C19965e {
    /* renamed from: a */
    public static void m8598a(final MagicIndicator magicIndicator, ViewPager viewPager) {
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: net.lucode.hackware.magicindicator.e.1
            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                MagicIndicator.this.m8686a(i, f, i2);
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                MagicIndicator.this.m8687a(i);
            }

            @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                MagicIndicator.this.m8685b(i);
            }
        });
    }
}
