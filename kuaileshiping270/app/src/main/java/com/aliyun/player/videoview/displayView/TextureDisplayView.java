package com.aliyun.player.videoview.displayView;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.aliyun.player.IPlayer;
import com.aliyun.player.videoview.displayView.IDisplayView;
import com.cicada.player.utils.Logger;

/* loaded from: classes3.dex */
public class TextureDisplayView extends IDisplayView {
    public static final String TAG = "AliDisplayView_" + TextureDisplayView.class.getSimpleName();
    public TextureView mTextureView = null;
    public SurfaceTexture mSurfaceTexture = null;
    public Surface mSurface = null;
    public boolean mReuseSurface = true;

    public TextureDisplayView(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private Bitmap adjustPhotoRotation(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.preRotate(this.mTextureView.getRotation());
        matrix.preScale(this.mTextureView.getScaleX(), this.mTextureView.getScaleY());
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public View getRenderView(Context context) {
        TextureView textureView = new TextureView(context);
        this.mTextureView = textureView;
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.aliyun.player.videoview.displayView.TextureDisplayView.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                if (TextureDisplayView.this.mSurfaceTexture == null) {
                    TextureDisplayView.this.mSurfaceTexture = surfaceTexture;
                    TextureDisplayView.this.mSurface = new Surface(surfaceTexture);
                } else if (!TextureDisplayView.this.mReuseSurface || Build.VERSION.SDK_INT < 16) {
                    TextureDisplayView.this.mSurface.release();
                    TextureDisplayView.this.mSurfaceTexture = surfaceTexture;
                    TextureDisplayView.this.mSurface = new Surface(surfaceTexture);
                } else {
                    TextureDisplayView.this.mTextureView.setSurfaceTexture(TextureDisplayView.this.mSurfaceTexture);
                }
                String str = TextureDisplayView.TAG;
                Logger.m1024i(str, TextureDisplayView.this.mTextureView + " onSurfaceTextureAvailable  " + surfaceTexture);
                TextureDisplayView textureDisplayView = TextureDisplayView.this;
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = textureDisplayView.mOnViewStatusListener;
                if (onDisplayViewStatusListener != null) {
                    onDisplayViewStatusListener.onSurfaceCreated(textureDisplayView.mSurface);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                String str = TextureDisplayView.TAG;
                Logger.m1024i(str, TextureDisplayView.this.mTextureView + " onSurfaceTextureDestroyed  ");
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = TextureDisplayView.this.mOnViewStatusListener;
                if (onDisplayViewStatusListener == null) {
                    return false;
                }
                onDisplayViewStatusListener.onSurfaceDestroy();
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                String str = TextureDisplayView.TAG;
                Logger.m1024i(str, TextureDisplayView.this.mTextureView + " onSurfaceTextureSizeChanged  ");
                IDisplayView.OnDisplayViewStatusListener onDisplayViewStatusListener = TextureDisplayView.this.mOnViewStatusListener;
                if (onDisplayViewStatusListener != null) {
                    onDisplayViewStatusListener.onSurfaceSizeChanged();
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
        return this.mTextureView;
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public boolean mirrorRenderView(IPlayer.MirrorMode mirrorMode) {
        if (mirrorMode == IPlayer.MirrorMode.MIRROR_MODE_HORIZONTAL) {
            this.mTextureView.setScaleX(-1.0f);
            this.mTextureView.setScaleY(1.0f);
            return true;
        } else if (mirrorMode == IPlayer.MirrorMode.MIRROR_MODE_VERTICAL) {
            this.mTextureView.setScaleY(-1.0f);
            this.mTextureView.setScaleX(1.0f);
            return true;
        } else {
            this.mTextureView.setScaleY(1.0f);
            this.mTextureView.setScaleX(1.0f);
            return true;
        }
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public boolean rotateRenderView(IPlayer.RotateMode rotateMode) {
        if (rotateMode == IPlayer.RotateMode.ROTATE_90) {
            this.mTextureView.setRotation(90.0f);
            return true;
        } else if (rotateMode == IPlayer.RotateMode.ROTATE_180) {
            this.mTextureView.setRotation(180.0f);
            return true;
        } else if (rotateMode == IPlayer.RotateMode.ROTATE_270) {
            this.mTextureView.setRotation(270.0f);
            return true;
        } else {
            this.mTextureView.setRotation(0.0f);
            return true;
        }
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public void setSurfaceReuse(boolean z) {
        this.mReuseSurface = z;
    }

    @Override // com.aliyun.player.videoview.displayView.IDisplayView
    public Bitmap snapRenderView() {
        Bitmap bitmap = this.mTextureView.getBitmap();
        Bitmap adjustPhotoRotation = adjustPhotoRotation(bitmap);
        bitmap.recycle();
        return adjustPhotoRotation;
    }
}
