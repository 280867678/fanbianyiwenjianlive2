package cn.tillusory.sdk;

import androidx.annotation.Keep;
import cn.tillusory.sdk.bean.TiDistortionEnum;
import cn.tillusory.sdk.bean.TiFaceShapeEnum;
import cn.tillusory.sdk.bean.TiHairEnum;
import cn.tillusory.sdk.bean.TiOnekeyBeautyEnum;
import cn.tillusory.sdk.bean.TiRockEnum;
import cn.tillusory.sdk.bean.TiRotation;
import cn.tillusory.sdk.common.C1547a;
import cn.tillusory.sdk.gles.C1551a;
import cn.tillusory.sdk.library.JniMethod;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.qcloud.tim.uikit.component.video.CameraInterface;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import io.agora.rtc.Constants;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes.dex */
public class TiSDKManager {
    @Keep
    public static final int FORMAT_I420 = 5;
    @Keep
    public static final int FORMAT_NV12 = 4;
    @Keep
    public static final int FORMAT_NV21 = 1;
    @Keep
    public static final int FORMAT_RGBA = 3;

    /* renamed from: a */
    private static final TiSDKManager f7347a = new TiSDKManager();

    /* renamed from: b */
    private C1551a f7348b = new C1551a();

    /* renamed from: c */
    private EGLContext f7349c = null;

    /* renamed from: cn.tillusory.sdk.TiSDKManager$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C1543a {

        /* renamed from: a */
        static final /* synthetic */ int[] f7350a;

        static {
            int[] iArr = new int[TiHairEnum.values().length];
            f7350a = iArr;
            try {
                iArr[TiHairEnum.NO_HAIR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7350a[TiHairEnum.MY_PURPLE_HAIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7350a[TiHairEnum.CHOCOLATE_HAIR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7350a[TiHairEnum.AJ_BROWN_HAIR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7350a[TiHairEnum.CA_BROWN_HAIR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7350a[TiHairEnum.HON_BROWN_HAIR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7350a[TiHairEnum.LTG_BROWN_HAIR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7350a[TiHairEnum.ROSE_GOLD_HAIR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7350a[TiHairEnum.FW_GOLD_HAIR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7350a[TiHairEnum.SS_ORANGE_HAIR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7350a[TiHairEnum.FL_ORANGE_HAIR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7350a[TiHairEnum.VINTAGE_ROSE_HAIR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7350a[TiHairEnum.TENDER_ROSE_HAIR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f7350a[TiHairEnum.MG_PURPLE_HAIR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f7350a[TiHairEnum.SPR_BROWN_HAIR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f7350a[TiHairEnum.FROG_TARO_HAIR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f7350a[TiHairEnum.PEACOCK_BLUE_HAIR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f7350a[TiHairEnum.FB_GRAY_HAIR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f7350a[TiHairEnum.FG_BROWN_HAIR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f7350a[TiHairEnum.FL_GRAY_HAIR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    @Keep
    public static TiSDKManager getInstance() {
        return f7347a;
    }

    @Keep
    public void destroy() {
        JniMethod.renderRelease();
        C1551a aVar = this.f7348b;
        if (aVar != null) {
            aVar.m17458a();
        }
        if (this.f7349c != null) {
            this.f7349c = null;
        }
    }

    @Keep
    public void enableBodyShaping(boolean z) {
        JniMethod.enableBodyShaping(z);
    }

    @Keep
    public void enableMakeup(boolean z) {
        JniMethod.enableMakeup(z);
    }

    @Keep
    public int getFaceNumber() {
        return JniMethod.getFaceNumber();
    }

    @Keep
    public void renderEnable(boolean z) {
        JniMethod.renderSwitch(z);
    }

    @Keep
    public void renderImage(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        if (((EGL10) EGLContext.getEGL()).eglGetCurrentContext() == EGL10.EGL_NO_CONTEXT) {
            if (this.f7348b == null) {
                this.f7348b = new C1551a();
            }
            this.f7348b.m17457a(i2, i3);
        }
        JniMethod.renderImage(bArr, i, i2, i3, 0, 0, z, tiRotation.getValue(), i4);
    }

    @Keep
    public int renderOESTexture(int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        return JniMethod.renderOesTexture(i, i2, i3, 0, 0, z, tiRotation.getValue(), 1);
    }

    @Keep
    public int renderOESTexture(int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        EGLContext eGLContext = this.f7349c;
        if (eGLContext == null) {
            this.f7349c = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        } else if (eGLContext != ((EGL10) EGLContext.getEGL()).eglGetCurrentContext()) {
            this.f7349c = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
            JniMethod.renderRelease();
        }
        return JniMethod.renderOesTexture(i, i2, i3, 0, 0, z, tiRotation.getValue(), i4);
    }

    @Keep
    public void renderPixels(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        renderPixels(bArr, i, i2, i3, tiRotation, z, 1);
    }

    @Keep
    public synchronized void renderPixels(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        if (((EGL10) EGLContext.getEGL()).eglGetCurrentContext() == EGL10.EGL_NO_CONTEXT) {
            if (this.f7348b == null) {
                this.f7348b = new C1551a();
            }
            this.f7348b.m17457a(i2, i3);
        }
        JniMethod.renderPixels(bArr, i, i2, i3, 0, 0, z, tiRotation.getValue(), i4);
    }

    @Keep
    public int renderTexture2D(int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        return renderTexture2D(i, i2, i3, tiRotation, z, 1);
    }

    @Keep
    public int renderTexture2D(int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        EGLContext eGLContext = this.f7349c;
        if (eGLContext == null) {
            this.f7349c = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
        } else if (eGLContext != ((EGL10) EGLContext.getEGL()).eglGetCurrentContext()) {
            this.f7349c = ((EGL10) EGLContext.getEGL()).eglGetCurrentContext();
            JniMethod.renderRelease();
        }
        return JniMethod.renderTexture2D(i, i2, i3, 0, 0, z, tiRotation.getValue(), i4);
    }

    @Keep
    public void setBeautyEnable(boolean z) {
        JniMethod.enableBeauty(z);
    }

    @Keep
    public void setBeautyFilter(String str, int i) {
        JniMethod.setBeautyFilter(str, i);
    }

    @Keep
    public void setBlusher(String str, int i) {
        JniMethod.setBlusher(str, i);
    }

    @Keep
    public void setBrowCorner(int i) {
        JniMethod.setBrowCorner(i);
    }

    @Keep
    public void setBrowHeight(int i) {
        JniMethod.setBrowHeight(i);
    }

    @Keep
    public void setBrowLength(int i) {
        JniMethod.setBrowLength(i);
    }

    @Keep
    public void setBrowSize(int i) {
        JniMethod.setBrowSize(i);
    }

    @Keep
    public void setBrowSpace(int i) {
        JniMethod.setBrowSpace(i);
    }

    @Keep
    public void setCheekboneSlimming(int i) {
        JniMethod.setCheekboneSlimming(i);
    }

    @Keep
    public void setChinSlimming(int i) {
        JniMethod.setChinSlimming(i);
    }

    @Keep
    public void setCrowsFeet(int i) {
        JniMethod.setCrowsFeet(i);
    }

    @Keep
    public void setCustomMaximumEnabled(boolean z) {
        JniMethod.setCustomMaximumEnabled(z);
    }

    @Keep
    public void setDarkCircle(int i) {
        JniMethod.setDarkCircle(i);
    }

    @Keep
    public void setDistortionEnum(TiDistortionEnum tiDistortionEnum) {
        JniMethod.setDistortion(tiDistortionEnum.getValue());
    }

    @Keep
    public void setEyeBrow(String str, int i) {
        JniMethod.setEyeBrow(str, i);
    }

    @Keep
    public void setEyeCorners(int i) {
        JniMethod.setEyeCorners(i);
    }

    @Keep
    public void setEyeInnerCorners(int i) {
        JniMethod.setEyeInnerCorners(i);
    }

    @Keep
    public void setEyeLash(String str, int i) {
        JniMethod.setEyeLash(str, i);
    }

    @Keep
    public void setEyeLine(String str, int i) {
        JniMethod.setEyeLine(str, i);
    }

    @Keep
    public void setEyeMagnifying(int i) {
        JniMethod.setEyeMagnifying(i);
    }

    @Keep
    public void setEyeOuterCorners(int i) {
        JniMethod.setEyeOuterCorners(i);
    }

    @Keep
    public void setEyeShadow(String str, int i) {
        JniMethod.setEyeShadow(str, i);
    }

    @Keep
    public void setEyeSpacing(int i) {
        JniMethod.setEyeSpacing(i);
    }

    @Keep
    public void setFaceNarrowing(int i) {
        JniMethod.setFaceNarrowing(i);
    }

    @Keep
    public void setFaceShape(TiFaceShapeEnum tiFaceShapeEnum, int i) {
        JniMethod.setFaceShape(tiFaceShapeEnum.getValue(), i);
    }

    @Keep
    public void setFaceTrimEnable(boolean z) {
        JniMethod.enableFaceTrim(z);
    }

    @Keep
    public void setForeheadTransforming(int i) {
        JniMethod.setForeheadTransforming(i);
    }

    @Keep
    public void setGesture(String str) {
        JniMethod.setGesture(str);
    }

    @Keep
    public void setGift(String str) {
        JniMethod.setGift(str);
    }

    @Keep
    public void setGreenScreen(String str) {
        JniMethod.setGreenScreen(str);
    }

    @Keep
    public void setGreenScreen(String str, int i, int i2, int i3) {
        JniMethod.setGreenScreen(str, i, i2, i3);
    }

    @Keep
    public void setHair(TiHairEnum tiHairEnum, int i) {
        int i2;
        float f;
        int i3 = C1543a.f7350a[tiHairEnum.ordinal()];
        int i4 = 138;
        int i5 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
        int i6 = 0;
        switch (i3) {
            case 1:
            default:
                f = i;
                i2 = 0;
                i4 = 0;
                i5 = 0;
                break;
            case 2:
                f = i * 0.08f;
                i2 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i4 = 0;
                i6 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 3:
                f = i * 0.1f;
                i4 = 175;
                i2 = 0;
                i6 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 4:
                f = i * 0.06f;
                i2 = 0;
                i4 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i6 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 5:
                f = i * 0.1f;
                i2 = 0;
                i4 = 125;
                i6 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 6:
                f = i * 0.12f;
                i4 = 107;
                i2 = 68;
                i6 = CameraInterface.TYPE_RECORDER;
                break;
            case 7:
                f = i * 0.12f;
                i4 = Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED;
                i2 = 120;
                i6 = 192;
                break;
            case 8:
                f = i * 0.12f;
                i4 = 180;
                i2 = 164;
                i6 = 215;
                break;
            case 9:
                f = i * 0.12f;
                i4 = 210;
                i2 = 197;
                i6 = 233;
                break;
            case 10:
                f = i * 0.12f;
                i4 = 100;
                i2 = 77;
                i6 = 195;
                break;
            case 11:
                f = i * 0.12f;
                i4 = 148;
                i2 = MessageInfo.MSG_TYPE_CUSTOM_CALL;
                i6 = 204;
                break;
            case 12:
                f = i * 0.15f;
                i2 = 0;
                i4 = 0;
                i6 = 125;
                break;
            case 13:
                f = i * 0.09f;
                i2 = 0;
                i4 = 0;
                i6 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 14:
                f = i * 0.1f;
                i4 = 113;
                i2 = 140;
                i6 = 160;
                break;
            case 15:
                f = i * 0.1f;
                i2 = 138;
                i6 = 183;
                break;
            case 16:
                f = i * 0.1f;
                i2 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i4 = 0;
                break;
            case 17:
                f = i * 0.08f;
                i2 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i4 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                break;
            case 18:
                f = i * 0.08f;
                i2 = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
                i4 = 125;
                break;
            case 19:
                f = i * 0.1f;
                i4 = 170;
                i2 = 164;
                i6 = 176;
                break;
            case 20:
                f = i * 0.08f;
                i2 = 214;
                i4 = 214;
                i6 = 214;
                break;
        }
        JniMethod.setHair(i6, i4, i2, i5, f);
        if (TiSDK.getInstance().m17487b() == null) {
        }
    }

    @Keep
    public void setHighlight(int i) {
        JniMethod.setHighlight(i);
    }

    @Keep
    public void setImageIsChanged(boolean z) {
        JniMethod.setImageIsChanged(z);
    }

    @Keep
    public void setInteraction(String str) {
        JniMethod.setInteraction(str);
    }

    @Keep
    public void setJawSlimming(int i) {
        JniMethod.setJawSlimming(i);
    }

    @Keep
    public void setJawTransforming(int i) {
        JniMethod.setJawTransforming(i);
    }

    @Keep
    public void setJawboneSlimming(int i) {
        JniMethod.setJawboneSlimming(i);
    }

    @Keep
    public void setLipGloss(String str, int i) {
        JniMethod.setLipGloss(str, i);
    }

    @Keep
    public void setLongLeg(int i, int i2, int i3) {
        JniMethod.setLongLeg(i, i2, i3);
    }

    @Keep
    public void setMask(String str) {
        JniMethod.setMask(str);
    }

    @Keep
    public void setMouthHeight(int i) {
        JniMethod.setMouthHeight(i);
    }

    @Keep
    public void setMouthLipSize(int i) {
        JniMethod.setMouthLipSize(i);
    }

    @Keep
    public void setMouthSmiling(int i) {
        JniMethod.setMouthSmiling(i);
    }

    @Keep
    public void setMouthTransforming(int i) {
        JniMethod.setMouthTransforming(i);
    }

    @Keep
    public void setNasolabialFold(int i) {
        JniMethod.setNasolabialFold(i);
    }

    @Keep
    public void setNoseElongating(int i) {
        JniMethod.setNoseElongating(i);
    }

    @Keep
    public void setNoseMinifying(int i) {
        JniMethod.setNoseMinifying(i);
    }

    @Keep
    public void setOnekeyBeauty(TiOnekeyBeautyEnum tiOnekeyBeautyEnum, int i) {
        JniMethod.setOnekeyBeauty(tiOnekeyBeautyEnum.getValue(), i);
    }

    @Keep
    public void setPortrait(String str) {
        JniMethod.setPortrait(str);
    }

    @Keep
    public void setPreciseTenderness(int i) {
        JniMethod.setPreciseTenderness(i);
    }

    @Keep
    public void setRockEnum(TiRockEnum tiRockEnum) {
        JniMethod.setRock(tiRockEnum.getValue());
    }

    @Keep
    public void setSkinBlemishRemoval(int i) {
        JniMethod.setSkinBlemishRemoval(i);
    }

    @Keep
    public void setSkinBrightness(int i) {
        JniMethod.setSkinBrightness(i);
    }

    @Keep
    public void setSkinPreciseBeauty(int i) {
        JniMethod.setSkinPreciseBeauty(i);
    }

    @Keep
    public void setSkinSaturation(int i) {
        JniMethod.setSkinSaturation(i);
    }

    @Keep
    public void setSkinSharpness(int i) {
        JniMethod.setSkinSharpness(i);
    }

    @Keep
    public void setSkinTenderness(int i) {
        JniMethod.setSkinTenderness(i);
    }

    @Keep
    public void setSkinWhitening(int i) {
        JniMethod.setSkinWhitening(i);
    }

    @Keep
    public void setSlimBody(int i, int i2, int i3) {
        JniMethod.setSlimBody(i, i2, i3);
    }

    @Keep
    public void setSticker(String str) {
        JniMethod.setSticker(str);
    }

    @Keep
    public void setTeethWhitening(int i) {
        JniMethod.setTeethWhitening(i);
    }

    @Keep
    public void setTrackDistance(int i) {
        int i2;
        switch (i) {
            case 0:
                i2 = 120;
                break;
            case 1:
            default:
                i2 = GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN;
                break;
            case 2:
                i2 = SpatialRelationUtil.A_CIRCLE_DEGREE;
                break;
            case 3:
                i2 = GlMapUtil.DEVICE_DISPLAY_DPI_XHIGH;
                break;
            case 4:
                i2 = 600;
                break;
            case 5:
                i2 = 720;
                break;
            case 6:
                i2 = 1280;
                break;
        }
        JniMethod.setTrackShorter(i2);
    }

    @Keep
    public void setWatermark(boolean z, int i, int i2, int i3, String str) {
        if (i < 0 || i > 100 || i2 < 0 || i2 > 100 || i3 < 0 || i3 > 100 || i + i3 > 100) {
            C1547a.m17467a("TiSDK", "水印参数不正确");
        } else {
            JniMethod.setWatermark(z, i, i2, i3, str);
        }
    }

    @Keep
    public void switchCamera() {
        destroy();
    }
}
