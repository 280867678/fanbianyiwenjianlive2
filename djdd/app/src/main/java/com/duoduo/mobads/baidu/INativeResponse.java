package com.duoduo.mobads.baidu;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface INativeResponse {
    /* renamed from: ًًًٌٌٍٍٍََُِّّْٜٟٟٖٜٕٕٔ٘ٔ٘ٞ٘ٗ٘ٚ٘ٚٞٙٞٞ٘ٚٛ  reason: not valid java name and contains not printable characters */
    private static String m2979(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23074));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35222));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57775));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍَُِِِّّْٕٜٖٜٜٜٕٞٔٗٞ٘ٔٙٔٝٙٙٙٔٓٙٞٝٗ  reason: not valid java name and contains not printable characters */
    private static int m2980(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-677381952);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    String getAppPackage();

    long getAppSize();

    String getDesc();

    int getDuration();

    Map<String, String> getExtras();

    String getHtmlSnippet();

    String getIconUrl();

    String getImageUrl();

    int getMainPicHeight();

    int getMainPicWidth();

    IMaterialType getMaterialType();

    List<String> getMultiPicUrls();

    String getTitle();

    String getVideoUrl();

    WebView getWebView();

    void handleClick(View view);

    void handleClick(View view, int i2);

    boolean isAdAvailable(Context context);

    boolean isDownloadApp();

    void onClickAd(Context context);

    void onClose(Context context, int i2);

    void onComplete(Context context);

    void onError(Context context, int i2, int i3);

    void onFullScreen(Context context, int i2);

    void onStart(Context context);

    void recordImpression(View view);
}
