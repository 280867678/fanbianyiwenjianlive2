package e.q.c.c;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import e.q.c.b.b;
import e.q.c.d.h;

/* compiled from: PopupInfo.java */
/* loaded from: classes.dex */
public class a {
    public int j;
    public int k;
    public h m;
    public ViewGroup n;
    public int r;
    public int s;

    /* renamed from: a  reason: collision with root package name */
    public PopupType f11553a = null;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f11554b = true;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f11555c = true;

    /* renamed from: d  reason: collision with root package name */
    public Boolean f11556d = true;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f11557e = true;

    /* renamed from: f  reason: collision with root package name */
    public View f11558f = null;

    /* renamed from: g  reason: collision with root package name */
    public PopupAnimation f11559g = null;

    /* renamed from: h  reason: collision with root package name */
    public b f11560h = null;

    /* renamed from: i  reason: collision with root package name */
    public PointF f11561i = null;
    public Boolean l = false;
    public Boolean o = true;
    public PopupPosition p = null;
    public Boolean q = false;
    public Boolean t = true;
    public boolean u = false;
    public boolean v = true;

    public View a() {
        return this.f11558f;
    }

    public String toString() {
        return "PopupInfo{popupType=" + this.f11553a + ", isDismissOnBackPressed=" + this.f11554b + ", isDismissOnTouchOutside=" + this.f11555c + ", hasShadowBg=" + this.f11557e + ", atView=" + this.f11558f + ", popupAnimation=" + this.f11559g + ", customAnimator=" + this.f11560h + ", touchPoint=" + this.f11561i + ", maxWidth=" + this.j + ", maxHeight=" + this.k + '}';
    }
}
