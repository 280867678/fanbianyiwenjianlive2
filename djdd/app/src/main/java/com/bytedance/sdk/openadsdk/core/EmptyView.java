package com.bytedance.sdk.openadsdk.core;

import a.b.a.h0;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.a.c;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.q;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class EmptyView extends View implements ai.a {

    /* renamed from: a  reason: collision with root package name */
    private boolean f1905a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1906b;

    /* renamed from: c  reason: collision with root package name */
    private a f1907c;

    /* renamed from: d  reason: collision with root package name */
    private View f1908d;

    /* renamed from: e  reason: collision with root package name */
    private List<View> f1909e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private List<View> f1910f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1911g;

    /* renamed from: h  reason: collision with root package name */
    private int f1912h;

    /* renamed from: i  reason: collision with root package name */
    private final Handler f1913i = new ai(Looper.getMainLooper(), this);

    /* renamed from: j  reason: collision with root package name */
    private final AtomicBoolean f1914j = new AtomicBoolean(true);

    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٌٍََِِّّْْٕٟٕٖٜٖٜٕٜٟٖٖٜ٘ٝٙٝٚٔٙٝٙٓٛٝٔ  reason: not valid java name and contains not printable characters */
        private static String m1237(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38434));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8647));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61813));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُُِّّْٜٕٕٖٕٜٕٖٜٖٟٝٓٛٙٙ٘ٚٗٛٞٓٝٔٝٔ  reason: not valid java name and contains not printable characters */
        private static int m1238(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1069311958);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void a(View view);

        void a(boolean z);

        void b();
    }

    public EmptyView(Context context, View view) {
        super(n.a());
        this.f1908d = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
    }

    private void b() {
        a aVar;
        if (this.f1914j.getAndSet(false) && (aVar = this.f1907c) != null) {
            aVar.a();
        }
    }

    private void c() {
        a aVar;
        if (!this.f1914j.getAndSet(true) && (aVar = this.f1907c) != null) {
            aVar.b();
        }
    }

    private void d() {
        if (this.f1906b && !this.f1905a) {
            this.f1905a = true;
            this.f1913i.sendEmptyMessage(1);
        }
    }

    private void e() {
        if (this.f1905a) {
            this.f1913i.removeCallbacksAndMessages(null);
            this.f1905a = false;
        }
    }

    /* renamed from: ًٌٌٍٍَََُُُِّّْْٕٕٟٖٟٔ٘ٛٗٝٔٚ٘ٔٔٞٝٔٝٗٛٙٝ٘  reason: not valid java name and contains not printable characters */
    private static int m1235(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 438788674;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٍٍُُُُِِِّّْْْْْْٖٟٖٖٜٟٕٛ٘٘ٙٞٛٙٓٚٞٓ٘ٚٚٙٓ  reason: not valid java name and contains not printable characters */
    private static String m1236(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 30327));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 20133));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56526));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        a(this.f1909e, null);
        a(this.f1910f, null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        this.f1911g = false;
        b();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
        this.f1911g = true;
        c();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        c();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        a aVar = this.f1907c;
        if (aVar != null) {
            aVar.a(z);
        }
    }

    public void setAdType(int i2) {
        this.f1912h = i2;
    }

    public void setCallback(a aVar) {
        this.f1907c = aVar;
    }

    public void setNeedCheckingShow(boolean z) {
        this.f1906b = z;
        if (!z && this.f1905a) {
            e();
        } else if (z && !this.f1905a) {
            d();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.f1909e = list;
    }

    public void setRefCreativeViews(@h0 List<View> list) {
        this.f1910f = list;
    }

    public void a(List<View> list, c cVar) {
        if (q.b(list)) {
            for (View view : list) {
                view.setOnClickListener(cVar);
                view.setOnTouchListener(cVar);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        int i2 = message.what;
        if (i2 != 1) {
            if (i2 == 2) {
                boolean d2 = af.d(n.a(), n.a().getPackageName());
                if (aa.a(this.f1908d, 20, this.f1912h) || !d2) {
                    this.f1913i.sendEmptyMessageDelayed(2, 1000L);
                } else if (!this.f1911g) {
                    setNeedCheckingShow(true);
                }
            }
        } else if (!this.f1905a) {
        } else {
            if (aa.a(this.f1908d, 20, this.f1912h)) {
                e();
                this.f1913i.sendEmptyMessageDelayed(2, 1000L);
                a aVar = this.f1907c;
                if (aVar != null) {
                    aVar.a(this.f1908d);
                    return;
                }
                return;
            }
            this.f1913i.sendEmptyMessageDelayed(1, 1000L);
        }
    }
}
