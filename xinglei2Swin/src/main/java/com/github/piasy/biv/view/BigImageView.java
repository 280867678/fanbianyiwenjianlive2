package com.github.piasy.biv.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.piasy.biv.BigImageViewer;
import com.github.piasy.biv.R;
import com.github.piasy.biv.indicator.ProgressIndicator;
import com.github.piasy.biv.loader.ImageLoader;
import com.github.piasy.biv.loader.ImageLoader.Callback;
import com.github.piasy.biv.metadata.ImageInfoExtractor;
import com.github.piasy.biv.utils.DisplayOptimizeListener;
import com.github.piasy.biv.utils.ThreadedCallbacks;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.io.File;

@Keep
public class BigImageView extends FrameLayout implements Callback {
    public static final int DEFAULT_IMAGE_SCALE_TYPE = 3;
    public static final ScaleType[] IMAGE_SCALE_TYPES = new ScaleType[]{ScaleType.CENTER, ScaleType.CENTER_CROP, ScaleType.CENTER_INSIDE, ScaleType.FIT_CENTER, ScaleType.FIT_END, ScaleType.FIT_START, ScaleType.FIT_XY};
    public static final int INIT_SCALE_TYPE_CENTER = 0;
    public static final int INIT_SCALE_TYPE_CENTER_CROP = 1;
    public static final int INIT_SCALE_TYPE_CENTER_INSIDE = 2;
    public static final int INIT_SCALE_TYPE_CUSTOM = 7;
    public static final int INIT_SCALE_TYPE_FIT_CENTER = 3;
    public static final int INIT_SCALE_TYPE_FIT_END = 4;
    public static final int INIT_SCALE_TYPE_FIT_START = 5;
    public static final int INIT_SCALE_TYPE_FIT_XY = 6;
    public static final int INIT_SCALE_TYPE_START = 8;
    private File mCurrentImageFile;
    private boolean mDelayMainImageForTransition;
    private DisplayOptimizeListener mDisplayOptimizeListener;
    private final OnClickListener mFailureImageClickListener;
    private ScaleType mFailureImageScaleType;
    private ImageView mFailureImageView;
    private final ImageLoader mImageLoader;
    private ImageSaveCallback mImageSaveCallback;
    private ImageShownCallback mImageShownCallback;
    private int mInitScaleType;
    private final Callback mInternalCallback;
    private View mMainView;
    private OnClickListener mOnClickListener;
    private OnLongClickListener mOnLongClickListener;
    private boolean mOptimizeDisplay;
    private ProgressIndicator mProgressIndicator;
    private View mProgressIndicatorView;
    private SubsamplingScaleImageView mSSIV;
    private boolean mTapToRetry;
    private Uri mThumbnail;
    private ScaleType mThumbnailScaleType;
    private View mThumbnailView;
    private final Handler mUiHandler;
    private Uri mUri;
    private Callback mUserCallback;
    private ImageViewFactory mViewFactory;

    public BigImageView(Context context) {
        this(context, null);
    }

    public BigImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BigImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mUiHandler = new Handler(Looper.getMainLooper());
        this.mDelayMainImageForTransition = false;
        this.mFailureImageClickListener = new BigImageView$1(this);
        context = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.BigImageView, i, 0);
        this.mInitScaleType = context.getInteger(R.styleable.BigImageView_initScaleType, 3);
        if (context.hasValue(R.styleable.BigImageView_failureImage) != null) {
            this.mFailureImageScaleType = scaleType(context.getInteger(R.styleable.BigImageView_failureImageInitScaleType, 3));
            setFailureImage(context.getDrawable(R.styleable.BigImageView_failureImage));
        }
        if (context.hasValue(R.styleable.BigImageView_thumbnailScaleType) != null) {
            this.mThumbnailScaleType = scaleType(context.getInteger(R.styleable.BigImageView_thumbnailScaleType, 3));
        }
        this.mOptimizeDisplay = context.getBoolean(R.styleable.BigImageView_optimizeDisplay, true);
        this.mTapToRetry = context.getBoolean(R.styleable.BigImageView_tapToRetry, true);
        context.recycle();
        if (isInEditMode() != null) {
            this.mImageLoader = null;
        } else {
            this.mImageLoader = BigImageViewer.imageLoader();
        }
        this.mInternalCallback = (Callback) ThreadedCallbacks.create(Callback.class, this);
        this.mViewFactory = new ImageViewFactory();
    }

    public static ScaleType scaleType(int i) {
        if (i >= 0) {
            ScaleType[] scaleTypeArr = IMAGE_SCALE_TYPES;
            if (i < scaleTypeArr.length) {
                return scaleTypeArr[i];
            }
        }
        return IMAGE_SCALE_TYPES[3];
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
        View view = this.mMainView;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setOnLongClickListener(OnLongClickListener onLongClickListener) {
        this.mOnLongClickListener = onLongClickListener;
        View view = this.mMainView;
        if (view != null) {
            view.setOnLongClickListener(onLongClickListener);
        }
    }

    public void setImageViewFactory(ImageViewFactory imageViewFactory) {
        if (imageViewFactory != null) {
            this.mViewFactory = imageViewFactory;
        }
    }

    public void setFailureImageInitScaleType(ScaleType scaleType) {
        this.mFailureImageScaleType = scaleType;
    }

    public void setFailureImage(Drawable drawable) {
        if (drawable != null) {
            if (this.mFailureImageView == null) {
                this.mFailureImageView = new ImageView(getContext());
                this.mFailureImageView.setVisibility(8);
                this.mFailureImageView.setOnClickListener(this.mFailureImageClickListener);
                ScaleType scaleType = this.mFailureImageScaleType;
                if (scaleType != null) {
                    this.mFailureImageView.setScaleType(scaleType);
                }
                addView(this.mFailureImageView);
            }
            this.mFailureImageView.setImageDrawable(drawable);
        }
    }

    public void setInitScaleType(int i) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.mSSIV;
        if (subsamplingScaleImageView != null) {
            this.mInitScaleType = i;
            if (i == 1) {
                subsamplingScaleImageView.setMinimumScaleType(2);
            } else if (i == 7) {
                subsamplingScaleImageView.setMinimumScaleType(3);
            } else if (i != 8) {
                subsamplingScaleImageView.setMinimumScaleType(1);
            } else {
                subsamplingScaleImageView.setMinimumScaleType(4);
            }
            DisplayOptimizeListener displayOptimizeListener = this.mDisplayOptimizeListener;
            if (displayOptimizeListener != null) {
                displayOptimizeListener.setInitScaleType(i);
            }
        }
    }

    public void setThumbnailScaleType(ScaleType scaleType) {
        this.mThumbnailScaleType = scaleType;
    }

    public void setOptimizeDisplay(boolean z) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.mSSIV;
        if (subsamplingScaleImageView != null) {
            this.mOptimizeDisplay = z;
            if (this.mOptimizeDisplay) {
                this.mDisplayOptimizeListener = new DisplayOptimizeListener(subsamplingScaleImageView);
                this.mSSIV.setOnImageEventListener(this.mDisplayOptimizeListener);
            } else {
                this.mDisplayOptimizeListener = null;
                subsamplingScaleImageView.setOnImageEventListener(null);
            }
        }
    }

    public void setTapToRetry(boolean z) {
        this.mTapToRetry = z;
    }

    public void setImageSaveCallback(ImageSaveCallback imageSaveCallback) {
        this.mImageSaveCallback = imageSaveCallback;
    }

    public void setImageShownCallback(ImageShownCallback imageShownCallback) {
        this.mImageShownCallback = imageShownCallback;
    }

    public void setProgressIndicator(ProgressIndicator progressIndicator) {
        this.mProgressIndicator = progressIndicator;
    }

    public void setImageLoaderCallback(Callback callback) {
        this.mUserCallback = callback;
    }

    public File getCurrentImageFile() {
        return this.mCurrentImageFile;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    @androidx.annotation.WorkerThread
    public void saveImageIntoGallery() {
        /*
        r6 = this;
        r0 = r6.mCurrentImageFile;
        r1 = 0;
        if (r0 != 0) goto L_0x0010;
    L_0x0005:
        r0 = new java.lang.IllegalStateException;
        r2 = "image not downloaded yet";
        r0.<init>(r2);
        r6.fireSaveImageCallback(r1, r0);
        return;
    L_0x0010:
        r0 = android.os.Build.VERSION.SDK_INT;
        r2 = 29;
        if (r0 < r2) goto L_0x0090;
    L_0x0016:
        r0 = 0;
        r2 = r6.getContext();	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r2 = r2.getContentResolver();	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r3 = new android.content.ContentValues;	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r3.<init>();	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r4 = "_display_name";
        r5 = r6.mCurrentImageFile;	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r5 = r5.getName();	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r3.put(r4, r5);	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r4 = "mime_type";
        r5 = "image/jpeg";
        r3.put(r4, r5);	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r4 = "relative_path";
        r5 = android.os.Environment.DIRECTORY_PICTURES;	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r3.put(r4, r5);	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r4 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI;	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        r3 = r2.insert(r4, r3);	 Catch:{ IOException -> 0x0070, all -> 0x006d }
        if (r3 == 0) goto L_0x005c;
    L_0x0045:
        r2 = r2.openOutputStream(r3);	 Catch:{ IOException -> 0x0069, all -> 0x006d }
        r4 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        r5 = r6.mCurrentImageFile;	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        r4.<init>(r5);	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        com.github.piasy.biv.utils.IOUtils.copy(r4, r2);	 Catch:{ IOException -> 0x0055 }
        r0 = 1;
        goto L_0x0077;
    L_0x0055:
        r5 = move-exception;
        goto L_0x0074;
    L_0x0057:
        r0 = move-exception;
        goto L_0x0089;
    L_0x0059:
        r5 = move-exception;
        r4 = r1;
        goto L_0x0074;
    L_0x005c:
        r2 = new java.lang.RuntimeException;	 Catch:{ IOException -> 0x0069, all -> 0x006d }
        r4 = "saveImageIntoGallery fail: insert to MediaStore error";
        r2.<init>(r4);	 Catch:{ IOException -> 0x0069, all -> 0x006d }
        r6.fireSaveImageCallback(r1, r2);	 Catch:{ IOException -> 0x0069, all -> 0x006d }
        r2 = r1;
        r4 = r2;
        goto L_0x0077;
    L_0x0069:
        r5 = move-exception;
        r2 = r1;
        r4 = r2;
        goto L_0x0074;
    L_0x006d:
        r0 = move-exception;
        r2 = r1;
        goto L_0x0089;
    L_0x0070:
        r5 = move-exception;
        r2 = r1;
        r3 = r2;
        r4 = r3;
    L_0x0074:
        r6.fireSaveImageCallback(r1, r5);	 Catch:{ all -> 0x0087 }
    L_0x0077:
        com.github.piasy.biv.utils.IOUtils.closeQuietly(r4);
        com.github.piasy.biv.utils.IOUtils.closeQuietly(r2);
        if (r0 == 0) goto L_0x00b2;
    L_0x007f:
        r0 = r3.toString();
        r6.fireSaveImageCallback(r0, r1);
        goto L_0x00b2;
    L_0x0087:
        r0 = move-exception;
        r1 = r4;
    L_0x0089:
        com.github.piasy.biv.utils.IOUtils.closeQuietly(r1);
        com.github.piasy.biv.utils.IOUtils.closeQuietly(r2);
        throw r0;
    L_0x0090:
        r0 = r6.getContext();	 Catch:{ IOException -> 0x00ae }
        r0 = r0.getContentResolver();	 Catch:{ IOException -> 0x00ae }
        r2 = r6.mCurrentImageFile;	 Catch:{ IOException -> 0x00ae }
        r2 = r2.getAbsolutePath();	 Catch:{ IOException -> 0x00ae }
        r3 = r6.mCurrentImageFile;	 Catch:{ IOException -> 0x00ae }
        r3 = r3.getName();	 Catch:{ IOException -> 0x00ae }
        r4 = "";
        r0 = android.provider.MediaStore.Images.Media.insertImage(r0, r2, r3, r4);	 Catch:{ IOException -> 0x00ae }
        r6.fireSaveImageCallback(r0, r1);	 Catch:{ IOException -> 0x00ae }
        goto L_0x00b2;
    L_0x00ae:
        r0 = move-exception;
        r6.fireSaveImageCallback(r1, r0);
    L_0x00b2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.piasy.biv.view.BigImageView.saveImageIntoGallery():void");
    }

    @WorkerThread
    private void fireSaveImageCallback(String str, Throwable th) {
        ImageSaveCallback imageSaveCallback = this.mImageSaveCallback;
        if (imageSaveCallback != null) {
            this.mUiHandler.post(new BigImageView$2(this, th, imageSaveCallback, str));
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancel();
    }

    public void showImage(Uri uri) {
        showImage(Uri.EMPTY, uri);
    }

    public void showImage(Uri uri, Uri uri2) {
        showImage(uri, uri2, false);
    }

    public void showImage(Uri uri, Uri uri2, boolean z) {
        this.mThumbnail = uri;
        this.mUri = uri2;
        clearThumbnailAndProgressIndicator();
        this.mDelayMainImageForTransition = z;
        if (this.mDelayMainImageForTransition) {
            BigImageViewer.prefetch(new Uri[]{uri2});
            this.mImageLoader.loadImage(hashCode(), uri, this.mInternalCallback);
        } else {
            this.mImageLoader.loadImage(hashCode(), uri2, this.mInternalCallback);
        }
        uri = this.mFailureImageView;
        if (uri != null) {
            uri.setVisibility(8);
        }
    }

    public void loadMainImageNow() {
        this.mDelayMainImageForTransition = false;
        this.mImageLoader.loadImage(hashCode(), this.mUri, this.mInternalCallback);
    }

    public void cancel() {
        this.mImageLoader.cancel(hashCode());
    }

    public SubsamplingScaleImageView getSSIV() {
        return this.mSSIV;
    }

    public View getMainView() {
        return this.mMainView;
    }

    public void onCacheHit(int i, File file) {
        this.mCurrentImageFile = file;
        doShowImage(i, file, this.mDelayMainImageForTransition);
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onCacheHit(i, file);
        }
    }

    public void onCacheMiss(int i, File file) {
        this.mCurrentImageFile = file;
        doShowImage(i, file, this.mDelayMainImageForTransition);
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onCacheMiss(i, file);
        }
    }

    public void onStart(boolean z) {
        View view;
        if (this.mThumbnail != Uri.EMPTY) {
            this.mThumbnailView = this.mViewFactory.createThumbnailView(getContext(), this.mThumbnailScaleType, true);
            this.mViewFactory.loadThumbnailContent(this.mThumbnailView, this.mThumbnail);
            view = this.mThumbnailView;
            if (view != null) {
                addView(view, -1, -1);
            }
        }
        ProgressIndicator progressIndicator = this.mProgressIndicator;
        if (progressIndicator != null) {
            this.mProgressIndicatorView = progressIndicator.getView(this, z);
            this.mProgressIndicator.onStart();
            view = this.mProgressIndicatorView;
            if (view != null) {
                addView(view);
            }
        }
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onStart(z);
        }
    }

    public void onProgress(int i) {
        ProgressIndicator progressIndicator = this.mProgressIndicator;
        if (progressIndicator != null) {
            progressIndicator.onProgress(i);
        }
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onProgress(i);
        }
    }

    public void onFinish() {
        doOnFinish();
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onFinish();
        }
    }

    public void onSuccess(File file) {
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onSuccess(file);
        }
    }

    public void onFail(Exception exception) {
        showFailImage();
        Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onFail(exception);
        }
    }

    @UiThread
    private void doOnFinish() {
        ProgressIndicator progressIndicator;
        if (this.mOptimizeDisplay) {
            Animation animationSet = new AnimationSet(true);
            Animation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(500);
            alphaAnimation.setFillAfter(true);
            animationSet.addAnimation(alphaAnimation);
            View view = this.mThumbnailView;
            if (view != null) {
                view.setAnimation(animationSet);
            }
            view = this.mProgressIndicatorView;
            if (view != null) {
                view.setAnimation(animationSet);
            }
            progressIndicator = this.mProgressIndicator;
            if (progressIndicator != null) {
                progressIndicator.onFinish();
            }
            alphaAnimation.setAnimationListener(new BigImageView$3(this));
            return;
        }
        progressIndicator = this.mProgressIndicator;
        if (progressIndicator != null) {
            progressIndicator.onFinish();
        }
        clearThumbnailAndProgressIndicator();
    }

    @UiThread
    private void doShowImage(int i, File file, boolean z) {
        if (z) {
            i = this.mThumbnailView;
            if (i != 0) {
                removeView(i);
            }
            this.mThumbnailView = this.mViewFactory.createThumbnailView(getContext(), this.mThumbnailScaleType, false);
            i = this.mThumbnailView;
            if (i != 0) {
                addView(i, -1, -1);
                this.mThumbnailView.setOnClickListener(this.mOnClickListener);
                this.mThumbnailView.setOnLongClickListener(this.mOnLongClickListener);
                i = this.mThumbnailView;
                if (i instanceof ImageView) {
                    this.mViewFactory.loadThumbnailContent(i, file);
                    i = this.mImageShownCallback;
                    if (i != 0) {
                        i.onThumbnailShown();
                    }
                }
            }
        } else {
            z = this.mMainView;
            if (z) {
                removeView(z);
            }
            this.mMainView = this.mViewFactory.createMainView(getContext(), i, this.mInitScaleType);
            z = this.mMainView;
            if (z) {
                addView(z, -1, -1);
                this.mMainView.setOnClickListener(this.mOnClickListener);
                this.mMainView.setOnLongClickListener(this.mOnLongClickListener);
                z = this.mMainView;
                if (z instanceof SubsamplingScaleImageView) {
                    this.mSSIV = (SubsamplingScaleImageView) z;
                    this.mSSIV.setMinimumTileDpi(ErrorCode.STARTDOWNLOAD_1);
                    setOptimizeDisplay(this.mOptimizeDisplay);
                    setInitScaleType(this.mInitScaleType);
                }
                if (this.mViewFactory.isAnimatedContent(i)) {
                    this.mViewFactory.loadAnimatedContent(this.mMainView, i, file);
                } else {
                    this.mViewFactory.loadSillContent(this.mMainView, Uri.fromFile(file));
                }
                i = this.mImageShownCallback;
                if (i != 0) {
                    i.onMainImageShown();
                }
            } else {
                z = new StringBuilder();
                z.append("Image type not supported: ");
                z.append(ImageInfoExtractor.typeName(i));
                onFail(new RuntimeException(z.toString()));
                return;
            }
        }
        i = this.mFailureImageView;
        if (i != 0) {
            i.setVisibility(8);
        }
    }

    @UiThread
    private void showFailImage() {
        if (this.mFailureImageView != null) {
            View view = this.mMainView;
            if (view != null) {
                removeView(view);
            }
            this.mFailureImageView.setVisibility(0);
            clearThumbnailAndProgressIndicator();
        }
    }

    private void clearThumbnailAndProgressIndicator() {
        View view = this.mThumbnailView;
        if (view != null) {
            removeView(view);
            this.mThumbnailView = null;
        }
        view = this.mProgressIndicatorView;
        if (view != null) {
            removeView(view);
            this.mProgressIndicatorView = null;
        }
    }
}
