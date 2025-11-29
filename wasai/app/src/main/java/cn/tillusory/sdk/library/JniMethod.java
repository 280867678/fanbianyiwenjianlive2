package cn.tillusory.sdk.library;

import android.content.Context;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public class JniMethod {
    static {
        C1552a.m17456a();
    }

    public static native void enableBeauty(boolean z);

    public static native void enableBodyShaping(boolean z);

    public static native void enableFaceTrim(boolean z);

    public static native void enableMakeup(boolean z);

    public static native int getFaceNumber();

    public static native int init(String str, Context context, String str2);

    public static native void renderImage(byte[] bArr, int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7);

    public static native int renderOesTexture(int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7);

    public static native void renderPixels(byte[] bArr, int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7);

    public static native void renderRelease();

    public static native void renderSwitch(boolean z);

    public static native int renderTexture2D(int i, int i2, int i3, int i4, int i5, boolean z, int i6, int i7);

    public static native void setBeautyFilter(String str, int i);

    public static native void setBlusher(String str, int i);

    public static native void setBrowCorner(int i);

    public static native void setBrowHeight(int i);

    public static native void setBrowLength(int i);

    public static native void setBrowSize(int i);

    public static native void setBrowSpace(int i);

    public static native void setCheekboneSlimming(int i);

    public static native void setChinSlimming(int i);

    public static native void setCrowsFeet(int i);

    public static native void setCustomMaximumEnabled(boolean z);

    public static native void setDarkCircle(int i);

    public static native void setDistortion(int i);

    public static native void setEyeBrow(String str, int i);

    public static native void setEyeCorners(int i);

    public static native void setEyeInnerCorners(int i);

    public static native void setEyeLash(String str, int i);

    public static native void setEyeLine(String str, int i);

    public static native void setEyeMagnifying(int i);

    public static native void setEyeOuterCorners(int i);

    public static native void setEyeShadow(String str, int i);

    public static native void setEyeSpacing(int i);

    public static native void setFaceNarrowing(int i);

    public static native void setFaceShape(int i, int i2);

    public static native void setFilter(int i);

    public static native void setFilter(int i, int i2);

    public static native void setForeheadTransforming(int i);

    public static native void setGesture(String str);

    public static native void setGift(String str);

    public static native void setGreenScreen(String str);

    public static native void setGreenScreen(String str, int i, int i2, int i3);

    public static native void setHair(int i, int i2, int i3, int i4, float f);

    public static native void setHighlight(int i);

    public static native void setImageIsChanged(boolean z);

    public static native void setInteraction(String str);

    public static native void setJawSlimming(int i);

    public static native void setJawTransforming(int i);

    public static native void setJawboneSlimming(int i);

    public static native void setLipGloss(String str, int i);

    public static native void setLongLeg(int i, int i2, int i3);

    public static native void setMask(String str);

    public static native void setMouthHeight(int i);

    public static native void setMouthLipSize(int i);

    public static native void setMouthSmiling(int i);

    public static native void setMouthTransforming(int i);

    public static native void setNasolabialFold(int i);

    public static native void setNoseElongating(int i);

    public static native void setNoseMinifying(int i);

    public static native void setOnekeyBeauty(int i, int i2);

    public static native void setPortrait(String str);

    public static native void setPreciseTenderness(int i);

    public static native void setRock(int i);

    public static native void setSkinBlemishRemoval(int i);

    public static native void setSkinBrightness(int i);

    public static native void setSkinPreciseBeauty(int i);

    public static native void setSkinSaturation(int i);

    public static native void setSkinSharpness(int i);

    public static native void setSkinTenderness(int i);

    public static native void setSkinWhitening(int i);

    public static native void setSlimBody(int i, int i2, int i3);

    public static native void setSticker(String str);

    public static native void setTeethWhitening(int i);

    public static native void setTrackShorter(int i);

    public static native void setWatermark(boolean z, int i, int i2, int i3, String str);

    public static native int version();
}
