package com.duoduo.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes.dex */
public class PullToRefreshListView extends ListView {
    private static final float B = 1.7f;
    private static final int C = 700;
    private static final int D = 100;
    private static final float E = 1.4f;
    private static final int F = 250;
    private static int G;

    /* renamed from: a  reason: collision with root package name */
    private boolean f4540a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4541b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4542c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4543d;

    /* renamed from: e  reason: collision with root package name */
    private String f4544e;

    /* renamed from: f  reason: collision with root package name */
    private String f4545f;

    /* renamed from: g  reason: collision with root package name */
    private String f4546g;

    /* renamed from: h  reason: collision with root package name */
    private String f4547h;

    /* renamed from: j  reason: collision with root package name */
    private float f4549j;

    /* renamed from: k  reason: collision with root package name */
    private int f4550k;
    private boolean l;
    private g n;
    private LinearLayout o;
    private RelativeLayout p;
    private RotateAnimation q;
    private RotateAnimation r;
    private ImageView s;
    private ProgressBar t;
    private TextView u;
    private TextView v;
    private AdapterView.OnItemClickListener w;
    private AdapterView.OnItemLongClickListener x;
    private c y;
    private float z;

    /* renamed from: i  reason: collision with root package name */
    private SimpleDateFormat f4548i = new SimpleDateFormat(m3624("谣ᦹ兊ﾲ谊᧽儭ﾷ豽ᦰ儈").intern());
    private long m = -1;
    private final int A = 5;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4551a = new int[g.values().length];

        static {
            try {
                f4551a[g.RELEASE_TO_REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4551a[g.PULL_TO_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4551a[g.REFRESHING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }

        /* renamed from: ًًًًٌٌٍَََُِِِّّْْْْْْٖٜٕٖٜٟٞٛٔٝٝٓٛٝٚٚ٘٘  reason: not valid java name and contains not printable characters */
        private static String m3625(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 59465));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29657));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53413));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌَََََُُُِِِْْٟٟٜٜٜٖٞٝٛٚٔٛٛٚٞٞٚٞٓٙٙٙٔٞ٘  reason: not valid java name and contains not printable characters */
        private static int m3626(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 416160985;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Animation.AnimationListener {

        /* renamed from: a  reason: collision with root package name */
        private int f4552a;

        /* renamed from: b  reason: collision with root package name */
        private int f4553b;

        /* renamed from: c  reason: collision with root package name */
        private g f4554c;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            /* renamed from: ًٍَََِِّّْٜٟٖٜٖٟٟٖٜٟٖٜٟٜٔٗٚ٘٘ٞٓٗٚ٘ٓٔٔٝٗٔ  reason: not valid java name and contains not printable characters */
            private static String m3629(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 60608));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 51717));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 58502));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًٌٌٌٍٍٍََََُُِِّْْْٜٖٜٜٜٟٕٛٗٝٚٙٝٚٞٔٗٛ  reason: not valid java name and contains not printable characters */
            private static int m3630(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 582560679;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                PullToRefreshListView.this.f();
            }
        }

        public b(int i2) {
            this.f4553b = i2;
        }

        /* renamed from: ًًًًٌٌٍََََُُِِّّّْٕٜٟٟٜٟٓٛٗٓٙٝٚٙ٘ٝٚٓٔٚٝ  reason: not valid java name and contains not printable characters */
        private static int m3627(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1532002144;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍٍُّْْٜٟٜٜٖٛ٘ٛ٘ٔٗٙٙٓٗٚٙٔٝٔٓٔٗٚ٘ٝٗٝٗٔ  reason: not valid java name and contains not printable characters */
        private static String m3628(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29720));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 4869));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3811));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            PullToRefreshListView.this.b(this.f4554c == g.REFRESHING ? 0 : (-PullToRefreshListView.G) - PullToRefreshListView.this.o.getTop());
            PullToRefreshListView.this.setSelection(0);
            ViewGroup.LayoutParams layoutParams = PullToRefreshListView.this.getLayoutParams();
            layoutParams.height = this.f4552a;
            PullToRefreshListView.this.setLayoutParams(layoutParams);
            if (PullToRefreshListView.this.f4540a) {
                PullToRefreshListView.this.setVerticalScrollBarEnabled(true);
            }
            if (PullToRefreshListView.this.f4541b) {
                PullToRefreshListView.this.f4541b = false;
                PullToRefreshListView.this.postDelayed(new a(), 100L);
            } else if (this.f4554c != g.REFRESHING) {
                PullToRefreshListView.this.a(g.PULL_TO_REFRESH);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f4554c = PullToRefreshListView.this.n;
            ViewGroup.LayoutParams layoutParams = PullToRefreshListView.this.getLayoutParams();
            this.f4552a = layoutParams.height;
            layoutParams.height = PullToRefreshListView.this.getHeight() - this.f4553b;
            PullToRefreshListView.this.setLayoutParams(layoutParams);
            if (PullToRefreshListView.this.f4540a) {
                PullToRefreshListView.this.setVerticalScrollBarEnabled(false);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        /* renamed from: ًًًٌٌٍَََُُُُِِّْْْْْٕٜٟٜٖٜٖٙٛٚ٘ٔٚٔٗٙٙٚٛ  reason: not valid java name and contains not printable characters */
        private static String m3631(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 54873));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25117));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56624));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍََُِّّْٖٜٖٖٕٖٔٓٝٛٚٗٗٗٛٛٙٗٚٔٚٙ٘ٞٔٝ  reason: not valid java name and contains not printable characters */
        private static int m3632(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-772007249);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements ViewTreeObserver.OnGlobalLayoutListener {
        private d() {
        }

        /* renamed from: ًًًٌٌٌٍٍََُُِِِْٜٜٖٖٜٜٕٖٟٖٚٞٓٔٝٝٛٛٔٔٛٓٓٞ  reason: not valid java name and contains not printable characters */
        private static int m3633(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-102239651);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍَُُِِِِْٜٜٜٟٖٕٗٓٝٚ٘ٙ٘ٚ٘٘ٓٛٚٗٗٗٞٚ  reason: not valid java name and contains not printable characters */
        private static String m3634(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2812));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29309));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 55339));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int height = PullToRefreshListView.this.p.getHeight();
            if (height > 0) {
                int unused = PullToRefreshListView.G = height;
                if (PullToRefreshListView.G > 0 && PullToRefreshListView.this.n != g.REFRESHING) {
                    PullToRefreshListView.this.b(-PullToRefreshListView.G);
                    PullToRefreshListView.this.requestLayout();
                }
            }
            PullToRefreshListView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }

        /* synthetic */ d(PullToRefreshListView pullToRefreshListView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements AdapterView.OnItemClickListener {
        private e() {
        }

        /* renamed from: ًًٌٍٍٍََُُِِْْْٟٜٕٕٕٟٝٛ٘ٞٗٙٙٛٞٔٝٗٚ٘ٓ٘ٗ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m3635(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65530));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48424));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58105));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍَُُُِّّْْٖٜٜٖٙٛٛٚٓٗٓٙٚٞٛٗٛٙ٘ٝٝٔ٘ٗٞٙ  reason: not valid java name and contains not printable characters */
        private static int m3636(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1590592996);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            PullToRefreshListView.this.l = false;
            if (PullToRefreshListView.this.w != null && PullToRefreshListView.this.n == g.PULL_TO_REFRESH) {
                PullToRefreshListView.this.w.onItemClick(adapterView, view, i2 - PullToRefreshListView.this.getHeaderViewsCount(), j2);
            }
        }

        /* synthetic */ e(PullToRefreshListView pullToRefreshListView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements AdapterView.OnItemLongClickListener {
        private f() {
        }

        /* renamed from: ًًٌٍٍََََُِِِّْٟٕٖٜٟٟٖٚٚٛ٘ٝٛٚٔٔٝٝٚٙٙٞٓٙٙ  reason: not valid java name and contains not printable characters */
        private static String m3637(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 34403));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58441));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26389));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌَُُّّّّْٖٟٕٞٚٝٗٓ٘ٙٝٔٞٙٓٓٞٞٓٙٞٞٛٗٞٗٗ  reason: not valid java name and contains not printable characters */
        private static int m3638(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1871295023;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            PullToRefreshListView.this.l = false;
            if (PullToRefreshListView.this.x == null || PullToRefreshListView.this.n != g.PULL_TO_REFRESH) {
                return false;
            }
            return PullToRefreshListView.this.x.onItemLongClick(adapterView, view, i2 - PullToRefreshListView.this.getHeaderViewsCount(), j2);
        }

        /* synthetic */ f(PullToRefreshListView pullToRefreshListView, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum g {
        PULL_TO_REFRESH,
        RELEASE_TO_REFRESH,
        REFRESHING;

        /* renamed from: ًٌََُُِّْْْٖٟٖٟٟٜٛٝٓٔٗٔٔٛٞٝٞٓٝٚٚٔٞٓٛٗ٘ٗٞ  reason: not valid java name and contains not printable characters */
        private static String m3639(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 29360));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47194));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19008));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌََََُِِّّّّْْْْْٟٖٜٕٟ٘ٔٝ٘ٞٝٔٝٓٚٞٚٚ  reason: not valid java name and contains not printable characters */
        private static int m3640(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1609699886;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    public PullToRefreshListView(Context context) {
        super(context);
        e();
    }

    /* renamed from: ًٌٍََُِِِّْْٜٜٕٟٜٖٖٖٖٜٖٖٖٞٙ٘ٛ٘ٙٙٝٚٛٓٓٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m3623(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1579244464);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍََُُّّْٖٜٟٖٟٜٕٟٕٖٖٟٖ٘ٗٙٓٓٝٛ٘ٓٝٚٓٙٚ  reason: not valid java name and contains not printable characters */
    private static String m3624(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35911));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6621));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20837));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.View
    protected void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (!this.l) {
            if (G > 0 && this.n != g.REFRESHING) {
                b(-G);
            }
            this.l = true;
        }
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f4542c && (this.n == g.REFRESHING || (getAnimation() != null && !getAnimation().hasEnded()))) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (getFirstVisiblePosition() == 0) {
                this.f4549j = motionEvent.getY();
            } else {
                this.f4549j = -1.0f;
            }
            this.z = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2 && this.f4549j != -1.0f && getFirstVisiblePosition() == 0 && Math.abs(this.z - motionEvent.getY()) > 5.0f) {
                float y = motionEvent.getY();
                float f2 = y - this.f4549j;
                if (f2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                    f2 /= B;
                }
                this.f4549j = y;
                int max = Math.max(Math.round(this.f4550k + f2), -this.p.getHeight());
                if (!(max == this.f4550k || this.n == g.REFRESHING)) {
                    b(max);
                    if (this.n == g.PULL_TO_REFRESH && this.f4550k > 0) {
                        a(g.RELEASE_TO_REFRESH);
                        this.s.clearAnimation();
                        this.s.startAnimation(this.q);
                    } else if (this.n == g.RELEASE_TO_REFRESH && this.f4550k < 0) {
                        a(g.PULL_TO_REFRESH);
                        this.s.clearAnimation();
                        this.s.startAnimation(this.r);
                    }
                }
            }
        } else if (this.f4549j != -1.0f && (this.n == g.RELEASE_TO_REFRESH || getFirstVisiblePosition() == 0)) {
            int i2 = a.f4551a[this.n.ordinal()];
            if (i2 == 1) {
                a(g.REFRESHING);
                d();
            } else if (i2 == 2) {
                f();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setLastUpdatedDateFormat(SimpleDateFormat simpleDateFormat) {
        this.f4548i = simpleDateFormat;
    }

    public void setLockScrollWhileRefreshing(boolean z) {
        this.f4542c = z;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.w = onItemClickListener;
    }

    @Override // android.widget.AdapterView
    public void setOnItemLongClickListener(AdapterView.OnItemLongClickListener onItemLongClickListener) {
        this.x = onItemLongClickListener;
    }

    public void setOnRefreshListener(c cVar) {
        this.y = cVar;
    }

    public void setRefreshing() {
        this.n = g.REFRESHING;
        scrollTo(0, 0);
        g();
        b(0);
    }

    public void setShowLastUpdatedText(boolean z) {
        this.f4543d = z;
        if (!z) {
            this.v.setVisibility(8);
        }
    }

    public void setTextPullToRefresh(String str) {
        this.f4544e = str;
        if (this.n == g.PULL_TO_REFRESH) {
            this.u.setText(str);
        }
    }

    public void setTextRefreshing(String str) {
        this.f4546g = str;
        if (this.n == g.REFRESHING) {
            this.u.setText(str);
        }
    }

    public void setTextReleaseToRefresh(String str) {
        this.f4545f = str;
        if (this.n == g.RELEASE_TO_REFRESH) {
            this.u.setText(str);
        }
    }

    private void d() {
        int i2;
        if (this.n == g.REFRESHING) {
            i2 = this.p.getHeight() - this.o.getHeight();
        } else {
            i2 = ((-this.o.getHeight()) - this.o.getTop()) + getPaddingTop();
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0, CropImageView.DEFAULT_ASPECT_RATIO, 0, CropImageView.DEFAULT_ASPECT_RATIO, 0, CropImageView.DEFAULT_ASPECT_RATIO, 0, i2);
        translateAnimation.setDuration(700L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillAfter(false);
        translateAnimation.setFillBefore(true);
        translateAnimation.setInterpolator(new OvershootInterpolator(E));
        translateAnimation.setAnimationListener(new b(i2));
        startAnimation(translateAnimation);
    }

    private void e() {
        setVerticalFadingEdgeEnabled(false);
        this.o = (LinearLayout) LayoutInflater.from(getContext()).inflate(m3623(794579283), (ViewGroup) null);
        this.p = (RelativeLayout) this.o.findViewById(R.id.ptr_id_header);
        this.u = (TextView) this.p.findViewById(R.id.ptr_id_text);
        this.v = (TextView) this.p.findViewById(R.id.ptr_id_last_updated);
        this.s = (ImageView) this.p.findViewById(R.id.ptr_id_image);
        this.t = (ProgressBar) this.p.findViewById(R.id.ptr_id_spinner);
        this.f4544e = getContext().getString(m3623(794776181));
        this.f4545f = getContext().getString(m3623(794776183));
        this.f4546g = getContext().getString(m3623(794776182));
        this.f4547h = getContext().getString(m3623(794776180));
        this.q = new RotateAnimation(CropImageView.DEFAULT_ASPECT_RATIO, -180.0f, 1, 0.5f, 1, 0.5f);
        this.q.setInterpolator(new LinearInterpolator());
        this.q.setDuration(250L);
        this.q.setFillAfter(true);
        this.r = new RotateAnimation(-180.0f, CropImageView.DEFAULT_ASPECT_RATIO, 1, 0.5f, 1, 0.5f);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.setDuration(250L);
        this.r.setFillAfter(true);
        addHeaderView(this.o);
        a(g.PULL_TO_REFRESH);
        this.f4540a = isVerticalScrollBarEnabled();
        this.p.getViewTreeObserver().addOnGlobalLayoutListener(new d(this, null));
        super.setOnItemClickListener(new e(this, null));
        super.setOnItemLongClickListener(new f(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (getFirstVisiblePosition() > 0) {
            b(-this.p.getHeight());
            a(g.PULL_TO_REFRESH);
        } else if (getAnimation() == null || getAnimation().hasEnded()) {
            d();
        } else {
            this.f4541b = true;
        }
    }

    private void g() {
        this.t.setVisibility(0);
        this.s.clearAnimation();
        this.s.setVisibility(4);
        this.u.setText(this.f4546g);
    }

    public void b() {
        this.n = g.PULL_TO_REFRESH;
        f();
        this.m = System.currentTimeMillis();
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        this.f4550k = i2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
        marginLayoutParams.setMargins(0, Math.round(i2), 0, 0);
        this.p.setLayoutParams(marginLayoutParams);
    }

    public boolean a() {
        return this.n == g.REFRESHING;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar) {
        this.n = gVar;
        int i2 = a.f4551a[gVar.ordinal()];
        if (i2 == 1) {
            this.t.setVisibility(4);
            this.s.setVisibility(0);
            this.u.setText(this.f4545f);
        } else if (i2 == 2) {
            this.t.setVisibility(4);
            this.s.setVisibility(0);
            this.u.setText(this.f4544e);
            if (this.f4543d && this.m != -1) {
                this.v.setVisibility(0);
                this.v.setText(String.format(this.f4547h, this.f4548i.format(new Date(this.m))));
            }
        } else if (i2 == 3) {
            g();
            this.m = System.currentTimeMillis();
            c cVar = this.y;
            if (cVar == null) {
                a(g.PULL_TO_REFRESH);
            } else {
                cVar.a();
            }
        }
    }

    public PullToRefreshListView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        e();
    }
}
