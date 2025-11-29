package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiGreenScreenEdit {
    SIMILARITY(C1559R.string.green_screen_similarity, C1559R.C1560drawable.ic_ti_green_screen_similarity),
    SMOOTHNESS(C1559R.string.green_screen_smoothness, C1559R.C1560drawable.ic_ti_green_screen_smoothness),
    ALPHA(C1559R.string.green_screen_alpha, C1559R.C1560drawable.ic_ti_green_screen_alpha);
    
    private int imageId;
    private int stringId;

    TiGreenScreenEdit(int i, int i2) {
        this.stringId = i;
        this.imageId = i2;
    }

    public String getString(Context context) {
        return context.getResources().getString(this.stringId);
    }

    public Drawable getImageDrawable(Context context) {
        return context.getResources().getDrawable(this.imageId);
    }
}
