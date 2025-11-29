package cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import cn.bingoogolapple.qrcode.core.C3250a;
import cn.bingoogolapple.qrcode.core.C3257h;
import cn.bingoogolapple.qrcode.core.EnumC3251b;
import cn.bingoogolapple.qrcode.core.QRCodeView;
import java.util.Map;
import p063c.p118i.p195d.C2933c;
import p063c.p118i.p195d.C2939i;
import p063c.p118i.p195d.C2941k;
import p063c.p118i.p195d.C2945o;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.EnumC2931a;
import p063c.p118i.p195d.EnumC2935e;
import p063c.p118i.p195d.p199u.C2964h;
import p063c.p118i.p195d.p199u.C2966j;

/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {

    /* renamed from: q */
    private C2939i f13431q;

    /* renamed from: r */
    private Map<EnumC2935e, Object> f13432r;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: E */
    private boolean m14646E(EnumC2931a enumC2931a) {
        return m14706i() && enumC2931a == EnumC2931a.QR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: o */
    public C3257h mo14645o(Bitmap bitmap) {
        return new C3257h(C3258a.m14642a(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3257h mo14644p(byte[] bArr, int i, int i2, boolean z) {
        C2945o c2945o;
        Rect rect;
        try {
            try {
                rect = this.f13304d.m14683h(i2);
                try {
                    C2941k c2941k = rect != null ? new C2941k(bArr, i, i2, rect.left, rect.top, rect.width(), rect.height(), false) : new C2941k(bArr, i, i2, 0, 0, i, i2, false);
                    c2945o = this.f13431q.m15751c(new C2933c(new C2964h(c2941k)));
                    if (c2945o == null) {
                        try {
                            c2945o = this.f13431q.m15751c(new C2933c(new C2966j(c2941k)));
                            if (c2945o != null) {
                                C3250a.m14670e("GlobalHistogramBinarizer 没识别到，HybridBinarizer 能识别到");
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (c2945o != null) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    c2945o = null;
                }
            } catch (Exception e3) {
                e = e3;
                c2945o = null;
                rect = null;
            }
            if (c2945o != null) {
                return null;
            }
            String m15740f = c2945o.m15740f();
            if (TextUtils.isEmpty(m15740f)) {
                return null;
            }
            EnumC2931a m15744b = c2945o.m15744b();
            C3250a.m14670e("格式为：" + m15744b.name());
            boolean m14646E = m14646E(m15744b);
            if (m14705j() || m14646E) {
                C2947q[] m15741e = c2945o.m15741e();
                PointF[] pointFArr = new PointF[m15741e.length];
                int i3 = 0;
                for (C2947q c2947q : m15741e) {
                    pointFArr[i3] = new PointF(c2947q.m15735c(), c2947q.m15734d());
                    i3++;
                }
                if (m14715D(pointFArr, rect, m14646E, m15740f)) {
                    return null;
                }
            }
            return new C3257h(m15740f);
        } finally {
            this.f13431q.reset();
        }
    }

    @Override // cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: r */
    protected void mo14643r() {
        C2939i c2939i = new C2939i();
        this.f13431q = c2939i;
        EnumC3251b enumC3251b = this.f13311k;
        c2939i.m15750d(enumC3251b == EnumC3251b.ONE_DIMENSION ? C3258a.f13434b : enumC3251b == EnumC3251b.TWO_DIMENSION ? C3258a.f13435c : enumC3251b == EnumC3251b.ONLY_QR_CODE ? C3258a.f13436d : enumC3251b == EnumC3251b.ONLY_CODE_128 ? C3258a.f13437e : enumC3251b == EnumC3251b.ONLY_EAN_13 ? C3258a.f13438f : enumC3251b == EnumC3251b.HIGH_FREQUENCY ? C3258a.f13439g : enumC3251b == EnumC3251b.CUSTOM ? this.f13432r : C3258a.f13433a);
    }
}
