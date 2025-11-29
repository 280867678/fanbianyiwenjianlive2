package com.yalantis.ucrop;

import a.b.a.g0;
import a.b.a.k;
import a.b.a.v;
import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.content.c;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.util.SelectedStateListDrawable;
import com.yalantis.ucrop.view.CropImageView;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class UCropActivity extends AppCompatActivity {
    public static final int ALL = 3;
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
    public static final int DEFAULT_COMPRESS_QUALITY = 90;
    public static final int NONE = 0;
    public static final int ROTATE = 2;
    private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
    public static final int SCALE = 1;
    private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
    private static final int TABS_COUNT = 3;
    private static final String TAG = "UCropActivity";
    private int mActiveWidgetColor;
    private View mBlockingView;
    private GestureCropImageView mGestureCropImageView;
    private ViewGroup mLayoutAspectRatio;
    private ViewGroup mLayoutRotate;
    private ViewGroup mLayoutScale;
    private int mLogoColor;
    private OverlayView mOverlayView;
    private boolean mShowBottomControls;
    private int mStatusBarColor;
    private TextView mTextViewRotateAngle;
    private TextView mTextViewScalePercent;
    private int mToolbarColor;
    private String mToolbarTitle;
    private int mToolbarWidgetColor;
    private UCropView mUCropView;
    private ViewGroup mWrapperStateAspectRatio;
    private ViewGroup mWrapperStateRotate;
    private ViewGroup mWrapperStateScale;
    private boolean mShowLoader = true;
    private List<ViewGroup> mCropAspectRatioViews = new ArrayList();
    private Bitmap.CompressFormat mCompressFormat = DEFAULT_COMPRESS_FORMAT;
    private int mCompressQuality = 90;
    private int[] mAllowedGestures = {1, 2, 3};
    private TransformImageView.TransformImageListener mImageListener = new TransformImageView.TransformImageListener() { // from class: com.yalantis.ucrop.UCropActivity.1
        /* renamed from: ٌٌٌََََُُِِِّْْٜٖٖٖٖٓٗٗٓٗٓٝٝٓ٘ٞٛٞٓٞٚ٘ٙٛٞ  reason: not valid java name and contains not printable characters */
        private static int m5254(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 604324580;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٌٌَُُُُِِِِِّّْْْٟٕٟٖٟٖٜٟٞٝٙٝٞٛٓٓٓٛٝٙ  reason: not valid java name and contains not printable characters */
        private static String m5255(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6137));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59206));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19725));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadComplete() {
            UCropActivity.this.mUCropView.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.mBlockingView.setClickable(false);
            UCropActivity.this.mShowLoader = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [com.yalantis.ucrop.UCropActivity, android.app.Activity] */
        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadFailure(@g0 Exception exc) {
            UCropActivity.this.setResultError(exc);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onRotate(float f2) {
            UCropActivity.this.setAngleText(f2);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onScale(float f2) {
            UCropActivity.this.setScaleText(f2);
        }
    };
    private final View.OnClickListener mStateClickListener = new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.7
        /* renamed from: ًٌٌٌٌٍٍَََُُِِِّّّْْْْٜٕٕٖٜٖٟٟٓٙٔٔ٘ٛٚٛ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m5266(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1466000456;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُِِّّّْْْْٖٖٕٕٟٕٓٛٓٞٞ٘ٔٛٓٓٚٓٔٗٚٔٗٔ  reason: not valid java name and contains not printable characters */
        private static String m5267(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49940));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28357));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47817));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!view.isSelected()) {
                UCropActivity.this.setWidgetState(view.getId());
            }
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GestureTypes {
        /* renamed from: ٌٍُُِّّّْْٜٟٕٕٜٕٖٜٟٕٟٜٓٓٓ٘ٗٚٝٞٞٚٓٞٞٝٙٚٙٗ  reason: not valid java name and contains not printable characters */
        private static int m5270(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-2099048939);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًُُُِِِّْْْٖٕٜٜٟٜٟٜٜٞٝ٘ٔٗٔٚٔٔٛٙٓٓٓٙٙٝٛٛ  reason: not valid java name and contains not printable characters */
        private static String m5271(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8511));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8563));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13157));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    static {
        StubApp.interface11(9817);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addBlockingView() {
        if (this.mBlockingView == null) {
            this.mBlockingView = new View(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(3, R.id.toolbar);
            this.mBlockingView.setLayoutParams(layoutParams);
            this.mBlockingView.setClickable(true);
        }
        ((RelativeLayout) findViewById(R.id.ucrop_photobox)).addView(this.mBlockingView);
    }

    private void initiateRootViews() {
        this.mUCropView = (UCropView) findViewById(R.id.ucrop);
        this.mGestureCropImageView = this.mUCropView.getCropImageView();
        this.mOverlayView = this.mUCropView.getOverlayView();
        this.mGestureCropImageView.setTransformImageListener(this.mImageListener);
        ((ImageView) findViewById(R.id.image_view_logo)).setColorFilter(this.mLogoColor, PorterDuff.Mode.SRC_ATOP);
    }

    private void processOptions(@g0 Intent intent) {
        String stringExtra = intent.getStringExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댺\uec4fגּﾍ댰\uec51בּﾖ댺\uec4cﬄﾐ댧\uec4fﬣﾋ댛\uec43אָﾚ").intern());
        Bitmap.CompressFormat valueOf = !TextUtils.isEmpty(stringExtra) ? Bitmap.CompressFormat.valueOf(stringExtra) : null;
        if (valueOf == null) {
            valueOf = DEFAULT_COMPRESS_FORMAT;
        }
        this.mCompressFormat = valueOf;
        this.mCompressQuality = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댺\uec4fגּﾍ댰\uec51בּﾖ댺\uec4cﬓﾊ댴\uec4eשׂﾋ댬").intern(), 90);
        int[] intArrayExtra = intent.getIntArrayExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댹\uec4eשּׂﾈ댰\uec46ﬅﾚ댦\uec56\ufb37ﾍ댰\uec51").intern());
        if (intArrayExtra != null && intArrayExtra.length == 3) {
            this.mAllowedGestures = intArrayExtra;
        }
        this.mGestureCropImageView.setMaxBitmapSize(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾲ댴\uec5aﬀﾖ댡\uec4fﬣﾏ댆\uec4bטּﾚ").intern(), 0));
        this.mGestureCropImageView.setMaxScaleMultiplier(intent.getFloatExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾲ댴\uec5a\ufb11ﾜ댴\uec4eﬧﾲ댠\uec4eזּﾖ댥\uec4eשׂﾚ댧").intern(), 10.0f));
        this.mGestureCropImageView.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾶ댸\uec43ﬥﾚ댁\uec4dﬁﾍ댺\uec52ﬀﾐ댠\uec4cﬦﾌ댔\uec4cשׂﾒ댑\uec57אּﾞ댡\uec4bשּׂﾑ").intern(), 500));
        this.mOverlayView.setFreestyleCropEnabled(intent.getBooleanExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾹ댧\uec47ﬧﾬ댡\uec5bאַﾚ댖\uec50שּׂﾏ").intern(), false));
        this.mOverlayView.setDimmedColor(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾻ댼\uec4fאָﾚ댱\uec6eﬣﾆ댰\uec50ﬁﾐ댹\uec4dאּ").intern(), getResources().getColor(R.color.ucrop_color_default_dimmed)));
        this.mOverlayView.setCircleDimmedLayer(intent.getBooleanExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댼\uec50ﬡﾓ댰\uec66שׂﾒ댸\uec47ﬦﾳ댴\uec5bﬧﾍ").intern(), false));
        this.mOverlayView.setShowCropFrame(intent.getBooleanExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾬ댽\uec4dוּﾼ댧\uec4dגּﾹ댧\uec43אָﾚ").intern(), true));
        this.mOverlayView.setCropFrameColor(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾹ댧\uec43אָﾚ댖\uec4dאַﾐ댧").intern(), getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        this.mOverlayView.setCropFrameStrokeWidth(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾹ댧\uec43אָﾚ댆\uec56אּﾐ댾\uec47ﬕﾖ댱\uec56שׁ").intern(), getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.mOverlayView.setShowCropGrid(intent.getBooleanExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾬ댽\uec4dוּﾼ댧\uec4dגּﾸ댧\uec4bﬦ").intern(), true));
        this.mOverlayView.setCropGridRowCount(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾸ댧\uec4bﬦﾭ댺\uec55ﬁﾐ댠\uec4cזּ").intern(), 2));
        this.mOverlayView.setCropGridColumnCount(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾸ댧\uec4bﬦﾼ댺\uec4e\ufb37ﾒ댻\uec61שּׂﾊ댻\uec56").intern(), 2));
        this.mOverlayView.setCropGridColor(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾸ댧\uec4bﬦﾼ댺\uec4eשּׂﾍ").intern(), getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        this.mOverlayView.setCropGridStrokeWidth(intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾸ댧\uec4bﬦﾬ댡\uec50שּׂﾔ댰\uec75שׂﾛ댡\uec4a").intern(), getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)));
        float floatExtra = intent.getFloatExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb1a").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
        float floatExtra2 = intent.getFloatExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb1b").intern(), CropImageView.DEFAULT_ASPECT_RATIO);
        int intExtra = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb11ﾚ댹\uec47ﬡﾋ댰\uec46ﬀﾆ댑\uec47ﬤﾞ댠\uec4eזּ").intern(), 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb0dﾏ댡\uec4bשּׂﾑ댦").intern());
        if (floatExtra > CropImageView.DEFAULT_ASPECT_RATIO && floatExtra2 > CropImageView.DEFAULT_ASPECT_RATIO) {
            ViewGroup viewGroup = this.mWrapperStateAspectRatio;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            this.mGestureCropImageView.setTargetAspectRatio(floatExtra / floatExtra2);
        } else if (parcelableArrayListExtra == null || intExtra >= parcelableArrayListExtra.size()) {
            this.mGestureCropImageView.setTargetAspectRatio(CropImageView.DEFAULT_ASPECT_RATIO);
        } else {
            this.mGestureCropImageView.setTargetAspectRatio(((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioX() / ((AspectRatio) parcelableArrayListExtra.get(intExtra)).getAspectRatioY());
        }
        int intExtra2 = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾲ댴\uec5a\ufb11ﾖ댯\uec47\ufb1a").intern(), 0);
        int intExtra3 = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾲ댴\uec5a\ufb11ﾖ댯\uec47\ufb1b").intern(), 0);
        if (intExtra2 > 0 && intExtra3 > 0) {
            this.mGestureCropImageView.setMaxResultImageSizeX(intExtra2);
            this.mGestureCropImageView.setMaxResultImageSizeY(intExtra3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetRotation() {
        GestureCropImageView gestureCropImageView = this.mGestureCropImageView;
        gestureCropImageView.postRotate(-gestureCropImageView.getCurrentAngle());
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateByAngle(int i2) {
        this.mGestureCropImageView.postRotate(i2);
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    private void setAllowedGestures(int i2) {
        GestureCropImageView gestureCropImageView = this.mGestureCropImageView;
        int[] iArr = this.mAllowedGestures;
        boolean z = false;
        gestureCropImageView.setScaleEnabled(iArr[i2] == 3 || iArr[i2] == 1);
        GestureCropImageView gestureCropImageView2 = this.mGestureCropImageView;
        int[] iArr2 = this.mAllowedGestures;
        if (iArr2[i2] == 3 || iArr2[i2] == 2) {
            z = true;
        }
        gestureCropImageView2.setRotateEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAngleText(float f2) {
        TextView textView = this.mTextViewRotateAngle;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), m5252("데\uec0cﭳﾙ돥").intern(), Float.valueOf(f2)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setImageData(@g0 Intent intent) {
        Uri uri = (Uri) intent.getParcelableExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾶ댻\uec52\ufb37ﾋ대\uec50שׂ").intern());
        Uri uri2 = (Uri) intent.getParcelableExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾰ댠\uec56גּﾊ댡\uec77אּﾖ").intern());
        processOptions(intent);
        if (uri == null || uri2 == null) {
            setResultError(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent)));
            finish();
            return;
        }
        try {
            this.mGestureCropImageView.setImageUri(uri, uri2);
        } catch (Exception e2) {
            setResultError(e2);
            finish();
        }
    }

    private void setInitialState() {
        if (!this.mShowBottomControls) {
            setAllowedGestures(0);
        } else if (this.mWrapperStateAspectRatio.getVisibility() == 0) {
            setWidgetState(R.id.state_aspect_ratio);
        } else {
            setWidgetState(R.id.state_scale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleText(float f2) {
        TextView textView = this.mTextViewScalePercent;
        if (textView != null) {
            textView.setText(String.format(Locale.getDefault(), m5252("데\uec46ﭧￚ").intern(), Integer.valueOf((int) (f2 * 100.0f))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @TargetApi(21)
    private void setStatusBarColor(@k int i2) {
        Window window;
        if (Build.VERSION.SDK_INT >= 21 && (window = getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWidgetState(@v int i2) {
        if (this.mShowBottomControls) {
            this.mWrapperStateAspectRatio.setSelected(i2 == R.id.state_aspect_ratio);
            this.mWrapperStateRotate.setSelected(i2 == R.id.state_rotate);
            this.mWrapperStateScale.setSelected(i2 == R.id.state_scale);
            int i3 = 8;
            this.mLayoutAspectRatio.setVisibility(i2 == R.id.state_aspect_ratio ? 0 : 8);
            this.mLayoutRotate.setVisibility(i2 == R.id.state_rotate ? 0 : 8);
            ViewGroup viewGroup = this.mLayoutScale;
            if (i2 == R.id.state_scale) {
                i3 = 0;
            }
            viewGroup.setVisibility(i3);
            if (i2 == R.id.state_scale) {
                setAllowedGestures(0);
            } else if (i2 == R.id.state_rotate) {
                setAllowedGestures(1);
            } else {
                setAllowedGestures(2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupAppBar() {
        setStatusBarColor(this.mStatusBarColor);
        Toolbar findViewById = findViewById(R.id.toolbar);
        findViewById.setBackgroundColor(this.mToolbarColor);
        findViewById.setTitleTextColor(this.mToolbarWidgetColor);
        TextView textView = (TextView) findViewById.findViewById(R.id.toolbar_title);
        textView.setTextColor(this.mToolbarWidgetColor);
        textView.setText(this.mToolbarTitle);
        Drawable mutate = c.c(this, R.drawable.ucrop_ic_cross).mutate();
        mutate.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
        findViewById.setNavigationIcon(mutate);
        setSupportActionBar(findViewById);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.g(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupAspectRatioWidget(@g0 Intent intent) {
        int intExtra = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb11ﾚ댹\uec47ﬡﾋ댰\uec46ﬀﾆ댑\uec47ﬤﾞ댠\uec4eזּ").intern(), 0);
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d\ufb0dﾏ댡\uec4bשּׂﾑ댦").intern());
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
            intExtra = 2;
            parcelableArrayListExtra = new ArrayList();
            parcelableArrayListExtra.add(new AspectRatio(null, 1.0f, 1.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 4.0f));
            parcelableArrayListExtra.add(new AspectRatio(getString(R.string.ucrop_label_original).toUpperCase(), CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO));
            parcelableArrayListExtra.add(new AspectRatio(null, 3.0f, 2.0f));
            parcelableArrayListExtra.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            FrameLayout frameLayout = (FrameLayout) getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, (ViewGroup) null);
            frameLayout.setLayoutParams(layoutParams);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) frameLayout.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.mActiveWidgetColor);
            aspectRatioTextView.setAspectRatio((AspectRatio) it.next());
            linearLayout.addView(frameLayout);
            this.mCropAspectRatioViews.add(frameLayout);
        }
        this.mCropAspectRatioViews.get(intExtra).setSelected(true);
        for (ViewGroup viewGroup : this.mCropAspectRatioViews) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.2
                /* renamed from: ًًًٌٌٌََِِِِّّّّْْٟٟٟٖٜٝٔٙٞٛٔٝٙٚٝٚٙٓٓٙٞٓ  reason: not valid java name and contains not printable characters */
                private static String m5256(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 3464));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 56064));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 26670));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ًٌٌٌٍٍَََُِّّْْٟٕٜٖٟٕٜٜٕٟٛٚٞٙٙٛٓٝٔٚٓٓٗٝٞ  reason: not valid java name and contains not printable characters */
                private static int m5257(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1490873120;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) view).getChildAt(0)).getAspectRatio(view.isSelected()));
                    UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
                    if (!view.isSelected()) {
                        for (ViewGroup viewGroup2 : UCropActivity.this.mCropAspectRatioViews) {
                            viewGroup2.setSelected(viewGroup2 == view);
                        }
                    }
                }
            });
        }
    }

    private void setupRotateWidget() {
        this.mTextViewRotateAngle = (TextView) findViewById(R.id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.ScrollingListener() { // from class: com.yalantis.ucrop.UCropActivity.3
            /* renamed from: ًًٌٌٍٍَََُُُِِِِّٕٟٟٟٟٖٕٙٞٛٛٛٔٓٔٗٓٗٝٓٔٙٗ  reason: not valid java name and contains not printable characters */
            private static int m5258(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1465884111;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ٌٌٌٍَََُِّْْٖٕٕٖٟٜٟٖٖٜٛٞٓٛٚٔ٘ٛٞٝٙٓٛٙٗ٘ٔٓ  reason: not valid java name and contains not printable characters */
            private static String m5259(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44666));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 62526));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 63382));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScroll(float f2, float f3) {
                UCropActivity.this.mGestureCropImageView.postRotate(f2 / 42.0f);
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScrollEnd() {
                UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScrollStart() {
                UCropActivity.this.mGestureCropImageView.cancelAllAnimations();
            }
        });
        ((HorizontalProgressWheelView) findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
        findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.4
            /* renamed from: ًًًٌٍََُِِِّّْْْْٖٖٜٖٖٜٜٜٖٜٟ٘ٛٙٓٝٞ٘ٞ٘ٔٓٞ  reason: not valid java name and contains not printable characters */
            private static int m5260(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1013291928);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍََََُُُُِٟٟٖٟٜٖٕٜٕ٘ٛ٘ٔ٘ٞٓٗٝٝٗٛٔٛٔ٘  reason: not valid java name and contains not printable characters */
            private static String m5261(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 60826));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 53678));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51774));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.resetRotation();
            }
        });
        findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new View.OnClickListener() { // from class: com.yalantis.ucrop.UCropActivity.5
            /* renamed from: ًٌٌٌٌٌٍٍٍُِْٖٜٕٕٟٕٗٚٝٛ٘٘ٞٞٝٓٞٝٔٔٔٚٚٝٚٓٛٝ  reason: not valid java name and contains not printable characters */
            private static String m5262(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 37271));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 15686));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19166));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٍٍَََُِِّْْٟٕٖٕٖٜٖٕٟٖٕٕٛٝٞٝٝٞٙٗٓٗ٘ٞٞٓٔٔٙ  reason: not valid java name and contains not printable characters */
            private static int m5263(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1461026263;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UCropActivity.this.rotateByAngle(90);
            }
        });
    }

    private void setupScaleWidget() {
        this.mTextViewScalePercent = (TextView) findViewById(R.id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(R.id.scale_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.ScrollingListener() { // from class: com.yalantis.ucrop.UCropActivity.6
            /* renamed from: ًًٌٌٌٌَُُِّّْٕٜٕٜٕٖٕٜٖٕٜٝٗٝٛٔٙٗٛٓٝٗٚٗٝٗٓ  reason: not valid java name and contains not printable characters */
            private static int m5264(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 200330600;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٍَُُِِّّّْٕٜٕٜٕٖٕٔٚٞٓٙٓ٘ٓٔٔٞ٘ٙ٘ٔٞٙٔٗ  reason: not valid java name and contains not printable characters */
            private static String m5265(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19986));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 10457));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 5453));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScroll(float f2, float f3) {
                if (f2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    UCropActivity.this.mGestureCropImageView.zoomInImage(UCropActivity.this.mGestureCropImageView.getCurrentScale() + (f2 * ((UCropActivity.this.mGestureCropImageView.getMaxScale() - UCropActivity.this.mGestureCropImageView.getMinScale()) / 15000.0f)));
                } else {
                    UCropActivity.this.mGestureCropImageView.zoomOutImage(UCropActivity.this.mGestureCropImageView.getCurrentScale() + (f2 * ((UCropActivity.this.mGestureCropImageView.getMaxScale() - UCropActivity.this.mGestureCropImageView.getMinScale()) / 15000.0f)));
                }
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScrollEnd() {
                UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
            }

            @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
            public void onScrollStart() {
                UCropActivity.this.mGestureCropImageView.cancelAllAnimations();
            }
        });
        ((HorizontalProgressWheelView) findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
    }

    private void setupStatesWrapper() {
        ImageView imageView = (ImageView) findViewById(R.id.image_view_state_scale);
        ImageView imageView2 = (ImageView) findViewById(R.id.image_view_state_rotate);
        ImageView imageView3 = (ImageView) findViewById(R.id.image_view_state_aspect_ratio);
        imageView.setImageDrawable(new SelectedStateListDrawable(imageView.getDrawable(), this.mActiveWidgetColor));
        imageView2.setImageDrawable(new SelectedStateListDrawable(imageView2.getDrawable(), this.mActiveWidgetColor));
        imageView3.setImageDrawable(new SelectedStateListDrawable(imageView3.getDrawable(), this.mActiveWidgetColor));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupViews(@g0 Intent intent) {
        this.mStatusBarColor = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾬ댡\uec43זּﾊ댦\uec60ﬣﾍ댖\uec4dאַﾐ댧").intern(), c.a(this, R.color.ucrop_color_statusbar));
        this.mToolbarColor = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾫ댺\uec4dאַﾝ댴\uec50ﬁﾐ댹\uec4dאּ").intern(), c.a(this, R.color.ucrop_color_toolbar));
        this.mActiveWidgetColor = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾪ댶\uec50שּׂﾏ댖\uec4dאַﾐ댧\uec75שׂﾛ댲\uec47זּﾾ댶\uec56שׂﾉ댰").intern(), c.a(this, R.color.ucrop_color_widget_active));
        this.mToolbarWidgetColor = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾪ댶\uec50שּׂﾏ댁\uec4dשּׂﾓ댷\uec43אּﾨ댼\uec46ﬥﾚ댡\uec61שּׂﾓ댺\uec50").intern(), c.a(this, R.color.ucrop_color_toolbar_widget));
        this.mToolbarTitle = intent.getStringExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾪ댶\uec50שּׂﾏ댁\uec4dשּׂﾓ댷\uec43אּﾫ댼\uec56אַﾚ댁\uec47ךּﾋ").intern());
        this.mToolbarTitle = !TextUtils.isEmpty(this.mToolbarTitle) ? this.mToolbarTitle : getResources().getString(R.string.ucrop_label_edit_photo);
        this.mLogoColor = intent.getIntExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾪ댶\uec50שּׂﾏ댙\uec4dﬥﾐ댖\uec4dאַﾐ댧").intern(), c.a(this, R.color.ucrop_color_default_logo));
        this.mShowBottomControls = !intent.getBooleanExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾷ댼\uec46ﬧﾽ댺\uec56זּﾐ댸\uec61שּׂﾑ댡\uec50שּׂﾓ댦").intern(), false);
        setupAppBar();
        initiateRootViews();
        if (this.mShowBottomControls) {
            View.inflate(this, R.layout.ucrop_controls, (ViewGroup) findViewById(R.id.ucrop_photobox));
            this.mWrapperStateAspectRatio = (ViewGroup) findViewById(R.id.state_aspect_ratio);
            this.mWrapperStateAspectRatio.setOnClickListener(this.mStateClickListener);
            this.mWrapperStateRotate = (ViewGroup) findViewById(R.id.state_rotate);
            this.mWrapperStateRotate.setOnClickListener(this.mStateClickListener);
            this.mWrapperStateScale = (ViewGroup) findViewById(R.id.state_scale);
            this.mWrapperStateScale.setOnClickListener(this.mStateClickListener);
            this.mLayoutAspectRatio = (ViewGroup) findViewById(R.id.layout_aspect_ratio);
            this.mLayoutRotate = (ViewGroup) findViewById(R.id.layout_rotate_wheel);
            this.mLayoutScale = (ViewGroup) findViewById(R.id.layout_scale_wheel);
            setupAspectRatioWidget(intent);
            setupRotateWidget();
            setupScaleWidget();
            setupStatesWrapper();
        }
    }

    /* renamed from: ًٌٍٍََُُِِِّّّٖٖٖٕٜٜٜٕٜٔ٘ٗٞٛٓ٘ٞ٘ٙ٘ٝٛٓٛٝٔ  reason: not valid java name and contains not printable characters */
    private static String m5252(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45909));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60450));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64322));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍَََُِّّّّْٕٜٕٜٟٖٖٞٔٓٝٚٛٛٗٛ٘ٚٓٝٗٔٝٞٔ  reason: not valid java name and contains not printable characters */
    private static int m5253(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1964127001);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected void cropAndSaveImage() {
        this.mBlockingView.setClickable(true);
        this.mShowLoader = true;
        supportInvalidateOptionsMenu();
        this.mGestureCropImageView.cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new BitmapCropCallback() { // from class: com.yalantis.ucrop.UCropActivity.8
            /* renamed from: ًًًٍٍٍََََُُُُُُِِّْٟٕٕٖٔ٘ٛٓٔ٘٘ٞٙٞٗٝٚٔٞٛ  reason: not valid java name and contains not printable characters */
            private static String m5268(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 12426));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 52447));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64441));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٍُُِِّّْْٜٖٟٕٚٝٚٛ٘ٙٞٛٞٔٝٝٛٗٗٞ٘ٔ٘٘ٞٚ  reason: not valid java name and contains not printable characters */
            private static int m5269(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1902185027);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX WARN: Type inference failed for: r8v1, types: [com.yalantis.ucrop.UCropActivity, android.app.Activity] */
            @Override // com.yalantis.ucrop.callback.BitmapCropCallback
            public void onBitmapCropped(@g0 Uri uri, int i2, int i3, int i4, int i5) {
                UCropActivity uCropActivity = UCropActivity.this;
                uCropActivity.setResultUri(uri, uCropActivity.mGestureCropImageView.getTargetAspectRatio(), i2, i3, i4, i5);
                UCropActivity.this.finish();
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [com.yalantis.ucrop.UCropActivity, android.app.Activity] */
            @Override // com.yalantis.ucrop.callback.BitmapCropCallback
            public void onCropFailure(@g0 Throwable th) {
                UCropActivity.this.setResultError(th);
                UCropActivity.this.finish();
            }
        });
    }

    public native void onCreate(Bundle bundle);

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.ucrop_menu_activity, menu);
        MenuItem findItem = menu.findItem(R.id.menu_loader);
        Drawable icon = findItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
                findItem.setIcon(icon);
            } catch (IllegalStateException e2) {
                Log.i(m5252("대\uec61אּﾐ댥\uec63ﬡﾋ댼\uec54שׂﾋ댬").intern(), String.format(m5252("데\uec51ﭢￒ덵\uec07בּ").intern(), e2.getMessage(), getString(R.string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) findItem.getIcon()).start();
        }
        MenuItem findItem2 = menu.findItem(R.id.menu_crop);
        Drawable icon2 = findItem2.getIcon();
        if (icon2 != null) {
            icon2.mutate();
            icon2.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
            findItem2.setIcon(icon2);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.menu_crop) {
            cropAndSaveImage();
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return UCropActivity.super.onOptionsItemSelected(menuItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R.id.menu_crop).setVisible(!this.mShowLoader);
        menu.findItem(R.id.menu_loader).setVisible(this.mShowLoader);
        return UCropActivity.super.onPrepareOptionsMenu(menu);
    }

    protected void onStop() {
        UCropActivity.super.onStop();
        GestureCropImageView gestureCropImageView = this.mGestureCropImageView;
        if (gestureCropImageView != null) {
            gestureCropImageView.cancelAllAnimations();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setResultError(Throwable th) {
        setResult(96, new Intent().putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾺ댧\uec50שּׂﾍ").intern(), th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void setResultUri(Uri uri, float f2, int i2, int i3, int i4, int i5) {
        setResult(-1, new Intent().putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾰ댠\uec56גּﾊ댡\uec77אּﾖ").intern(), uri).putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾼ댧\uec4dגּﾾ댦\uec52ﬧﾜ댡\uec70ﬣﾋ댼\uec4d").intern(), f2).putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾶ댸\uec43ﬥﾚ댂\uec4bﬦﾋ댽").intern(), i4).putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾶ댸\uec43ﬥﾚ댝\uec47שׂﾘ댽\uec56").intern(), i5).putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾰ댳\uec44בּﾚ댡\uec7a").intern(), i2).putExtra(m5252("댶\uec4dאָ\uffd1댬\uec43אַﾞ댻\uec56שׂﾌ덻\uec57ﬡﾍ댺\uec52ﭬﾰ댳\uec44בּﾚ댡\uec7b").intern(), i3));
    }
}
