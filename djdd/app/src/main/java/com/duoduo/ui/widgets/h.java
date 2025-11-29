package com.duoduo.ui.widgets;

import android.widget.AbsListView;
import android.widget.ListAdapter;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IPullableView.java */
/* loaded from: classes.dex */
public interface h {

    /* compiled from: IPullableView.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٌٍَُُُُُِِّْْْٜٟٜٟٟٕٕٖٟ٘ٛٝٙٗٛٔٗٚٚٗٗ  reason: not valid java name and contains not printable characters */
        private static int m3759(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1760719455);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌَََُِِّّّْٕٖٖٕٚٞٙٔٓٞٔٙٗٓٓٝٞٛٔٗٗٙٓٚ  reason: not valid java name and contains not printable characters */
        private static String m3760(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21975));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54443));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11203));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a();
    }

    /* renamed from: ًًًًٌٌٍٍََُُِّْْْٕٕٟٟٖٕٖٖٔٔٞٓٞٓٗٚٔٚٛ٘ٔ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m3757(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25473));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23543));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36039));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍَََُِِْْٟٟٜٕٖٜٙٛٞٛٞٝٞٚٙٗٓٝٞٓٙٞٚٓ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m3758(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-203634840);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(boolean z);

    ListAdapter getViewAdapter();

    void setOnExtScrollListener(AbsListView.OnScrollListener onScrollListener);

    void setOnRefreshListener(a aVar);
}
