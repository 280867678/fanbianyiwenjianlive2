package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiQuickBeauty {
    STANDARD(C1559R.string.standard, TiQuickBeautyVal.STANDARD_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_standard),
    DELICATE(C1559R.string.delicate, TiQuickBeautyVal.DELICATE_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_delicate),
    CUTE(C1559R.string.cute, TiQuickBeautyVal.CUTE_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_cute),
    CELEBRITY(C1559R.string.celebrity, TiQuickBeautyVal.CELEBRITY_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_celebrity),
    NATURAL(C1559R.string.natural, TiQuickBeautyVal.NATURAL_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_natural),
    LOLITA(C1559R.string.lolita, TiQuickBeautyVal.LOLITA_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_lolita),
    ELEGANT(C1559R.string.elegant, TiQuickBeautyVal.ELEGANT_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_elegant),
    FIRST_LOVE(C1559R.string.first_love, TiQuickBeautyVal.FIRST_LOVE_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_first_love),
    GODDESS(C1559R.string.goddess, TiQuickBeautyVal.GODDESS_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_goddess),
    SENIOR(C1559R.string.senior, TiQuickBeautyVal.SENIOR_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_senior),
    LOW_END(C1559R.string.low_end, TiQuickBeautyVal.LOW_END_QUICK_BEAUTY, C1559R.C1560drawable.ic_ti_low_end);
    
    private int imageId;
    private TiQuickBeautyVal quickBeautyVal;
    private int stringId;

    TiQuickBeauty(int i, TiQuickBeautyVal tiQuickBeautyVal, int i2) {
        this.stringId = i;
        this.quickBeautyVal = tiQuickBeautyVal;
        this.imageId = i2;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }

    public Drawable getImageDrawable(Context context) {
        return context.getResources().getDrawable(this.imageId);
    }

    public TiQuickBeautyVal getQuickBeautyVal() {
        return this.quickBeautyVal;
    }
}
