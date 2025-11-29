package p272cn.bingoogolapple.qrcode.zxing;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import java.util.Map;
import p063c.p118i.p195d.C2915c;
import p063c.p118i.p195d.C2921i;
import p063c.p118i.p195d.C2923k;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2946h;
import p063c.p118i.p195d.p199u.C2948j;
import p272cn.bingoogolapple.qrcode.core.C3232a;
import p272cn.bingoogolapple.qrcode.core.C3239h;
import p272cn.bingoogolapple.qrcode.core.EnumC3233b;
import p272cn.bingoogolapple.qrcode.core.QRCodeView;

/* renamed from: cn.bingoogolapple.qrcode.zxing.ZXingView */
/* loaded from: classes.dex */
public class ZXingView extends QRCodeView {

    /* renamed from: q */
    private C2921i f13425q;

    /* renamed from: r */
    private Map<EnumC2917e, Object> f13426r;

    public ZXingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ZXingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: E */
    private boolean m15148E(EnumC2913a enumC2913a) {
        return mo10750i() && enumC2913a == EnumC2913a.QR_CODE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: o */
    public C3239h mo10756o(Bitmap bitmap) {
        return new C3239h(C3240a.m15152a(bitmap));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3239h mo10759p(byte[] bArr, int i, int i2, boolean z) {
        C2927o c2927o;
        Rect rect;
        try {
            try {
                rect = this.f13298d.mo10803h(i2);
                try {
                    C2923k c2923k = rect != null ? new C2923k(bArr, i, i2, rect.left, rect.top, rect.width(), rect.height(), false) : new C2923k(bArr, i, i2, 0, 0, i, i2, false);
                    c2927o = this.f13425q.mo10137c(new C2915c(new C2946h(c2923k)));
                    if (c2927o == null) {
                        try {
                            c2927o = this.f13425q.mo10137c(new C2915c(new C2948j(c2923k)));
                            if (c2927o != null) {
                                C3232a.m15124e("GlobalHistogramBinarizer 没识别到，HybridBinarizer 能识别到");
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (c2927o != null) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    c2927o = null;
                }
            } catch (Exception e3) {
                e = e3;
                c2927o = null;
                rect = null;
            }
            if (c2927o != null) {
                return null;
            }
            String mo10146f = c2927o.mo10146f();
            if (TextUtils.isEmpty(mo10146f)) {
                return null;
            }
            EnumC2913a mo10142b = c2927o.mo10142b();
            C3232a.m15124e("格式为：" + mo10142b.name());
            boolean m15148E = m15148E(mo10142b);
            if (mo10751j() || m15148E) {
                C2929q[] mo10145e = c2927o.mo10145e();
                PointF[] pointFArr = new PointF[mo10145e.length];
                int i3 = 0;
                for (C2929q c2929q : mo10145e) {
                    pointFArr[i3] = new PointF(c2929q.mo10150c(), c2929q.mo10151d());
                    i3++;
                }
                if (mo10743D(pointFArr, rect, m15148E, mo10146f)) {
                    return null;
                }
            }
            return new C3239h(mo10146f);
        } finally {
            this.f13425q.reset();
        }
    }

    @Override // p272cn.bingoogolapple.qrcode.core.QRCodeView
    /* renamed from: r */
    protected void mo10760r() {
        C2921i c2921i = new C2921i();
        this.f13425q = c2921i;
        EnumC3233b enumC3233b = this.f13305k;
        c2921i.mo10138d(enumC3233b == EnumC3233b.ONE_DIMENSION ? C3240a.f13428b : enumC3233b == EnumC3233b.TWO_DIMENSION ? C3240a.f13429c : enumC3233b == EnumC3233b.ONLY_QR_CODE ? C3240a.f13430d : enumC3233b == EnumC3233b.ONLY_CODE_128 ? C3240a.f13431e : enumC3233b == EnumC3233b.ONLY_EAN_13 ? C3240a.f13432f : enumC3233b == EnumC3233b.HIGH_FREQUENCY ? C3240a.f13433g : enumC3233b == EnumC3233b.CUSTOM ? this.f13426r : C3240a.f13427a);
    }
}
