package cn.tillusory.tiui.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.adapter.TiFaceTrimAdapter;

/* loaded from: classes.dex */
public enum TiFaceTrim {
    EYE_MAGNIFYING(C1559R.string.eye_magnifying, C1559R.C1560drawable.ic_ti_eye_magnifying, C1559R.C1560drawable.ic_ti_eye_magnifying_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    CHIN_SLIMMING(C1559R.string.chin_slimming, C1559R.C1560drawable.ic_ti_chin_slimming, C1559R.C1560drawable.ic_ti_chin_slimming_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    LABEL_SMALL_SHAPING(C1559R.string.small_shaping, TiFaceTrimAdapter.ITEM_LABEL),
    FACE_NARROWING(C1559R.string.face_narrowing, C1559R.C1560drawable.ic_ti_face_narrowing, C1559R.C1560drawable.ic_ti_face_narrowing_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    CHEEKBONE_SLIMMING(C1559R.string.cheekbone_slimming, C1559R.C1560drawable.ic_ti_cheekbone_slimming, C1559R.C1560drawable.ic_ti_cheekbone_slimming_full, TiFaceTrimAdapter.ITEM_COMMON, C1559R.string.category_face),
    JAWBONE_SLIMMING(C1559R.string.jawbone_slimming, C1559R.C1560drawable.ic_ti_jawbone_slimming, C1559R.C1560drawable.ic_ti_jawbone_slimming_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    JAW_TRANSFORMING(C1559R.string.jaw_transforming, C1559R.C1560drawable.ic_ti_jaw_transforming, C1559R.C1560drawable.ic_ti_jaw_transforming_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    JAW_SLIMMING(C1559R.string.jaw_slimming, C1559R.C1560drawable.ic_ti_jaw_slimming, C1559R.C1560drawable.ic_ti_jaw_slimming_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    FOREHEAD_TRANSFORMING(C1559R.string.forehead_transforming, C1559R.C1560drawable.ic_ti_forehead_transforming, C1559R.C1560drawable.ic_ti_forehead_transforming_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    EYE_INNER_CORNERS(C1559R.string.eye_inner_corners, C1559R.C1560drawable.ic_ti_eye_inner_corners, C1559R.C1560drawable.ic_ti_eye_inner_corners_full, TiFaceTrimAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_eye),
    EYE_OUTER_CORNERS(C1559R.string.eye_outer_corners, C1559R.C1560drawable.ic_ti_eye_outer_corners, C1559R.C1560drawable.ic_ti_eye_outer_corners_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    EYE_SPACING(C1559R.string.eye_spacing, C1559R.C1560drawable.ic_ti_eye_spacing, C1559R.C1560drawable.ic_ti_eye_spacing_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    EYE_CORNERS(C1559R.string.eye_corners, C1559R.C1560drawable.ic_ti_eye_corners, C1559R.C1560drawable.ic_ti_eye_corners_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    NOSE_MINIFYING(C1559R.string.nose_minifying, C1559R.C1560drawable.ic_ti_nose_minifying, C1559R.C1560drawable.ic_ti_nose_minifying_full, TiFaceTrimAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_nose),
    NOSE_ELONGATING(C1559R.string.nose_elongating, C1559R.C1560drawable.ic_ti_nose_elongating, C1559R.C1560drawable.ic_ti_nose_elongating_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    MOUTH_TRANSFORMING(C1559R.string.mouth_transforming, C1559R.C1560drawable.ic_ti_mouth_transforming, C1559R.C1560drawable.ic_ti_mouth_transforming_full, TiFaceTrimAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_mouth),
    MOUTH_HEIGHT(C1559R.string.mouth_height, C1559R.C1560drawable.ic_ti_mouth_height, C1559R.C1560drawable.ic_ti_mouth_height_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    MOUTH_LIP_SIZE(C1559R.string.mouth_lip_size, C1559R.C1560drawable.ic_ti_mouth_lip_size, C1559R.C1560drawable.ic_ti_mouth_lip_size_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    MOUTH_SMILING(C1559R.string.mouth_smiling, C1559R.C1560drawable.ic_ti_mouth_smiling, C1559R.C1560drawable.ic_ti_mouth_smiling_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    BROW_HEIGHT(C1559R.string.brow_height, C1559R.C1560drawable.ic_ti_brow_height, C1559R.C1560drawable.ic_ti_brow_height_full, TiFaceTrimAdapter.ITEM_CATEGORY_TITLE, C1559R.string.category_brow),
    BROW_LENGTH(C1559R.string.brow_length, C1559R.C1560drawable.ic_ti_brow_length, C1559R.C1560drawable.ic_ti_brow_length_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    BROW_SPACE(C1559R.string.brow_space, C1559R.C1560drawable.ic_ti_brow_space, C1559R.C1560drawable.ic_ti_brow_space_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    BROW_SIZE(C1559R.string.brow_size, C1559R.C1560drawable.ic_ti_brow_size, C1559R.C1560drawable.ic_ti_brow_size_full, TiFaceTrimAdapter.ITEM_COMMON, 0),
    BROW_CORNER(C1559R.string.brow_corner, C1559R.C1560drawable.ic_ti_brow_corner, C1559R.C1560drawable.ic_ti_brow_corner_full, TiFaceTrimAdapter.ITEM_COMMON, 0);
    
    private int fullImgId;
    private int imageId;
    private final int stringId;
    private int titleId;
    private int type;

    TiFaceTrim(int i, int i2, int i3, int i4, int i5) {
        this.stringId = i;
        this.imageId = i2;
        this.fullImgId = i3;
        this.type = i4;
        this.titleId = i5;
    }

    TiFaceTrim(int i, int i2) {
        this.stringId = i;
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

    public String getTitle(Context context) {
        return context.getResources().getString(this.titleId);
    }
}
