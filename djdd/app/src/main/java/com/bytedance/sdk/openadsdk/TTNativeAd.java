package com.bytedance.sdk.openadsdk;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface TTNativeAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ٌٌٌٍٍٍٍٍٍٍَُُِّّْٟٖٟٟٖٟٖٜٟٜٞٙٚ٘ٗٚٛٞٙٙٔٔٛ  reason: not valid java name and contains not printable characters */
        private static int m883(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1602032846);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍَُُِّْْٕٟٕٟٖٟٖٕٕ٘ٛٚٔٞٔٗ٘ٗٙٛ٘ٞ٘ٞٗٚٓٚٔ  reason: not valid java name and contains not printable characters */
        private static String m884(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64687));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9087));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 423));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void onAdClicked(View view, TTNativeAd tTNativeAd);

        void onAdCreativeClick(View view, TTNativeAd tTNativeAd);

        void onAdShow(TTNativeAd tTNativeAd);
    }

    /* renamed from: ًًًًٌٌَِّّّّْٟٜٖٜٜٜٖٗٚ٘ٞٓٛٗٗٝٛ٘ٓٛٗٛٚٚ٘ٛٙ  reason: not valid java name and contains not printable characters */
    private static String m881(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 40261));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25286));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4855));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌُُُِْٕٖٕٕٖٕٗٓٚٚ٘ٛٗٓ٘ٓٝٓٞٝٚٝٔ٘ٗٙٗٚٔٝ  reason: not valid java name and contains not printable characters */
    private static int m882(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 718363791;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    Bitmap getAdLogo();

    View getAdView();

    int getAppCommentNum();

    int getAppScore();

    int getAppSize();

    String getButtonText();

    String getDescription();

    TTAdDislike getDislikeDialog(Activity activity);

    TTAdDislike getDislikeDialog(TTDislikeDialogAbstract tTDislikeDialogAbstract);

    DownloadStatusController getDownloadStatusController();

    List<FilterWord> getFilterWords();

    TTImage getIcon();

    List<TTImage> getImageList();

    int getImageMode();

    int getInteractionType();

    Map<String, Object> getMediaExtraInfo();

    String getSource();

    String getTitle();

    @h0
    TTImage getVideoCoverImage();

    void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 View view, AdInteractionListener adInteractionListener);

    void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 List<View> list, @h0 List<View> list2, @h0 View view, AdInteractionListener adInteractionListener);

    void registerViewForInteraction(@g0 ViewGroup viewGroup, @g0 List<View> list, @h0 List<View> list2, AdInteractionListener adInteractionListener);

    void setActivityForDownloadApp(@g0 Activity activity);

    void setDownloadListener(TTAppDownloadListener tTAppDownloadListener);
}
