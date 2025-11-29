package com.tomatolive.library.p400ui.view.ijkplayer;

import android.graphics.SurfaceTexture;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import com.tomato.ijk.media.player.IMediaPlayer;

/* renamed from: com.tomatolive.library.ui.view.ijkplayer.IRenderView */
/* loaded from: classes5.dex */
public interface IRenderView {
    public static final int AR_16_9_FIT_PARENT = 4;
    public static final int AR_4_3_FIT_PARENT = 5;
    public static final int AR_ASPECT_FILL_PARENT = 1;
    public static final int AR_ASPECT_FIT_PARENT = 0;
    public static final int AR_ASPECT_WRAP_CONTENT = 2;
    public static final int AR_MATCH_PARENT = 3;

    /* renamed from: com.tomatolive.library.ui.view.ijkplayer.IRenderView$IRenderCallback */
    /* loaded from: classes5.dex */
    public interface IRenderCallback {
        void onSurfaceChanged(@AbstractC0208af ISurfaceHolder iSurfaceHolder, int i, int i2, int i3);

        void onSurfaceCreated(@AbstractC0208af ISurfaceHolder iSurfaceHolder, int i, int i2);

        void onSurfaceDestroyed(@AbstractC0208af ISurfaceHolder iSurfaceHolder);
    }

    /* renamed from: com.tomatolive.library.ui.view.ijkplayer.IRenderView$ISurfaceHolder */
    /* loaded from: classes5.dex */
    public interface ISurfaceHolder {
        void bindToMediaPlayer(IMediaPlayer iMediaPlayer);

        @AbstractC0208af
        IRenderView getRenderView();

        @AbstractC0209ag
        SurfaceHolder getSurfaceHolder();

        @AbstractC0209ag
        SurfaceTexture getSurfaceTexture();

        @AbstractC0209ag
        Surface openSurface();
    }

    void addRenderCallback(@AbstractC0208af IRenderCallback iRenderCallback);

    View getView();

    void removeRenderCallback(@AbstractC0208af IRenderCallback iRenderCallback);

    void setAspectRatio(int i);

    void setVideoRotation(int i);

    void setVideoSampleAspectRatio(int i, int i2);

    void setVideoSize(int i, int i2);

    boolean shouldWaitForResize();
}
