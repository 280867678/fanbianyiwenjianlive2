package p067e.p273q.p276c;

import android.content.Context;
import android.graphics.Color;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupType;
import p067e.p273q.p276c.p278c.PopupInfo;

/* renamed from: e.q.c.a */
/* loaded from: classes.dex */
public class XPopup {

    /* renamed from: a */
    public static int f17216a = Color.parseColor("#121212");

    /* renamed from: b */
    public static int f17217b = 360;

    /* renamed from: c */
    public static int f17218c = Color.parseColor("#55343434");

    /* compiled from: XPopup.java */
    /* renamed from: e.q.c.a$a */
    /* loaded from: classes.dex */
    public static class C4735a {

        /* renamed from: a */
        public final PopupInfo f17219a = new PopupInfo();

        public C4735a(Context context) {
        }

        /* renamed from: a */
        public C4735a m4895a(PopupType popupType) {
            this.f17219a.f17250a = popupType;
            return this;
        }

        /* renamed from: a */
        public C4735a m4894a(Boolean bool) {
            this.f17219a.f17264o = bool;
            return this;
        }

        /* renamed from: a */
        public BasePopupView m4896a(BasePopupView basePopupView) {
            if (basePopupView instanceof CenterPopupView) {
                m4895a(PopupType.Center);
            } else if (basePopupView instanceof BottomPopupView) {
                m4895a(PopupType.Bottom);
            } else if (basePopupView instanceof AttachPopupView) {
                m4895a(PopupType.AttachView);
            }
            basePopupView.f4068b = this.f17219a;
            return basePopupView;
        }
    }

    /* renamed from: a */
    public static int m4898a() {
        return f17217b;
    }

    /* renamed from: b */
    public static int m4897b() {
        return f17216a;
    }
}
