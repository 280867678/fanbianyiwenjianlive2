package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiMakeupType {
    BLUSHER_MAKEUP(C1559R.string.blusher, C1559R.C1560drawable.ic_ti_blusher_normal, C1559R.C1560drawable.ic_ti_blusher_normal_full),
    EYEBROW_MAKEUP(C1559R.string.eyebrow, C1559R.C1560drawable.ic_ti_eyebrow_normal, C1559R.C1560drawable.ic_ti_eyebrow_normal_full),
    EYESHADOW_MAKEUP(C1559R.string.eyeshadow, C1559R.C1560drawable.ic_ti_eyeshadow_normal, C1559R.C1560drawable.ic_ti_eyeshadow_normal_full),
    Lip_Gloss(C1559R.string.lip_gloss, C1559R.C1560drawable.ic_ti_lip_gloss_normak, C1559R.C1560drawable.ic_ti_lip_gloss_normal_full);
    
    private final int fullImgId;
    private final int imageId;
    private final int stringId;

    TiMakeupType(int i, int i2, int i3) {
        this.stringId = i;
        this.imageId = i2;
        this.fullImgId = i3;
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
}
