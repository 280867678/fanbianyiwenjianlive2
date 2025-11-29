package com.github.piasy.biv.view;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.annotation.RequiresPermission;
import androidx.annotation.UiThread;
import androidx.annotation.WorkerThread;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.github.piasy.biv.BigImageViewer;
import com.github.piasy.biv.C2478R;
import com.github.piasy.biv.indicator.ProgressIndicator;
import com.github.piasy.biv.loader.ImageLoader;
import com.github.piasy.biv.metadata.ImageInfoExtractor;
import com.github.piasy.biv.utils.DisplayOptimizeListener;
import com.github.piasy.biv.utils.IOUtils;
import com.github.piasy.biv.utils.ThreadedCallbacks;
import com.tencent.smtt.sdk.TbsListener;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@Keep
/* loaded from: classes7.dex */
public class BigImageView extends FrameLayout implements ImageLoader.Callback {
    public static final int DEFAULT_IMAGE_SCALE_TYPE = 3;
    public static final ImageView.ScaleType[] IMAGE_SCALE_TYPES = {ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_XY};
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
    private final View.OnClickListener mFailureImageClickListener;
    private ImageView.ScaleType mFailureImageScaleType;
    private ImageView mFailureImageView;
    private final ImageLoader mImageLoader;
    private ImageSaveCallback mImageSaveCallback;
    private ImageShownCallback mImageShownCallback;
    private int mInitScaleType;
    private final ImageLoader.Callback mInternalCallback;
    private View mMainView;
    private View.OnClickListener mOnClickListener;
    private View.OnLongClickListener mOnLongClickListener;
    private boolean mOptimizeDisplay;
    private ProgressIndicator mProgressIndicator;
    private View mProgressIndicatorView;
    private SubsamplingScaleImageView mSSIV;
    private boolean mTapToRetry;
    private Uri mThumbnail;
    private ImageView.ScaleType mThumbnailScaleType;
    private View mThumbnailView;
    private final Handler mUiHandler;
    private Uri mUri;
    private ImageLoader.Callback mUserCallback;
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
        this.mFailureImageClickListener = new View.OnClickListener() { // from class: com.github.piasy.biv.view.BigImageView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (BigImageView.this.mTapToRetry) {
                    BigImageView bigImageView = BigImageView.this;
                    bigImageView.showImage(bigImageView.mThumbnail, BigImageView.this.mUri);
                } else if (BigImageView.this.mOnClickListener != null) {
                    BigImageView.this.mOnClickListener.onClick(view);
                }
            }
        };
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C2478R.styleable.BigImageView, i, 0);
        this.mInitScaleType = obtainStyledAttributes.getInteger(C2478R.styleable.BigImageView_initScaleType, 3);
        if (obtainStyledAttributes.hasValue(C2478R.styleable.BigImageView_failureImage)) {
            this.mFailureImageScaleType = scaleType(obtainStyledAttributes.getInteger(C2478R.styleable.BigImageView_failureImageInitScaleType, 3));
            setFailureImage(obtainStyledAttributes.getDrawable(C2478R.styleable.BigImageView_failureImage));
        }
        if (obtainStyledAttributes.hasValue(C2478R.styleable.BigImageView_thumbnailScaleType)) {
            this.mThumbnailScaleType = scaleType(obtainStyledAttributes.getInteger(C2478R.styleable.BigImageView_thumbnailScaleType, 3));
        }
        this.mOptimizeDisplay = obtainStyledAttributes.getBoolean(C2478R.styleable.BigImageView_optimizeDisplay, true);
        this.mTapToRetry = obtainStyledAttributes.getBoolean(C2478R.styleable.BigImageView_tapToRetry, true);
        obtainStyledAttributes.recycle();
        if (isInEditMode()) {
            this.mImageLoader = null;
        } else {
            this.mImageLoader = BigImageViewer.imageLoader();
        }
        this.mInternalCallback = (ImageLoader.Callback) ThreadedCallbacks.create(ImageLoader.Callback.class, this);
        this.mViewFactory = new ImageViewFactory();
    }

    public static ImageView.ScaleType scaleType(int i) {
        if (i >= 0) {
            ImageView.ScaleType[] scaleTypeArr = IMAGE_SCALE_TYPES;
            if (i < scaleTypeArr.length) {
                return scaleTypeArr[i];
            }
        }
        return IMAGE_SCALE_TYPES[3];
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
        View view = this.mMainView;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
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

    public void setFailureImageInitScaleType(ImageView.ScaleType scaleType) {
        this.mFailureImageScaleType = scaleType;
    }

    public void setFailureImage(Drawable drawable) {
        if (drawable != null) {
            if (this.mFailureImageView == null) {
                this.mFailureImageView = new ImageView(getContext());
                this.mFailureImageView.setVisibility(8);
                this.mFailureImageView.setOnClickListener(this.mFailureImageClickListener);
                ImageView.ScaleType scaleType = this.mFailureImageScaleType;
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

    public void setThumbnailScaleType(ImageView.ScaleType scaleType) {
        this.mThumbnailScaleType = scaleType;
    }

    public void setOptimizeDisplay(boolean z) {
        SubsamplingScaleImageView subsamplingScaleImageView = this.mSSIV;
        if (subsamplingScaleImageView != null) {
            this.mOptimizeDisplay = z;
            if (this.mOptimizeDisplay) {
                this.mDisplayOptimizeListener = new DisplayOptimizeListener(subsamplingScaleImageView);
                this.mSSIV.setOnImageEventListener(this.mDisplayOptimizeListener);
                return;
            }
            this.mDisplayOptimizeListener = null;
            subsamplingScaleImageView.setOnImageEventListener(null);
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

    public void setImageLoaderCallback(ImageLoader.Callback callback) {
        this.mUserCallback = callback;
    }

    public File getCurrentImageFile() {
        return this.mCurrentImageFile;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @RequiresPermission(Permission.WRITE_EXTERNAL_STORAGE)
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void saveImageIntoGallery() {
        OutputStream outputStream;
        Throwable th;
        Uri uri;
        IOException e;
        FileInputStream fileInputStream = null;
        if (this.mCurrentImageFile == null) {
            fireSaveImageCallback(null, new IllegalStateException("image not downloaded yet"));
        } else if (Build.VERSION.SDK_INT >= 29) {
            boolean z = false;
            try {
                try {
                    ContentResolver contentResolver = getContext().getContentResolver();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", this.mCurrentImageFile.getName());
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES);
                    uri = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    try {
                        if (uri != null) {
                            outputStream = contentResolver.openOutputStream(uri);
                            try {
                                fileInputStream = new FileInputStream(this.mCurrentImageFile);
                                try {
                                    try {
                                        IOUtils.copy(fileInputStream, outputStream);
                                        z = true;
                                    } catch (IOException e2) {
                                        e = e2;
                                        fireSaveImageCallback(null, e);
                                        IOUtils.closeQuietly(fileInputStream);
                                        IOUtils.closeQuietly(outputStream);
                                        if (!z) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    IOUtils.closeQuietly(fileInputStream);
                                    IOUtils.closeQuietly(outputStream);
                                    throw th;
                                }
                            } catch (IOException e3) {
                                e = e3;
                                fileInputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                IOUtils.closeQuietly(fileInputStream);
                                IOUtils.closeQuietly(outputStream);
                                throw th;
                            }
                        } else {
                            fireSaveImageCallback(null, new RuntimeException("saveImageIntoGallery fail: insert to MediaStore error"));
                            outputStream = null;
                            fileInputStream = null;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        outputStream = null;
                        fileInputStream = null;
                    }
                } catch (IOException e5) {
                    e = e5;
                    outputStream = null;
                    uri = null;
                    fileInputStream = null;
                }
                IOUtils.closeQuietly(fileInputStream);
                IOUtils.closeQuietly(outputStream);
                if (!z) {
                    fireSaveImageCallback(uri.toString(), null);
                }
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
            }
        } else {
            try {
                fireSaveImageCallback(MediaStore.Images.Media.insertImage(getContext().getContentResolver(), this.mCurrentImageFile.getAbsolutePath(), this.mCurrentImageFile.getName(), ""), null);
            } catch (IOException e6) {
                fireSaveImageCallback(null, e6);
            }
        }
    }

    @WorkerThread
    private void fireSaveImageCallback(final String str, final Throwable th) {
        final ImageSaveCallback imageSaveCallback = this.mImageSaveCallback;
        if (imageSaveCallback != null) {
            this.mUiHandler.post(new Runnable() { // from class: com.github.piasy.biv.view.BigImageView.2
                @Override // java.lang.Runnable
                public void run() {
                    Throwable th2 = th;
                    if (th2 != null) {
                        imageSaveCallback.onFail(th2);
                    } else {
                        imageSaveCallback.onSuccess(str);
                    }
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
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
            BigImageViewer.prefetch(uri2);
            this.mImageLoader.loadImage(hashCode(), uri, this.mInternalCallback);
        } else {
            this.mImageLoader.loadImage(hashCode(), uri2, this.mInternalCallback);
        }
        ImageView imageView = this.mFailureImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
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

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onCacheHit(int i, File file) {
        this.mCurrentImageFile = file;
        doShowImage(i, file, this.mDelayMainImageForTransition);
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onCacheHit(i, file);
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onCacheMiss(int i, File file) {
        this.mCurrentImageFile = file;
        doShowImage(i, file, this.mDelayMainImageForTransition);
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onCacheMiss(i, file);
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onStart(boolean z) {
        if (this.mThumbnail != Uri.EMPTY) {
            this.mThumbnailView = this.mViewFactory.createThumbnailView(getContext(), this.mThumbnailScaleType, true);
            this.mViewFactory.loadThumbnailContent(this.mThumbnailView, this.mThumbnail);
            View view = this.mThumbnailView;
            if (view != null) {
                addView(view, -1, -1);
            }
        }
        ProgressIndicator progressIndicator = this.mProgressIndicator;
        if (progressIndicator != null) {
            this.mProgressIndicatorView = progressIndicator.getView(this, z);
            this.mProgressIndicator.onStart();
            View view2 = this.mProgressIndicatorView;
            if (view2 != null) {
                addView(view2);
            }
        }
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onStart(z);
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onProgress(int i) {
        ProgressIndicator progressIndicator = this.mProgressIndicator;
        if (progressIndicator != null) {
            progressIndicator.onProgress(i);
        }
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onProgress(i);
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onFinish() {
        doOnFinish();
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onFinish();
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onSuccess(File file) {
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onSuccess(file);
        }
    }

    @Override // com.github.piasy.biv.loader.ImageLoader.Callback
    public void onFail(Exception exc) {
        showFailImage();
        ImageLoader.Callback callback = this.mUserCallback;
        if (callback != null) {
            callback.onFail(exc);
        }
    }

    @UiThread
    private void doOnFinish() {
        if (this.mOptimizeDisplay) {
            AnimationSet animationSet = new AnimationSet(true);
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(500L);
            alphaAnimation.setFillAfter(true);
            animationSet.addAnimation(alphaAnimation);
            View view = this.mThumbnailView;
            if (view != null) {
                view.setAnimation(animationSet);
            }
            View view2 = this.mProgressIndicatorView;
            if (view2 != null) {
                view2.setAnimation(animationSet);
            }
            ProgressIndicator progressIndicator = this.mProgressIndicator;
            if (progressIndicator != null) {
                progressIndicator.onFinish();
            }
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.github.piasy.biv.view.BigImageView.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    if (BigImageView.this.mThumbnailView != null) {
                        BigImageView.this.mThumbnailView.setVisibility(8);
                    }
                    if (BigImageView.this.mProgressIndicatorView != null) {
                        BigImageView.this.mProgressIndicatorView.setVisibility(8);
                    }
                    if (BigImageView.this.mThumbnailView != null || BigImageView.this.mProgressIndicatorView != null) {
                        BigImageView.this.post(new Runnable() { // from class: com.github.piasy.biv.view.BigImageView.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                BigImageView.this.clearThumbnailAndProgressIndicator();
                            }
                        });
                    }
                }
            });
            return;
        }
        ProgressIndicator progressIndicator2 = this.mProgressIndicator;
        if (progressIndicator2 != null) {
            progressIndicator2.onFinish();
        }
        clearThumbnailAndProgressIndicator();
    }

    @UiThread
    private void doShowImage(int i, File file, boolean z) {
        if (z) {
            View view = this.mThumbnailView;
            if (view != null) {
                removeView(view);
            }
            this.mThumbnailView = this.mViewFactory.createThumbnailView(getContext(), this.mThumbnailScaleType, false);
            View view2 = this.mThumbnailView;
            if (view2 != null) {
                addView(view2, -1, -1);
                this.mThumbnailView.setOnClickListener(this.mOnClickListener);
                this.mThumbnailView.setOnLongClickListener(this.mOnLongClickListener);
                View view3 = this.mThumbnailView;
                if (view3 instanceof ImageView) {
                    this.mViewFactory.loadThumbnailContent(view3, file);
                    ImageShownCallback imageShownCallback = this.mImageShownCallback;
                    if (imageShownCallback != null) {
                        imageShownCallback.onThumbnailShown();
                    }
                }
            }
        } else {
            View view4 = this.mMainView;
            if (view4 != null) {
                removeView(view4);
            }
            this.mMainView = this.mViewFactory.createMainView(getContext(), i, this.mInitScaleType);
            View view5 = this.mMainView;
            if (view5 == null) {
                onFail(new RuntimeException("Image type not supported: " + ImageInfoExtractor.typeName(i)));
                return;
            }
            addView(view5, -1, -1);
            this.mMainView.setOnClickListener(this.mOnClickListener);
            this.mMainView.setOnLongClickListener(this.mOnLongClickListener);
            View view6 = this.mMainView;
            if (view6 instanceof SubsamplingScaleImageView) {
                this.mSSIV = (SubsamplingScaleImageView) view6;
                this.mSSIV.setMinimumTileDpi(TbsListener.ErrorCode.STARTDOWNLOAD_1);
                setOptimizeDisplay(this.mOptimizeDisplay);
                setInitScaleType(this.mInitScaleType);
            }
            if (this.mViewFactory.isAnimatedContent(i)) {
                this.mViewFactory.loadAnimatedContent(this.mMainView, i, file);
            } else {
                this.mViewFactory.loadSillContent(this.mMainView, Uri.fromFile(file));
            }
            ImageShownCallback imageShownCallback2 = this.mImageShownCallback;
            if (imageShownCallback2 != null) {
                imageShownCallback2.onMainImageShown();
            }
        }
        ImageView imageView = this.mFailureImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void clearThumbnailAndProgressIndicator() {
        View view = this.mThumbnailView;
        if (view != null) {
            removeView(view);
            this.mThumbnailView = null;
        }
        View view2 = this.mProgressIndicatorView;
        if (view2 != null) {
            removeView(view2);
            this.mProgressIndicatorView = null;
        }
    }
}
