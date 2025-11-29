package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a;

import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import com.alibaba.fastjson.asm.Label;
import com.slzhibo.library.p018ui.view.widget.pop.basepopup.BasePopupWindow;
import java.util.HashMap;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p425b.PopupBlurOption;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.C5951a;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.AnimationHelper;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c.p428d.ScaleConfig;

/* renamed from: e.t.a.h.f.k.y.a.k */
/* loaded from: classes2.dex */
public class QuickPopupConfig implements BasePopupFlag, ClearMemoryObject {

    /* renamed from: A */
    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> f19944A;

    /* renamed from: B */
    public volatile boolean f19945B;

    /* renamed from: b */
    public int f19946b;

    /* renamed from: c */
    public Animation f19947c;

    /* renamed from: d */
    public Animation f19948d;

    /* renamed from: e */
    public Animator f19949e;

    /* renamed from: f */
    public Animator f19950f;

    /* renamed from: h */
    public BasePopupWindow.AbstractC2952f f19952h;

    /* renamed from: i */
    public C5951a.AbstractC5954c f19953i;

    /* renamed from: j */
    public BasePopupWindow.AbstractC2949c f19954j;

    /* renamed from: k */
    public BasePopupWindow.AbstractC2951e f19955k;

    /* renamed from: l */
    public PopupBlurOption f19956l;

    /* renamed from: o */
    public int f19959o;

    /* renamed from: p */
    public int f19960p;

    /* renamed from: q */
    public int f19961q;

    /* renamed from: r */
    public int f19962r;

    /* renamed from: u */
    public int f19965u;

    /* renamed from: v */
    public int f19966v;

    /* renamed from: w */
    public int f19967w;

    /* renamed from: x */
    public int f19968x;

    /* renamed from: z */
    public View f19970z;

    /* renamed from: g */
    public int f19951g = 151912637;

    /* renamed from: m */
    public int f19957m = 17;

    /* renamed from: n */
    public int f19958n = 48;

    /* renamed from: s */
    public int f19963s = 805306368;

    /* renamed from: t */
    public int f19964t = Label.FORWARD_REFERENCE_TYPE_SHORT;

    /* renamed from: y */
    public Drawable f19969y = new ColorDrawable(BasePopupWindow.f9114k);

    public QuickPopupConfig() {
        if (Build.VERSION.SDK_INT == 23) {
            this.f19951g &= -129;
        }
    }

    /* renamed from: A */
    public static QuickPopupConfig m1771A() {
        QuickPopupConfig kVar = new QuickPopupConfig();
        AnimationHelper.C5955a a = AnimationHelper.m1668a();
        a.m1669a(ScaleConfig.f20013t);
        kVar.m1763b(a.m1665b());
        AnimationHelper.C5955a a2 = AnimationHelper.m1668a();
        a2.m1669a(ScaleConfig.f20013t);
        kVar.m1767a(a2.m1667a());
        kVar.m1762b(Build.VERSION.SDK_INT != 23);
        return kVar;
    }

    /* renamed from: a */
    public QuickPopupConfig m1767a(Animation animation) {
        this.f19948d = animation;
        return this;
    }

    /* renamed from: b */
    public QuickPopupConfig m1763b(Animation animation) {
        this.f19947c = animation;
        return this;
    }

    /* renamed from: c */
    public int m1761c() {
        return this.f19946b;
    }

    /* renamed from: d */
    public Animation m1760d() {
        return this.f19948d;
    }

    /* renamed from: e */
    public Animator m1759e() {
        return this.f19950f;
    }

    /* renamed from: f */
    public BasePopupWindow.AbstractC2952f m1758f() {
        return this.f19952h;
    }

    /* renamed from: g */
    public int m1757g() {
        return this.f19957m;
    }

    /* renamed from: h */
    public BasePopupWindow.AbstractC2949c m1756h() {
        return this.f19954j;
    }

    /* renamed from: i */
    public View m1755i() {
        return this.f19970z;
    }

    /* renamed from: j */
    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> m1754j() {
        return this.f19944A;
    }

    /* renamed from: k */
    public int m1753k() {
        return this.f19961q;
    }

    /* renamed from: l */
    public int m1752l() {
        return this.f19962r;
    }

    /* renamed from: m */
    public int m1751m() {
        return this.f19968x;
    }

    /* renamed from: n */
    public int m1750n() {
        return this.f19966v;
    }

    /* renamed from: o */
    public int m1749o() {
        return this.f19967w;
    }

    /* renamed from: p */
    public int m1748p() {
        return this.f19965u;
    }

    /* renamed from: q */
    public int m1747q() {
        return this.f19959o;
    }

    /* renamed from: r */
    public int m1746r() {
        return this.f19960p;
    }

    /* renamed from: s */
    public BasePopupWindow.AbstractC2951e m1745s() {
        return this.f19955k;
    }

    /* renamed from: t */
    public C5951a.AbstractC5954c m1744t() {
        return this.f19953i;
    }

    /* renamed from: u */
    public int m1743u() {
        return this.f19964t;
    }

    /* renamed from: v */
    public int m1742v() {
        return this.f19963s;
    }

    /* renamed from: w */
    public PopupBlurOption m1741w() {
        return this.f19956l;
    }

    /* renamed from: x */
    public Animation m1740x() {
        return this.f19947c;
    }

    /* renamed from: y */
    public Animator m1739y() {
        return this.f19949e;
    }

    /* renamed from: z */
    public boolean m1738z() {
        return this.f19945B;
    }

    /* renamed from: a */
    public QuickPopupConfig m1769a(int i) {
        this.f19946b = i;
        return this;
    }

    /* renamed from: b */
    public QuickPopupConfig m1762b(boolean z) {
        m1768a(128, z);
        return this;
    }

    /* renamed from: a */
    public int m1770a() {
        return this.f19958n;
    }

    /* renamed from: b */
    public QuickPopupConfig m1764b(int i) {
        this.f19957m = i;
        return this;
    }

    /* renamed from: a */
    public final void m1768a(int i, boolean z) {
        if (!z) {
            this.f19951g = (i ^ (-1)) & this.f19951g;
            return;
        }
        this.f19951g = i | this.f19951g;
    }

    /* renamed from: b */
    public Drawable m1765b() {
        return this.f19969y;
    }

    /* renamed from: a */
    public void m1766a(boolean z) {
        this.f19945B = true;
        PopupBlurOption cVar = this.f19956l;
        if (cVar != null) {
            cVar.m1712a();
        }
        this.f19947c = null;
        this.f19948d = null;
        this.f19949e = null;
        this.f19950f = null;
        this.f19952h = null;
        this.f19955k = null;
        this.f19969y = null;
        this.f19970z = null;
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> hashMap = this.f19944A;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f19954j = null;
        this.f19953i = null;
        this.f19944A = null;
    }
}
