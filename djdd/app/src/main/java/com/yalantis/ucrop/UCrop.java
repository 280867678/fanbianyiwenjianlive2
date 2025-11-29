package com.yalantis.ucrop;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k;
import a.b.a.q;
import a.b.a.x;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public class UCrop {
    public static final String EXTRA_ASPECT_RATIO_X = "com.yalantis.ucrop.AspectRatioX";
    public static final String EXTRA_ASPECT_RATIO_Y = "com.yalantis.ucrop.AspectRatioY";
    public static final String EXTRA_ERROR = "com.yalantis.ucrop.Error";
    public static final String EXTRA_INPUT_URI = "com.yalantis.ucrop.InputUri";
    public static final String EXTRA_MAX_SIZE_X = "com.yalantis.ucrop.MaxSizeX";
    public static final String EXTRA_MAX_SIZE_Y = "com.yalantis.ucrop.MaxSizeY";
    public static final String EXTRA_OUTPUT_CROP_ASPECT_RATIO = "com.yalantis.ucrop.CropAspectRatio";
    public static final String EXTRA_OUTPUT_IMAGE_HEIGHT = "com.yalantis.ucrop.ImageHeight";
    public static final String EXTRA_OUTPUT_IMAGE_WIDTH = "com.yalantis.ucrop.ImageWidth";
    public static final String EXTRA_OUTPUT_OFFSET_X = "com.yalantis.ucrop.OffsetX";
    public static final String EXTRA_OUTPUT_OFFSET_Y = "com.yalantis.ucrop.OffsetY";
    public static final String EXTRA_OUTPUT_URI = "com.yalantis.ucrop.OutputUri";
    private static final String EXTRA_PREFIX = "com.yalantis.ucrop";
    public static final int REQUEST_CROP = 69;
    public static final int RESULT_ERROR = 96;
    private Intent mCropIntent = new Intent();
    private Bundle mCropOptionsBundle = new Bundle();

    /* loaded from: classes.dex */
    public static class Options {
        public static final String EXTRA_ALLOWED_GESTURES = "com.yalantis.ucrop.AllowedGestures";
        public static final String EXTRA_ASPECT_RATIO_OPTIONS = "com.yalantis.ucrop.AspectRatioOptions";
        public static final String EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT = "com.yalantis.ucrop.AspectRatioSelectedByDefault";
        public static final String EXTRA_CIRCLE_DIMMED_LAYER = "com.yalantis.ucrop.CircleDimmedLayer";
        public static final String EXTRA_COMPRESSION_FORMAT_NAME = "com.yalantis.ucrop.CompressionFormatName";
        public static final String EXTRA_COMPRESSION_QUALITY = "com.yalantis.ucrop.CompressionQuality";
        public static final String EXTRA_CROP_FRAME_COLOR = "com.yalantis.ucrop.CropFrameColor";
        public static final String EXTRA_CROP_FRAME_STROKE_WIDTH = "com.yalantis.ucrop.CropFrameStrokeWidth";
        public static final String EXTRA_CROP_GRID_COLOR = "com.yalantis.ucrop.CropGridColor";
        public static final String EXTRA_CROP_GRID_COLUMN_COUNT = "com.yalantis.ucrop.CropGridColumnCount";
        public static final String EXTRA_CROP_GRID_ROW_COUNT = "com.yalantis.ucrop.CropGridRowCount";
        public static final String EXTRA_CROP_GRID_STROKE_WIDTH = "com.yalantis.ucrop.CropGridStrokeWidth";
        public static final String EXTRA_DIMMED_LAYER_COLOR = "com.yalantis.ucrop.DimmedLayerColor";
        public static final String EXTRA_FREE_STYLE_CROP = "com.yalantis.ucrop.FreeStyleCrop";
        public static final String EXTRA_HIDE_BOTTOM_CONTROLS = "com.yalantis.ucrop.HideBottomControls";
        public static final String EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";
        public static final String EXTRA_MAX_BITMAP_SIZE = "com.yalantis.ucrop.MaxBitmapSize";
        public static final String EXTRA_MAX_SCALE_MULTIPLIER = "com.yalantis.ucrop.MaxScaleMultiplier";
        public static final String EXTRA_SHOW_CROP_FRAME = "com.yalantis.ucrop.ShowCropFrame";
        public static final String EXTRA_SHOW_CROP_GRID = "com.yalantis.ucrop.ShowCropGrid";
        public static final String EXTRA_STATUS_BAR_COLOR = "com.yalantis.ucrop.StatusBarColor";
        public static final String EXTRA_TOOL_BAR_COLOR = "com.yalantis.ucrop.ToolbarColor";
        public static final String EXTRA_UCROP_COLOR_WIDGET_ACTIVE = "com.yalantis.ucrop.UcropColorWidgetActive";
        public static final String EXTRA_UCROP_LOGO_COLOR = "com.yalantis.ucrop.UcropLogoColor";
        public static final String EXTRA_UCROP_TITLE_TEXT_TOOLBAR = "com.yalantis.ucrop.UcropToolbarTitleText";
        public static final String EXTRA_UCROP_WIDGET_COLOR_TOOLBAR = "com.yalantis.ucrop.UcropToolbarWidgetColor";
        private final Bundle mOptionBundle = new Bundle();

        /* renamed from: ًًٌٍٍٍَََُُُِِِّّْْٜٟٕٖٕٖٗ٘ٙٓٗٓٞٞٛٗٛٗ٘ٓٗ  reason: not valid java name and contains not printable characters */
        private static String m5250(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28304));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9807));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61441));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍََُُِِِْٟٜٟٖٜٖٟٛٔ٘ٗٚٙٗٓٚٞٓٗٗٚٚٓٞٓ  reason: not valid java name and contains not printable characters */
        private static int m5251(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-466087997);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @g0
        public Bundle getOptionBundle() {
            return this.mOptionBundle;
        }

        public void setActiveWidgetColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾪ滳☽\uf06eﾏ滓☠\uf06dﾐ滢☘\uf068ﾛ滷☪\uf075ﾾ滳☻\uf068ﾉ滵").intern(), i2);
        }

        public void setAllowedGestures(int i2, int i3, int i4) {
            this.mOptionBundle.putIntArray(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滼☣\uf06eﾈ滵☫\uf046ﾚ滣☻\uf074ﾍ滵☼").intern(), new int[]{i2, i3, i4});
        }

        public void setAspectRatioOptions(int i2, AspectRatio... aspectRatioArr) {
            if (i2 <= aspectRatioArr.length) {
                this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf052ﾚ滼☪\uf062ﾋ滵☫\uf043ﾆ滔☪\uf067ﾞ滥☣\uf075").intern(), i2);
                this.mOptionBundle.putParcelableArrayList(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf04eﾏ滤☦\uf06eﾑ滣").intern(), new ArrayList<>(Arrays.asList(aspectRatioArr)));
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, m5250("滙☡\uf065ﾚ滨♯\uf05aﾌ滵☣\uf064ﾜ滤☪\uf065ﾽ滩☋\uf064ﾙ滱☺\uf06dﾋ溰♲\uf021ￚ滴☒\uf021ﾜ滱☡\uf06fﾐ滤♯\uf063ﾚ溰☧\uf068ﾘ滸☪\uf073\uffdf滤☧\uf060ﾑ溰☮\uf072ﾏ滵☬\uf075\uffdf滢☮\uf075ﾖ滿♯\uf06eﾏ滤☦\uf06eﾑ滣♯\uf062ﾐ滥☡\uf075\uffdf滋☬\uf06eﾊ滾☻\uf021ￂ溰♪\uf065ﾢ溾").intern(), Integer.valueOf(i2), Integer.valueOf(aspectRatioArr.length)));
        }

        public void setCircleDimmedLayer(boolean z) {
            this.mOptionBundle.putBoolean(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滹☽\uf062ﾓ滵☋\uf068ﾒ滽☪\uf065ﾳ滱☶\uf064ﾍ").intern(), z);
        }

        public void setCompressionFormat(@g0 Bitmap.CompressFormat compressFormat) {
            this.mOptionBundle.putString(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滿☢\uf071ﾍ滵☼\uf072ﾖ滿☡\uf047ﾐ滢☢\uf060ﾋ滞☮\uf06cﾚ").intern(), compressFormat.name());
        }

        public void setCompressionQuality(@x(from = 0) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滿☢\uf071ﾍ滵☼\uf072ﾖ滿☡\uf050ﾊ滱☣\uf068ﾋ滩").intern(), i2);
        }

        public void setCropFrameColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾹ滢☮\uf06cﾚ滓☠\uf06dﾐ滢").intern(), i2);
        }

        public void setCropFrameStrokeWidth(@x(from = 0) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾹ滢☮\uf06cﾚ滃☻\uf073ﾐ滻☪\uf056ﾖ滴☻\uf069").intern(), i2);
        }

        public void setCropGridColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾸ滢☦\uf065ﾼ滿☣\uf06eﾍ").intern(), i2);
        }

        public void setCropGridColumnCount(@x(from = 0) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾸ滢☦\uf065ﾼ滿☣\uf074ﾒ滾☌\uf06eﾊ滾☻").intern(), i2);
        }

        public void setCropGridRowCount(@x(from = 0) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾸ滢☦\uf065ﾭ滿☸\uf042ﾐ滥☡\uf075").intern(), i2);
        }

        public void setCropGridStrokeWidth(@x(from = 0) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾼ滢☠\uf071ﾸ滢☦\uf065ﾬ滤☽\uf06eﾔ滵☘\uf068ﾛ滤☧").intern(), i2);
        }

        public void setDimmedLayerColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾻ滹☢\uf06cﾚ滴☃\uf060ﾆ滵☽\uf042ﾐ滼☠\uf073").intern(), i2);
        }

        public void setFreeStyleCropEnabled(boolean z) {
            this.mOptionBundle.putBoolean(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾹ滢☪\uf064ﾬ滤☶\uf06dﾚ滓☽\uf06eﾏ").intern(), z);
        }

        public void setHideBottomControls(boolean z) {
            this.mOptionBundle.putBoolean(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾷ滹☫\uf064ﾽ滿☻\uf075ﾐ滽☌\uf06eﾑ滤☽\uf06eﾓ滣").intern(), z);
        }

        public void setImageToCropBoundsAnimDuration(@x(from = 100) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾶ滽☮\uf066ﾚ滄☠\uf042ﾍ滿☿\uf043ﾐ滥☡\uf065ﾌ滑☡\uf068ﾒ滔☺\uf073ﾞ滤☦\uf06eﾑ").intern(), i2);
        }

        public void setLogoColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾪ滳☽\uf06eﾏ滜☠\uf066ﾐ滓☠\uf06dﾐ滢").intern(), i2);
        }

        public void setMaxBitmapSize(@x(from = 100) int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾲ滱☷\uf043ﾖ滤☢\uf060ﾏ滃☦\uf07bﾚ").intern(), i2);
        }

        public void setMaxScaleMultiplier(@q(from = 1.0d, fromInclusive = false) float f2) {
            this.mOptionBundle.putFloat(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾲ滱☷\uf052ﾜ滱☣\uf064ﾲ滥☣\uf075ﾖ滠☣\uf068ﾚ滢").intern(), f2);
        }

        public void setShowCropFrame(boolean z) {
            this.mOptionBundle.putBoolean(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾬ滸☠\uf076ﾼ滢☠\uf071ﾹ滢☮\uf06cﾚ").intern(), z);
        }

        public void setShowCropGrid(boolean z) {
            this.mOptionBundle.putBoolean(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾬ滸☠\uf076ﾼ滢☠\uf071ﾸ滢☦\uf065").intern(), z);
        }

        public void setStatusBarColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾬ滤☮\uf075ﾊ滣☍\uf060ﾍ滓☠\uf06dﾐ滢").intern(), i2);
        }

        public void setToolbarColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾫ滿☠\uf06dﾝ滱☽\uf042ﾐ滼☠\uf073").intern(), i2);
        }

        public void setToolbarTitle(@h0 String str) {
            this.mOptionBundle.putString(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾪ滳☽\uf06eﾏ滄☠\uf06eﾓ滲☮\uf073ﾫ滹☻\uf06dﾚ滄☪\uf079ﾋ").intern(), str);
        }

        public void setToolbarWidgetColor(@k int i2) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾪ滳☽\uf06eﾏ滄☠\uf06eﾓ滲☮\uf073ﾨ滹☫\uf066ﾚ滤☌\uf06eﾓ滿☽").intern(), i2);
        }

        public void useSourceImageAspectRatio() {
            this.mOptionBundle.putFloat(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf059").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
            this.mOptionBundle.putFloat(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf058").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
        }

        public void withAspectRatio(float f2, float f3) {
            this.mOptionBundle.putFloat(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf059").intern(), f2);
            this.mOptionBundle.putFloat(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾾ滣☿\uf064ﾜ滤☝\uf060ﾋ滹☠\uf058").intern(), f3);
        }

        public void withMaxResultSize(@x(from = 100) int i2, @x(from = 100) int i3) {
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾲ滱☷\uf052ﾖ滪☪\uf059").intern(), i2);
            this.mOptionBundle.putInt(m5250("滳☠\uf06c\uffd1滩☮\uf06dﾞ滾☻\uf068ﾌ溾☺\uf062ﾍ滿☿\uf02fﾲ滱☷\uf052ﾖ滪☪\uf058").intern(), i3);
        }
    }

    private UCrop(@g0 Uri uri, @g0 Uri uri2) {
        this.mCropOptionsBundle.putParcelable(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾶ颓鯸椋ﾋ風鯺椗").intern(), uri);
        this.mCropOptionsBundle.putParcelable(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾰ颈鯼椎ﾊ颉鯝椌ﾖ").intern(), uri2);
    }

    @h0
    public static Throwable getError(@g0 Intent intent) {
        return (Throwable) intent.getSerializableExtra(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾺ颏鯺椑ﾍ").intern());
    }

    @h0
    public static Uri getOutput(@g0 Intent intent) {
        return (Uri) intent.getParcelableExtra(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾰ颈鯼椎ﾊ颉鯝椌ﾖ").intern());
    }

    public static float getOutputCropAspectRatio(@g0 Intent intent) {
        return ((Float) intent.getParcelableExtra(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾼ颏鯧椎ﾾ颎鯸椛ﾜ颉鯚椟ﾋ颔鯧").intern())).floatValue();
    }

    public static UCrop of(@g0 Uri uri, @g0 Uri uri2) {
        return new UCrop(uri, uri2);
    }

    /* renamed from: ًًًٌٌٌٍَُِِّّْْْٖٖٕٟٟٜٟٕٗٔٝٞ٘ٗٗٓٗٚٗ٘ٙٚٗٙ  reason: not valid java name and contains not printable characters */
    private static String m5248(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39165));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39816));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27006));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍَُُُِِّّّْْْٟٖٖٕٖٜٕٖٖٙٞ٘ٚٞٞٛٓٛٗٚٝٝ  reason: not valid java name and contains not printable characters */
    private static int m5249(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2064004116);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Intent getIntent(@g0 Context context) {
        this.mCropIntent.setClass(context, UCropActivity.class);
        this.mCropIntent.putExtras(this.mCropOptionsBundle);
        return this.mCropIntent;
    }

    public void start(@g0 Activity activity) {
        start(activity, 69);
    }

    public UCrop useSourceImageAspectRatio() {
        this.mCropOptionsBundle.putFloat(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾾ颎鯸椛ﾜ颉鯚椟ﾋ颔鯧椦").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
        this.mCropOptionsBundle.putFloat(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾾ颎鯸椛ﾜ颉鯚椟ﾋ颔鯧椧").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
        return this;
    }

    public UCrop withAspectRatio(float f2, float f3) {
        this.mCropOptionsBundle.putFloat(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾾ颎鯸椛ﾜ颉鯚椟ﾋ颔鯧椦").intern(), f2);
        this.mCropOptionsBundle.putFloat(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾾ颎鯸椛ﾜ颉鯚椟ﾋ颔鯧椧").intern(), f3);
        return this;
    }

    public UCrop withMaxResultSize(@x(from = 100) int i2, @x(from = 100) int i3) {
        this.mCropOptionsBundle.putInt(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾲ颜鯰椭ﾖ颇鯭椦").intern(), i2);
        this.mCropOptionsBundle.putInt(m5248("颞鯧椓\uffd1预鯩椒ﾞ颓鯼椗ﾌ飓鯽椝ﾍ颒鯸楐ﾲ颜鯰椭ﾖ颇鯭椧").intern(), i3);
        return this;
    }

    public UCrop withOptions(@g0 Options options) {
        this.mCropOptionsBundle.putAll(options.getOptionBundle());
        return this;
    }

    public void start(@g0 Activity activity, int i2) {
        activity.startActivityForResult(getIntent(activity), i2);
    }

    public void start(@g0 Context context, @g0 Fragment fragment) {
        start(context, fragment, 69);
    }

    public void start(@g0 Context context, @g0 android.support.v4.app.Fragment fragment) {
        start(context, fragment, 69);
    }

    @TargetApi(11)
    public void start(@g0 Context context, @g0 Fragment fragment, int i2) {
        fragment.startActivityForResult(getIntent(context), i2);
    }

    public void start(@g0 Context context, @g0 android.support.v4.app.Fragment fragment, int i2) {
        fragment.a(getIntent(context), i2);
    }
}
