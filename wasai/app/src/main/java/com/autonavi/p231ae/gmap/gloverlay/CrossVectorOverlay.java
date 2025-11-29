package com.autonavi.p231ae.gmap.gloverlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.util.TypedValue;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.CrossOverlay;
import com.amap.api.p213a.p214a.IAMapDelegate;
import com.amap.api.p213a.p214a.PboPluginTexture;
import com.autonavi.p231ae.gmap.gloverlay.GLCrossVector;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: com.autonavi.ae.gmap.gloverlay.CrossVectorOverlay */
/* loaded from: classes.dex */
public class CrossVectorOverlay extends BaseMapOverlay<GLCrossVector, Object> implements PboPluginTexture.AbstractC2041a {
    private CrossOverlay.GenerateCrossImageListener imageListener;
    private PboPluginTexture pluginTexture;
    private boolean isImageMode = false;
    GLCrossVector.AVectorCrossAttr attr = null;

    @Override // com.autonavi.p231ae.gmap.gloverlay.BaseMapOverlay
    public void addItem(Object obj) {
    }

    public CrossVectorOverlay(int i, Context context, IAMapDelegate lmVar) {
        super(i, context, lmVar);
    }

    @Override // com.autonavi.p231ae.gmap.gloverlay.BaseMapOverlay
    protected void iniGLOverlay() {
        this.mGLOverlay = new GLCrossVector(this.mEngineID, this.mMapView, hashCode());
    }

    @Override // com.autonavi.p231ae.gmap.gloverlay.BaseMapOverlay
    public void resumeMarker(Bitmap bitmap) {
        AddOverlayTexture(bitmap, 12345, 4);
        ((GLCrossVector) this.mGLOverlay).setArrowResId(false, 12345);
        ((GLCrossVector) this.mGLOverlay).setCarResId(12345);
        BitmapDescriptor fromAsset = BitmapDescriptorFactory.fromAsset("cross/crossing_nigth_bk.data");
        AddOverlayTexture(fromAsset != null ? fromAsset.getBitmap() : null, 54321, 0);
        ((GLCrossVector) this.mGLOverlay).setBackgroundResId(54321);
    }

    public void AddOverlayTexture(Bitmap bitmap, int i, int i2) {
        GLTextureProperty gLTextureProperty = new GLTextureProperty();
        gLTextureProperty.mId = i;
        gLTextureProperty.mAnchor = i2;
        gLTextureProperty.mBitmap = bitmap;
        gLTextureProperty.mXRatio = 0.0f;
        gLTextureProperty.mYRatio = 0.0f;
        gLTextureProperty.isGenMimps = true;
        this.mMapView.addOverlayTexture(this.mEngineID, gLTextureProperty);
    }

    public int dipToPixel(Context context, int i) {
        if (context == null) {
            return i;
        }
        try {
            return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
        } catch (Exception unused) {
            return i;
        }
    }

    public void setAttribute(GLCrossVector.AVectorCrossAttr aVectorCrossAttr) {
        this.attr = aVectorCrossAttr;
    }

    public int setData(byte[] bArr) {
        int i;
        if (Build.VERSION.SDK_INT < 21) {
            return -1;
        }
        if (this.attr == null) {
            this.attr = new GLCrossVector.AVectorCrossAttr();
            this.attr.stAreaRect = new Rect(0, 0, this.mMapView.getMapWidth(), (this.mMapView.getMapHeight() * 4) / 11);
            this.attr.stAreaColor = Color.argb(217, 95, 95, 95);
            this.attr.fArrowBorderWidth = dipToPixel(this.mContext, 22);
            this.attr.stArrowBorderColor = Color.argb(0, 0, 50, 20);
            this.attr.fArrowLineWidth = dipToPixel(this.mContext, 18);
            this.attr.stArrowLineColor = Color.argb((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN, 253, 65);
            this.attr.dayMode = false;
        }
        if (bArr == null || this.attr == null) {
            i = -1;
        } else {
            final int mapWidth = this.mMapView.getMapWidth();
            final int mapHeight = this.mMapView.getMapHeight();
            if (this.isImageMode && this.imageListener != null) {
                initImageMode(mapWidth, mapHeight);
            }
            i = ((GLCrossVector) this.mGLOverlay).addVectorItem(this.attr, bArr, bArr.length);
            ((GLCrossVector) this.mGLOverlay).setVisible(true);
            if (this.isImageMode && this.imageListener != null) {
                this.mMapView.queueEvent(new Runnable() { // from class: com.autonavi.ae.gmap.gloverlay.CrossVectorOverlay.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (CrossVectorOverlay.this.mGLOverlay != 0 && ((GLCrossVector) CrossVectorOverlay.this.mGLOverlay).isVisible() && CrossVectorOverlay.this.pluginTexture != null && !CrossVectorOverlay.this.pluginTexture.m15509c()) {
                            CrossVectorOverlay.this.pluginTexture.m15518a(mapWidth, mapHeight);
                            CrossVectorOverlay.this.pluginTexture.m15519a();
                        }
                    }
                });
            }
        }
        if (i == -1) {
            drawVectorFailed(i);
        }
        return i;
    }

    private void drawVectorFailed(int i) {
        PboPluginTexture eVar = this.pluginTexture;
        if (eVar != null) {
            eVar.m15512b();
        }
        CrossOverlay.GenerateCrossImageListener generateCrossImageListener = this.imageListener;
        if (generateCrossImageListener != null) {
            generateCrossImageListener.onGenerateComplete(null, i);
        }
    }

    private void initImageMode(int i, int i2) {
        if (this.pluginTexture == null) {
            this.pluginTexture = new PboPluginTexture(this.mMapView);
            this.pluginTexture.m15514a(this.imageListener);
            this.pluginTexture.m15517a(this);
            this.pluginTexture.m15511b(this.attr.stAreaRect.width(), this.attr.stAreaRect.height());
        }
        if (this.mGLOverlay != 0) {
            ((GLCrossVector) this.mGLOverlay).initFBOTexture(i, i2);
        }
    }

    public void remove() {
        PboPluginTexture eVar = this.pluginTexture;
        if (eVar != null) {
            eVar.m15512b();
            this.pluginTexture = null;
        }
        this.imageListener = null;
        setVisible(false);
        releaseInstance();
    }

    public void setImageMode(boolean z) {
        this.isImageMode = z;
    }

    public void setGenerateCrossImageListener(CrossOverlay.GenerateCrossImageListener generateCrossImageListener) {
        this.imageListener = generateCrossImageListener;
        PboPluginTexture eVar = this.pluginTexture;
        if (eVar != null) {
            eVar.m15514a(this.imageListener);
        }
    }

    @Override // com.amap.api.p213a.p214a.PboPluginTexture.AbstractC2041a
    public int getTextureID() {
        return ((GLCrossVector) this.mGLOverlay).getFBOTextureId();
    }
}
