package tencent.p655ub;

import androidx.viewpager2.widget.ViewPager2;
import net.lucode.hackware.magicindicator.MagicIndicator;
import tencent.p208ft.IPagerNavigator;

/* renamed from: tencent.ub.b */
/* loaded from: classes.dex */
public final class ViewPagerIndicatorExt extends ViewPager2.OnPageChangeCallback {

    /* renamed from: a */
    public final /* synthetic */ MagicIndicator f21276a;

    public ViewPagerIndicatorExt(MagicIndicator magicIndicator) {
        this.f21276a = magicIndicator;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
        IPagerNavigator aVar = this.f21276a.f5002a;
        if (aVar != null) {
            aVar.onPageScrollStateChanged(i);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int i, float f, int i2) {
        super.onPageScrolled(i, f, i2);
        IPagerNavigator aVar = this.f21276a.f5002a;
        if (aVar != null) {
            aVar.onPageScrolled(i, f, i2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        IPagerNavigator aVar = this.f21276a.f5002a;
        if (aVar != null) {
            aVar.onPageSelected(i);
        }
    }
}
