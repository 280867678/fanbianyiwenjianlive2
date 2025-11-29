package com.slzhibo.library.p095ui.view.widget.magicindicator.abs;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.abs.IPagerNavigator */
public interface IPagerNavigator {
    void onAttachToMagicIndicator();

    void onDetachFromMagicIndicator();

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);
}
