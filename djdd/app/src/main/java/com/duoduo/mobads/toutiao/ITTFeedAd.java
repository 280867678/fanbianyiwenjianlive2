package com.duoduo.mobads.toutiao;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* loaded from: classes.dex */
public interface ITTFeedAd {

    /* loaded from: classes.dex */
    public interface AdInteractionListener {
        /* renamed from: ًًٌٌٍٍٍٍُِِّّْْْٟٟٕٕٕٖٕٗٛٗٔ٘ٝٙٚٗٚٚٞ٘ٗٙٓٛ  reason: not valid java name and contains not printable characters */
        private static String m3077(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56539));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60887));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 25049));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٌٌٍٍَُِِّْٜٜٟٕٖٜٜٜٖٖ٘ٙٚٞٔٛ٘ٚٓٝ٘٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3078(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-191973158);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onAdClicked(View view, ITTFeedAd iTTFeedAd);

        void onAdCreativeClick(View view, ITTFeedAd iTTFeedAd);

        void onAdShow(ITTFeedAd iTTFeedAd);
    }

    /* renamed from: ًٌٌٍََُُُُِّْْْْٟٜٖٜٜٜٔٚٓٝٓٝ٘ٙٚ٘ٚٔٚٔ٘ٚٞٗ  reason: not valid java name and contains not printable characters */
    private static String m3075(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9448));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 65049));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17086));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍَُِِْْْْْٟٕٟٟٖٟٟٔٞٞٞٛٙٝٙٛٞ٘ٙ٘ٙٝٙ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m3076(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2016110313);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    View getAdView();

    View getAdView(boolean z, boolean z2);

    String getDescription();

    ITTImage getIcon();

    List<ITTImage> getImageList();

    int getImageMode();

    int getInteractionType();

    String getSource();

    String getTitle();

    void registerViewForInteraction(ViewGroup viewGroup, View view, AdInteractionListener adInteractionListener);

    void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, AdInteractionListener adInteractionListener);

    void setActivityForDownloadApp(Activity activity);
}
