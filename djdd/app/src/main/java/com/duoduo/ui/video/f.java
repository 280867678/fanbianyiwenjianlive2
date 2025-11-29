package com.duoduo.ui.video;

import a.b.a.h0;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.ui.video.a;
import com.duoduo.util.a0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.d;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import d.e.b.f.x;
import d.e.b.g.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GiftWndFragment.java */
/* loaded from: classes.dex */
public class f extends d.e.d.h1.c implements AdapterView.OnItemClickListener, View.OnClickListener {
    private static final String W0 = "DownloadQualityWnd";
    private View A0;
    private TextView B0;
    private View[] C0;
    private GridView D0;
    private m E0;
    private com.duoduo.data.model.i F0;
    private String G0;
    private int H0;
    private int I0;
    private int J0;
    private o M0;
    private a.g N0;
    private FragmentActivity O0;
    private View P0;
    private List<View> Q0;
    private List<TextView> R0;
    private List<ImageView> S0;
    private List<v> T0;
    private n U0;
    private View v0;
    private int w0;
    protected View x0;
    private View y0;
    private View z0;
    private boolean K0 = false;
    protected boolean L0 = false;
    private View.OnClickListener V0 = new l(this, null);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class a implements a0.f {
        a() {
        }

        /* renamed from: ًٌٌٌٍٍٍََََُِِْْٜٖٜٕٖٛٛٝٙٚٗٞٞٔٔٛٛٞ٘ٔٙٗٛٓ  reason: not valid java name and contains not printable characters */
        private static int m3233(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1761115885;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌُِِّّٜٟٕٕٖٖٖٝٛٞٙٓٓٔٚٚٞٝٚٙٔٞٔٞ٘ٙٚٛٗ  reason: not valid java name and contains not printable characters */
        private static String m3234(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25821));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47488));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43412));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            d.e.d.o.a(f.this.O0, m3234("撚맩\ua9f2ﾋ").intern(), 1, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class c implements AbsListView.OnScrollListener {
        c() {
        }

        /* renamed from: ًٍٍٍٍَََُُِِّْْْٖٕٟٖٜٕٖٕٟٚٔٝٝٚ٘ٝٝٗ٘ٙٞٔٗٝ  reason: not valid java name and contains not printable characters */
        private static int m3237(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 614853338;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَُِّّّّٟٜٕٖٖٖٖٟٟٟٜٕٖٖٞ٘ٙٚٛٙٛٔٝٔٙ٘ٔٔٗ  reason: not valid java name and contains not printable characters */
        private static String m3238(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26117));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43643));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15297));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i2, int i3, int i4) {
            if (f.this.N0 == null) {
                return;
            }
            if (i4 <= 0) {
                f.this.N0.a(true);
            } else if (i2 == 0 && absListView.getChildAt(0).getTop() == absListView.getPaddingTop()) {
                f.this.N0.a(true);
            } else {
                f.this.N0.a(false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i2) {
        }
    }

    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    class d implements Runnable {
        d() {
        }

        /* renamed from: ًٍٍٍَََُِِِِِٖٟٖٕٜٜٕٔٛ٘ٝٓٝٓٚٙٙٗ٘ٛٚٔٗٔ٘ٔٚ  reason: not valid java name and contains not printable characters */
        private static int m3239(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-815183635);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌَُُُِّْْٖٜٖٟٕٜٜٖٖ٘ٛٗٛ٘ٓٗ٘ٛٗٞٗٓٔٔٙٚٔ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m3240(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59661));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31554));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 46474));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            f.this.B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.a<JSONObject> {
        e() {
        }

        /* renamed from: ًٍٍَُِِّْٜٖٜٖٖٟٖٖٜٜٜٟٟٔٞ٘ٝٓٓٛٝٞٞٓٞٝٔٞٚٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3241(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1050670091);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍٍُُُٜٕٖٟٜٜٟٟٛٔ٘ٝٓٞٔٙٝٛٙٚٔٞٗٙٞٛ  reason: not valid java name and contains not printable characters */
        private static String m3242(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12891));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27321));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28508));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* renamed from: com.duoduo.ui.video.f$f  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0093f implements d.c<JSONObject> {
        C0093f() {
        }

        /* renamed from: ًٌٌٍٍٍٍََُُُِِّْْٕٕٜٟٜٟٟٚٛ٘ٞٔٗٓٞٔٔٙٓ٘ٙٛٗ  reason: not valid java name and contains not printable characters */
        private static String m3243(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28771));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50240));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 16005));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍُُُِْْْٟٕٟٜٕٟٟٖٝٛٗٞٓٓٙٗٗ٘ٝٛٞٗ٘ٓٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3244(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 639695310;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject != null && jSONObject.optInt(m3243("瀱쐥㻱ﾼ瀌쐤㻠").intern()) == 200) {
                f.this.T0 = v.a(jSONObject, m3243("瀯쐩㻶ﾋ").intern());
                f.this.E0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class g implements d.b {
        g() {
        }

        /* renamed from: ًًٌٌٌٌٌٍُُُُِْٖٜٜٜٜٕٕٜٙٓ٘ٔ٘٘ٛٚٚٙٗٓٛٞ٘ٞٙٙ  reason: not valid java name and contains not printable characters */
        private static int m3245(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1760372070;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَُُُُِّْْْْْٟٜٟٖٕٟٖٜٕ٘ٛٛ٘ٞٗ٘ٞٗ٘ٔٙٙٓٓ  reason: not valid java name and contains not printable characters */
        private static String m3246(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41963));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27813));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1060));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class h implements d.a<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f4235a;

        h(com.duoduo.util.w0.f fVar) {
            this.f4235a = fVar;
        }

        /* renamed from: ًٌٌٍٍََُِِْْْْْٕٟٖٟٜٜٖٕٕٟٔ٘ٙٙٛٞٗٔ٘ٛ٘ٚٛٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3247(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 672351077;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍَُِِِّّْْْْٜٜٟٕٟٜٕ٘ٛٛٙٙٔٙٛٓٓٛٝٓٞٓٚٙ  reason: not valid java name and contains not printable characters */
        private static String m3248(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33344));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 27814));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47837));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(m3248("舄泉몪ﾑ般泉몼ﾛ舑泓몼ﾓ舩泒몤ﾨ舮泂").intern(), m3248("ﵓ㟾퍁겪Ƿ㽰\ud8cd굠絚").intern() + this.f4235a.g());
            f.this.a(0, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class i implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f4237a;

        i(com.duoduo.util.w0.f fVar) {
            this.f4237a = fVar;
        }

        /* renamed from: ًًٍََُُُِِّّْْْْٜٖٖٕٟٟٟٝٚٚٙٔٛٓٗٛٛٛٚٙٔٞٓٔ  reason: not valid java name and contains not printable characters */
        private static String m3249(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3203));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29607));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42697));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍََُُُُِّّْٟٖٜٖٖٜ٘ٝٔٛٗٓٗٚٚٚٚٔٞ٘ٔٙٓ  reason: not valid java name and contains not printable characters */
        private static int m3250(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1903857497);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            com.duoduo.util.v0.a.c(m3249("ೇ珈ꚾﾑ೯珈ꚨﾛ\u0cd2珒ꚨﾓ೪珓ꚰﾨ೭珃").intern(), m3249("珒ൻ콕겪輴ⁱ쓙굠\uf399").intern() + this.f4237a.g());
            f.this.a(1, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class j implements d.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.util.w0.f f4239a;

        j(com.duoduo.util.w0.f fVar) {
            this.f4239a = fVar;
        }

        /* renamed from: ًًًًٌٍَُُِِِِْْْْْٟٖٕٜٕٜٕٖٕٓٓٝٛ٘ٛٙٞ٘ٞٛٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3251(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13744));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26271));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 9807));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٍٍٍٍَِِّْْْٟٕٖٟٟٜٚٝٙٚٗٗٚٔٗٔٞ٘ٙٛٗٛٙٚ  reason: not valid java name and contains not printable characters */
        private static int m3252(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1531189033;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
            com.duoduo.util.v0.a.b(m3251("㗴曰☸ﾑ㗜曰☮ﾛ㗡曪☮ﾓ㗙曫☶ﾨ㗞曻").intern(), m3251("尬㗊ꗸ갩沁\uebba\ud955").intern() + this.f4239a.g());
            f fVar = f.this;
            if (!fVar.L0) {
                fVar.y0.setVisibility(8);
                f.this.z0.setVisibility(0);
                f.this.K0 = false;
                f.this.x0.setVisibility(8);
                f.this.A0.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class k implements a0.f {
        k() {
        }

        /* renamed from: ًٌٌٌٌٌٍٍََُُُّّّْْٜٜٕٕٜٕٜٔٝٔٗ٘ٞٔٗٔ٘ٚٙٝٞ٘  reason: not valid java name and contains not printable characters */
        private static String m3253(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59615));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21933));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42410));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍٍَُُُِْْْٟٟ٘ٝٛٔٛٝٛٔٓٙٚ٘ٙٞٗٙٝٚ٘ٛٛ٘ٞ  reason: not valid java name and contains not printable characters */
        private static int m3254(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 654983269;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            d.e.d.o.a(f.this.O0, k0.b(m3254(443180077)), m3253("\ue8b7嗙ꗞﾏ\ue8ac喗ꖅ\uffd0\ue8a8嗚ꗝ\uffd1\ue8bb嗇ꗎﾊ\ue8b0嗉ꗟﾐ\ue8f1嗎ꗅﾒ\ue8f0嗎ꗅﾑ\ue8ab嗈ꗄﾋ\ue8f0嗊ꗏﾋ\ue8f2嗋ꗆﾐ\ue8a8嗈ꗘ\uffd1\ue8b7嗙ꗇﾓ").intern());
        }
    }

    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    private class l implements View.OnClickListener {

        /* compiled from: GiftWndFragment.java */
        /* loaded from: classes.dex */
        class a implements q.g {
            a() {
            }

            /* renamed from: ًٌٍٍَُُُِِِِّْْٜٖٕٖٖٟٖٕٟٟٛٝٔٛٛٞٔٙٝٞٔٔٔٞٙ  reason: not valid java name and contains not printable characters */
            private static int m3257(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 2076189674;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌََََِِِّٖٕٟٖٞ٘ٞٛٗٔٞٛ٘ٛٔٚٙٚٓٔٓٚ٘ٝٓٙٛ٘ٚ  reason: not valid java name and contains not printable characters */
            private static String m3258(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34621));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 1513));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 3204));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.e.b.g.q.g
            public void a() {
                f.this.C0();
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }

        private l() {
        }

        /* renamed from: ًٌٌٍٍٍََّّّْْٜٜٟٖٖٟٟٛٛٓٙ٘ٙٓٝٛٝٝٛٔٙٞٗٝٞٗٔ  reason: not valid java name and contains not printable characters */
        private static int m3255(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1556753409;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًًٌٍَُُِِّْٜٖٖٖٟٜٖٜٞٓٝ٘ٝٚٞٞٛٞٚٗٝٝٗٚ  reason: not valid java name and contains not printable characters */
        private static String m3256(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49153));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39174));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56076));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_cancel) {
                if (id == R.id.btn_send_gift) {
                    q.k().a((Activity) f.this.O0, (q.g) new a());
                } else if (id != R.id.tv_coin_recharge) {
                    switch (id) {
                        case R.id.btn_gift_cnt_1 /* 2131296421 */:
                            f.this.J0 = 1;
                            f.this.h(0);
                            return;
                        case R.id.btn_gift_cnt_20 /* 2131296422 */:
                            f.this.J0 = 20;
                            f.this.h(2);
                            return;
                        case R.id.btn_gift_cnt_5 /* 2131296423 */:
                            f.this.J0 = 5;
                            f.this.h(1);
                            return;
                        case R.id.btn_gift_cnt_66 /* 2131296424 */:
                            f.this.J0 = 66;
                            f.this.h(3);
                            return;
                        case R.id.btn_gift_cnt_99 /* 2131296425 */:
                            f.this.J0 = 99;
                            f.this.h(4);
                            return;
                        default:
                            return;
                    }
                } else {
                    q.k().a((Activity) f.this.O0, (q.g) new b());
                }
            } else if (f.this.U0 != null) {
                f.this.U0.onCancel();
            }
        }

        /* compiled from: GiftWndFragment.java */
        /* loaded from: classes.dex */
        class b implements q.g {
            b() {
            }

            /* renamed from: ًًٌٌٌٌٍُُِِّّّّّّّّْْٜٕٕٟٖٖٜٚٚٓٔٛٗ٘ٗٝٚٝٛ  reason: not valid java name and contains not printable characters */
            private static int m3259(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-493678096);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٍَََََُُِِّّْْْٟٕٕٜٖٖٜٟٗٓٗٝٛٓٚٞٙٓٞٛٛ٘  reason: not valid java name and contains not printable characters */
            private static String m3260(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22520));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59398));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 28285));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.e.b.g.q.g
            public void a() {
                if (f.this.U0 != null) {
                    f.this.U0.onCancel();
                }
                d.e.d.o.a(f.this.O0, m3260("垿\ue86f減ﾋ").intern(), 1, 0);
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
                n0.b(n0.e.Error, str);
            }
        }

        /* synthetic */ l(f fVar, c cVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public static class m extends d.e.d.h1.b<com.duoduo.data.model.i> {

        /* renamed from: e  reason: collision with root package name */
        private int f4245e;

        /* synthetic */ m(FragmentActivity fragmentActivity, c cVar) {
            this(fragmentActivity);
        }

        /* renamed from: ًٌٌٌٍٍٍٍٍَََِِّْْْٟٜٟٜٕٕٖٟٞٙٙٞٙٞٔٔٗٞٛ٘ٓٗ  reason: not valid java name and contains not printable characters */
        private static int m3261(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1673073048);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٍٍٍُِِّّْْٕٖٟٕٕٖٟٙٝٞٛٚٝٚ٘ٛٙٙٔٔٙ٘ٗٝٗٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3262(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32151));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61665));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 63555));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void c(int i2) {
            this.f4245e = i2;
            d();
        }

        @Override // d.e.d.h1.b, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            View inflate = this.f8639c.getLayoutInflater().inflate(m3261(392456367), viewGroup, false);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_price);
            com.duoduo.data.model.i item = getItem(i2);
            com.duoduo.util.u0.b.b(item.a(50), (ImageView) inflate.findViewById(R.id.tv_gift_icon), m3261(392194677));
            String str = item.f3645d + m3262("綫\uf088\uf82eﾘ綷\uf092\uf831ﾜ綪\uf0c6\uf82aﾜ緈\uf082\uf82cﾖ緹\uf0c6\uf86c\uffc1").intern();
            if (item.f3642a == 1001) {
                str = item.f3645d + m3262("ꖫ\u2fd8").intern();
            }
            textView.setText(com.duoduo.util.f.a(str, 0.85f));
            if (i2 == this.f4245e) {
                inflate.setBackgroundResource(m3261(392194545));
            } else {
                inflate.setBackgroundResource(m3261(392194557));
            }
            return inflate;
        }

        private m(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }
    }

    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public interface n {
        /* renamed from: ًٌٍَََُُُُُِِِِّْٖٕٕٟٟٖٕٜٟٝٗٔٔٙٚٝ٘ٛٞٛٙٛٝ  reason: not valid java name and contains not printable characters */
        private static String m3263(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9677));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 31339));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41884));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍُُِّّْْْٟٟٛٗٛٝٚٝٚٔٚٞٔٚٝٔٞٙٛٔ٘ٔ٘٘ٔٓٝ  reason: not valid java name and contains not printable characters */
        private static int m3264(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1642714318);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void onCancel();
    }

    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public interface o {
        /* renamed from: ًًًًًًٌٌٍٍِِّّْٜٟٕٕٟٕٕٖٝ٘٘ٗٞٞٝ٘ٞ٘٘٘ٔٔ٘ٙٙ  reason: not valid java name and contains not printable characters */
        private static int m3265(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1047990574);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَُِّٟٕٕٟٖٟٟٕٔ٘ٞٝٞٞ٘ٔ٘ٚٔٗٚٚٞٓٞٔٔٙٙٔ  reason: not valid java name and contains not printable characters */
        private static String m3266(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24364));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52301));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4708));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2, int i3, int i4);
    }

    private com.duoduo.util.w0.f A0() {
        if (m3232("뙶\ud997\uf601ﾘ뙬\ud99c").intern().equals(this.G0)) {
            return d.e.b.c.c(m3232("뙖\ud997\uf601ﾘ뙺\ud99f\uf606ﾙ뙑").intern(), this.H0);
        }
        return d.e.b.c.c(m3232("뙓\ud991\uf60bﾚ뙊\ud9a7\uf608ﾖ뙃\ud98c").intern(), this.H0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        com.duoduo.util.w0.k.c().a(A0(), (d.a<JSONObject>) new e(), false, true, (d.c<JSONObject>) new C0093f(), (d.b) new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0() {
        com.duoduo.data.model.i iVar;
        if (this.H0 == 0 || (iVar = this.F0) == null) {
            n0.a(k0.b(m3231(-1847464005)));
            return;
        }
        int i2 = iVar.f3642a;
        int i3 = m3231(-1847464408);
        int i4 = m3231(-1847464233);
        if (i2 == 1001) {
            if (q.k().f8059c.y < this.F0.f3645d * this.J0) {
                a0.a(this.O0, k0.b(m3231(-1847464024)), k0.b(m3231(-1847464064)), new k(), k0.b(i4), null, true);
            } else if (q.k().f8059c.f3717a != this.I0) {
                D0();
            } else {
                n0.a(k0.b(i3));
            }
        } else if (q.k().f8059c.x <= this.F0.f3645d * this.J0) {
            a0.a(this.O0, k0.b(m3231(-1847464444)), k0.b(m3231(-1847464404)), new a(), k0.b(i4), null, true);
        } else if (q.k().f8059c.f3717a != this.I0) {
            D0();
        } else {
            n0.a(k0.b(i3));
        }
        n nVar = this.U0;
        if (nVar != null) {
            nVar.onCancel();
        }
    }

    private void D0() {
        if (q.k().h()) {
            n0.b(n0.e.Warning, com.duoduo.util.g.TIP_USERNAME_IS_ILLEGAL);
            return;
        }
        String k2 = d.e.b.c.k();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m3232("뙢\ud991\uf609ﾋ뙬\ud99c").intern(), this.F0.f3642a);
            jSONObject.put(m3232("뙦\ud996\uf61b").intern(), this.J0);
            jSONObject.put(m3232("뙱\ud9ad\uf606ﾛ").intern(), this.I0);
            jSONObject.put(m3232("뙰\ud991\uf60b").intern(), q.k().c());
            jSONObject.put(m3232("뙱\ud981\uf61fﾚ").intern(), this.w0);
            jSONObject.put(m3232("뙬\ud98c\uf60aﾒ뙬\ud99c").intern(), this.H0);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        d.e.b.c.a(k2, m3232("뙂\ud991\uf619ﾚ뙺\ud99f\uf606ﾙ뙑").intern(), jSONObject.toString(), new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0() {
        List<v> list = this.T0;
        if (list == null || list.size() == 0) {
            this.P0.setVisibility(8);
            this.v0.findViewById(R.id.tv_no_gift_tips).setVisibility(0);
            return;
        }
        this.P0.setVisibility(0);
        this.v0.findViewById(R.id.tv_no_gift_tips).setVisibility(8);
        for (View view : this.Q0) {
            view.setVisibility(8);
        }
        for (int i2 = 0; i2 < this.T0.size() && i2 < this.Q0.size(); i2++) {
            v vVar = this.T0.get(i2);
            if (vVar.x > 0) {
                this.R0.get(i2).setText(com.duoduo.util.f.a(vVar.x + m3232("똙\ud991\uf602ﾘ똅\ud98b\uf61dﾜ똘\ud9df\uf606ﾜ뙺\ud99b\uf600ﾖ뙋\ud9df\uf640\uffc1").intern(), 0.85f));
            } else {
                this.R0.get(i2).setText(vVar.y + m3232("渙ہ").intern());
            }
            boolean e2 = k0.e(vVar.f3723g);
            int i3 = m3231(-1847136272);
            if (!e2) {
                com.duoduo.util.u0.b.c(vVar.b(), this.S0.get(i2), i3);
            } else {
                this.S0.get(i2).setImageResource(i3);
            }
            this.Q0.get(i2).setVisibility(0);
        }
    }

    private void n(boolean z) {
        if (z || (!this.K0 && this.y0 != null)) {
            this.K0 = true;
            this.y0.setVisibility(0);
            this.z0.setVisibility(8);
            this.A0.setVisibility(8);
            com.duoduo.util.w0.f c2 = d.e.b.c.c(0);
            if (c2 != null) {
                com.duoduo.util.w0.k.c().a(c2, (d.a<JSONObject>) new h(c2), true, true, (d.c<JSONObject>) new i(c2), (d.b) new j(c2));
            }
        }
    }

    private void z0() {
        Bundle g2 = g();
        if (g2 != null) {
            this.H0 = g2.getInt(m3232("뙬\ud98c\uf60aﾒ뙬\ud99c").intern());
            this.I0 = g2.getInt(m3232("뙱\ud997\uf63aﾖ뙁").intern());
            String intern = m3232("뙳\ud991\uf60b").intern();
            this.G0 = g2.getString(m3232("뙱\ud981\uf61fﾚ").intern(), intern);
            this.J0 = 1;
            if (m3232("뙶\ud997\uf601ﾘ뙬\ud99c").intern().equals(this.G0)) {
                this.w0 = 1;
            } else if (intern.equals(this.G0)) {
                this.w0 = 2;
            } else {
                this.w0 = 3;
            }
        }
    }

    /* renamed from: ًٌٌٌٍٍٍٍََُُِِّّّْْْْْٟٖٖٛٚٙٓٔٚٞٞٙٔ٘٘ٓٞٔ  reason: not valid java name and contains not printable characters */
    private static int m3231(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1942455534;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍَُُِِِِّّْْْٜٜٖٖٕٕ٘ٛٔٚٔٗ٘ٝٛٗ٘٘ٙٔٔٓٞٗ  reason: not valid java name and contains not printable characters */
    private static String m3232(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46629));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55800));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 63087));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.duoduo.data.model.q qVar;
        int id = view.getId();
        if (id == R.id.gift_layout || id == R.id.gift_more) {
            if (m3232("뙶\ud997\uf601ﾘ뙬\ud99c").intern().equals(this.G0)) {
                q.b bVar = q.b.Gift;
                q.c cVar = q.c.SongGift;
                qVar = new com.duoduo.data.model.q(bVar, cVar, cVar, this.H0, "");
            } else {
                q.b bVar2 = q.b.Gift;
                q.c cVar2 = q.c.VideoGift;
                qVar = new com.duoduo.data.model.q(bVar2, cVar2, cVar2, this.H0, "");
            }
            n nVar = this.U0;
            if (nVar != null) {
                nVar.onCancel();
            }
            d.e.d.o.a(this.O0, qVar);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        this.F0 = this.E0.getItem(i2);
        this.E0.c(i2);
    }

    private void d(View view) {
        this.P0 = view.findViewById(R.id.gift_layout);
        this.Q0 = new ArrayList();
        this.Q0.add(view.findViewById(R.id.gift_layout_1));
        this.Q0.add(view.findViewById(R.id.gift_layout_2));
        this.Q0.add(view.findViewById(R.id.gift_layout_3));
        this.Q0.add(view.findViewById(R.id.gift_layout_4));
        this.Q0.add(view.findViewById(R.id.gift_layout_5));
        this.R0 = new ArrayList();
        this.R0.add((TextView) view.findViewById(R.id.gift_cnt_1));
        this.R0.add((TextView) view.findViewById(R.id.gift_cnt_2));
        this.R0.add((TextView) view.findViewById(R.id.gift_cnt_3));
        this.R0.add((TextView) view.findViewById(R.id.gift_cnt_4));
        this.R0.add((TextView) view.findViewById(R.id.gift_cnt_5));
        this.S0 = new ArrayList();
        this.S0.add((ImageView) view.findViewById(R.id.gift_user_1));
        this.S0.add((ImageView) view.findViewById(R.id.gift_user_2));
        this.S0.add((ImageView) view.findViewById(R.id.gift_user_3));
        this.S0.add((ImageView) view.findViewById(R.id.gift_user_4));
        this.S0.add((ImageView) view.findViewById(R.id.gift_user_5));
        view.findViewById(R.id.gift_more).setOnClickListener(this);
        this.P0.setOnClickListener(this);
    }

    private void e(View view) {
        this.B0 = (TextView) view.findViewById(R.id.tv_gift_coin_cnt);
        view.findViewById(R.id.btn_send_gift).setOnClickListener(this.V0);
        view.findViewById(R.id.tv_coin_recharge).setOnClickListener(this.V0);
        this.C0 = new View[5];
        View findViewById = view.findViewById(R.id.btn_gift_cnt_1);
        findViewById.setOnClickListener(this.V0);
        this.C0[0] = findViewById;
        View findViewById2 = view.findViewById(R.id.btn_gift_cnt_5);
        findViewById2.setOnClickListener(this.V0);
        this.C0[1] = findViewById2;
        View findViewById3 = view.findViewById(R.id.btn_gift_cnt_20);
        findViewById3.setOnClickListener(this.V0);
        this.C0[2] = findViewById3;
        View findViewById4 = view.findViewById(R.id.btn_gift_cnt_66);
        findViewById4.setOnClickListener(this.V0);
        this.C0[3] = findViewById4;
        View findViewById5 = view.findViewById(R.id.btn_gift_cnt_99);
        findViewById5.setOnClickListener(this.V0);
        this.C0[4] = findViewById5;
        h(0);
        this.D0 = (GridView) view.findViewById(R.id.lv_gift_list);
        this.D0.setAdapter((ListAdapter) this.E0);
        this.D0.setOnItemClickListener(this);
        this.D0.setOnScrollListener(new c());
        this.y0 = view.findViewById(R.id.state_loading);
        this.z0 = view.findViewById(R.id.state_loading_error);
        this.A0 = view.findViewById(R.id.state_no_content);
        view.findViewById(R.id.btn_reload).setOnClickListener(this.V0);
        this.x0 = view.findViewById(R.id.data_view);
        d(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i2) {
        for (View view : this.C0) {
            view.setBackgroundResource(m3231(-1847136697));
        }
        this.C0[i2].setBackgroundResource(m3231(-1847136699));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GiftWndFragment.java */
    /* loaded from: classes.dex */
    public class b implements com.duoduo.util.w0.o {
        b() {
        }

        /* renamed from: ًًًٌٌٌٌٍََُُِّْْٖٜٟٖٟٖٖٕٞٚٞٚٚٔٙ٘٘ٔٔٗٝٙٞٗ  reason: not valid java name and contains not printable characters */
        private static String m3235(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37819));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47549));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41597));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌَََُّّْْٜٕٟٕٖٟٖٖٞٝ٘ٓٓٚٓٛٝٙٝٛٙٛٞٞٗ٘٘ٗ  reason: not valid java name and contains not printable characters */
        private static int m3236(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1506883279;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            n0.a(k0.b(m3236(-1329541474)) + iOException.getMessage());
            if (f.this.M0 != null) {
                f.this.M0.a(1, 0, 0);
            }
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            if (!k0.e(str)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(com.duoduo.util.s0.c.e(str));
                if (a2.f5079a == 200) {
                    d.e.b.g.q.k().f8059c.y = a2.f5081c;
                    d.e.b.g.q.k().f8059c.x = a2.f5082d;
                    if (f.this.M0 != null) {
                        f.this.M0.a(0, f.this.F0.f3642a, f.this.J0);
                    }
                    i.b.a.c.e().c(new x(d.e.b.f.h.UserInfoChanged, 1));
                    n0.a(k0.b(m3236(-1329541476)));
                    return;
                }
                n0.a(String.format(k0.b(m3236(-1329541475)), Integer.valueOf(a2.f5079a), a2.f5080b));
                if (f.this.M0 != null) {
                    f.this.M0.a(a2.f5079a, 0, 0);
                }
            }
        }
    }

    public void a(o oVar) {
        this.M0 = oVar;
    }

    public void a(a.g gVar) {
        this.N0 = gVar;
    }

    @h0
    public View a(LayoutInflater layoutInflater, @h0 ViewGroup viewGroup, @h0 Bundle bundle) {
        this.v0 = layoutInflater.inflate(m3231(-1847398420), viewGroup, false);
        z0();
        return this.v0;
    }

    public void a(View view, @h0 Bundle bundle) {
        f.super.a(view, bundle);
        this.O0 = b();
        this.E0 = new m(this.O0, null);
        e(view);
        if (this.H0 != 0) {
            if (d.e.b.g.q.k().f8059c != null) {
                this.B0.setText(com.duoduo.util.f.a(m3232("퓀뻱").intern() + d.e.b.g.q.k().f8059c.y + m3232("渙ہ").intern() + d.e.b.g.q.k().f8059c.x + m3232("똙\ud991\uf602ﾘ똅\ud98b\uf61dﾜ똘\ud9df\uf606ﾜ뙺\ud99b\uf600ﾖ뙋\ud9df\uf640\uffc1").intern()));
            } else {
                this.B0.setText(m3231(-1847464753));
            }
            n(false);
            view.postDelayed(new d(), 600L);
        }
    }

    public void a(n nVar) {
        this.U0 = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.y0.setVisibility(8);
            this.z0.setVisibility(8);
            this.x0.setVisibility(0);
            this.A0.setVisibility(8);
            if (!d.e.d.h1.m.b(jSONObject)) {
                try {
                    List<com.duoduo.data.model.i> a2 = com.duoduo.data.model.i.a(jSONObject);
                    if (a2 != null && a2.size() > 0) {
                        if (this.F0 == null) {
                            this.F0 = a2.get(0);
                        }
                        this.E0.c(a2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } else {
            this.y0.setVisibility(8);
            this.z0.setVisibility(0);
            this.A0.setVisibility(8);
        }
        this.K0 = false;
    }
}
