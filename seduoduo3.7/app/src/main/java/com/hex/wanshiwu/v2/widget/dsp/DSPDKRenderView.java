package com.hex.wanshiwu.v2.widget.dsp;

import android.graphics.Bitmap;
import android.view.View;
import androidx.annotation.NonNull;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.render.IRenderView;

/* renamed from: com.hex.wanshiwu.v2.widget.dsp.DSPDKRenderView */
/* loaded from: classes2.dex */
public class DSPDKRenderView implements IRenderView {

    /* renamed from: a */
    public IRenderView f32376a;

    public DSPDKRenderView(@NonNull IRenderView iRenderView) {
        this.f32376a = iRenderView;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void attachToPlayer(@NonNull AbstractPlayer abstractPlayer) {
        this.f32376a.attachToPlayer(abstractPlayer);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public Bitmap doScreenShot() {
        return this.f32376a.doScreenShot();
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public View getView() {
        return this.f32376a.getView();
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void release() {
        this.f32376a.release();
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setScaleType(int i) {
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setVideoRotation(int i) {
        this.f32376a.setVideoRotation(i);
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public void setVideoSize(int i, int i2) {
        if (i > 0 && i2 > 0) {
            this.f32376a.setVideoSize(i, i2);
            if (i2 > i) {
                this.f32376a.setScaleType(5);
            } else {
                this.f32376a.setScaleType(0);
            }
        }
    }
}
