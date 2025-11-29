package com.slzhibo.library.ui.view.widget.pop.blur;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.slzhibo.library.ui.view.widget.pop.blur.thread.ThreadPoolManager;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.concurrent.atomic.AtomicBoolean;

public class BlurImageView extends ImageView {
    private static final String TAG = "BlurImageView";
    private volatile boolean abortBlur;
    private AtomicBoolean blurFinish;
    private int cutoutX;
    private int cutoutY;
    private volatile boolean isAnimating;
    private boolean isAttachedToWindow;
    private CacheAction mAttachedCache;
    private PopupBlurOption mBlurOption;
    private CacheAction mCacheAction;
    private long startDuration;

    class CacheAction {
        private static final long BLUR_TASK_WAIT_TIMEOUT = 1000;
        Runnable action;
        long delay;
        final long startTime = System.currentTimeMillis();

        CacheAction(Runnable runnable, long j) {
            this.action = runnable;
            this.delay = j;
        }

        void restore() {
            if (isOverTime()) {
                PopupLog.e(BlurImageView.TAG, "模糊超时");
                destroy();
                return;
            }
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        void forceRestore() {
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.post(runnable);
            }
        }

        boolean isOverTime() {
            return System.currentTimeMillis() - this.startTime > 1000;
        }

        void destroy() {
            Runnable runnable = this.action;
            if (runnable != null) {
                BlurImageView.this.removeCallbacks(runnable);
            }
            this.action = null;
            this.delay = 0;
        }

        public boolean matches(Runnable runnable) {
            if (!(runnable == null && this.action == null)) {
                Runnable runnable2 = this.action;
                if (runnable2 == null || runnable2.equals(runnable) == null) {
                    return null;
                }
            }
            return true;
        }
    }

    class CreateBlurBitmapRunnable implements Runnable {
        private Bitmap mBitmap;
        private int outHeight;
        private int outWidth;

        CreateBlurBitmapRunnable(View view) {
            this.outWidth = view.getWidth();
            this.outHeight = view.getHeight();
            this.mBitmap = BlurHelper.getViewBitmap(view, BlurImageView.this.mBlurOption.getBlurPreScaleRatio(), BlurImageView.this.mBlurOption.isFullScreen(), BlurImageView.this.cutoutX, BlurImageView.this.cutoutY);
        }

        public void run() {
            boolean access$600 = BlurImageView.this.abortBlur;
            String str = BlurImageView.TAG;
            if (!access$600) {
                if (BlurImageView.this.mBlurOption != null) {
                    PopupLog.i(str, "子线程模糊执行");
                    ImageView imageView = BlurImageView.this;
                    imageView.setImageBitmapOnUiThread(BlurHelper.blur(imageView.getContext(), this.mBitmap, this.outWidth, this.outHeight, BlurImageView.this.mBlurOption.getBlurRadius()), false);
                    return;
                }
            }
            PopupLog.e(str, "放弃模糊，可能是已经移除了布局");
        }
    }

    public BlurImageView(Context context) {
        this(context, null);
    }

    public BlurImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BlurImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.abortBlur = false;
        this.blurFinish = new AtomicBoolean(false);
        this.isAnimating = false;
        this.isAttachedToWindow = false;
        init();
    }

    private void init() {
        setFocusable(false);
        setFocusableInTouchMode(false);
        setScaleType(ScaleType.MATRIX);
        if (VERSION.SDK_INT >= 16) {
            setBackground(null);
        } else {
            setBackgroundDrawable(null);
        }
    }

    public BlurImageView setCutoutX(int i) {
        this.cutoutX = i;
        return this;
    }

    public BlurImageView setCutoutY(int i) {
        this.cutoutY = i;
        return this;
    }

    public void applyBlurOption(PopupBlurOption popupBlurOption) {
        applyBlurOption(popupBlurOption, false);
    }

    private void applyBlurOption(PopupBlurOption popupBlurOption, boolean z) {
        if (popupBlurOption != null) {
            this.mBlurOption = popupBlurOption;
            View blurView = popupBlurOption.getBlurView();
            String str = TAG;
            if (blurView == null) {
                PopupLog.e(str, new Object[]{"模糊锚点View为空，放弃模糊操作..."});
                destroy();
                return;
            }
            if (!popupBlurOption.isBlurAsync() || z) {
                try {
                    PopupLog.i(str, "主线程blur");
                    if (!BlurHelper.renderScriptSupported()) {
                        PopupLog.e(str, "不支持脚本模糊。。。最低支持api 17(Android 4.2.2)，将采用fastblur");
                    }
                    setImageBitmapOnUiThread(BlurHelper.blur(getContext(), blurView, popupBlurOption.getBlurPreScaleRatio(), popupBlurOption.getBlurRadius(), popupBlurOption.isFullScreen(), this.cutoutX, this.cutoutY), z);
                } catch (PopupBlurOption popupBlurOption2) {
                    PopupLog.e(str, new Object[]{"模糊异常", popupBlurOption2});
                    popupBlurOption2.printStackTrace();
                    destroy();
                }
            } else {
                PopupLog.i(str, new Object[]{"子线程blur"});
                startBlurTask(blurView);
            }
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.abortBlur = true;
    }

    public void update() {
        PopupBlurOption popupBlurOption = this.mBlurOption;
        if (popupBlurOption != null) {
            applyBlurOption(popupBlurOption, true);
        }
    }

    public void start(long j) {
        this.startDuration = j;
        boolean z = this.blurFinish.get();
        String str = TAG;
        if (z) {
            CacheAction cacheAction = this.mCacheAction;
            if (cacheAction != null) {
                cacheAction.destroy();
                this.mCacheAction = null;
            }
            if (!this.isAnimating) {
                PopupLog.i(str, "开始模糊alpha动画");
                this.isAnimating = true;
                if (j > 0) {
                    startAlphaInAnimation(j);
                } else if (j == -2) {
                    j = this.mBlurOption;
                    startAlphaInAnimation(j == null ? 500 : j.getBlurInDuration());
                } else {
                    setImageAlpha(255);
                }
                return;
            }
            return;
        }
        if (this.mCacheAction == null) {
            this.mCacheAction = new CacheAction(new Runnable() {
                public void run() {
                    BlurImageView blurImageView = BlurImageView.this;
                    blurImageView.start(blurImageView.startDuration);
                }
            }, 0);
            PopupLog.e(str, new Object[]{"缓存模糊动画，等待模糊完成"});
        }
    }

    private void startAlphaInAnimation(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, 255});
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.isAnimating = false;
            }
        });
        ofInt.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    public void dismiss(long j) {
        this.isAnimating = false;
        PopupLog.i(TAG, "dismiss模糊imageview alpha动画");
        if (j > 0) {
            startAlphaOutAnimation(j);
        } else if (j == -2) {
            j = this.mBlurOption;
            startAlphaOutAnimation(j == null ? 500 : j.getBlurOutDuration());
        } else {
            setImageAlpha(0);
        }
    }

    private void startAlphaOutAnimation(long j) {
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{255, 0});
        ofInt.setDuration(j);
        ofInt.setInterpolator(new AccelerateInterpolator());
        ofInt.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                BlurImageView.this.isAnimating = false;
            }
        });
        ofInt.addUpdateListener(new AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BlurImageView.this.setImageAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        ofInt.start();
    }

    private void startBlurTask(View view) {
        ThreadPoolManager.execute(new CreateBlurBitmapRunnable(view));
    }

    private void setImageBitmapOnUiThread(final Bitmap bitmap, final boolean z) {
        if (isUiThread()) {
            handleSetImageBitmap(bitmap, z);
        } else if (this.isAttachedToWindow) {
            post(new Runnable() {
                public void run() {
                    BlurImageView.this.handleSetImageBitmap(bitmap, z);
                }
            });
        } else {
            this.mAttachedCache = new CacheAction(new Runnable() {
                public void run() {
                    BlurImageView.this.handleSetImageBitmap(bitmap, z);
                }
            }, null);
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isAttachedToWindow = true;
        CacheAction cacheAction = this.mAttachedCache;
        if (cacheAction != null) {
            cacheAction.forceRestore();
        }
    }

    private void handleSetImageBitmap(Bitmap bitmap, boolean z) {
        if (bitmap != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bitmap: 【");
            stringBuilder.append(bitmap.getWidth());
            stringBuilder.append(",");
            stringBuilder.append(bitmap.getHeight());
            stringBuilder.append("】");
            PopupLog.i(stringBuilder.toString());
        }
        setImageAlpha(z ? true : false);
        setImageBitmap(bitmap);
        bitmap = this.mBlurOption;
        if (!(bitmap == null || bitmap.isFullScreen())) {
            bitmap = bitmap.getBlurView();
            if (bitmap != null) {
                z = new Rect();
                bitmap.getGlobalVisibleRect(z);
                bitmap = getImageMatrix();
                bitmap.setTranslate((float) z.left, (float) z.top);
                setImageMatrix(bitmap);
            } else {
                return;
            }
        }
        this.blurFinish.compareAndSet(false, true);
        bitmap = new Object[1];
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("设置成功：");
        stringBuilder2.append(this.blurFinish.get());
        bitmap[0] = stringBuilder2.toString();
        String str = TAG;
        PopupLog.i(str, bitmap);
        if (this.mCacheAction != null) {
            PopupLog.i(str, new Object[]{"恢复缓存动画"});
            this.mCacheAction.restore();
        }
        bitmap = this.mAttachedCache;
        if (bitmap != null) {
            bitmap.destroy();
            this.mAttachedCache = null;
        }
    }

    private boolean isUiThread() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public void destroy() {
        setImageBitmap(null);
        this.abortBlur = true;
        if (this.mBlurOption != null) {
            this.mBlurOption = null;
        }
        CacheAction cacheAction = this.mCacheAction;
        if (cacheAction != null) {
            cacheAction.destroy();
            this.mCacheAction = null;
        }
        this.blurFinish.set(false);
        this.isAnimating = false;
        this.startDuration = 0;
    }
}
