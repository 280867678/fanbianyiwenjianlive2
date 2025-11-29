package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.sdk.bean.TiDistortionEnum;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiDistortion {
    NO_DISTORTION(TiDistortionEnum.NO_DISTORTION, C1559R.C1560drawable.ic_ti_none, C1559R.C1560drawable.ic_ti_none_full, C1559R.string.none),
    ET_DISTORTION(TiDistortionEnum.ET_DISTORTION, C1559R.C1560drawable.ic_ti_et, C1559R.C1560drawable.ic_ti_et_full, C1559R.string.distortion_et),
    PEAR_FACE_DISTORTION(TiDistortionEnum.PEAR_FACE_DISTORTION, C1559R.C1560drawable.ic_ti_pear_face, C1559R.C1560drawable.ic_ti_pear_face_full, C1559R.string.distortion_pear_face),
    SLIM_FACE_DISTORTION(TiDistortionEnum.SLIM_FACE_DISTORTION, C1559R.C1560drawable.ic_ti_slim_face, C1559R.C1560drawable.ic_ti_slim_face_full, C1559R.string.distortion_slim_face),
    SQUARE_FACE_DISTORTION(TiDistortionEnum.SQUARE_FACE_DISTORTION, C1559R.C1560drawable.ic_ti_square_face, C1559R.C1560drawable.ic_ti_square_face_full, C1559R.string.square_face);
    
    private final TiDistortionEnum distortionEnum;
    private final int fullImgId;
    private final int imageId;
    private final int stringId;

    TiDistortion(TiDistortionEnum tiDistortionEnum, int i, int i2, int i3) {
        this.distortionEnum = tiDistortionEnum;
        this.imageId = i;
        this.fullImgId = i2;
        this.stringId = i3;
    }

    public TiDistortionEnum getDistortionEnum() {
        return this.distortionEnum;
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
