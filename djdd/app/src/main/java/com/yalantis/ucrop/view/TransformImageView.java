package com.yalantis.ucrop.view;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.x;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FastBitmapDrawable;
import com.yalantis.ucrop.util.RectUtils;

/* loaded from: classes.dex */
public class TransformImageView extends ImageView {
    private static final int MATRIX_VALUES_COUNT = 9;
    private static final int RECT_CENTER_POINT_COORDS = 2;
    private static final int RECT_CORNER_POINTS_COORDS = 8;
    private static final String TAG = "TransformImageView";
    protected boolean mBitmapDecoded;
    protected boolean mBitmapLaidOut;
    protected final float[] mCurrentImageCenter;
    protected final float[] mCurrentImageCorners;
    protected Matrix mCurrentImageMatrix;
    private ExifInfo mExifInfo;
    private String mImageInputPath;
    private String mImageOutputPath;
    private float[] mInitialImageCenter;
    private float[] mInitialImageCorners;
    private final float[] mMatrixValues;
    private int mMaxBitmapSize;
    protected int mThisHeight;
    protected int mThisWidth;
    protected TransformImageListener mTransformImageListener;

    /* loaded from: classes.dex */
    public interface TransformImageListener {
        /* renamed from: ٌٍٍََُِّّْْٕٕٖٜٟٜٟٖٚٙٞٔٔٓٚٞٞ٘ٓٗٞ٘ٙ٘ٙٙ٘٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m5346(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1360962271);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌَََُُّْْٜٕٟٜٜٕٜٜٟٜٕٞٙٝٝٚٞ٘ٔٚٗٔٓٛٛٔٓٙٚ  reason: not valid java name and contains not printable characters */
        private static String m5347(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59668));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31582));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46565));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onLoadComplete();

        void onLoadFailure(@g0 Exception exc);

        void onRotate(float f2);

        void onScale(float f2);
    }

    public TransformImageView(Context context) {
        this(context, null);
    }

    private void updateCurrentImagePoints() {
        this.mCurrentImageMatrix.mapPoints(this.mCurrentImageCorners, this.mInitialImageCorners);
        this.mCurrentImageMatrix.mapPoints(this.mCurrentImageCenter, this.mInitialImageCenter);
    }

    /* renamed from: ًًََََِِّّّْٖٖٖٜٜٖٕٟٗٚٚٝٗٔ٘ٚ٘ٙٗ٘ٛٚٗٚٚٔٞٛ  reason: not valid java name and contains not printable characters */
    private static int m5342(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 882038198;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍُُِِْْْٜٟٜٖٗٓٓ٘ٚٞٓٛ٘ٝٗٓٚٓٞٞٗ٘ٚٛٞٝٓ  reason: not valid java name and contains not printable characters */
    private static String m5343(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20544));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65418));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62487));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public float getCurrentAngle() {
        return getMatrixAngle(this.mCurrentImageMatrix);
    }

    public float getCurrentScale() {
        return getMatrixScale(this.mCurrentImageMatrix);
    }

    public ExifInfo getExifInfo() {
        return this.mExifInfo;
    }

    public String getImageInputPath() {
        return this.mImageInputPath;
    }

    public String getImageOutputPath() {
        return this.mImageOutputPath;
    }

    public float getMatrixAngle(@g0 Matrix matrix) {
        return (float) (-(Math.atan2(getMatrixValue(matrix, 1), getMatrixValue(matrix, 0)) * 57.29577951308232d));
    }

    public float getMatrixScale(@g0 Matrix matrix) {
        return (float) Math.sqrt(Math.pow(getMatrixValue(matrix, 0), 2.0d) + Math.pow(getMatrixValue(matrix, 3), 2.0d));
    }

    protected float getMatrixValue(@g0 Matrix matrix, @x(from = 0, to = 9) int i2) {
        matrix.getValues(this.mMatrixValues);
        return this.mMatrixValues[i2];
    }

    public int getMaxBitmapSize() {
        if (this.mMaxBitmapSize <= 0) {
            this.mMaxBitmapSize = BitmapLoadUtils.calculateMaxBitmapSize(getContext());
        }
        return this.mMaxBitmapSize;
    }

    @h0
    public Bitmap getViewBitmap() {
        if (getDrawable() == null || !(getDrawable() instanceof FastBitmapDrawable)) {
            return null;
        }
        return ((FastBitmapDrawable) getDrawable()).getBitmap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void init() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onImageLaidOut() {
        Drawable drawable = getDrawable();
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            Log.d(m5343("倔\ufff8\uf476ﾑ倳￬\uf478ﾍ倭ￃ\uf47aﾞ倧\uffef\uf441ﾖ倥�").intern(), String.format(m5343("倉\uffe7\uf476ﾘ倥ﾪ\uf464ﾖ债\uffef\uf42d\uffdf倛ﾯ\uf473ￅ健￮\uf44a").intern(), Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
            RectF rectF = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, intrinsicWidth, intrinsicHeight);
            this.mInitialImageCorners = RectUtils.getCornersFromRect(rectF);
            this.mInitialImageCenter = RectUtils.getCenterFromRect(rectF);
            this.mBitmapLaidOut = true;
            TransformImageListener transformImageListener = this.mTransformImageListener;
            if (transformImageListener != null) {
                transformImageListener.onLoadComplete();
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z || (this.mBitmapDecoded && !this.mBitmapLaidOut)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            this.mThisWidth = (getWidth() - getPaddingRight()) - paddingLeft;
            this.mThisHeight = (getHeight() - getPaddingBottom()) - paddingTop;
            onImageLaidOut();
        }
    }

    public void postRotate(float f2, float f3, float f4) {
        if (f2 != CropImageView.DEFAULT_ASPECT_RATIO) {
            this.mCurrentImageMatrix.postRotate(f2, f3, f4);
            setImageMatrix(this.mCurrentImageMatrix);
            TransformImageListener transformImageListener = this.mTransformImageListener;
            if (transformImageListener != null) {
                transformImageListener.onRotate(getMatrixAngle(this.mCurrentImageMatrix));
            }
        }
    }

    public void postScale(float f2, float f3, float f4) {
        if (f2 != CropImageView.DEFAULT_ASPECT_RATIO) {
            this.mCurrentImageMatrix.postScale(f2, f2, f3, f4);
            setImageMatrix(this.mCurrentImageMatrix);
            TransformImageListener transformImageListener = this.mTransformImageListener;
            if (transformImageListener != null) {
                transformImageListener.onScale(getMatrixScale(this.mCurrentImageMatrix));
            }
        }
    }

    public void postTranslate(float f2, float f3) {
        if (f2 != CropImageView.DEFAULT_ASPECT_RATIO || f3 != CropImageView.DEFAULT_ASPECT_RATIO) {
            this.mCurrentImageMatrix.postTranslate(f2, f3);
            setImageMatrix(this.mCurrentImageMatrix);
        }
    }

    protected void printMatrix(@g0 String str, @g0 Matrix matrix) {
        float matrixValue = getMatrixValue(matrix, 2);
        float matrixValue2 = getMatrixValue(matrix, 5);
        float matrixScale = getMatrixScale(matrix);
        float matrixAngle = getMatrixAngle(matrix);
        Log.d(m5343("倔\ufff8\uf476ﾑ倳￬\uf478ﾍ倭ￃ\uf47aﾞ倧\uffef\uf441ﾖ倥�").intern(), str + m5343("偺ﾪ\uf47aﾞ倴\ufff8\uf47eﾇ偺ﾪ\uf46c\uffdf倸ﾰ\uf437").intern() + matrixValue + m5343("偬ﾪ\uf46eￅ偠").intern() + matrixValue2 + m5343("偬ﾪ\uf464ﾜ倡￦\uf472ￅ偠").intern() + matrixScale + m5343("偬ﾪ\uf476ﾑ倧￦\uf472ￅ偠").intern() + matrixAngle + m5343("偠\ufff7").intern());
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new FastBitmapDrawable(bitmap));
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.mCurrentImageMatrix.set(matrix);
        updateCurrentImagePoints();
    }

    public void setImageUri(@g0 Uri uri, @h0 Uri uri2) throws Exception {
        int maxBitmapSize = getMaxBitmapSize();
        BitmapLoadUtils.decodeBitmapInBackground(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new BitmapLoadCallback() { // from class: com.yalantis.ucrop.view.TransformImageView.1
            /* renamed from: ًًٌََُُِّٜٕٜٟٖٜٟٖٕٜٟٔٚٝٛٚ٘٘ٞٗٞٓٞٞٔٛٙٝٞٗٓ  reason: not valid java name and contains not printable characters */
            private static int m5344(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 57623201;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًًٌٌٌٍََُُِِّّّْٖٕٜٖٟٖٙٙٞٛٙ٘ٙٝٛٚٚ٘ٛ٘ٔ  reason: not valid java name and contains not printable characters */
            private static String m5345(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 49201));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 12037));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 4009));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.yalantis.ucrop.callback.BitmapLoadCallback
            public void onBitmapLoaded(@g0 Bitmap bitmap, @g0 ExifInfo exifInfo, @g0 String str, @h0 String str2) {
                TransformImageView.this.mImageInputPath = str;
                TransformImageView.this.mImageOutputPath = str2;
                TransformImageView.this.mExifInfo = exifInfo;
                TransformImageView transformImageView = TransformImageView.this;
                transformImageView.mBitmapDecoded = true;
                transformImageView.setImageBitmap(bitmap);
            }

            @Override // com.yalantis.ucrop.callback.BitmapLoadCallback
            public void onFailure(@g0 Exception exc) {
                Log.e(m5345("쁥⽷࿈ﾑ쁂⽣࿆ﾍ쁜⽌࿄ﾞ쁖⽠\u0fffﾖ쁔⽲").intern(), m5345("쁞⽫\u0fefﾞ쁘⽩\u0fdcﾍ쁔⼿ྉﾌ쁔⽱\u0fe0ﾒ쁐⽢࿌ﾪ쁃⽬").intern(), exc);
                TransformImageListener transformImageListener = TransformImageView.this.mTransformImageListener;
                if (transformImageListener != null) {
                    transformImageListener.onLoadFailure(exc);
                }
            }
        });
    }

    public void setMaxBitmapSize(int i2) {
        this.mMaxBitmapSize = i2;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w(m5343("倔\ufff8\uf476ﾑ倳￬\uf478ﾍ倭ￃ\uf47aﾞ倧\uffef\uf441ﾖ倥�").intern(), m5343("倉￤\uf461ﾞ倬￣\uf473\uffdf倓￩\uf476ﾓ倥\uffde\uf46eﾏ倥ﾤ\uf437ﾰ倮￦\uf46e\uffdf倓￩\uf476ﾓ倥\uffde\uf46eﾏ倥ﾤ\uf45aﾾ倔\uffd8\uf45eﾧ偠￩\uf476ﾑ偠￨\uf472\uffdf倵\ufff9\uf472ﾛ").intern());
        }
    }

    public void setTransformImageListener(TransformImageListener transformImageListener) {
        this.mTransformImageListener = transformImageListener;
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mCurrentImageCorners = new float[8];
        this.mCurrentImageCenter = new float[2];
        this.mMatrixValues = new float[9];
        this.mCurrentImageMatrix = new Matrix();
        this.mBitmapDecoded = false;
        this.mBitmapLaidOut = false;
        this.mMaxBitmapSize = 0;
        init();
    }
}
