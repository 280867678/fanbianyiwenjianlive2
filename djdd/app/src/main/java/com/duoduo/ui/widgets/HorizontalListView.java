package com.duoduo.ui.widgets;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.support.v4.view.b0;
import android.support.v4.widget.i;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.Scroller;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public class HorizontalListView extends AdapterView<ListAdapter> {
    private static final int G = -1;
    private static final int H = 0;
    private static final float I = 30.0f;
    private static final float J = 0.009f;
    private static final String K = "BUNDLE_ID_CURRENT_X";
    private static final String L = "BUNDLE_ID_PARENT_STATE";
    private ViewPager C;
    private View.OnClickListener D;

    /* renamed from: c  reason: collision with root package name */
    private GestureDetector f4512c;

    /* renamed from: d  reason: collision with root package name */
    private int f4513d;

    /* renamed from: e  reason: collision with root package name */
    protected ListAdapter f4514e;
    protected int l;
    protected int m;
    private int p;
    private int q;
    private int r;
    private i x;
    private i y;
    private int z;

    /* renamed from: a  reason: collision with root package name */
    protected Scroller f4510a = new Scroller(getContext());

    /* renamed from: b  reason: collision with root package name */
    private final d f4511b = new d(this, null);

    /* renamed from: f  reason: collision with root package name */
    private List<Queue<View>> f4515f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private boolean f4516g = false;

    /* renamed from: h  reason: collision with root package name */
    private Rect f4517h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    private View f4518i = null;

    /* renamed from: j  reason: collision with root package name */
    private int f4519j = 0;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f4520k = null;
    private Integer n = null;
    private int o = m3591(1019002044);
    private h s = null;
    private int t = 0;
    private boolean u = false;
    private g v = null;
    private g.a w = g.a.SCROLL_STATE_IDLE;
    private boolean A = false;
    private boolean B = false;
    private DataSetObserver E = new b();
    private Runnable F = new c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnTouchListener {
        a() {
        }

        /* renamed from: ًًٌٍٍَََُُّّّْٟٕٜٖٜٖٟٕٟٟٙٚٛٙ٘ٓٓٛٔٗٙٛ٘ٚٗٗ  reason: not valid java name and contains not printable characters */
        private static String m3593(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28493));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11697));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24746));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍََُُِِّّّْْٟٕٜٕٚٙٔٓٞٞٙٝٛٚٝ٘ٚٔٙ٘ٞٚٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m3594(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1153384529);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return HorizontalListView.this.f4512c.onTouchEvent(motionEvent);
        }
    }

    /* loaded from: classes.dex */
    class b extends DataSetObserver {
        b() {
        }

        /* renamed from: ًًًًًًًٌََََُِّْْٜٜٖٕٕٕٜٕٖٚ٘ٗٔٗٚٙٞٞٙٞٗٛٔ  reason: not valid java name and contains not printable characters */
        private static String m3595(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57784));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38555));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 65051));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍََِِِِِِِِّْٕٟٖٖٖٖٜٖٖٖٛٞٛٝٔ٘ٛٗٓٚٛ٘ٝٗ  reason: not valid java name and contains not printable characters */
        private static int m3596(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 674002768;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            HorizontalListView.this.f4516g = true;
            HorizontalListView.this.u = false;
            HorizontalListView.this.m();
            HorizontalListView.this.invalidate();
            HorizontalListView.this.requestLayout();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            HorizontalListView.this.u = false;
            HorizontalListView.this.m();
            HorizontalListView.this.l();
            HorizontalListView.this.invalidate();
            HorizontalListView.this.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        /* renamed from: ًًًٌٌٍََُِِّْْٜٖٟٖٕٖٟٜٟٙٞٛٚٛٛٓٛٛٓٚٔٙٓ٘ٞ٘  reason: not valid java name and contains not printable characters */
        private static int m3597(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-89115514);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَََُِٜٖٜٖٜٟٟٖٜٟٟٕٕٝٚٙٞ٘ٔٙٙٚ٘ٞٞٚٙٓٙ  reason: not valid java name and contains not printable characters */
        private static String m3598(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14957));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 58018));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 14437));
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
            HorizontalListView.this.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    private class d extends GestureDetector.SimpleOnGestureListener {
        private d() {
        }

        /* renamed from: ًٌَُِِِّّْْْٖٖٕٜٟٖٕٕٟٖٕٖٕٜٔٓٗٔ٘ٙٛٛٝٞٔٛٚٗ  reason: not valid java name and contains not printable characters */
        private static String m3599(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26062));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29277));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60746));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍَََُّّٕٕٕٜٟٕٕٗٝٚٗ٘ٓٞٝ٘ٗ٘ٝٞٞٝٔٛٛٓٛٛٓ٘  reason: not valid java name and contains not printable characters */
        private static int m3600(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-244804472);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return HorizontalListView.this.a(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            return HorizontalListView.this.a(motionEvent, motionEvent2, f2, f3);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            HorizontalListView.this.m();
            int c2 = HorizontalListView.this.c((int) motionEvent.getX(), (int) motionEvent.getY());
            if (c2 >= 0 && !HorizontalListView.this.A) {
                View childAt = HorizontalListView.this.getChildAt(c2);
                AdapterView.OnItemLongClickListener onItemLongClickListener = HorizontalListView.this.getOnItemLongClickListener();
                if (onItemLongClickListener != null) {
                    int i2 = HorizontalListView.this.p + c2;
                    HorizontalListView horizontalListView = HorizontalListView.this;
                    if (onItemLongClickListener.onItemLongClick(horizontalListView, childAt, i2, horizontalListView.f4514e.getItemId(i2))) {
                        HorizontalListView.this.performHapticFeedback(0);
                    }
                }
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            HorizontalListView.this.a((Boolean) true);
            HorizontalListView.this.a(g.a.SCROLL_STATE_TOUCH_SCROLL);
            HorizontalListView.this.m();
            HorizontalListView horizontalListView = HorizontalListView.this;
            horizontalListView.m += (int) f2;
            horizontalListView.j(Math.round(f2));
            HorizontalListView.this.requestLayout();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            HorizontalListView.this.m();
            AdapterView.OnItemClickListener onItemClickListener = HorizontalListView.this.getOnItemClickListener();
            int c2 = HorizontalListView.this.c((int) motionEvent.getX(), (int) motionEvent.getY());
            if (c2 >= 0 && !HorizontalListView.this.A) {
                View childAt = HorizontalListView.this.getChildAt(c2);
                int i2 = HorizontalListView.this.p + c2;
                if (onItemClickListener != null) {
                    HorizontalListView horizontalListView = HorizontalListView.this;
                    onItemClickListener.onItemClick(horizontalListView, childAt, i2, horizontalListView.f4514e.getItemId(i2));
                    return true;
                }
            }
            if (HorizontalListView.this.D == null || HorizontalListView.this.A) {
                return false;
            }
            HorizontalListView.this.D.onClick(HorizontalListView.this);
            return false;
        }

        /* synthetic */ d(HorizontalListView horizontalListView, a aVar) {
            this();
        }
    }

    @TargetApi(11)
    /* loaded from: classes.dex */
    private static final class e {
        static {
            if (Build.VERSION.SDK_INT < 11) {
                throw new RuntimeException(m3602("ﾚ흦貍ﾊﾥ흪賂ﾑﾦ흺賂ﾘﾬ흺賂ﾋﾦ휮貪ﾐﾧ흫貛ﾜﾦ흣貀ﾯﾥ흻貑\uffdfﾪ흢貃ﾌﾺ휮貗ﾑﾥ흫貑ﾌ￩흽貆ﾔ￩흧貑\uffdf\ufff7휳賂ￎ\ufff8휯").intern());
            }
        }

        private e() {
        }

        public static void a(Scroller scroller, float f2) {
            if (scroller != null) {
                scroller.setFriction(f2);
            }
        }

        /* renamed from: ًًًٍٍَُِِِِّّّْْٜٕٟٕٕٜٛٝٗ٘ٞٞٝٞٞٞٛٞٗٙ٘ٔٚٗ  reason: not valid java name and contains not printable characters */
        private static int m3601(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1018476425);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٍُِِّّّّْٜٟٕٜٖٜٖٓٗٓٔٓٙٓٙٝٝٛٝ٘ٛٔٞٝ  reason: not valid java name and contains not printable characters */
        private static String m3602(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65481));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55054));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36066));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(14)
    /* loaded from: classes.dex */
    public static final class f {
        static {
            if (Build.VERSION.SDK_INT < 14) {
                throw new RuntimeException(m3603("됿䖓\u00adﾊ됀䖟âﾑ됃䖏âﾘ됉䖏âﾋ됃䗛\u008bﾜ됉䖸°ﾚ됍䖖\u0091ﾞ됂䖟µﾖ됏䖓\u0092ﾓ됙䖈âﾜ됀䖚±ﾌ둌䖎¬ﾓ됉䖈±\uffdf됟䖟©\uffdf됅䖈â\uffc1둑䗛óￋ둍").intern());
            }
        }

        private f() {
        }

        public static float a(Scroller scroller) {
            return scroller.getCurrVelocity();
        }

        /* renamed from: ًًًًًٌٌٍٍََُِِِِّّّّْْٟٟٙ٘ٝٛٙٙٓٓٓٔٝٞٙٙٝٛ  reason: not valid java name and contains not printable characters */
        private static String m3603(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46188));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17915));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 194));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََََُُُُِّّّْْْٖٟٜٛٚٚٝٗ٘ٞٙٛٙٔٓٗٚ٘ٔٔ  reason: not valid java name and contains not printable characters */
        private static int m3604(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 674063527;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    public interface g {

        /* loaded from: classes.dex */
        public enum a {
            SCROLL_STATE_IDLE,
            SCROLL_STATE_TOUCH_SCROLL,
            SCROLL_STATE_FLING;

            /* renamed from: ًًٌٍٍٍَََُُِّٖٖٟٔٔٓٗٓ٘ٔ٘ٞٝٙ٘ٙٚٓٝ٘٘ٞٙٔ٘ٓٔ  reason: not valid java name and contains not printable characters */
            private static int m3607(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 357579702;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍٍَِِِّّّْٕٟٜٖٜٟٟٖٜٜٖٛٚٝٛٚٛٚٓٚٝٓٝٗٛٛ  reason: not valid java name and contains not printable characters */
            private static String m3608(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 8212));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 62377));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 10778));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }
        }

        /* renamed from: ًًًًٌٍٍََّّْْْٖٟٟٜٜٟٜٜٛ٘ٔٚٙٗٗٞٛٞٞٙٙٔٝٞ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m3605(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-325796341);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍََََُِٟٟٟٖٖٝ٘ٝٞٗ٘ٓٗ٘ٙٚٓٗٝٗٝٔٞٗٔٓٗٓ  reason: not valid java name and contains not printable characters */
        private static String m3606(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44516));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44544));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39079));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(a aVar);
    }

    /* loaded from: classes.dex */
    public interface h {
        /* renamed from: ًًًًٌٌٌٍٍَِِّٖٖٟٜٖٖٟٓٙٔٗٞٓٞٛٙٚٓٗ٘ٗٓٓٙٞٚٛ  reason: not valid java name and contains not printable characters */
        private static int m3609(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1907784565;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍَُِِْْٜٖٜٖٖٕٜٜٜٖٖٖٔٛٚٝٔٙٔٛ٘ٔٙٗٗٓٗٛ  reason: not valid java name and contains not printable characters */
        private static String m3610(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6446));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 62119));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 22454));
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

    public HorizontalListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.x = new i(context);
        this.y = new i(context);
        this.f4512c = new GestureDetector(context, this.f4511b);
        a();
        i();
        a(context, attributeSet);
        setWillNotDraw(false);
        if (Build.VERSION.SDK_INT >= 11) {
            e.a(this.f4510a, J);
        }
    }

    private boolean g(int i2) {
        return i2 == this.f4514e.getCount() - 1;
    }

    private void h(int i2) {
        int childCount = getChildCount();
        if (childCount > 0) {
            this.f4513d += i2;
            int i3 = this.f4513d;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                int paddingLeft = getPaddingLeft() + i3;
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
                i3 += childAt.getMeasuredWidth() + this.f4519j;
            }
        }
    }

    private void i() {
        this.p = -1;
        this.q = -1;
        this.f4513d = 0;
        this.l = 0;
        this.m = 0;
        this.o = m3591(1019002044);
        a(g.a.SCROLL_STATE_IDLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i2) {
        if (this.x != null && this.y != null) {
            int i3 = this.l + i2;
            Scroller scroller = this.f4510a;
            if (scroller != null && !scroller.isFinished()) {
                return;
            }
            if (i3 < 0) {
                this.x.a(Math.abs(i2) / g());
                if (!this.y.b()) {
                    this.y.c();
                }
            } else if (i3 > this.o) {
                this.y.a(Math.abs(i2) / g());
                if (!this.x.b()) {
                    this.x.c();
                }
            }
        }
    }

    private void k() {
        i iVar = this.x;
        if (iVar != null) {
            iVar.c();
        }
        i iVar2 = this.y;
        if (iVar2 != null) {
            iVar2.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        i();
        removeAllViewsInLayout();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        View view = this.f4518i;
        if (view != null) {
            view.setPressed(false);
            refreshDrawableState();
            this.f4518i = null;
        }
    }

    /* renamed from: ًٌٍٍٍُُٖٜٜٖٕٕٜٕٕٖٟٕٞ٘ٔٗٙٝٚٝٓٗٔٙٚٓٞٙ٘ٞٔٞٔ  reason: not valid java name and contains not printable characters */
    private static int m3591(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1394646083;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍَُُُْْٕٖٕٟٖٕٖٕٜٗٚٝٗٝٓٝٗٗٗٞٚٚٔٙ٘ٔٙٗ  reason: not valid java name and contains not printable characters */
    private static String m3592(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7615));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 646));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11117));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        b(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager = this.C;
        if (viewPager != null) {
            viewPager.requestDisallowInterceptTouchEvent(true);
        }
        return this.f4512c.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AdapterView
    public int getFirstVisiblePosition() {
        return this.p;
    }

    @Override // android.widget.AdapterView
    public int getLastVisiblePosition() {
        return this.q;
    }

    @Override // android.view.View
    protected float getLeftFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i2 = this.l;
        if (i2 == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (i2 < horizontalFadingEdgeLength) {
            return i2 / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    protected float getRightFadingEdgeStrength() {
        int horizontalFadingEdgeLength = getHorizontalFadingEdgeLength();
        int i2 = this.l;
        int i3 = this.o;
        if (i2 == i3) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        if (i3 - i2 < horizontalFadingEdgeLength) {
            return (i3 - i2) / horizontalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        return c(this.r);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewPager viewPager = this.C;
        if (viewPager != null) {
            viewPager.requestDisallowInterceptTouchEvent(true);
        }
        return this.f4512c.onTouchEvent(motionEvent);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f4514e != null) {
            invalidate();
            if (this.f4516g) {
                int i6 = this.l;
                i();
                removeAllViewsInLayout();
                this.m = i6;
                this.f4516g = false;
            }
            Integer num = this.n;
            if (num != null) {
                this.m = num.intValue();
                this.n = null;
            }
            if (this.f4510a.computeScrollOffset()) {
                this.m = this.f4510a.getCurrX();
            }
            int i7 = this.m;
            if (i7 < 0) {
                this.m = 0;
                if (this.x.b()) {
                    this.x.a((int) b());
                }
                this.f4510a.forceFinished(true);
                a(g.a.SCROLL_STATE_IDLE);
            } else {
                int i8 = this.o;
                if (i7 > i8) {
                    this.m = i8;
                    if (this.y.b()) {
                        this.y.a((int) b());
                    }
                    this.f4510a.forceFinished(true);
                    a(g.a.SCROLL_STATE_IDLE);
                }
            }
            int i9 = this.l - this.m;
            i(i9);
            b(i9);
            h(i9);
            this.l = this.m;
            if (d()) {
                onLayout(z, i2, i3, i4, i5);
            } else if (!this.f4510a.isFinished()) {
                b0.a(this, this.F);
            } else if (this.w == g.a.SCROLL_STATE_FLING) {
                a(g.a.SCROLL_STATE_IDLE);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        this.z = i3;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.n = Integer.valueOf(bundle.getInt(m3592("᷽˓⬣ﾻ\u1df3˃⬲ﾶ\u1dfb˙⬮ﾪ\u1ded˔⬨ﾱ\u1deb˙⬵").intern()));
            super.onRestoreInstanceState(bundle.getParcelable(m3592("᷽˓⬣ﾻ\u1df3˃⬲ﾶ\u1dfb˙⬽ﾾ\u1ded˃⬣ﾫᷠ˕⬹ﾾ\u1deb˃").intern()));
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable(m3592("᷽˓⬣ﾻ\u1df3˃⬲ﾶ\u1dfb˙⬽ﾾ\u1ded˃⬣ﾫᷠ˕⬹ﾾ\u1deb˃").intern(), super.onSaveInstanceState());
        bundle.putInt(m3592("᷽˓⬣ﾻ\u1df3˃⬲ﾶ\u1dfb˙⬮ﾪ\u1ded˔⬨ﾱ\u1deb˙⬵").intern(), this.l);
        return bundle;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            Scroller scroller = this.f4510a;
            if (scroller == null || scroller.isFinished()) {
                a(g.a.SCROLL_STATE_IDLE);
            }
            a((Boolean) false);
            k();
        } else if (motionEvent.getAction() == 3) {
            m();
            k();
            a((Boolean) false);
        }
        ViewPager viewPager = this.C;
        if (viewPager != null) {
            viewPager.requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDivider(Drawable drawable) {
        this.f4520k = drawable;
        if (drawable != null) {
            setDividerWidth(drawable.getIntrinsicWidth());
        } else {
            setDividerWidth(0);
        }
    }

    public void setDividerWidth(int i2) {
        this.f4519j = i2;
        requestLayout();
        invalidate();
    }

    @Override // android.widget.AdapterView, android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.D = onClickListener;
    }

    public void setOnScrollStateChangedListener(g gVar) {
        this.v = gVar;
    }

    public void setRunningOutOfDataListener(h hVar, int i2) {
        this.s = hVar;
        this.t = i2;
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i2) {
        this.r = i2;
    }

    public void setViewPager(ViewPager viewPager) {
        this.C = viewPager;
    }

    private View c(int i2) {
        int i3 = this.p;
        if (i2 < i3 || i2 > this.q) {
            return null;
        }
        return getChildAt(i2 - i3);
    }

    private View d(int i2) {
        int itemViewType = this.f4514e.getItemViewType(i2);
        if (f(itemViewType)) {
            return this.f4515f.get(itemViewType).poll();
        }
        return null;
    }

    private void e(int i2) {
        this.f4515f.clear();
        for (int i3 = 0; i3 < i2; i3++) {
            this.f4515f.add(new LinkedList());
        }
    }

    private boolean f(int i2) {
        return i2 < this.f4515f.size();
    }

    private int g() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.widget.AdapterView
    public ListAdapter getAdapter() {
        return this.f4514e;
    }

    public void setAdapter(ListAdapter listAdapter) {
        ListAdapter listAdapter2 = this.f4514e;
        if (listAdapter2 != null) {
            listAdapter2.unregisterDataSetObserver(this.E);
        }
        if (listAdapter != null) {
            this.u = false;
            this.f4514e = listAdapter;
            this.f4514e.registerDataSetObserver(this.E);
        }
        e(this.f4514e.getViewTypeCount());
        l();
    }

    private void b(View view) {
        int i2;
        ViewGroup.LayoutParams a2 = a(view);
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.z, getPaddingTop() + getPaddingBottom(), a2.height);
        int i3 = a2.width;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        } else {
            i2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(i2, childMeasureSpec);
    }

    private int f() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(int i2, int i3) {
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            getChildAt(i4).getHitRect(this.f4517h);
            if (this.f4517h.contains(i2, i3)) {
                return i4;
            }
        }
        return -1;
    }

    private View e() {
        return getChildAt(0);
    }

    private boolean d() {
        View h2;
        if (g(this.q) && (h2 = h()) != null) {
            int i2 = this.o;
            this.o = (this.l + (h2.getRight() - getPaddingLeft())) - g();
            if (this.o < 0) {
                this.o = 0;
            }
            if (this.o != i2) {
                return true;
            }
        }
        return false;
    }

    private void a() {
        setOnTouchListener(new a());
    }

    private void c() {
        ListAdapter listAdapter;
        if (this.s != null && (listAdapter = this.f4514e) != null && listAdapter.getCount() - (this.q + 1) < this.t && !this.u) {
            this.u = true;
            this.s.a();
        }
    }

    private void i(int i2) {
        View e2 = e();
        while (e2 != null && e2.getRight() + i2 <= 0) {
            this.f4513d += g(this.p) ? e2.getMeasuredWidth() : this.f4519j + e2.getMeasuredWidth();
            a(this.p, e2);
            removeViewInLayout(e2);
            this.p++;
            e2 = e();
        }
        View h2 = h();
        while (h2 != null && h2.getLeft() + i2 >= getWidth()) {
            a(this.q, h2);
            removeViewInLayout(h2);
            this.q--;
            h2 = h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Boolean bool) {
        if (this.B != bool.booleanValue()) {
            for (View view = this; view.getParent() instanceof View; view = (View) view.getParent()) {
                if ((view.getParent() instanceof ListView) || (view.getParent() instanceof ScrollView)) {
                    view.getParent().requestDisallowInterceptTouchEvent(bool.booleanValue());
                    this.B = bool.booleanValue();
                    return;
                }
            }
        }
    }

    private float b() {
        return Build.VERSION.SDK_INT >= 14 ? f.a(this.f4510a) : I;
    }

    private void b(int i2) {
        View h2 = h();
        int i3 = 0;
        b(h2 != null ? h2.getRight() : 0, i2);
        View e2 = e();
        if (e2 != null) {
            i3 = e2.getLeft();
        }
        a(i3, i2);
    }

    private View h() {
        return getChildAt(getChildCount() - 1);
    }

    private boolean j() {
        ListAdapter listAdapter = this.f4514e;
        return listAdapter != null && !listAdapter.isEmpty() && this.o > 0;
    }

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.HorizontalListView);
            Drawable drawable = obtainStyledAttributes.getDrawable(1);
            if (drawable != null) {
                setDivider(drawable);
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(3, 0);
            if (dimensionPixelSize != 0) {
                setDividerWidth(dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
        }
    }

    private void b(int i2, int i3) {
        while (i2 + i3 + this.f4519j < getWidth() && this.q + 1 < this.f4514e.getCount()) {
            this.q++;
            if (this.p < 0) {
                this.p = this.q;
            }
            ListAdapter listAdapter = this.f4514e;
            int i4 = this.q;
            View view = listAdapter.getView(i4, d(i4), this);
            a(view, -1);
            i2 += (this.q == 0 ? 0 : this.f4519j) + view.getMeasuredWidth();
            c();
        }
    }

    private void a(int i2, View view) {
        int itemViewType = this.f4514e.getItemViewType(i2);
        if (f(itemViewType)) {
            this.f4515f.get(itemViewType).offer(view);
        }
    }

    private void a(View view, int i2) {
        addViewInLayout(view, i2, a(view), true);
        b(view);
    }

    private void b(Canvas canvas) {
        i iVar = this.x;
        if (iVar == null || iVar.b() || !j()) {
            i iVar2 = this.y;
            if (iVar2 != null && !iVar2.b() && j()) {
                int save = canvas.save();
                int width = getWidth();
                canvas.rotate(90.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
                canvas.translate(getPaddingTop(), -width);
                this.y.a(f(), g());
                if (this.y.a(canvas)) {
                    invalidate();
                }
                canvas.restoreToCount(save);
                return;
            }
            return;
        }
        int save2 = canvas.save();
        int height = getHeight();
        canvas.rotate(-90.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        canvas.translate((-height) + getPaddingBottom(), CropImageView.DEFAULT_ASPECT_RATIO);
        this.x.a(f(), g());
        if (this.x.a(canvas)) {
            invalidate();
        }
        canvas.restoreToCount(save2);
    }

    private ViewGroup.LayoutParams a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-2, -1) : layoutParams;
    }

    private void a(int i2, int i3) {
        int i4;
        while ((i2 + i3) - this.f4519j > 0 && (i4 = this.p) >= 1) {
            this.p = i4 - 1;
            ListAdapter listAdapter = this.f4514e;
            int i5 = this.p;
            View view = listAdapter.getView(i5, d(i5), this);
            a(view, 0);
            i2 -= this.p == 0 ? view.getMeasuredWidth() : this.f4519j + view.getMeasuredWidth();
            this.f4513d -= i2 + i3 == 0 ? view.getMeasuredWidth() : view.getMeasuredWidth() + this.f4519j;
        }
    }

    public void a(int i2) {
        Scroller scroller = this.f4510a;
        int i3 = this.m;
        scroller.startScroll(i3, 0, i2 - i3, 0);
        a(g.a.SCROLL_STATE_FLING);
        requestLayout();
    }

    private void a(Canvas canvas) {
        int childCount = getChildCount();
        Rect rect = this.f4517h;
        rect.top = getPaddingTop();
        Rect rect2 = this.f4517h;
        rect2.bottom = rect2.top + f();
        for (int i2 = 0; i2 < childCount; i2++) {
            if (i2 != childCount - 1 || !g(this.q)) {
                View childAt = getChildAt(i2);
                rect.left = childAt.getRight();
                rect.right = childAt.getRight() + this.f4519j;
                if (rect.left < getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                }
                if (rect.right > getWidth() - getPaddingRight()) {
                    rect.right = getWidth() - getPaddingRight();
                }
                a(canvas, rect);
                if (i2 == 0 && childAt.getLeft() > getPaddingLeft()) {
                    rect.left = getPaddingLeft();
                    rect.right = childAt.getLeft();
                    a(canvas, rect);
                }
            }
        }
    }

    private void a(Canvas canvas, Rect rect) {
        Drawable drawable = this.f4520k;
        if (drawable != null) {
            drawable.setBounds(rect);
            this.f4520k.draw(canvas);
        }
    }

    protected boolean a(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        this.f4510a.fling(this.m, 0, (int) (-f2), 0, 0, this.o, 0, 0);
        a(g.a.SCROLL_STATE_FLING);
        requestLayout();
        return true;
    }

    protected boolean a(MotionEvent motionEvent) {
        int c2;
        this.A = !this.f4510a.isFinished();
        this.f4510a.forceFinished(true);
        a(g.a.SCROLL_STATE_IDLE);
        m();
        if (!this.A && (c2 = c((int) motionEvent.getX(), (int) motionEvent.getY())) >= 0) {
            this.f4518i = getChildAt(c2);
            View view = this.f4518i;
            if (view != null) {
                view.setPressed(true);
                refreshDrawableState();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g.a aVar) {
        g gVar;
        if (!(this.w == aVar || (gVar = this.v) == null)) {
            gVar.a(aVar);
        }
        this.w = aVar;
    }
}
