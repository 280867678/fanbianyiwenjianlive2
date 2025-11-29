package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;

/* loaded from: classes.dex */
public enum TiFaceShape {
    CLASSIC(C1559R.string.classic, TiFaceShapeVal.CLASSIC_FACE_SHAPE, C1559R.C1560drawable.ic_ti_classic_face_shape, C1559R.C1560drawable.ic_ti_classic_face_shape_full),
    SQUARE_FACE(C1559R.string.square_face, TiFaceShapeVal.SQUARE_FACE_SHAPE, C1559R.C1560drawable.ic_ti_square_face_shape, C1559R.C1560drawable.ic_ti_square_face_shape_full),
    LONG_FACE(C1559R.string.long_face, TiFaceShapeVal.LONG_FACE_SHAPE, C1559R.C1560drawable.ic_ti_long_face_shape, C1559R.C1560drawable.ic_ti_long_face_shape_full),
    ROUND_FACE(C1559R.string.round_face, TiFaceShapeVal.ROUND_FACE_SHAPE, C1559R.C1560drawable.ic_ti_round_face_shape, C1559R.C1560drawable.ic_ti_round_face_shape_full),
    THIN_FACE(C1559R.string.thin_face, TiFaceShapeVal.THIN_FACE_SHAPE, C1559R.C1560drawable.ic_ti_thin_face_shape, C1559R.C1560drawable.ic_ti_thin_face_shape_full);
    
    private TiFaceShapeVal faceShapeVal;
    private int fullImgId;
    private int imageId;
    private int stringId;

    TiFaceShape(int i, TiFaceShapeVal tiFaceShapeVal, int i2, int i3) {
        this.stringId = i;
        this.faceShapeVal = tiFaceShapeVal;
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

    public TiFaceShapeVal getFaceShapeVal() {
        return this.faceShapeVal;
    }
}
