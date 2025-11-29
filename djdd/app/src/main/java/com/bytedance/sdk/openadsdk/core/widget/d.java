package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: VideoOnTouchLayout.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final a f2795a;

    /* renamed from: d  reason: collision with root package name */
    private float f2798d;

    /* renamed from: e  reason: collision with root package name */
    private float f2799e;

    /* renamed from: f  reason: collision with root package name */
    private int f2800f;

    /* renamed from: g  reason: collision with root package name */
    private int f2801g;

    /* renamed from: k  reason: collision with root package name */
    private boolean f2805k;

    /* renamed from: b  reason: collision with root package name */
    private boolean f2796b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f2797c = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f2802h = true;

    /* renamed from: i  reason: collision with root package name */
    private boolean f2803i = false;

    /* renamed from: j  reason: collision with root package name */
    private final View.OnTouchListener f2804j = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.d.1
        /* renamed from: ًًًًٍٍَََََُّّْْٖٕٟٜٖٖٞٞٔٙٓٞٝ٘ٙٗٝٔ٘ٛٙٔٞٔ  reason: not valid java name and contains not printable characters */
        private static String m1853(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65179));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 34044));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 65328));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍَِِّّّّْْْٕٜٜٖٖٖٖٟٟٖٖٕٙٞٔٓ٘٘ٙٔٚٚٓٞٚٞٞٗ  reason: not valid java name and contains not printable characters */
        private static int m1854(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1336103569;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (d.this.f2795a.m()) {
                return d.this.f2796b || !d.this.f2797c;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                d dVar = d.this;
                dVar.f2805k = dVar.a(motionEvent);
                d.this.f2798d = x;
                d.this.f2799e = y;
                d.this.f2800f = (int) x;
                d.this.f2801g = (int) y;
                d.this.f2802h = true;
                if (d.this.f2795a != null && d.this.f2797c && !d.this.f2796b) {
                    d.this.f2795a.a(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - d.this.f2800f) > 20.0f || Math.abs(y - d.this.f2801g) > 20.0f) {
                    d.this.f2802h = false;
                }
                if (!d.this.f2796b) {
                    d.this.f2802h = true;
                }
                d.this.f2803i = false;
                d.this.f2798d = CropImageView.DEFAULT_ASPECT_RATIO;
                d.this.f2799e = CropImageView.DEFAULT_ASPECT_RATIO;
                d.this.f2800f = 0;
                if (d.this.f2795a != null) {
                    d.this.f2795a.a(view, d.this.f2802h);
                }
                d.this.f2805k = false;
            } else if (action != 2) {
                if (action == 3) {
                    d.this.f2805k = false;
                }
            } else if (d.this.f2796b && !d.this.f2805k) {
                float abs = Math.abs(x - d.this.f2798d);
                float abs2 = Math.abs(y - d.this.f2799e);
                if (!d.this.f2803i) {
                    if (abs <= 20.0f && abs2 <= 20.0f) {
                        return true;
                    }
                    d.this.f2803i = true;
                }
                if (d.this.f2795a != null) {
                    d.this.f2795a.l();
                }
                d.this.f2798d = x;
                d.this.f2799e = y;
            }
            return d.this.f2796b || !d.this.f2797c;
        }
    };

    /* compiled from: VideoOnTouchLayout.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٍٍٍََُُُُُُُُِِِّّْٖٟٕٖٕٖٔٔٔٔ٘٘ٓٝٛٗٝ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m1855(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 2434));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46438));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8049));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍََُِّّّْْٕٟٖٕٜٕٕٟٟٖٟٓٞٔٛٞٓٛٛٗٙٞٚٓ  reason: not valid java name and contains not printable characters */
        private static int m1856(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1154158543;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a(View view, boolean z);

        void l();

        boolean m();
    }

    public d(a aVar) {
        this.f2795a = aVar;
    }

    /* renamed from: ًًٌَُِِْْٕٟٖٜٖٕٟٟٜٕٔٞٙٓٝٞٛٓٗٝٚٓٓٛٝٙٚٙٝٞٝ  reason: not valid java name and contains not printable characters */
    private static int m1851(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 871571730;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍَََََََُُُُّْْٟٖٖٖٟٜٕٙٔٗٔٞٔ٘ٛٛٞٛٛٞٛٓٝ  reason: not valid java name and contains not printable characters */
    private static String m1852(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16130));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62757));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33686));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(View view) {
        if (view != null) {
            view.setOnTouchListener(this.f2804j);
        }
    }

    public void a(boolean z) {
        this.f2797c = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int b2 = ag.b(StubApp.getOrigApplicationContext(n.a().getApplicationContext()));
        int c2 = ag.c(StubApp.getOrigApplicationContext(n.a().getApplicationContext()));
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f2 = b2;
        if (rawX > f2 * 0.01f && rawX < f2 * 0.99f) {
            float f3 = c2;
            if (rawY > 0.01f * f3 && rawY < f3 * 0.99f) {
                return false;
            }
        }
        return true;
    }
}
