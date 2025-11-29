package com.duoduo.ui.widgets.lrcview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class LrcView extends View {
    private static final long G = 100;
    private static final long H = 4000;
    private int A;
    private float B;
    private float C;
    private float D;
    private GestureDetector.SimpleOnGestureListener E;
    private Runnable F;

    /* renamed from: a  reason: collision with root package name */
    private List<com.duoduo.ui.widgets.lrcview.a> f4677a;

    /* renamed from: b  reason: collision with root package name */
    private TextPaint f4678b;

    /* renamed from: c  reason: collision with root package name */
    private TextPaint f4679c;

    /* renamed from: d  reason: collision with root package name */
    private Paint.FontMetrics f4680d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f4681e;

    /* renamed from: f  reason: collision with root package name */
    private float f4682f;

    /* renamed from: g  reason: collision with root package name */
    private long f4683g;

    /* renamed from: h  reason: collision with root package name */
    private int f4684h;

    /* renamed from: i  reason: collision with root package name */
    private int f4685i;

    /* renamed from: j  reason: collision with root package name */
    private int f4686j;

    /* renamed from: k  reason: collision with root package name */
    private int f4687k;
    private int l;
    private int m;
    private int n;
    private String o;
    private float p;
    private h q;
    private ValueAnimator r;
    private GestureDetector s;
    private Scroller t;
    private float u;
    private int v;
    private Object w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4688a;

        a(String str) {
            this.f4688a = str;
        }

        /* renamed from: ًٌٍَُُُُُّْْْْٖٖٕٟٖٟٜٖٖٓ٘٘ٛٚٓٔٚٝٝٓٛٚٛٗٝٞ  reason: not valid java name and contains not printable characters */
        private static int m3777(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 167081449;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍٍَََََُُّْٟٟٖٟٟٕٜٟٟ٘ٝ٘ٞٙٓٝٞ٘ٗٓ٘٘ٔٙٓ  reason: not valid java name and contains not printable characters */
        private static String m3778(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 43780));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33731));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1966));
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
            LrcView.this.o = this.f4688a;
            LrcView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f4690a;

        /* loaded from: classes.dex */
        class a extends AsyncTask<File, Integer, List<com.duoduo.ui.widgets.lrcview.a>> {
            a() {
            }

            /* renamed from: ًًًٌٍٍٍََُُُِِّّْٕٜٖٕٖٔ٘ٞٗٙٓٞٞ٘ٞٛٔ٘ٙٝ٘ٞٓ  reason: not valid java name and contains not printable characters */
            private static String m3781(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27076));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59103));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 7364));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٍٍُُُِِّّّْٖٟٟٟٜٟٕٖٝٝ٘ٗ٘ٓٝٝٝٛٗٚٛٝٛٝٛٞٞ  reason: not valid java name and contains not printable characters */
            private static int m3782(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1356601454);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public List<com.duoduo.ui.widgets.lrcview.a> doInBackground(File... fileArr) {
                return com.duoduo.ui.widgets.lrcview.a.a(fileArr[0]);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(List<com.duoduo.ui.widgets.lrcview.a> list) {
                Object e2 = LrcView.this.e();
                b bVar = b.this;
                if (e2 == bVar.f4690a) {
                    LrcView.this.a(list);
                    LrcView.this.a((Object) null);
                }
            }
        }

        b(File file) {
            this.f4690a = file;
        }

        /* renamed from: ًًًًٌٌٍٍٍٍََََُُُِّّّْٟٕٜٖٟٔٙٓ٘ٓ٘ٞٗٙٞٚٝٞ  reason: not valid java name and contains not printable characters */
        private static int m3779(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 19820662;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٍٍٍََُِٜٟٖٖٟٝٛٞٞٛٓ٘ٙٚٞٝ٘ٙٙٚٞٝٝٙ٘ٓٞ  reason: not valid java name and contains not printable characters */
        private static String m3780(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65194));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 164));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 5188));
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
            LrcView.this.h();
            LrcView.this.a((Object) this.f4690a);
            new a().execute(this.f4690a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f4693a;

        /* loaded from: classes.dex */
        class a extends AsyncTask<String, Integer, List<com.duoduo.ui.widgets.lrcview.a>> {
            a() {
            }

            /* renamed from: ٌٍٍٍََُُُُِِِِِّْْْٜٖٜٕٟٟٓٝٙٔ٘ٓٙٔٞٛٛٚ٘ٙ٘  reason: not valid java name and contains not printable characters */
            private static String m3785(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42591));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 2050));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 22562));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٌٍَُُُّّْٟٟٕٟٖٕٜٙٛٓٝٙٚٔٝٗٝٙٚٝ٘ٚٚٗٓ  reason: not valid java name and contains not printable characters */
            private static int m3786(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 360190474;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public List<com.duoduo.ui.widgets.lrcview.a> doInBackground(String... strArr) {
                return com.duoduo.ui.widgets.lrcview.a.b(strArr[0]);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(List<com.duoduo.ui.widgets.lrcview.a> list) {
                Object e2 = LrcView.this.e();
                c cVar = c.this;
                if (e2 == cVar.f4693a) {
                    LrcView.this.a(list);
                    LrcView.this.a((Object) null);
                }
            }
        }

        c(String str) {
            this.f4693a = str;
        }

        /* renamed from: ًًًًٌٌٌٌٌٍَُُِّّْْْٖٖٕٟٜٜٗٓٚٔٔٗٛٚ٘ٗٝٞٔٙٞ  reason: not valid java name and contains not printable characters */
        private static String m3783(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7147));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21033));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29273));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍَِِّّّْْْٜٖٜٟٕٖٖٝٛٙ٘ٞٙٓٚٝٔ٘ٛٔٛٔٙٔ٘٘ٔٓ  reason: not valid java name and contains not printable characters */
        private static int m3784(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-722153895);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            LrcView.this.h();
            LrcView.this.a((Object) this.f4693a);
            new a().execute(this.f4693a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f4696a;

        d(long j2) {
            this.f4696a = j2;
        }

        /* renamed from: ًٌٌٍٍَُِّّْْٕٖٜٕٖٜٖٟٟٟٕ٘٘ٛ٘ٔٛٛ٘ٚٞٛٔٛٛٞٗٝ  reason: not valid java name and contains not printable characters */
        private static String m3787(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15285));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60992));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 38206));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍََُُُِِّْْْْٕٕٟٕٗٝٓ٘ٓٓٚٚٔٛٙٗٚٚٝٛ٘ٞٚ  reason: not valid java name and contains not printable characters */
        private static int m3788(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-713187830);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            int c2;
            if (LrcView.this.a() && (c2 = LrcView.this.c(this.f4696a)) != LrcView.this.v) {
                LrcView.this.v = c2;
                if (!LrcView.this.x) {
                    LrcView.this.b(c2);
                } else {
                    LrcView.this.invalidate();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class e extends GestureDetector.SimpleOnGestureListener {
        e() {
        }

        /* renamed from: ًًٌٍٍََُِّْْْٖٖٕٗٚٓٞٔٙٔٚٞٚٚٔٓٙٗٙٓٞٓٗٚٝ٘ٚ  reason: not valid java name and contains not printable characters */
        private static int m3789(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1861679739;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌََُِِِّّّْْٟٖٖٕٕٜٜٖٝٗٗٝ٘ٞٗٚٝٛ٘٘ٓٛٓٚٚ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m3790(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15686));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40391));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57603));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!LrcView.this.a() || LrcView.this.q == null) {
                return super.onDown(motionEvent);
            }
            LrcView.this.t.forceFinished(true);
            LrcView lrcView = LrcView.this;
            lrcView.removeCallbacks(lrcView.F);
            LrcView.this.y = true;
            LrcView.this.x = true;
            LrcView.this.invalidate();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (!LrcView.this.a()) {
                return super.onFling(motionEvent, motionEvent2, f2, f3);
            }
            LrcView lrcView = LrcView.this;
            LrcView.this.t.fling(0, (int) LrcView.this.u, 0, (int) f3, 0, 0, (int) lrcView.a(lrcView.f4677a.size() - 1), (int) LrcView.this.a(0));
            LrcView.this.z = true;
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
            if (!LrcView.this.a()) {
                return super.onScroll(motionEvent, motionEvent2, f2, f3);
            }
            LrcView.this.u += -f3;
            LrcView lrcView = LrcView.this;
            lrcView.u = Math.min(lrcView.u, LrcView.this.a(0));
            LrcView lrcView2 = LrcView.this;
            float f4 = lrcView2.u;
            LrcView lrcView3 = LrcView.this;
            lrcView2.u = Math.max(f4, lrcView3.a(lrcView3.f4677a.size() - 1));
            LrcView.this.invalidate();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (LrcView.this.a() && LrcView.this.x && LrcView.this.f4681e.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                int d2 = LrcView.this.d();
                long d3 = ((com.duoduo.ui.widgets.lrcview.a) LrcView.this.f4677a.get(d2)).d();
                if (LrcView.this.q != null && LrcView.this.q.a(d3)) {
                    LrcView.this.x = false;
                    LrcView lrcView = LrcView.this;
                    lrcView.removeCallbacks(lrcView.F);
                    LrcView.this.v = d2;
                    LrcView.this.invalidate();
                    return true;
                }
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    }

    /* loaded from: classes.dex */
    class f implements Runnable {
        f() {
        }

        /* renamed from: ًًٌٌٍَُُُْٖٟٟٕٜٟٕٕٜٟٟٞٙٗٓٔٓٓٝٛٞٛٙٛٝٔٚٝٝٗ  reason: not valid java name and contains not printable characters */
        private static int m3791(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 568239065;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍٍٍَُُُُِِّْٟٖٜٟٟٕٕٞٔٛٗٝٗٞٚٙٔٙٓٓٞٞ  reason: not valid java name and contains not printable characters */
        private static String m3792(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 13942));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28191));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2954));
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
            if (LrcView.this.a() && LrcView.this.x) {
                LrcView.this.x = false;
                LrcView lrcView = LrcView.this;
                lrcView.b(lrcView.v);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        /* renamed from: ًًٌٌٌٍٍُُِِِِِِّّّْْْٕٖٖ٘ٗٙٙٗٔٗٓٔٓٞٞٙٞٗ٘  reason: not valid java name and contains not printable characters */
        private static int m3793(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1572630246);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍَََُُّٖٕٖٖٖٜٟٚٛٗٓٞٙٛٝٔٛٚٓٓٛٛٔٓٔٛٞٔٔ  reason: not valid java name and contains not printable characters */
        private static String m3794(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46596));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1509));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30296));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            LrcView.this.u = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            LrcView.this.invalidate();
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        /* renamed from: ًًٌٌٍٍََََُُِّّْْْٟٜٖٜٕٕٟٖٔٓٛٞٗٝ٘ٝ٘ٙٗٗٗٞ  reason: not valid java name and contains not printable characters */
        private static int m3795(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-863747632);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَُُِّْْْْْْٕٕٖٕٕٟٟٟٚٗٛٝٞٞٓ٘ٛٚٞ٘ٔٞٙٔٓ  reason: not valid java name and contains not printable characters */
        private static String m3796(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21157));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 26535));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53666));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        boolean a(long j2);
    }

    public LrcView(Context context) {
        this(context, null);
    }

    /* renamed from: ًًٌٌٌٍٍََُُُِِّْْْْْٜٟٟٖٚ٘ٙٔٔٝٛ٘ٛٗٗٞٞٛٝٞ  reason: not valid java name and contains not printable characters */
    private static String m3775(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4550));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21245));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2088));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍَُُُِِِِّّْٟٟٖٜٕٕٗٙٝٙٞٗٞ٘ٞٓٔٓٚٙٛ٘ٔٞ  reason: not valid java name and contains not printable characters */
    private static int m3776(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1079309613;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.t.computeScrollOffset()) {
            this.u = this.t.getCurrY();
            invalidate();
        }
        if (this.z && this.t.isFinished()) {
            this.z = false;
            if (a() && !this.y) {
                b();
                postDelayed(this.F, 4000L);
            }
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.F);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        this.f4678b.clearShadowLayer();
        if (!a()) {
            this.f4678b.setColor(this.f4685i);
            a(canvas, new StaticLayout(this.o, this.f4678b, (int) f(), Layout.Alignment.ALIGN_CENTER, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, false), height);
            return;
        }
        int d2 = d();
        if (this.x) {
            this.f4681e.draw(canvas);
            this.f4679c.setColor(this.f4687k);
            float f2 = height;
            canvas.drawLine(this.n, f2, getWidth() - this.n, f2, this.f4679c);
            this.f4679c.setColor(this.l);
            Paint.FontMetrics fontMetrics = this.f4680d;
            canvas.drawText(com.duoduo.ui.widgets.lrcview.b.a(this.f4677a.get(d2).d()), getWidth() - (this.n / 2), f2 - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f), this.f4679c);
        }
        float f3 = this.u;
        float f4 = CropImageView.DEFAULT_ASPECT_RATIO;
        canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, f3);
        for (int i2 = 0; i2 < this.f4677a.size(); i2++) {
            if (i2 > 0) {
                f4 += ((this.f4677a.get(i2 - 1).a() + this.f4677a.get(i2).a()) / 2) + this.f4682f;
            }
            if (i2 == this.v) {
                this.f4678b.setColor(this.f4685i);
                this.f4678b.setShadowLayer(this.D, this.B, this.C, this.A);
            } else if (!this.x || i2 != d2) {
                this.f4678b.setColor(this.f4684h);
            } else {
                this.f4678b.setColor(this.f4686j);
            }
            a(canvas, this.f4677a.get(i2).c(), f4);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            g();
            int i6 = (this.n - this.m) / 2;
            int i7 = this.m;
            int height = (getHeight() / 2) - (i7 / 2);
            this.f4681e.setBounds(i6, height, i6 + i7, i7 + height);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.y = false;
            if (a() && !this.z) {
                b();
                postDelayed(this.F, 4000L);
            }
        }
        return this.s.onTouchEvent(motionEvent);
    }

    public void setCurrentColor(int i2) {
        this.f4685i = i2;
        postInvalidate();
    }

    public void setLabel(String str) {
        a((Runnable) new a(str));
    }

    public void setNormalColor(int i2) {
        this.f4684h = i2;
        postInvalidate();
    }

    public void setOnPlayClickListener(h hVar) {
        this.q = hVar;
    }

    public void setTimeTextColor(int i2) {
        this.l = i2;
        postInvalidate();
    }

    public void setTimelineColor(int i2) {
        this.f4687k = i2;
        postInvalidate();
    }

    public void setTimelineTextColor(int i2) {
        this.f4686j = i2;
        postInvalidate();
    }

    public LrcView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d() {
        int i2 = 0;
        float f2 = Float.MAX_VALUE;
        for (int i3 = 0; i3 < this.f4677a.size(); i3++) {
            if (Math.abs(this.u - a(i3)) < f2) {
                f2 = Math.abs(this.u - a(i3));
                i2 = i3;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object e() {
        return this.w;
    }

    private float f() {
        return getWidth() - (this.p * 2.0f);
    }

    private void g() {
        if (a() && getWidth() != 0) {
            Collections.sort(this.f4677a);
            for (com.duoduo.ui.widgets.lrcview.a aVar : this.f4677a) {
                aVar.a(this.f4678b, (int) f());
            }
            this.u = getHeight() / 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        c();
        this.t.forceFinished(true);
        this.x = false;
        this.y = false;
        this.z = false;
        removeCallbacks(this.F);
        this.f4677a.clear();
        this.u = CropImageView.DEFAULT_ASPECT_RATIO;
        this.v = 0;
        invalidate();
    }

    public LrcView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4677a = new ArrayList();
        this.f4678b = new TextPaint();
        this.f4679c = new TextPaint();
        this.E = new e();
        this.F = new f();
        a(attributeSet);
    }

    private void c() {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.r.end();
        }
    }

    public void b(long j2) {
        a((Runnable) new d(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        a(i2, this.f4683g);
    }

    private void b() {
        a(d(), G);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(long j2) {
        int size = this.f4677a.size();
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) / 2;
            if (j2 < this.f4677a.get(i3).d()) {
                size = i3 - 1;
            } else {
                i2 = i3 + 1;
                if (i2 >= this.f4677a.size() || j2 < this.f4677a.get(i2).d()) {
                    return i3;
                }
            }
        }
        return 0;
    }

    private void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.LrcView);
        float dimension = obtainStyledAttributes.getDimension(11, getResources().getDimension(m3776(1378495902)));
        this.f4682f = obtainStyledAttributes.getDimension(2, getResources().getDimension(m3776(1378495900)));
        int integer = getResources().getInteger(m3776(1378299172));
        this.f4683g = obtainStyledAttributes.getInt(0, integer);
        long j2 = this.f4683g;
        if (j2 < 0) {
            j2 = integer;
        }
        this.f4683g = j2;
        this.f4684h = obtainStyledAttributes.getColor(4, getResources().getColor(m3776(1378561084)));
        this.f4685i = obtainStyledAttributes.getColor(1, getResources().getColor(m3776(1378561062)));
        this.f4686j = obtainStyledAttributes.getColor(16, getResources().getColor(m3776(1378561079)));
        this.o = obtainStyledAttributes.getString(3);
        this.o = TextUtils.isEmpty(this.o) ? getContext().getString(m3776(1377971367)) : this.o;
        this.p = obtainStyledAttributes.getDimension(5, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f4687k = obtainStyledAttributes.getColor(14, getResources().getColor(m3776(1378561082)));
        float dimension2 = obtainStyledAttributes.getDimension(15, getResources().getDimension(m3776(1378495899)));
        this.f4681e = obtainStyledAttributes.getDrawable(6);
        Drawable drawable = this.f4681e;
        if (drawable == null) {
            drawable = getResources().getDrawable(m3776(1378168561));
        }
        this.f4681e = drawable;
        this.l = obtainStyledAttributes.getColor(12, getResources().getColor(m3776(1378561081)));
        float dimension3 = obtainStyledAttributes.getDimension(13, getResources().getDimension(m3776(1378495897)));
        this.A = obtainStyledAttributes.getColor(7, 16777215);
        this.B = obtainStyledAttributes.getFloat(8, CropImageView.DEFAULT_ASPECT_RATIO);
        this.C = obtainStyledAttributes.getFloat(9, CropImageView.DEFAULT_ASPECT_RATIO);
        this.D = obtainStyledAttributes.getFloat(10, CropImageView.DEFAULT_ASPECT_RATIO);
        obtainStyledAttributes.recycle();
        this.m = (int) getResources().getDimension(m3776(1378495903));
        this.n = (int) getResources().getDimension(m3776(1378495896));
        this.f4678b.setAntiAlias(true);
        this.f4678b.setTextSize(dimension);
        this.f4678b.setTextAlign(Paint.Align.LEFT);
        this.f4679c.setAntiAlias(true);
        this.f4679c.setTextSize(dimension3);
        this.f4679c.setTextAlign(Paint.Align.CENTER);
        this.f4679c.setStrokeWidth(dimension2);
        this.f4679c.setStrokeCap(Paint.Cap.ROUND);
        this.f4680d = this.f4679c.getFontMetrics();
        this.s = new GestureDetector(getContext(), this.E);
        this.s.setIsLongpressEnabled(false);
        this.t = new Scroller(getContext());
    }

    public void a(File file) {
        a((Runnable) new b(file));
    }

    public void a(String str) {
        a((Runnable) new c(str));
    }

    public boolean a() {
        return !this.f4677a.isEmpty();
    }

    @Deprecated
    public void a(long j2) {
        b(j2);
    }

    private void a(Canvas canvas, StaticLayout staticLayout, float f2) {
        canvas.save();
        canvas.translate(this.p, f2 - (staticLayout.getHeight() / 2));
        staticLayout.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<com.duoduo.ui.widgets.lrcview.a> list) {
        if (list != null && !list.isEmpty()) {
            this.f4677a.addAll(list);
        }
        g();
        invalidate();
    }

    private void a(int i2, long j2) {
        float a2 = a(i2);
        c();
        this.r = ValueAnimator.ofFloat(this.u, a2);
        this.r.setDuration(j2);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.addUpdateListener(new g());
        this.r.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float a(int i2) {
        if (this.f4677a.get(i2).b() == Float.MIN_VALUE) {
            float height = getHeight() / 2;
            for (int i3 = 1; i3 <= i2; i3++) {
                height -= ((this.f4677a.get(i3 - 1).a() + this.f4677a.get(i3).a()) / 2) + this.f4682f;
            }
            this.f4677a.get(i2).a(height);
        }
        return this.f4677a.get(i2).b();
    }

    private void a(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object obj) {
        this.w = obj;
    }
}
