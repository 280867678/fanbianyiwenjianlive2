package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiBeauty {
    WHITENING(C1559R.string.skin_whitening, C1559R.C1560drawable.ic_ti_whitening, C1559R.C1560drawable.ic_ti_whitening_full),
    BLEMISH_REMOVAL(C1559R.string.skin_blemish_removal, C1559R.C1560drawable.ic_ti_blemish_removal, C1559R.C1560drawable.ic_ti_blemish_removal_full),
    TENDERNESS(C1559R.string.skin_tenderness, C1559R.C1560drawable.ic_ti_tenderness, C1559R.C1560drawable.ic_ti_tenderness_full),
    SHARPNESS(C1559R.string.skin_sharpness, C1559R.C1560drawable.ic_ti_sharpness, C1559R.C1560drawable.ic_ti_sharpness_full),
    BRIGHTNESS(C1559R.string.skin_brightness, C1559R.C1560drawable.ic_ti_brightness, C1559R.C1560drawable.ic_ti_brightness_full),
    LABEL_PRECISE_BEAUTY(C1559R.string.skin_precise, 1),
    PRECISE_BEAUTY(C1559R.string.skin_grinding, C1559R.C1560drawable.ic_ti_precise_beauty, C1559R.C1560drawable.ic_ti_precise_beauty_full),
    PRECISE_TENDERNESS(C1559R.string.skin_precise_tenderness, C1559R.C1560drawable.ic_ti_precise_tenderness, C1559R.C1560drawable.ic_ti_precise_tenderness_full),
    HIGH_LIGHT(C1559R.string.high_light, C1559R.C1560drawable.ic_ti_high_light, C1559R.C1560drawable.ic_ti_high_light_full),
    DARK_CIRCLE(C1559R.string.skin_dark_circle, C1559R.C1560drawable.ic_ti_dark_circle, C1559R.C1560drawable.ic_ti_dark_circle_full),
    CROWS_FEET(C1559R.string.skin_cows_feet, C1559R.C1560drawable.ic_ti_crows_feet, C1559R.C1560drawable.ic_ti_crows_feet_full),
    NASOLABIAL_FOLD(C1559R.string.skin_nasolabial_fold, C1559R.C1560drawable.ic_ti_nasolabial_fold, C1559R.C1560drawable.ic_ti_nasolabial_fold_full);
    
    private final int fullImgId;
    private final int imageId;
    private final int stringId;
    private int type;

    TiBeauty(int i, int i2, int i3) {
        this.type = 0;
        this.stringId = i;
        this.imageId = i2;
        this.fullImgId = i3;
    }

    TiBeauty(int i, int i2) {
        this.type = 0;
        this.stringId = i;
        this.imageId = -1;
        this.fullImgId = -1;
        this.type = i2;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }

    public Drawable getImageDrawable(Context context) {
        return context.getResources().getDrawable(this.imageId);
    }

    public Drawable getFullImageDrawable(Context context) {
        return context.getResources().getDrawable(this.fullImgId);
    }

    public int getType() {
        return this.type;
    }
}
