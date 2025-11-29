package p067e.p273q.p276c.p278c;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.enums.PopupType;
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p279d.XPopupCallback;

/* renamed from: e.q.c.c.a */
/* loaded from: classes.dex */
public class PopupInfo {

    /* renamed from: j */
    public int f17259j;

    /* renamed from: k */
    public int f17260k;

    /* renamed from: m */
    public XPopupCallback f17262m;

    /* renamed from: n */
    public ViewGroup f17263n;

    /* renamed from: r */
    public int f17267r;

    /* renamed from: s */
    public int f17268s;

    /* renamed from: a */
    public PopupType f17250a = null;

    /* renamed from: b */
    public Boolean f17251b = true;

    /* renamed from: c */
    public Boolean f17252c = true;

    /* renamed from: d */
    public Boolean f17253d = true;

    /* renamed from: e */
    public Boolean f17254e = true;

    /* renamed from: f */
    public View f17255f = null;

    /* renamed from: g */
    public PopupAnimation f17256g = null;

    /* renamed from: h */
    public PopupAnimator f17257h = null;

    /* renamed from: i */
    public PointF f17258i = null;

    /* renamed from: l */
    public Boolean f17261l = false;

    /* renamed from: o */
    public Boolean f17264o = true;

    /* renamed from: p */
    public PopupPosition f17265p = null;

    /* renamed from: q */
    public Boolean f17266q = false;

    /* renamed from: t */
    public Boolean f17269t = true;

    /* renamed from: u */
    public boolean f17270u = false;

    /* renamed from: v */
    public boolean f17271v = true;

    /* renamed from: a */
    public View m4877a() {
        return this.f17255f;
    }

    public String toString() {
        return "PopupInfo{popupType=" + this.f17250a + ", isDismissOnBackPressed=" + this.f17251b + ", isDismissOnTouchOutside=" + this.f17252c + ", hasShadowBg=" + this.f17254e + ", atView=" + this.f17255f + ", popupAnimation=" + this.f17256g + ", customAnimator=" + this.f17257h + ", touchPoint=" + this.f17258i + ", maxWidth=" + this.f17259j + ", maxHeight=" + this.f17260k + '}';
    }
}
