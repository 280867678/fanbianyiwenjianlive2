package com.duoduo.mobads.gdt.nativ;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.duoduo.mobads.gdt.comm.util.IGdtNativeADMediaListener;
import com.duoduo.mobads.gdt.f.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface IGdtNativeUnifiedADData {
    public static final Map<String, String> ext = new HashMap();

    /* renamed from: ًًًٌٌٌٌٌٍَُُُُِْٜٖٜٟٜٖٜٕٕ٘ٝٞٙ٘ٓٚٓٗٞٛٝٙٚٔ  reason: not valid java name and contains not printable characters */
    private static String m3045(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29545));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12505));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38089));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍََُُُِِّّٕٟٟٕٕٟٖٕٕٞٛٗ٘ٝٚٓٞٙٗ٘ٛ٘ٗٓٔ  reason: not valid java name and contains not printable characters */
    private static int m3046(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 98785991;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void bindAdToView(Context context, ViewGroup viewGroup, FrameLayout.LayoutParams layoutParams, List<View> list);

    void bindMediaView(FrameLayout frameLayout, a aVar, IGdtNativeADMediaListener iGdtNativeADMediaListener);

    void destroy();

    boolean equalsAdData(IGdtNativeUnifiedADData iGdtNativeUnifiedADData);

    int getAdPatternType();

    double getAppPrice();

    int getAppScore();

    int getAppStatus();

    String getDesc();

    long getDownloadCount();

    int getECPM();

    String getECPMLevel();

    String getIconUrl();

    List<String> getImgList();

    String getImgUrl();

    int getPictureHeight();

    int getPictureWidth();

    int getProgress();

    Object getSdk();

    String getTitle();

    int getVideoCurrentPosition();

    int getVideoDuration();

    boolean isAppAd();

    void negativeFeedback();

    void onVideoADExposured(View view);

    void pauseVideo();

    void resume();

    void resumeVideo();

    void setNativeAdEventListener(IGdtNativeADEventListener iGdtNativeADEventListener);

    void setVideoMute(boolean z);

    void startVideo();

    void stopVideo();
}
