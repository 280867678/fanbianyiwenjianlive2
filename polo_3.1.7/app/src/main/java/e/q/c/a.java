package e.q.c;

import android.content.Context;
import android.graphics.Color;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.enums.PopupType;

/* compiled from: XPopup.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f11519a = Color.parseColor("#121212");

    /* renamed from: b  reason: collision with root package name */
    public static int f11520b = 360;

    /* renamed from: c  reason: collision with root package name */
    public static int f11521c = Color.parseColor("#55343434");

    /* compiled from: XPopup.java */
    /* renamed from: e.q.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0114a {

        /* renamed from: a  reason: collision with root package name */
        public final e.q.c.c.a f11522a = new e.q.c.c.a();

        public C0114a(Context context) {
        }

        public C0114a a(PopupType popupType) {
            this.f11522a.f11553a = popupType;
            return this;
        }

        public C0114a a(Boolean bool) {
            this.f11522a.o = bool;
            return this;
        }

        public BasePopupView a(BasePopupView basePopupView) {
            if (basePopupView instanceof CenterPopupView) {
                a(PopupType.Center);
            } else if (basePopupView instanceof BottomPopupView) {
                a(PopupType.Bottom);
            } else if (basePopupView instanceof AttachPopupView) {
                a(PopupType.AttachView);
            }
            basePopupView.f2849b = this.f11522a;
            return basePopupView;
        }
    }

    public static int a() {
        return f11520b;
    }

    public static int b() {
        return f11519a;
    }
}
