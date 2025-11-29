package com.aliyun.player.videoview.displayView;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.aliyun.player.IPlayer;
import com.aliyun.player.videoview.displayView.IDisplayView;
import com.cicada.player.utils.Logger;

/* loaded from: classes3.dex */
public class SurfaceDisplayView extends IDisplayView {
    public static final String TAG = "AliDisplayView_" + SurfaceDisplayView.class.getSimpleName();
    public SurfaceView surfaceView = null;

    public SurfaceDisplayView(ViewGroup viewGroup) {
        super(viewGroup);
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public View getRenderView(Context context) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.surfaceView = surfaceView;
        surfaceView.getHolder().addCallback(new SurfaceHolder.Callback2() { // from class: com.aliyun.player.videoview.displayView.SurfaceDisplayView.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                Logger.m1024i(SurfaceDisplayView.TAG, "surfaceChanged ");
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = SurfaceDisplayView.this.mOnViewStatusListener;
                if (onDisplayViewStatusListener != null) {
                    onDisplayViewStatusListener.onSurfaceSizeChanged();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
                Surface surface = surfaceHolder.getSurface();
                String str = SurfaceDisplayView.TAG;
                Logger.m1024i(str, "onSurfaceCreated  " + surface);
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = SurfaceDisplayView.this.mOnViewStatusListener;
                if (onDisplayViewStatusListener != null) {
                    onDisplayViewStatusListener.onSurfaceCreated(surface);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
                Logger.m1024i(SurfaceDisplayView.TAG, "surfaceDestroyed ");
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = SurfaceDisplayView.this.mOnViewStatusListener;
                if (onDisplayViewStatusListener != null) {
                    onDisplayViewStatusListener.onSurfaceDestroy();
                }
            }

            @Override // android.view.SurfaceHolder.Callback2
            public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
                Logger.m1024i(SurfaceDisplayView.TAG, "surfaceRedrawNeeded ");
            }
        });
        return this.surfaceView;
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public boolean mirrorRenderView(IPlayer.MirrorMode mirrorMode) {
        return false;
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public boolean rotateRenderView(IPlayer.RotateMode rotateMode) {
        return false;
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public void setSurfaceReuse(boolean z) {
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public Bitmap snapRenderView() {
        return null;
    }
}
