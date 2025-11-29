package com.duoduo.ui.video;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import java.util.List;

/* compiled from: UserVideoAdapterBak.java */
/* loaded from: classes.dex */
class q extends com.duoduo.ui.widgets.nbrecycleView.b<Video> {
    private static final int n = 0;
    private c m;

    /* compiled from: UserVideoAdapterBak.java */
    /* loaded from: classes.dex */
    public class a extends RecyclerView.d0 {
        private TextView I;
        private ImageView J;
        private TextView K;
        private TextView L;
        private TextView M;
        private ImageView N;

        public a(View view) {
            super(view);
        }

        /* renamed from: ًًٍٍٍٍَُُّّّْْٖٖٟٜٜٖٟٟ٘ٓ٘ٞٝٚٓٛٓ٘ٙٚٓٚٝٗٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3417(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24680));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61217));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 13768));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍُُُِِِْْٜٖٟٜٖٟٟٟٟٜٗٞٝٙٙٓٞ٘٘ٚٔ٘ٔٔٝ  reason: not valid java name and contains not printable characters */
        private static int m3418(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1049093337;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: UserVideoAdapterBak.java */
    /* loaded from: classes.dex */
    public class b extends RecyclerView.d0 {
        private TextView I;

        public b(View view) {
            super(view);
            this.I = (TextView) view.findViewById(R.id.tv_dialog_title);
        }

        /* renamed from: ًًًًٌٍٍٍََََُُُّّّْْٖٕٖٜٜٜٕ٘ٓٛٙ٘ٔٚٔٚٔٚٙ٘  reason: not valid java name and contains not printable characters */
        private static String m3419(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37789));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 20551));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6241));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٍٍََُِِِْْٟٟٟٟٟٖٟٕٜٛ٘ٝٝٓٔٓ٘ٗٛٔٙٞٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3420(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-63088255);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: UserVideoAdapterBak.java */
    /* loaded from: classes.dex */
    interface c {
        /* renamed from: ًٌٍَََُُِّّّْْْٟٖٖٕٖٕٕٞٝٝٙٛٗٔٚٚٛٓٚٔ٘ٔٓٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3421(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-411820414);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍُُُِّّّّْْْٟٟٖٕٜٜٖٙٞٛٝٚٔٛ٘٘ٚٔٔٓ٘ٞٔٚٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3422(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 17596));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6623));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 6731));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(Video video);

        void b(Video video);

        void c(Video video);

        void d(Video video);
    }

    /* compiled from: UserVideoAdapterBak.java */
    /* loaded from: classes.dex */
    public class d extends a {
        private View P;
        private TextView Q;

        public d(View view) {
            super(view);
        }

        /* renamed from: ًٌٌٍٍَََُِّّٖٟٖٟٖٟٜٜٟٟٖٕٜٟٔٝٙٗٝٔٗٝ٘ٓ٘٘ٚٙ  reason: not valid java name and contains not printable characters */
        private static int m3423(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-689954397);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍُُُُِّّْْٕٜٕٖٕٕٜٕٖٕٜٟٖٞٔٝٛٔٙٓٓٚٓٗٙٓٝٝ  reason: not valid java name and contains not printable characters */
        private static String m3424(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30153));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2085));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31359));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Context context) {
        super(context);
    }

    /* renamed from: ًًًٌٌٌٍٍٍٍََُِِّّّّّْْٜٜٖٖٜٕٓٗٝٝٗٛٚ٘ٗٛٓٚ  reason: not valid java name and contains not printable characters */
    private static String m3415(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20245));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62536));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59852));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍٍََُُِِِِِّّٖٖٖٖٕٞٔٔ٘٘ٛٝٚٙٞٗٔٚٚٔٗٝ  reason: not valid java name and contains not printable characters */
    private static int m3416(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1268721797);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.ui.widgets.nbrecycleView.b, com.duoduo.ui.widgets.nbrecycleView.c
    public RecyclerView.d0 a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i2) {
        return null;
    }

    public void a(c cVar) {
        this.m = cVar;
    }

    public void b(RecyclerView.d0 d0Var, int i2) {
        Video f2 = f(i2);
        if (f2 != null) {
            if (b(i2) == 0) {
                ((b) d0Var).I.setText(f2.f3578b);
            } else {
                ((a) d0Var).I.setText(f2.f3578b);
            }
        }
    }

    public void c(List<Video> list) {
        if (list != null) {
            b(list);
        }
    }
}
