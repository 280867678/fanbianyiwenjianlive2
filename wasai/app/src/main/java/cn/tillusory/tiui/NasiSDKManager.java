package cn.tillusory.tiui;

import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.sdk.bean.TiDistortionEnum;
import cn.tillusory.sdk.bean.TiFaceShapeEnum;
import cn.tillusory.sdk.bean.TiHairEnum;
import cn.tillusory.sdk.bean.TiOnekeyBeautyEnum;
import cn.tillusory.sdk.bean.TiRockEnum;
import cn.tillusory.sdk.bean.TiRotation;
import com.wasai.apk.log.C6080Ls;

/* loaded from: classes.dex */
public class NasiSDKManager {
    public static TiSDKManager tisdk() {
        return TiSDKManager.getInstance();
    }

    private static void log(Object... objArr) {
        C6080Ls.logStack(2, "tisdk", objArr);
    }

    public static int renderOESTexture(int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        return tisdk().renderOESTexture(i, i2, i3, tiRotation, z);
    }

    public static int renderOESTexture(int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        return tisdk().renderOESTexture(i, i2, i3, tiRotation, z, i4);
    }

    public static int renderTexture2D(int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        return tisdk().renderTexture2D(i, i2, i3, tiRotation, z);
    }

    public static int renderTexture2D(int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        return tisdk().renderTexture2D(i, i2, i3, tiRotation, z, i4);
    }

    public static void renderPixels(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z) {
        tisdk().renderPixels(bArr, i, i2, i3, tiRotation, z);
    }

    public static synchronized void renderPixels(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        synchronized (NasiSDKManager.class) {
            tisdk().renderPixels(bArr, i, i2, i3, tiRotation, z, i4);
        }
    }

    public static void renderImage(byte[] bArr, int i, int i2, int i3, TiRotation tiRotation, boolean z, int i4) {
        tisdk().renderImage(bArr, i, i2, i3, tiRotation, z, i4);
    }

    public static void switchCamera() {
        log("switchCamera");
        tisdk().switchCamera();
    }

    public static void destroy() {
        log("destroy");
        tisdk().destroy();
    }

    public static void setBeautyEnable(boolean z) {
        log("setBeautyEnable", Boolean.valueOf(z));
        tisdk().setBeautyEnable(z);
    }

    public static void setSkinWhitening(int i) {
        log("setSkinWhitening", Integer.valueOf(i));
        tisdk().setSkinWhitening(i);
    }

    public static void setSkinBlemishRemoval(int i) {
        log("setSkinBlemishRemoval", Integer.valueOf(i));
        tisdk().setSkinBlemishRemoval(i);
    }

    public static void setSkinPreciseBeauty(int i) {
        log("setSkinPreciseBeauty", Integer.valueOf(i));
        tisdk().setSkinPreciseBeauty(i);
    }

    public static void setSkinSaturation(int i) {
        log("setSkinSaturation", Integer.valueOf(i));
        tisdk().setSkinSaturation(i);
    }

    public static void setSkinTenderness(int i) {
        log("setSkinTenderness", Integer.valueOf(i));
        tisdk().setSkinTenderness(i);
    }

    public static void setSkinBrightness(int i) {
        log("setSkinBrightness", Integer.valueOf(i));
        tisdk().setSkinBrightness(i);
    }

    public static void setSkinSharpness(int i) {
        log("setSkinSharpness", Integer.valueOf(i));
        tisdk().setSkinSharpness(i);
    }

    public static void setDarkCircle(int i) {
        log("setDarkCircle", Integer.valueOf(i));
        tisdk().setDarkCircle(i);
    }

    public static void setHighlight(int i) {
        log("setHighlight", Integer.valueOf(i));
        tisdk().setHighlight(i);
    }

    public static void setPreciseTenderness(int i) {
        log("setPreciseTenderness", Integer.valueOf(i));
        tisdk().setPreciseTenderness(i);
    }

    public static void setNasolabialFold(int i) {
        log("setNasolabialFold", Integer.valueOf(i));
        tisdk().setNasolabialFold(i);
    }

    public static void setCrowsFeet(int i) {
        log("setCrowsFeet", Integer.valueOf(i));
        tisdk().setCrowsFeet(i);
    }

    public static void setFaceTrimEnable(boolean z) {
        log("setFaceTrimEnable", Boolean.valueOf(z));
        tisdk().setFaceTrimEnable(z);
    }

    public static void setEyeMagnifying(int i) {
        log("setEyeMagnifying", Integer.valueOf(i));
        tisdk().setEyeMagnifying(i);
    }

    public static void setChinSlimming(int i) {
        log("setChinSlimming", Integer.valueOf(i));
        tisdk().setChinSlimming(i);
    }

    public static void setJawTransforming(int i) {
        log("setJawTransforming", Integer.valueOf(i));
        tisdk().setJawTransforming(i);
    }

    public static void setForeheadTransforming(int i) {
        log("setForeheadTransforming", Integer.valueOf(i));
        tisdk().setForeheadTransforming(i);
    }

    public static void setMouthTransforming(int i) {
        log("setMouthTransforming", Integer.valueOf(i));
        tisdk().setMouthTransforming(i);
    }

    public static void setNoseMinifying(int i) {
        log("setNoseMinifying", Integer.valueOf(i));
        tisdk().setNoseMinifying(i);
    }

    public static void setTeethWhitening(int i) {
        log("setTeethWhitening", Integer.valueOf(i));
        tisdk().setTeethWhitening(i);
    }

    public static void setFaceNarrowing(int i) {
        log("setFaceNarrowing", Integer.valueOf(i));
        tisdk().setFaceNarrowing(i);
    }

    public static void setEyeSpacing(int i) {
        log("setEyeSpacing", Integer.valueOf(i));
        tisdk().setEyeSpacing(i);
    }

    public static void setNoseElongating(int i) {
        log("setNoseElongating", Integer.valueOf(i));
        tisdk().setNoseElongating(i);
    }

    public static void setEyeCorners(int i) {
        log("setEyeCorners", Integer.valueOf(i));
        tisdk().setEyeCorners(i);
    }

    public static void setEyeInnerCorners(int i) {
        log("setEyeInnerCorners", Integer.valueOf(i));
        tisdk().setEyeInnerCorners(i);
    }

    public static void setEyeOuterCorners(int i) {
        log("setEyeOuterCorners", Integer.valueOf(i));
        tisdk().setEyeOuterCorners(i);
    }

    public static void setCheekboneSlimming(int i) {
        log("setCheekboneSlimming", Integer.valueOf(i));
        tisdk().setCheekboneSlimming(i);
    }

    public static void setJawboneSlimming(int i) {
        log("setJawboneSlimming", Integer.valueOf(i));
        tisdk().setJawboneSlimming(i);
    }

    public static void setMouthSmiling(int i) {
        log("setMouthSmiling", Integer.valueOf(i));
        tisdk().setMouthSmiling(i);
    }

    public static void setMouthHeight(int i) {
        log("setMouthHeight", Integer.valueOf(i));
        tisdk().setMouthHeight(i);
    }

    public static void setMouthLipSize(int i) {
        log("setMouthLipSize", Integer.valueOf(i));
        tisdk().setMouthLipSize(i);
    }

    public static void setBrowHeight(int i) {
        log("setBrowHeight", Integer.valueOf(i));
        tisdk().setBrowHeight(i);
    }

    public static void setBrowLength(int i) {
        log("setBrowLength", Integer.valueOf(i));
        tisdk().setBrowLength(i);
    }

    public static void setBrowSpace(int i) {
        log("setBrowSpace", Integer.valueOf(i));
        tisdk().setBrowSpace(i);
    }

    public static void setBrowSize(int i) {
        log("setBrowSize", Integer.valueOf(i));
        tisdk().setBrowSize(i);
    }

    public static void setBrowCorner(int i) {
        log("setBrowCorner", Integer.valueOf(i));
        tisdk().setBrowCorner(i);
    }

    public static void setJawSlimming(int i) {
        log("setJawSlimming", Integer.valueOf(i));
        tisdk().setJawSlimming(i);
    }

    public static void setGreenScreen(String str) {
        log("setGreenScreen", str);
        tisdk().setGreenScreen(str);
    }

    public static void setGreenScreen(String str, int i, int i2, int i3) {
        log("setGreenScreen", str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        tisdk().setGreenScreen(str, i, i2, i3);
    }

    public static void setBeautyFilter(String str, int i) {
        log("setBeautyFilter", str, Integer.valueOf(i));
        tisdk().setBeautyFilter(str, i);
    }

    public static void setRockEnum(TiRockEnum tiRockEnum) {
        log("setRockEnum", tiRockEnum);
        tisdk().setRockEnum(tiRockEnum);
    }

    public static void setDistortionEnum(TiDistortionEnum tiDistortionEnum) {
        log("setDistortionEnum", tiDistortionEnum);
        tisdk().setDistortionEnum(tiDistortionEnum);
    }

    public static void setSticker(String str) {
        log("setSticker", str);
        tisdk().setSticker(str);
    }

    public static void setGift(String str) {
        log("setGift", str);
        tisdk().setGift(str);
    }

    public static void setMask(String str) {
        log("setMask", str);
        tisdk().setMask(str);
    }

    public static void enableMakeup(boolean z) {
        log("enableMakeup", Boolean.valueOf(z));
        tisdk().enableMakeup(z);
    }

    public static void setBlusher(String str, int i) {
        log("setBlusher", str, Integer.valueOf(i));
        tisdk().setBlusher(str, i);
    }

    public static void setEyeBrow(String str, int i) {
        log("setEyeBrow", str, Integer.valueOf(i));
        tisdk().setEyeBrow(str, i);
    }

    public static void setEyeLash(String str, int i) {
        log("setEyeLash", str, Integer.valueOf(i));
        tisdk().setEyeLash(str, i);
    }

    public static void setEyeShadow(String str, int i) {
        log("setEyeShadow", str, Integer.valueOf(i));
        tisdk().setEyeShadow(str, i);
    }

    public static void setEyeLine(String str, int i) {
        log("setEyeLine", str, Integer.valueOf(i));
        tisdk().setEyeLine(str, i);
    }

    public static void setLipGloss(String str, int i) {
        log("setLipGloss", str, Integer.valueOf(i));
        tisdk().setLipGloss(str, i);
    }

    public static void enableBodyShaping(boolean z) {
        log("enableBodyShaping", Boolean.valueOf(z));
        tisdk().enableBodyShaping(z);
    }

    public static void setLongLeg(int i, int i2, int i3) {
        log("setLongLeg", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        tisdk().setLongLeg(i, i2, i3);
    }

    public static void setSlimBody(int i, int i2, int i3) {
        log("setSlimBody", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        tisdk().setSlimBody(i, i2, i3);
    }

    public static void setWatermark(boolean z, int i, int i2, int i3, String str) {
        log("setWatermark", Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str);
        tisdk().setWatermark(z, i, i2, i3, str);
    }

    public static void setInteraction(String str) {
        log("setInteraction", str);
        tisdk().setInteraction(str);
    }

    public static void setHair(TiHairEnum tiHairEnum, int i) {
        log("setHair", tiHairEnum, Integer.valueOf(i));
        tisdk().setHair(tiHairEnum, i);
    }

    public static void setPortrait(String str) {
        log("setPortrait", str);
        tisdk().setPortrait(str);
    }

    public static void setGesture(String str) {
        log("setGesture", str);
        tisdk().setGesture(str);
    }

    public static void renderEnable(boolean z) {
        log("renderEnable", Boolean.valueOf(z));
        tisdk().renderEnable(z);
    }

    public static int getFaceNumber() {
        return tisdk().getFaceNumber();
    }

    public static void setTrackDistance(int i) {
        log("setTrackDistance", Integer.valueOf(i));
        tisdk().setTrackDistance(i);
    }

    public static void setOnekeyBeauty(TiOnekeyBeautyEnum tiOnekeyBeautyEnum, int i) {
        log("setOnekeyBeauty", tiOnekeyBeautyEnum, Integer.valueOf(i));
        tisdk().setOnekeyBeauty(tiOnekeyBeautyEnum, i);
    }

    public static void setFaceShape(TiFaceShapeEnum tiFaceShapeEnum, int i) {
        log("setFaceShape", tiFaceShapeEnum, Integer.valueOf(i));
        tisdk().setFaceShape(tiFaceShapeEnum, i);
    }

    public static void setCustomMaximumEnabled(boolean z) {
        log("setCustomMaximumEnabled", Boolean.valueOf(z));
        tisdk().setCustomMaximumEnabled(z);
    }

    public static void setImageIsChanged(boolean z) {
        log("setImageIsChanged", Boolean.valueOf(z));
        tisdk().setImageIsChanged(z);
    }
}
