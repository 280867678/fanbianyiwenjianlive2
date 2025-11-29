package razerdp.basepopup;

import android.animation.Animator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import razerdp.basepopup.BasePopupWindow;
import razerdp.blur.C21685c;
import razerdp.util.C21698d;

/* renamed from: razerdp.basepopup.o */
/* loaded from: classes.dex */
public class C21670o implements AbstractC21647b {

    /* renamed from: B */
    protected BasePopupWindow.AbstractC21637f f67287B;

    /* renamed from: C */
    protected WeakReference<BasePopupWindow.AbstractC21636e> f67288C;

    /* renamed from: D */
    protected C21685c f67289D;

    /* renamed from: G */
    protected int f67292G;

    /* renamed from: H */
    protected int f67293H;

    /* renamed from: I */
    protected int f67294I;

    /* renamed from: J */
    protected int f67295J;

    /* renamed from: K */
    protected int f67296K;

    /* renamed from: L */
    protected int f67297L;

    /* renamed from: N */
    protected View f67299N;

    /* renamed from: O */
    HashMap<Integer, Pair<View.OnClickListener, Boolean>> f67300O;

    /* renamed from: v */
    protected int f67301v;

    /* renamed from: w */
    protected Animation f67302w;

    /* renamed from: x */
    protected Animation f67303x;

    /* renamed from: y */
    protected Animator f67304y;

    /* renamed from: z */
    protected Animator f67305z;

    /* renamed from: A */
    public int f67286A = 125;

    /* renamed from: E */
    protected int f67290E = 17;

    /* renamed from: F */
    protected int f67291F = 48;

    /* renamed from: M */
    protected Drawable f67298M = new ColorDrawable(BasePopupWindow.DEFAULT_BACKGROUND_COLOR);

    public C21670o() {
        if (Build.VERSION.SDK_INT == 23) {
            this.f67286A &= -65;
        }
    }

    /* renamed from: a */
    public static C21670o m610a() {
        boolean z = true;
        C21670o b = new C21670o().m602a(C21698d.m464a(true)).m594b(C21698d.m464a(false));
        if (Build.VERSION.SDK_INT == 23) {
            z = false;
        }
        return b.m593b(z);
    }

    /* renamed from: a */
    public C21670o m602a(Animation animation) {
        this.f67302w = animation;
        return this;
    }

    /* renamed from: b */
    public C21670o m594b(Animation animation) {
        this.f67303x = animation;
        return this;
    }

    /* renamed from: a */
    public C21670o m605a(Animator animator) {
        this.f67304y = animator;
        return this;
    }

    /* renamed from: b */
    public C21670o m595b(Animator animator) {
        this.f67305z = animator;
        return this;
    }

    /* renamed from: a */
    public C21670o m601a(BasePopupWindow.AbstractC21637f fVar) {
        this.f67287B = fVar;
        return this;
    }

    /* renamed from: a */
    public C21670o m599a(boolean z) {
        return m598a(z, (BasePopupWindow.AbstractC21636e) null);
    }

    /* renamed from: a */
    public C21670o m598a(boolean z, BasePopupWindow.AbstractC21636e eVar) {
        m606a(2048, z);
        this.f67288C = new WeakReference<>(eVar);
        return this;
    }

    /* renamed from: a */
    public C21670o m600a(C21685c cVar) {
        this.f67289D = cVar;
        return this;
    }

    /* renamed from: a */
    public C21670o m608a(int i, View.OnClickListener onClickListener) {
        return m607a(i, onClickListener, false);
    }

    /* renamed from: a */
    public C21670o m607a(int i, View.OnClickListener onClickListener, boolean z) {
        if (this.f67300O == null) {
            this.f67300O = new HashMap<>();
        }
        this.f67300O.put(Integer.valueOf(i), Pair.create(onClickListener, Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: b */
    public C21670o m593b(boolean z) {
        m606a(64, z);
        return this;
    }

    /* renamed from: a */
    public C21670o m609a(int i) {
        this.f67292G = i;
        return this;
    }

    /* renamed from: b */
    public C21670o m596b(int i) {
        this.f67293H = i;
        return this;
    }

    /* renamed from: c */
    public C21670o m590c(boolean z) {
        m606a(1024, z);
        return this;
    }

    /* renamed from: c */
    public C21670o m591c(int i) {
        this.f67291F = i;
        return this;
    }

    /* renamed from: d */
    public C21670o m587d(boolean z) {
        m606a(128, z);
        return this;
    }

    /* renamed from: a */
    public C21670o m604a(Drawable drawable) {
        this.f67298M = drawable;
        return this;
    }

    /* renamed from: d */
    public C21670o m588d(int i) {
        return m604a(new ColorDrawable(i));
    }

    /* renamed from: e */
    public C21670o m585e(int i) {
        this.f67290E = i;
        return this;
    }

    /* renamed from: e */
    public C21670o m584e(boolean z) {
        m606a(16, z);
        return this;
    }

    /* renamed from: f */
    public C21670o m581f(boolean z) {
        m606a(32, z);
        return this;
    }

    @Deprecated
    /* renamed from: g */
    public C21670o m578g(boolean z) {
        m606a(2, !z);
        return this;
    }

    /* renamed from: h */
    public C21670o m575h(boolean z) {
        m606a(2, z);
        return this;
    }

    /* renamed from: a */
    public C21670o m603a(View view) {
        this.f67299N = view;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C21670o m582f(int i) {
        this.f67301v = i;
        return this;
    }

    /* renamed from: i */
    public C21670o m572i(boolean z) {
        m606a(1, z);
        return this;
    }

    /* renamed from: g */
    public C21670o m579g(int i) {
        this.f67294I = i;
        return this;
    }

    /* renamed from: h */
    public C21670o m576h(int i) {
        this.f67295J = i;
        return this;
    }

    /* renamed from: i */
    public C21670o m573i(int i) {
        this.f67296K = i;
        return this;
    }

    /* renamed from: j */
    public C21670o m570j(int i) {
        this.f67297L = i;
        return this;
    }

    /* renamed from: j */
    public C21670o m569j(boolean z) {
        m606a(4, z);
        return this;
    }

    /* renamed from: k */
    public C21670o m567k(boolean z) {
        m606a(8, z);
        return this;
    }

    /* renamed from: l */
    public C21670o m565l(boolean z) {
        m606a(2048, z);
        return this;
    }

    /* renamed from: b */
    public Animation m597b() {
        return this.f67302w;
    }

    /* renamed from: c */
    public Animation m592c() {
        return this.f67303x;
    }

    /* renamed from: d */
    public Animator m589d() {
        return this.f67304y;
    }

    /* renamed from: e */
    public Animator m586e() {
        return this.f67305z;
    }

    /* renamed from: f */
    public C21685c m583f() {
        return this.f67289D;
    }

    /* renamed from: g */
    public int m580g() {
        return this.f67292G;
    }

    /* renamed from: h */
    public int m577h() {
        return this.f67293H;
    }

    /* renamed from: i */
    public HashMap<Integer, Pair<View.OnClickListener, Boolean>> m574i() {
        return this.f67300O;
    }

    /* renamed from: j */
    public BasePopupWindow.AbstractC21636e m571j() {
        WeakReference<BasePopupWindow.AbstractC21636e> weakReference = this.f67288C;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: k */
    public int m568k() {
        return this.f67291F;
    }

    /* renamed from: l */
    public BasePopupWindow.AbstractC21637f m566l() {
        return this.f67287B;
    }

    /* renamed from: m */
    public Drawable m564m() {
        return this.f67298M;
    }

    /* renamed from: n */
    public int m563n() {
        return this.f67290E;
    }

    /* renamed from: o */
    public int m562o() {
        return this.f67301v;
    }

    /* renamed from: p */
    public View m561p() {
        return this.f67299N;
    }

    /* renamed from: q */
    public int m560q() {
        return this.f67294I;
    }

    /* renamed from: r */
    public int m559r() {
        return this.f67295J;
    }

    /* renamed from: s */
    public int m558s() {
        return this.f67296K;
    }

    /* renamed from: t */
    public int m557t() {
        return this.f67297L;
    }

    /* renamed from: a */
    private void m606a(int i, boolean z) {
        if (!z) {
            this.f67286A = (i ^ (-1)) & this.f67286A;
            return;
        }
        this.f67286A = i | this.f67286A;
    }
}
