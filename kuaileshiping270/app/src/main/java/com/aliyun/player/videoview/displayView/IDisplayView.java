package com.aliyun.player.videoview.displayView;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.aliyun.player.IPlayer;
import com.aliyun.player.videoview.AliDisplayView;
import com.cicada.player.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes3.dex */
public abstract class IDisplayView {
    public static final String TAG = "AliDisplayView_" + IDisplayView.class.getSimpleName();
    public final ViewGroup mParent;
    public OnDisplayViewStatusListener mOnViewStatusListener = null;
    public int mVideoWidth = 0;
    public int mVideoHeight = 0;
    public int mVideoRotate = 0;
    public IPlayer.ScaleMode mScaleMode = IPlayer.ScaleMode.SCALE_ASPECT_FIT;
    public IPlayer.MirrorMode mMirrorMode = IPlayer.MirrorMode.MIRROR_MODE_NONE;
    public IPlayer.RotateMode mRotateMode = IPlayer.RotateMode.ROTATE_0;
    public boolean mDirectRender = false;
    public View mChildView = null;

    /* loaded from: classes3.dex */
    public interface OnDisplayViewStatusListener {
        void onSurfaceCreated(Surface surface);

        void onSurfaceDestroy();

        void onSurfaceSizeChanged();

        void onViewCreated(AliDisplayView.DisplayViewType displayViewType);
    }

    public IDisplayView(ViewGroup viewGroup) {
        this.mParent = viewGroup;
        String str = TAG;
        Logger.m1023v(str, this + " new IDisplayView()");
    }

    private void runOnUiThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.mParent.post(runnable);
        }
    }

    private void saveToSdcard(Bitmap bitmap) {
        File file = new File("/sdcard/" + UUID.randomUUID().toString() + ".png");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Logger.m1025e(TAG, file.getAbsolutePath());
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMirrorModeInner(IPlayer.MirrorMode mirrorMode) {
        if (mirrorMode != null) {
            this.mMirrorMode = mirrorMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRotateModeInner(IPlayer.RotateMode rotateMode) {
        if (rotateMode != null) {
            this.mRotateMode = rotateMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleModeInner(IPlayer.ScaleMode scaleMode) {
        if (scaleMode != null) {
            this.mScaleMode = scaleMode;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0081, code lost:
        if ((r3 * r2) < (r0 * r6)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
        if ((r3 * r2) > (r0 * r6)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009e, code lost:
        r2 = (int) (((r0 * 1.0f) * r6) / r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateViewParams() {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.player.videoview.displayView.IDisplayView.updateViewParams():void");
    }

    public void attachView() {
        Logger.m1023v(TAG, " attachView");
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.7
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.mParent.addView(IDisplayView.this.mChildView, 0);
                IDisplayView iDisplayView = IDisplayView.this;
                iDisplayView.setMirrorModeInner(iDisplayView.mMirrorMode);
                IDisplayView iDisplayView2 = IDisplayView.this;
                iDisplayView2.setScaleModeInner(iDisplayView2.mScaleMode);
                IDisplayView iDisplayView3 = IDisplayView.this;
                iDisplayView3.setRotateModeInner(iDisplayView3.mRotateMode);
                IDisplayView.this.updateViewParams();
            }
        });
    }

    public void detachView() {
        Logger.m1023v(TAG, " detachView");
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.6
            @Override // java.lang.Runnable
            public void run() {
                if (IDisplayView.this.mChildView.getParent() == IDisplayView.this.mParent) {
                    IDisplayView.this.mParent.removeView(IDisplayView.this.mChildView);
                }
            }
        });
    }

    public abstract View getRenderView(Context context);

    public void initView() {
        this.mChildView = getRenderView(this.mParent.getContext());
    }

    public abstract boolean mirrorRenderView(IPlayer.MirrorMode mirrorMode);

    public void parentSizeChanged() {
        Logger.m1023v(TAG, "parentSizeChanged  ");
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.1
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.updateViewParams();
            }
        });
    }

    public abstract boolean rotateRenderView(IPlayer.RotateMode rotateMode);

    public void setMirrorMode(final IPlayer.MirrorMode mirrorMode) {
        String str = TAG;
        Logger.m1023v(str, "setMirrorMode  " + mirrorMode);
        setMirrorModeInner(mirrorMode);
        this.mChildView.post(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.5
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.mirrorRenderView(mirrorMode);
            }
        });
    }

    public void setOnViewStatusListener(OnDisplayViewStatusListener onDisplayViewStatusListener) {
        String str = TAG;
        Logger.m1023v(str, this + " setOnViewStatusListener " + onDisplayViewStatusListener);
        this.mOnViewStatusListener = onDisplayViewStatusListener;
    }

    public void setRenderFlag(boolean z) {
        String str = TAG;
        Logger.m1023v(str, "setRenderFlag  " + z);
        this.mDirectRender = z;
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.2
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.updateViewParams();
            }
        });
    }

    public void setRotateMode(IPlayer.RotateMode rotateMode) {
        String str = TAG;
        Logger.m1023v(str, "setRotateMode  " + rotateMode);
        setRotateModeInner(rotateMode);
        updateViewParams();
    }

    public void setScaleMode(IPlayer.ScaleMode scaleMode) {
        String str = TAG;
        Logger.m1023v(str, "setScaleMode  " + scaleMode);
        setScaleModeInner(scaleMode);
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.4
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.updateViewParams();
            }
        });
    }

    public abstract void setSurfaceReuse(boolean z);

    public void setVideoSize(int i, int i2, int i3) {
        String str = TAG;
        Logger.m1023v(str, "setVideoSize  " + i + " ， " + i2 + " ， " + i3);
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        this.mVideoRotate = i3;
        runOnUiThread(new Runnable() { // from class: com.aliyun.player.videoview.displayView.IDisplayView.3
            @Override // java.lang.Runnable
            public void run() {
                IDisplayView.this.updateViewParams();
            }
        });
    }

    public abstract Bitmap snapRenderView();

    public Bitmap snapShot() {
        return snapRenderView();
    }
}
