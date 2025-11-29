package com.aliyun.player.nativeclass;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.aliyun.player.IPlayer;
import com.aliyun.player.videoview.AliDisplayView;
import com.aliyun.player.videoview.displayView.IDisplayView;
import com.aliyun.player.videoview.displayView.SurfaceDisplayView;
import com.aliyun.player.videoview.displayView.TextureDisplayView;
import com.cicada.player.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class DisplayViewHelper {
    public static final String TAG = "AliDisplayView_" + DisplayViewHelper.class.getSimpleName();
    public AliDisplayView mAliView;
    public IDisplayView mDisPlayView = null;
    public View mClearScreenView = null;
    public int oldWith = -1;
    public int oldHeight = -1;
    public boolean surfaceValid = false;
    public List<IDisplayView> mOldDisplayViews = new ArrayList();
    public int mBackgroundColor = -16777216;
    public int mVideoWidth = 0;
    public int mVideoHeight = 0;
    public int mVideoRotate = 0;
    public IPlayer.ScaleMode mScaleMode = IPlayer.ScaleMode.SCALE_ASPECT_FIT;
    public IPlayer.MirrorMode mMirrorMode = IPlayer.MirrorMode.MIRROR_MODE_NONE;
    public IPlayer.RotateMode mRotateMode = IPlayer.RotateMode.ROTATE_0;
    public boolean mDirectRender = false;
    public IDisplayView.OnDisplayViewStatusListener mListener = null;
    public boolean mReuseSurface = true;

    public DisplayViewHelper(AliDisplayView aliDisplayView) {
        this.mAliView = aliDisplayView;
        init();
    }

    private void init() {
        this.mClearScreenView = new View(this.mAliView.getContext());
        this.mAliView.addView(this.mClearScreenView, new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(Color.parseColor("#FF000000"));
        this.mAliView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.aliyun.player.nativeclass.DisplayViewHelper.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int measuredWidth = DisplayViewHelper.this.mAliView.getMeasuredWidth();
                int measuredHeight = DisplayViewHelper.this.mAliView.getMeasuredHeight();
                if (measuredWidth != DisplayViewHelper.this.oldWith || measuredHeight != DisplayViewHelper.this.oldHeight) {
                    DisplayViewHelper.this.oldWith = measuredWidth;
                    DisplayViewHelper.this.oldHeight = measuredHeight;
                    if (DisplayViewHelper.this.mDisPlayView != null) {
                        DisplayViewHelper.this.mDisPlayView.parentSizeChanged();
                    }
                }
            }
        });
    }

    private void runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.mClearScreenView.post(runnable);
        }
    }

    public void clearScreen() {
        Logger.m1024i(TAG, "clearScreen ");
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.nativeclass.DisplayViewHelper.3
            @Override // java.lang.Runnable
            public void run() {
                DisplayViewHelper.this.mClearScreenView.setVisibility(0);
                for (IDisplayView iDisplayView : DisplayViewHelper.this.mOldDisplayViews) {
                    if (iDisplayView != null) {
                        iDisplayView.detachView();
                    }
                }
                DisplayViewHelper.this.mOldDisplayViews.clear();
                if (DisplayViewHelper.this.mDisPlayView != null) {
                    DisplayViewHelper.this.mDisPlayView.detachView();
                    DisplayViewHelper.this.mDisPlayView = null;
                }
            }
        });
    }

    public synchronized void createDisplayView(AliDisplayView.DisplayViewType displayViewType, boolean z) {
        displayViewType = this.mAliView.getPreferDisplayViewType();
        if (displayViewType == null || displayViewType == AliDisplayView.DisplayViewType.Either) {
        }
        IDisplayView iDisplayView = this.mDisPlayView;
        if (displayViewType == AliDisplayView.DisplayViewType.TextureView) {
            TextureDisplayView textureDisplayView = new TextureDisplayView(this.mAliView);
            this.mDisPlayView = textureDisplayView;
            textureDisplayView.initView();
        } else {
            SurfaceDisplayView surfaceDisplayView = new SurfaceDisplayView(this.mAliView);
            this.mDisPlayView = surfaceDisplayView;
            surfaceDisplayView.initView();
        }
        if (this.mListener != null) {
            this.mListener.onViewCreated(displayViewType);
        }
        final AliDisplayView.OnViewStatusListener onViewStatusListener = this.mAliView.getOnViewStatusListener();
        if (onViewStatusListener != null) {
            onViewStatusListener.onViewCreated(displayViewType);
        }
        if (this.mDisPlayView != null) {
            this.mDisPlayView.setOnViewStatusListener(new IDisplayView.OnDisplayViewStatusListener() { // from class: com.aliyun.player.nativeclass.DisplayViewHelper.2
                @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
                public void onSurfaceCreated(Surface surface) {
                    DisplayViewHelper.this.surfaceValid = true;
                    if (DisplayViewHelper.this.mListener != null) {
                        DisplayViewHelper.this.mListener.onSurfaceCreated(surface);
                    }
                    AliDisplayView.OnViewStatusListener onViewStatusListener2 = onViewStatusListener;
                    if (onViewStatusListener2 != null) {
                        onViewStatusListener2.onSurfaceCreated();
                    }
                }

                @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
                public void onSurfaceDestroy() {
                    DisplayViewHelper.this.surfaceValid = false;
                    if (DisplayViewHelper.this.mListener != null) {
                        DisplayViewHelper.this.mListener.onSurfaceDestroy();
                    }
                    AliDisplayView.OnViewStatusListener onViewStatusListener2 = onViewStatusListener;
                    if (onViewStatusListener2 != null) {
                        onViewStatusListener2.onSurfaceDestroy();
                    }
                }

                @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
                public void onSurfaceSizeChanged() {
                    if (DisplayViewHelper.this.mListener != null) {
                        DisplayViewHelper.this.mListener.onSurfaceSizeChanged();
                    }
                    AliDisplayView.OnViewStatusListener onViewStatusListener2 = onViewStatusListener;
                    if (onViewStatusListener2 != null) {
                        onViewStatusListener2.onSurfaceSizeChanged();
                    }
                }

                @Override // com.aliyun.player.videoview.displayView.IDisplayView.OnDisplayViewStatusListener
                public void onViewCreated(AliDisplayView.DisplayViewType displayViewType2) {
                }
            });
            this.mDisPlayView.setSurfaceReuse(this.mReuseSurface);
            setRenderFlagChanged(z);
            this.mDisPlayView.setVideoSize(this.mVideoWidth, this.mVideoHeight, this.mVideoRotate);
            this.mDisPlayView.setMirrorMode(this.mMirrorMode);
            this.mDisPlayView.setRotateMode(this.mRotateMode);
            this.mDisPlayView.setScaleMode(this.mScaleMode);
            this.mDisPlayView.attachView();
            if (iDisplayView != null) {
                iDisplayView.setOnViewStatusListener(null);
                this.mOldDisplayViews.add(iDisplayView);
            }
        }
    }

    public void firstFrameRender(final boolean z) {
        String str = TAG;
        Logger.m1024i(str, "firstFrameRender , hasVideo = " + z);
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.nativeclass.DisplayViewHelper.4
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    for (IDisplayView iDisplayView : DisplayViewHelper.this.mOldDisplayViews) {
                        if (iDisplayView != null) {
                            iDisplayView.detachView();
                        }
                    }
                    DisplayViewHelper.this.mOldDisplayViews.clear();
                }
                DisplayViewHelper.this.mClearScreenView.setVisibility(4);
            }
        });
    }

    public boolean needUpdateView(AliDisplayView.DisplayViewType displayViewType) {
        return true;
    }

    public void setBackgroundColor(int i) {
        String str = TAG;
        Logger.m1024i(str, "setBackgroundColor " + i);
        this.mBackgroundColor = i;
        View view = this.mClearScreenView;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        this.mAliView.setBackgroundColor(i);
    }

    public void setMirrorMode(IPlayer.MirrorMode mirrorMode) {
        String str = TAG;
        Logger.m1024i(str, "setMirrorMode " + mirrorMode);
        this.mMirrorMode = mirrorMode;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setMirrorMode(mirrorMode);
        }
    }

    public void setOnViewStatusListener(IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener) {
        this.mListener = onDisplayViewStatusListener;
    }

    public void setRenderFlagChanged(boolean z) {
        String str = TAG;
        Logger.m1024i(str, "setRenderFlagChanged = " + z);
        this.mDirectRender = z;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setRenderFlag(z);
        }
    }

    public void setRotateMode(IPlayer.RotateMode rotateMode) {
        String str = TAG;
        Logger.m1024i(str, "setRotateMode " + rotateMode);
        this.mRotateMode = rotateMode;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setRotateMode(rotateMode);
        }
    }

    public void setScaleMode(IPlayer.ScaleMode scaleMode) {
        String str = TAG;
        Logger.m1024i(str, "setScaleMode " + scaleMode);
        this.mScaleMode = scaleMode;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setScaleMode(scaleMode);
        }
    }

    public void setSurfaceReuse(boolean z) {
        this.mReuseSurface = z;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setSurfaceReuse(z);
        }
    }

    public void setVideoSize(int i, int i2, int i3) {
        String str = TAG;
        Logger.m1024i(str, "setVideoSize " + i + " , " + i2);
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        this.mVideoRotate = i3;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView != null) {
            iDisplayView.setVideoSize(i, i2, i3);
        }
    }

    public Bitmap snapshot() {
        Bitmap snapShot;
        IDisplayView iDisplayView = this.mDisPlayView;
        if (iDisplayView == null || (snapShot = iDisplayView.snapShot()) == null) {
            return null;
        }
        this.mAliView.buildDrawingCache();
        Bitmap drawingCache = this.mAliView.getDrawingCache();
        if (drawingCache == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(drawingCache.getWidth(), drawingCache.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(drawingCache, 0.0f, 0.0f, new Paint());
        drawingCache.recycle();
        canvas.drawBitmap(snapShot, (drawingCache.getWidth() - snapShot.getWidth()) / 2.0f, (drawingCache.getHeight() - snapShot.getHeight()) / 2.0f, new Paint());
        snapShot.recycle();
        if (this.mClearScreenView.getVisibility() == 0) {
            this.mClearScreenView.buildDrawingCache();
            Bitmap drawingCache2 = this.mClearScreenView.getDrawingCache();
            if (drawingCache2 != null) {
                canvas.drawBitmap(drawingCache2, 0.0f, 0.0f, new Paint());
                drawingCache2.recycle();
            }
        }
        canvas.save();
        canvas.restore();
        return createBitmap;
    }
}
