package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.sdk.bean.TiHairEnum;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiHair {
    NO_HAIR(TiHairEnum.NO_HAIR, C1559R.C1560drawable.ic_ti_hair_no, C1559R.string.rock_no),
    MY_PURPLE_HAIR(TiHairEnum.MY_PURPLE_HAIR, C1559R.C1560drawable.ic_ti_hair_my_purple, C1559R.string.hair_my_purple),
    CHOCOLATE_HAIR(TiHairEnum.CHOCOLATE_HAIR, C1559R.C1560drawable.ic_ti_hair_chocolate, C1559R.string.hair_chocolate),
    VINTAGE_ROSE_HAIR(TiHairEnum.VINTAGE_ROSE_HAIR, C1559R.C1560drawable.ic_ti_hair_vintage_rose, C1559R.string.hair_vintage_rose),
    TENDER_ROSE_HAIR(TiHairEnum.TENDER_ROSE_HAIR, C1559R.C1560drawable.ic_ti_hair_tender_rose, C1559R.string.hair_tender_rose),
    FROG_TARO_HAIR(TiHairEnum.FROG_TARO_HAIR, C1559R.C1560drawable.ic_ti_hair_frog_taro, C1559R.string.hair_frog_taro),
    PEACOCK_BLUE_HAIR(TiHairEnum.PEACOCK_BLUE_HAIR, C1559R.C1560drawable.ic_ti_hair_peacock_blue, C1559R.string.hair_peacock_blue),
    FB_GRAY_HAIR(TiHairEnum.FB_GRAY_HAIR, C1559R.C1560drawable.ic_ti_hair_fb_gray, C1559R.string.hair_fb_gray);
    
    private final TiHairEnum hairEnum;
    private final int imageId;
    private final int stringId;

    TiHair(TiHairEnum tiHairEnum, int i, int i2) {
        this.hairEnum = tiHairEnum;
        this.imageId = i;
        this.stringId = i2;
    }

    public TiHairEnum getHairEnum() {
        return this.hairEnum;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }

    public Drawable getImageDrawable(Context context) {
        return context.getResources().getDrawable(this.imageId);
    }
}
