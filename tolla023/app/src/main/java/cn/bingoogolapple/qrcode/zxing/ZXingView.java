package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.C3311a;
import cn.bingoogolapple.qrcode.core.C3318h;
import cn.bingoogolapple.qrcode.core.EnumC3312b;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import java.util.Map;
import p063c.p120j.p197d.C2957c;
import p063c.p120j.p197d.C2963i;
import p063c.p120j.p197d.C2965k;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2988h;
import p063c.p120j.p197d.p201u.C2990j;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {

    /* renamed from: q */
    private C2963i f13573q;

    /* renamed from: r */
    private Map<EnumC2959e, Object> f13574r;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: E */
    private boolean m15583E(EnumC2955a enumC2955a) {
        return m15643i() && enumC2955a == EnumC2955a.QR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: o */
    public C3318h mo15582o(Bitmap bitmap) {
        return new C3318h(C3319a.m15579a(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3318h mo15581p(byte[] bArr, int i, int i2, boolean z) {
        C2969o c2969o;
        Rect rect;
        try {
            try {
                rect = this.f13446d.m15620h(i2);
                try {
                    C2965k c2965k = rect != null ? new C2965k(bArr, i, i2, rect.left, rect.top, rect.width(), rect.height(), false) : new C2965k(bArr, i, i2, 0, 0, i, i2, false);
                    c2969o = this.f13573q.m16758c(new C2957c(new C2988h(c2965k)));
                    if (c2969o == null) {
                        try {
                            c2969o = this.f13573q.m16758c(new C2957c(new C2990j(c2965k)));
                            if (c2969o != null) {
                                C3311a.m15607e("GlobalHistogramBinarizer 没识别到，HybridBinarizer 能识别到");
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (c2969o != null) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    c2969o = null;
                }
            } catch (Exception e3) {
                e = e3;
                c2969o = null;
                rect = null;
            }
            if (c2969o != null) {
                return null;
            }
            String m16747f = c2969o.m16747f();
            if (TextUtils.isEmpty(m16747f)) {
                return null;
            }
            EnumC2955a m16751b = c2969o.m16751b();
            C3311a.m15607e("格式为：" + m16751b.name());
            boolean m15583E = m15583E(m16751b);
            if (m15642j() || m15583E) {
                C2971q[] m16748e = c2969o.m16748e();
                PointF[] pointFArr = new PointF[m16748e.length];
                int i3 = 0;
                for (C2971q c2971q : m16748e) {
                    pointFArr[i3] = new PointF(c2971q.m16742c(), c2971q.m16741d());
                    i3++;
                }
                if (m15652D(pointFArr, rect, m15583E, m16747f)) {
                    return null;
                }
            }
            return new C3318h(m16747f);
        } finally {
            this.f13573q.reset();
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: r */
    protected void mo15580r() {
        C2963i c2963i = new C2963i();
        this.f13573q = c2963i;
        EnumC3312b enumC3312b = this.f13453k;
        c2963i.m16757d(enumC3312b == EnumC3312b.ONE_DIMENSION ? C3319a.f13576b : enumC3312b == EnumC3312b.TWO_DIMENSION ? C3319a.f13577c : enumC3312b == EnumC3312b.ONLY_QR_CODE ? C3319a.f13578d : enumC3312b == EnumC3312b.ONLY_CODE_128 ? C3319a.f13579e : enumC3312b == EnumC3312b.ONLY_EAN_13 ? C3319a.f13580f : enumC3312b == EnumC3312b.HIGH_FREQUENCY ? C3319a.f13581g : enumC3312b == EnumC3312b.CUSTOM ? this.f13574r : C3319a.f13575a);
    }
}
