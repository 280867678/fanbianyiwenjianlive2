package com.ogaclejapan.smarttablayout;

import com.ogaclejapan.smarttablayout.SmartTabLayout.TabColorizer;

class SmartTabStrip$SimpleTabColorizer implements TabColorizer {
    private int[] dividerColors;
    private int[] indicatorColors;

    private SmartTabStrip$SimpleTabColorizer() {
    }

    public final int getIndicatorColor(int i) {
        int[] iArr = this.indicatorColors;
        return iArr[i % iArr.length];
    }

    public final int getDividerColor(int i) {
        int[] iArr = this.dividerColors;
        return iArr[i % iArr.length];
    }

    void setIndicatorColors(int... iArr) {
        this.indicatorColors = iArr;
    }

    void setDividerColors(int... iArr) {
        this.dividerColors = iArr;
    }
}
