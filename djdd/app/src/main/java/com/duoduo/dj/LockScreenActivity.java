package com.duoduo.dj;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.j;
import com.duoduo.ui.widgets.LockSlideCloseLayout;
import com.duoduo.ui.widgets.lrcview.LrcView;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import d.b.a.u.k.l;
import d.e.a.a.c;
import d.e.b.g.q;
import i.b.a.o;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LockScreenActivity extends Activity implements View.OnClickListener {
    public static final int SLIDE_CLOSE_WHAT = 3000;
    private static final String v = "LockScreenActivity";

    /* renamed from: a  reason: collision with root package name */
    private final int f3842a = 1000;

    /* renamed from: b  reason: collision with root package name */
    private final int f3843b = 2000;

    /* renamed from: c  reason: collision with root package name */
    final SimpleDateFormat f3844c = new SimpleDateFormat(m2702("燖鍍㐌ﾒ燳").intern());

    /* renamed from: d  reason: collision with root package name */
    final SimpleDateFormat f3845d = new SimpleDateFormat(m2702("燓鍈匾ﾛ燺\uf6e0").intern());

    /* renamed from: e  reason: collision with root package name */
    private Handler f3846e = new Handler(new a());

    /* renamed from: f  reason: collision with root package name */
    private TextView f3847f;

    /* renamed from: g  reason: collision with root package name */
    private TextView f3848g;

    /* renamed from: h  reason: collision with root package name */
    private TextView f3849h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f3850i;

    /* renamed from: j  reason: collision with root package name */
    private ImageView f3851j;

    /* renamed from: k  reason: collision with root package name */
    private ImageView f3852k;
    private LrcView l;
    private ImageView m;
    private ImageView n;
    private ImageView o;
    private ImageView p;
    private TextView q;
    private Timer r;
    private Timer s;
    private r t;
    private AnimationDrawable u;

    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        /* renamed from: ًًًًٌٌٍٍََُُِِّّْٖٕٕٜٜٖٜٜٖٕٖٟٝٔٚٙٙٙٙٚٔٗٙ  reason: not valid java name and contains not printable characters */
        private static int m2703(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 385326353;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍٍٍَََُِّْٕٕٜٜٖٟٖٛٝٞٞٗٙٙٙٞٛٓٙ٘ٞٓٔٚٞٓٚٞ  reason: not valid java name and contains not printable characters */
        private static String m2704(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5604));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4435));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58870));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i2 = message.what;
            if (i2 == 1000) {
                Date date = new Date(System.currentTimeMillis());
                String format = LockScreenActivity.this.f3844c.format(date);
                String format2 = LockScreenActivity.this.f3845d.format(date);
                LockScreenActivity.this.f3847f.setText(format);
                LockScreenActivity.this.f3848g.setText(format2);
            } else if (i2 == 2000) {
                LockScreenActivity.this.c();
            } else if (i2 == 3000) {
                LockScreenActivity.this.finish();
                LockScreenActivity.this.overridePendingTransition(0, m2703(1846546698));
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        /* renamed from: ًًٌٌٍٍََََُُِِّّْٖٜٖٕٕٜٕٖٓٗٔٛٚٙٞ٘ٝٗ٘٘ٓٓٞ  reason: not valid java name and contains not printable characters */
        private static String m2705(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51177));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33286));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18236));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍَِّّّّْْْْْْٕٖٕٖٖٕٖٕٔ٘ٞٔٛٔٗٗٝٗٝٗٚٓ  reason: not valid java name and contains not printable characters */
        private static int m2706(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 363312604;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            LockScreenActivity.this.q.setVisibility(8);
            LockScreenActivity.this.q.startAnimation(LockScreenActivity.this.a(1.0f, (float) CropImageView.DEFAULT_ASPECT_RATIO));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends TimerTask {
        c() {
        }

        /* renamed from: ًًٍَُُِِّْْْْْٕٕٟٖٖ٘ٚٔٛٝٞٓٙٓٛٓ٘ٙٙٙٞٓٗٓٓٙ  reason: not valid java name and contains not printable characters */
        private static String m2707(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27401));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17349));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 41295));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََُِِِّّْْْْٖٜٜٖٕٜ٘ٚٓٞٞٗٛ٘ٞٝٚٛٓٞٛٔٓ  reason: not valid java name and contains not printable characters */
        private static int m2708(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1302216527;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LockScreenActivity.this.f3846e.sendMessage(LockScreenActivity.this.f3846e.obtainMessage(1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends TimerTask {
        d() {
        }

        /* renamed from: ًٌٌٍٍٍَُُُُِِّْٟٖٟٜٕٜٟٜٖٜٖٜٜٟ٘ٙٗٛ٘ٞٓٔٙٓٞ  reason: not valid java name and contains not printable characters */
        private static int m2709(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1181008333;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍُِّّْْْْْٜٟٖٕٕٟٜ٘ٓٝٙٔٞٛٔٛٞ٘٘ٓٗٚٞٚٚٙٓ  reason: not valid java name and contains not printable characters */
        private static String m2710(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10374));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58223));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35100));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LockScreenActivity.this.f3846e.sendMessage(LockScreenActivity.this.f3846e.obtainMessage(2000));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements d.a<JSONObject> {
        e() {
        }

        /* renamed from: ًًٌٌٌٍُُِِّّّّْْْٕٜٜٖٖٕٕٕٕٔ٘ٞٞٓٝٝٓٓٓٙٛٚٚ  reason: not valid java name and contains not printable characters */
        private static int m2711(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-815826122);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍَََِِّّّّْْٖٖٖٖٟٖٟٟٖٔ٘ٝ٘ٝٞٞٓٗٚٓ  reason: not valid java name and contains not printable characters */
        private static String m2712(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18172));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 2734));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30364));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(JSONObject jSONObject) {
            LockScreenActivity.this.a(jSONObject, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements d.c<JSONObject> {
        f() {
        }

        /* renamed from: ًٌٌٍٍٍٍٍَََُِّْْٜٖٖٜٕٖٕٖٟٜٖٖٕٔ٘ٞٓٛٗٚٞٓٓٙ  reason: not valid java name and contains not printable characters */
        private static String m2713(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 11449));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50277));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28708));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًََُُِِِْْْْٕٟٜٕٜٟٕٖٜٟٖٟٚٔٛٛٙ٘ٚٝٛٙٔٗٙٓ  reason: not valid java name and contains not printable characters */
        private static int m2714(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 183920199;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(JSONObject jSONObject) {
            LockScreenActivity.this.a(jSONObject, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements d.b {
        g() {
        }

        /* renamed from: ًًًًًٍٍٍٍَََُُُِّّّْٜٖٜٕٟٕٖ٘ٙٚ٘ٞ٘ٚٗ٘ٗٓٔٚ  reason: not valid java name and contains not printable characters */
        private static String m2715(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15856));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59942));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11735));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍََُُّّْْْٖٕٟٖٜٜ٘ٛٞٗٔٝٝٗٝ٘ٙٓٛٙ٘٘ٔٙٙٗ  reason: not valid java name and contains not printable characters */
        private static int m2716(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1412843939;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends l<Bitmap> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a extends c.d {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Bitmap f3861e;

            a(Bitmap bitmap) {
                this.f3861e = bitmap;
            }

            /* renamed from: ًٌٌٌٍٍَِِّّْْٕٟٖٜٜٟٟٛٔٙٛٓٗٝٔٗٛٓٗ٘ٔٝٓٝٝٔٚ  reason: not valid java name and contains not printable characters */
            private static int m2719(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-568891217);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٍَََُُُِِِّّّْْْٕٖٟٕٕٚٝٚٞٔٛٙٓٞٙٔ٘ٓ٘ٙ  reason: not valid java name and contains not printable characters */
            private static String m2720(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 43959));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 55771));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8170));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                LockScreenActivity.this.o.setImageBitmap(this.f3861e);
            }
        }

        h() {
        }

        /* renamed from: ًًٌٌٌٌٌٌِِّّّّٟٖٟٜٕٟٜٜٝٓ٘ٞٞٝٛٙٙٞٙ٘ٙٙٚٙٞٞ  reason: not valid java name and contains not printable characters */
        private static String m2717(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43349));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50051));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57177));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌََُُّّّْٜٜٟٖٕٟٓٔٗٗٝٛٓٚٚٞٝٞٗٔٛٙٔ٘ٔٞٗٓ  reason: not valid java name and contains not printable characters */
        private static int m2718(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1300925064);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.b.a.u.k.n
        public /* bridge */ /* synthetic */ void a(@g0 Object obj, @h0 d.b.a.u.l.f fVar) {
            a((Bitmap) obj, (d.b.a.u.l.f<? super Bitmap>) fVar);
        }

        public void a(@g0 Bitmap bitmap, @h0 d.b.a.u.l.f<? super Bitmap> fVar) {
            d.e.a.a.c.b().a(new a(com.duoduo.util.u0.b.a(bitmap, 65)));
        }

        @Override // d.b.a.u.k.b, d.b.a.u.k.n
        public void a(@h0 Drawable drawable) {
            super.a(drawable);
            LockScreenActivity.this.o.setImageResource(m2718(124812239));
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class i {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3863a = new int[j.values().length];

        static {
            try {
                f3863a[j.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3863a[j.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3863a[j.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3863a[j.PREPARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }

        /* renamed from: ٍَََِِِِّّْٜٜٜٟٜٕٞٗٝٓٚٝٔٔ٘ٛٝ٘٘ٙٛٛٝٙٗٙٓ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m2721(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 914));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11780));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45375));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍَُُِّّّْٕٖٕٜٕٞٚٗٓ٘ٛٔٗٚٞٛٝٔٔٝٛٞٔٚٞٞٞ  reason: not valid java name and contains not printable characters */
        private static int m2722(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1134914034);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    static {
        StubApp.interface11(4895);
    }

    /* renamed from: ًٌٌٍٍٍٍََُّّٕٟٜٜٕٙٓٔٓٔ٘ٓٙٔٛٛٗٙٔٝٔٔٙٚٔ٘ٓٞ  reason: not valid java name and contains not printable characters */
    private static int m2701(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1743728020;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍََِِِّّّْٜٜٟٕٟٕٖٝٚٝٔٗٛٗٝٙٓٞٓٙٔٛٚ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static String m2702(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29086));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37637));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13366));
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
        switch (view.getId()) {
            case R.id.lock_screen_fav /* 2131296899 */:
                if (q.k().f8059c != null) {
                    r rVar = this.t;
                    if (rVar == null || rVar.f3687a <= 0) {
                        n0.a(k0.b(m2701(-342124570)));
                        return;
                    } else if (!d.e.b.g.d.c().c(this.t.f3687a)) {
                        r rVar2 = this.t;
                        String valueOf = String.valueOf(d.e.b.a.CUR_SRC_TYPE);
                        String intern = m2702("燒鍪㑕ﾔ燍鍦㑄ﾚ燻鍫㑷ﾜ燪鍬㑀ﾖ燪鍼").intern();
                        d.e.d.u0.c.a(rVar2, valueOf, intern, intern);
                        this.n.setImageResource(m2701(-342059054));
                        return;
                    } else {
                        d.e.d.u0.c.c(this.t.f3687a);
                        this.n.setImageResource(m2701(-342059055));
                        return;
                    }
                } else if (this.q.getVisibility() != 0) {
                    this.q.setVisibility(0);
                    this.q.startAnimation(a(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
                    this.q.postDelayed(new b(), 3000L);
                    return;
                } else {
                    return;
                }
            case R.id.lock_screen_iv_bg /* 2131296900 */:
            case R.id.lock_screen_lrc /* 2131296901 */:
            default:
                return;
            case R.id.lock_screen_mode /* 2131296902 */:
                f();
                return;
            case R.id.lock_screen_next /* 2131296903 */:
                com.duoduo.media.e.x().s();
                return;
            case R.id.lock_screen_play /* 2131296904 */:
                com.duoduo.media.e.x().v();
                return;
            case R.id.lock_screen_pre /* 2131296905 */:
                com.duoduo.media.e.x().w();
                return;
        }
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        this.f3846e.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @i.b.a.j(threadMode = o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        int i2 = i.f3863a[fVar.f7831b.ordinal()];
        if (i2 != 1) {
            int i3 = m2701(-342059047);
            if (i2 == 2 || i2 == 3) {
                this.m.setImageResource(i3);
            } else if (i2 == 4) {
                this.m.setImageResource(i3);
                a(com.duoduo.media.e.x().m());
            }
        } else {
            this.m.setImageResource(m2701(-342059048));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        return i2 == 4 || i2 == 82 || super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        a();
        a(com.duoduo.media.e.x().m());
        i.b.a.c.e().e(this);
        this.u.start();
        e();
        d();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        i.b.a.c.e().g(this);
        Timer timer = this.r;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.s;
        if (timer2 != null) {
            timer2.cancel();
        }
        AnimationDrawable animationDrawable = this.u;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }

    private void b() {
        this.o = (ImageView) findViewById(R.id.lock_screen);
        this.f3847f = (TextView) findViewById(R.id.lock_screen_tv_time);
        this.f3848g = (TextView) findViewById(R.id.lock_screen_tv_date);
        this.f3849h = (TextView) findViewById(R.id.lock_screen_tv_title);
        this.f3850i = (TextView) findViewById(R.id.lock_screen_tv_artist);
        this.l = (LrcView) findViewById(R.id.lock_screen_lrc);
        this.f3851j = (ImageView) findViewById(R.id.lock_screen_iv_bg);
        this.f3852k = (ImageView) findViewById(R.id.lock_screen_slider);
        this.m = (ImageView) findViewById(R.id.lock_screen_play);
        this.n = (ImageView) findViewById(R.id.lock_screen_fav);
        this.q = (TextView) findViewById(R.id.tv_fav_tips);
        this.p = (ImageView) findViewById(R.id.lock_screen_mode);
        this.p.setOnClickListener(this);
        this.f3852k.setImageResource(m2701(-342059045));
        this.u = (AnimationDrawable) this.f3852k.getDrawable();
        ((LockSlideCloseLayout) findViewById(R.id.lock_screen_slide_layout)).setMainHandler(this.f3846e);
        if (com.duoduo.media.e.x().q()) {
            this.m.setImageResource(m2701(-342059048));
        }
        findViewById(R.id.lock_screen_pre).setOnClickListener(this);
        findViewById(R.id.lock_screen_next).setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        LrcView lrcView = this.l;
        if (lrcView == null || !lrcView.a()) {
            d.e.b.g.f b2 = d.e.b.g.f.b();
            String intern = m2702("燒鍼㑄ﾖ燽").intern();
            int a2 = b2.a(intern, m2702("燗鍶㑳ﾑ燿鍧㑚ﾚ").intern(), 1);
            int a3 = d.e.b.g.f.b().a(intern, m2702("燓鍬㑘ﾩ燻鍷").intern(), 2704);
            if (a2 != 1 || com.duoduo.util.b.VERSION_CODE < a3) {
                this.l.setVisibility(0);
            } else {
                this.l.setVisibility(4);
            }
        } else {
            this.l.b(com.duoduo.media.e.x().k());
            this.l.setVisibility(0);
        }
    }

    private void d() {
        this.s = new Timer();
        this.s.schedule(new d(), 1000L, 100L);
    }

    private void e() {
        this.r = new Timer(true);
        this.r.schedule(new c(), 0L, 1000L);
    }

    private void f() {
        com.duoduo.media.e.x().a();
        this.p.setImageLevel(com.duoduo.media.e.x().h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AlphaAnimation a(float f2, float f3) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(f2, f3);
        alphaAnimation.setDuration(1000L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.duoduo.dj.App] */
    private void a(r rVar) {
        if (rVar != null) {
            this.t = rVar;
            c(rVar);
            this.f3849h.setText(rVar.f3688b);
            this.f3850i.setText(rVar.f3691e);
            b(rVar);
            d.b.a.c.f(App.d()).a(rVar.c()).a(this.f3851j);
            if (d.e.b.g.d.c().c(rVar.f3687a)) {
                this.n.setImageResource(m2701(-342059054));
            } else {
                this.n.setImageResource(m2701(-342059055));
            }
        }
    }

    private void c(r rVar) {
        int i2;
        int i3;
        if (rVar == null || (i2 = rVar.f3687a) < 0 || (i3 = rVar.u) == -2 || i3 == -1) {
            a((JSONObject) null, 0);
        } else {
            k.a().a(d.e.b.c.f(i2), (d.a<JSONObject>) new e(), false, true, (d.c<JSONObject>) new f(), (d.b) new g());
        }
    }

    private void a() {
        this.p.setImageLevel(com.duoduo.media.e.x().h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, int i2) {
        if (jSONObject == null || jSONObject.optInt(m2702("燌鍠㑂ﾼ燱鍡㑓").intern()) != 304) {
            if (jSONObject != null) {
                String intern = m2702("燒鍼㑄ﾖ燽").intern();
                if (jSONObject.has(intern)) {
                    this.l.a(jSONObject.optString(intern));
                    return;
                }
            }
            this.l.a("");
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, com.duoduo.dj.App] */
    private void b(r rVar) {
        if (k0.e(rVar.c())) {
            this.o.setImageResource(m2701(-342059229));
        } else if (Build.VERSION.SDK_INT >= 21) {
            d.b.a.c.f(App.d()).d().a(rVar.c()).b((d.b.a.k<Bitmap>) new h());
        }
    }
}
