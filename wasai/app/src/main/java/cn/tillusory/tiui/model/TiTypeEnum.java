package cn.tillusory.tiui.model;

import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiTypeEnum {
    Beauty(C1559R.string.beauty),
    FaceTrim(C1559R.string.face_trim),
    Filter(C1559R.string.filter),
    Rock(C1559R.string.rock),
    Distortion(C1559R.string.distortion),
    Sticker(C1559R.string.sticker),
    Mask(C1559R.string.mask),
    Gift(C1559R.string.gift),
    Watermark(C1559R.string.watermark),
    GreenScreen(C1559R.string.green_screen),
    PORTRAIT(C1559R.string.portrait),
    Makeup(C1559R.string.makeup),
    HAIR(C1559R.string.hair);
    
    private int stringId;

    TiTypeEnum(int i) {
        this.stringId = i;
    }

    public int getStringId() {
        return this.stringId;
    }
}
