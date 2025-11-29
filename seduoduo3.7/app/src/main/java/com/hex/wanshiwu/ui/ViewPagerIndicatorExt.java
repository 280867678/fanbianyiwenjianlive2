package com.hex.wanshiwu.ui;

import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.hex.wanshiwu.ui.ViewPagerIndicatorExtKt */
/* loaded from: classes2.dex */
public final class ViewPagerIndicatorExt {
    /* renamed from: a */
    public static final void m14721a(@NotNull final MagicIndicator magicIndicator, @NotNull ViewPager2 viewPager) {
        Intrinsics.m3923c(magicIndicator, "<this>");
        Intrinsics.m3923c(viewPager, "viewPager");
        viewPager.m36159a(new ViewPager2.OnPageChangeCallback() { // from class: com.hex.wanshiwu.ui.ViewPagerIndicatorExtKt$bind$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: a */
            public void mo14719a(int i, float f, int i2) {
                super.mo14719a(i, f, i2);
                MagicIndicator.this.m3514a(i, f, i2);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: b */
            public void mo9832b(int i) {
                super.mo9832b(i);
                MagicIndicator.this.m3513b(i);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            /* renamed from: a */
            public void mo14720a(int i) {
                super.mo14720a(i);
                MagicIndicator.this.m3515a(i);
            }
        });
    }
}
