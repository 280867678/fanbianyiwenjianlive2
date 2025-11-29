package razerdp.basepopup;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import razerdp.basepopup.BasePopupWindow;
import razerdp.blur.C21685c;
import razerdp.library.C21686R;
import razerdp.p604a.AbstractC21622a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class BasePopupHelper implements AbstractC21647b, AbstractC21659h, AbstractC21664j, AbstractC21665k, AbstractC21666l {

    /* renamed from: B */
    private static int f67121B = 0;

    /* renamed from: v */
    static final int f67122v = -2;

    /* renamed from: w */
    static final int f67123w = -2;

    /* renamed from: x */
    private static final int f67124x = C21686R.C21688id.base_popup_content_root;

    /* renamed from: C */
    private Animation f67126C;

    /* renamed from: D */
    private Animator f67127D;

    /* renamed from: E */
    private Animation f67128E;

    /* renamed from: F */
    private Animator f67129F;

    /* renamed from: G */
    private BasePopupWindow.AbstractC21637f f67130G;

    /* renamed from: H */
    private BasePopupWindow.AbstractC21635d f67131H;

    /* renamed from: K */
    private int f67134K;

    /* renamed from: L */
    private int f67135L;

    /* renamed from: M */
    private int f67136M;

    /* renamed from: N */
    private int f67137N;

    /* renamed from: O */
    private int f67138O;

    /* renamed from: P */
    private int f67139P;

    /* renamed from: R */
    private int f67141R;

    /* renamed from: S */
    private int f67142S;

    /* renamed from: T */
    private C21685c f67143T;

    /* renamed from: W */
    private View f67146W;

    /* renamed from: X */
    private AbstractC21664j f67147X;

    /* renamed from: Y */
    private AbstractC21665k f67148Y;

    /* renamed from: Z */
    private AbstractC21666l f67149Z;

    /* renamed from: aa */
    private AbstractC21659h f67150aa;

    /* renamed from: ab */
    private AbstractC21622a f67151ab;

    /* renamed from: ad */
    private ViewGroup.MarginLayoutParams f67153ad;

    /* renamed from: af */
    private int f67155af;

    /* renamed from: ag */
    private int f67156ag;

    /* renamed from: ah */
    private int f67157ah;

    /* renamed from: ai */
    private int f67158ai;

    /* renamed from: aj */
    private C21627a f67159aj;

    /* renamed from: y */
    private ShowMode f67160y = ShowMode.SCREEN;

    /* renamed from: z */
    private int f67161z = f67124x;

    /* renamed from: A */
    private int f67125A = 125;

    /* renamed from: I */
    private BasePopupWindow.GravityMode f67132I = BasePopupWindow.GravityMode.RELATIVE_TO_ANCHOR;

    /* renamed from: J */
    private int f67133J = 0;

    /* renamed from: U */
    private Drawable f67144U = new ColorDrawable(BasePopupWindow.DEFAULT_BACKGROUND_COLOR);

    /* renamed from: V */
    private int f67145V = 48;

    /* renamed from: ac */
    private int f67152ac = 16;

    /* renamed from: ae */
    private Point f67154ae = new Point();

    /* renamed from: Q */
    private int[] f67140Q = new int[2];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum ShowMode {
        RELATIVE_TO_ANCHOR,
        SCREEN,
        POSITION
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: razerdp.basepopup.BasePopupHelper$a */
    /* loaded from: classes.dex */
    public static class C21627a {

        /* renamed from: a */
        WeakReference<View> f67163a;

        /* renamed from: b */
        boolean f67164b;

        C21627a(View view, boolean z) {
            this.f67163a = new WeakReference<>(view);
            this.f67164b = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BasePopupHelper(AbstractC21664j jVar) {
        this.f67147X = jVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m788a(AbstractC21665k kVar) {
        this.f67148Y = kVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m787a(AbstractC21666l lVar) {
        this.f67149Z = lVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m789a(AbstractC21659h hVar) {
        this.f67150aa = hVar;
        return this;
    }

    /* renamed from: a */
    public View m801a(Context context, int i) {
        try {
            View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            if (layoutParams == null) {
                return null;
            }
            m797a(layoutParams);
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                this.f67153ad = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                if ((this.f67125A & 16777216) != 0) {
                    this.f67153ad.width = this.f67138O;
                }
                if ((this.f67125A & 33554432) != 0) {
                    this.f67153ad.height = this.f67139P;
                }
                return inflate;
            }
            this.f67153ad = new ViewGroup.MarginLayoutParams(layoutParams);
            if ((this.f67125A & 16777216) != 0) {
                this.f67153ad.width = this.f67138O;
            }
            if ((this.f67125A & 33554432) != 0) {
                this.f67153ad.height = this.f67139P;
            }
            return inflate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private void m797a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                m792a(this.f67132I, ((LinearLayout.LayoutParams) layoutParams).gravity);
            } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                m792a(this.f67132I, ((FrameLayout.LayoutParams) layoutParams).gravity);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Animation m806a() {
        return this.f67126C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m796a(Animation animation) {
        Animation animation2 = this.f67126C;
        if (animation2 == animation) {
            return this;
        }
        if (animation2 != null) {
            animation2.cancel();
        }
        this.f67126C = animation;
        m786a(this.f67143T);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public Animator m784b() {
        return this.f67127D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m802a(Animator animator) {
        Animator animator2 = this.f67127D;
        if (animator2 == animator) {
            return this;
        }
        if (animator2 != null) {
            animator2.cancel();
        }
        this.f67127D = animator;
        m786a(this.f67143T);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Animation m776c() {
        return this.f67128E;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BasePopupHelper m779b(Animation animation) {
        Animation animation2 = this.f67128E;
        if (animation2 == animation) {
            return this;
        }
        if (animation2 != null) {
            animation2.cancel();
        }
        this.f67128E = animation;
        m786a(this.f67143T);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public Animator m770d() {
        return this.f67129F;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BasePopupHelper m781b(Animator animator) {
        Animator animator2 = this.f67129F;
        if (animator2 == animator) {
            return this;
        }
        if (animator2 != null) {
            animator2.cancel();
        }
        this.f67129F = animator;
        m786a(this.f67143T);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m766e() {
        return (this.f67125A & 50331648) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m762f() {
        if ((this.f67125A & 16777216) != 0) {
            return this.f67138O;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f67153ad;
        if (marginLayoutParams != null) {
            return marginLayoutParams.width;
        }
        return this.f67138O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m805a(int i) {
        this.f67138O = i;
        if (i != -2) {
            m803a(16777216, true);
            ViewGroup.MarginLayoutParams marginLayoutParams = this.f67153ad;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = i;
            }
        } else {
            m803a(16777216, false);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m759g() {
        if ((this.f67125A & 33554432) != 0) {
            return this.f67139P;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.f67153ad;
        if (marginLayoutParams != null) {
            return marginLayoutParams.height;
        }
        return this.f67139P;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BasePopupHelper m783b(int i) {
        this.f67139P = i;
        if (i != -2) {
            m803a(33554432, true);
            ViewGroup.MarginLayoutParams marginLayoutParams = this.f67153ad;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = i;
            }
        } else {
            m803a(33554432, false);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m756h() {
        return this.f67136M;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public BasePopupHelper m775c(int i) {
        this.f67136M = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m754i() {
        return this.f67137N;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BasePopupHelper m769d(int i) {
        this.f67137N = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public boolean m752j() {
        return (this.f67125A & 64) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m795a(PopupWindow popupWindow, boolean z) {
        if (popupWindow == null) {
            return this;
        }
        m803a(64, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public boolean m750k() {
        return (this.f67125A & 256) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m785a(boolean z) {
        m803a(256, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m804a(int i, int i2) {
        int[] iArr = this.f67140Q;
        iArr[0] = i;
        iArr[1] = i2;
        this.f67142S = 1;
        this.f67141R = 1;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public BasePopupWindow.GravityMode m748l() {
        return this.f67132I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int m746m() {
        return this.f67133J;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m792a(BasePopupWindow.GravityMode gravityMode, int i) {
        if (i == this.f67133J && this.f67132I == gravityMode) {
            return this;
        }
        this.f67132I = gravityMode;
        this.f67133J = i;
        return this;
    }

    /* renamed from: b */
    public BasePopupHelper m777b(boolean z) {
        m803a(16, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public int m745n() {
        return this.f67134K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BasePopupHelper m765e(int i) {
        this.f67134K = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public int m744o() {
        return this.f67135L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public BasePopupHelper m761f(int i) {
        this.f67135L = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public boolean m743p() {
        return (this.f67125A & 512) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BasePopupHelper m778b(PopupWindow popupWindow, boolean z) {
        if (popupWindow == null) {
            return this;
        }
        m803a(512, z);
        popupWindow.setSoftInputMode(z ? 16 : 1);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public BasePopupHelper m758g(int i) {
        this.f67152ac = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public boolean m742q() {
        return (this.f67125A & 128) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public BasePopupHelper m771c(boolean z) {
        m803a(128, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public BasePopupWindow.AbstractC21637f m741r() {
        return this.f67130G;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m790a(BasePopupWindow.AbstractC21637f fVar) {
        this.f67130G = fVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public BasePopupWindow.AbstractC21635d m740s() {
        return this.f67131H;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m791a(BasePopupWindow.AbstractC21635d dVar) {
        this.f67131H = dVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public boolean m739t() {
        return (this.f67125A & 1) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public BasePopupHelper m772c(PopupWindow popupWindow, boolean z) {
        if (popupWindow == null) {
            return this;
        }
        m803a(1, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public boolean m738u() {
        return (this.f67125A & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BasePopupHelper m768d(PopupWindow popupWindow, boolean z) {
        if (popupWindow == null) {
            return this;
        }
        m803a(2, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public BasePopupHelper m767d(boolean z) {
        m803a(32, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m794a(AbstractC21622a aVar) {
        this.f67151ab = aVar;
        return this;
    }

    /* renamed from: a */
    BasePopupHelper m799a(View view) {
        if (view == null) {
            return this;
        }
        view.getLocationOnScreen(this.f67140Q);
        this.f67142S = view.getWidth();
        this.f67141R = view.getHeight();
        return this;
    }

    /* renamed from: v */
    public Point m737v() {
        return this.f67154ae;
    }

    /* renamed from: b */
    public Point m782b(int i, int i2) {
        this.f67154ae.set(i, i2);
        return this.f67154ae;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w */
    public int m736w() {
        return this.f67142S;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public int m735x() {
        return this.f67141R;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: y */
    public int m734y() {
        return this.f67140Q[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public int m733z() {
        return this.f67140Q[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: A */
    public boolean m831A() {
        return (this.f67125A & 4) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: B */
    public boolean m830B() {
        return (this.f67125A & 32) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BasePopupHelper m764e(PopupWindow popupWindow, boolean z) {
        if (popupWindow == null) {
            return this;
        }
        m803a(4, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: C */
    public boolean m829C() {
        return (this.f67125A & 8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public BasePopupHelper m763e(boolean z) {
        m803a(8, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: D */
    public C21685c m828D() {
        return this.f67143T;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m786a(C21685c cVar) {
        this.f67143T = cVar;
        if (cVar != null) {
            if (cVar.m497d() <= 0) {
                long E = m827E();
                if (E > 0) {
                    cVar.m505a(E);
                }
            }
            if (cVar.m496e() <= 0) {
                long F = m826F();
                if (F > 0) {
                    cVar.m500b(F);
                }
            }
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: E */
    public long m827E() {
        long j;
        Animation animation = this.f67126C;
        if (animation != null) {
            j = animation.getDuration();
        } else {
            Animator animator = this.f67127D;
            j = animator != null ? m774c(animator) : 0L;
        }
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: F */
    public long m826F() {
        long j;
        Animation animation = this.f67128E;
        if (animation != null) {
            j = animation.getDuration();
        } else {
            Animator animator = this.f67129F;
            j = animator != null ? m774c(animator) : 0L;
        }
        if (j < 0) {
            return 500L;
        }
        return j;
    }

    /* renamed from: c */
    private long m774c(Animator animator) {
        if (animator == null) {
            return -1L;
        }
        if (!(animator instanceof AnimatorSet)) {
            return animator.getDuration();
        }
        AnimatorSet animatorSet = (AnimatorSet) animator;
        long duration = animatorSet.getDuration();
        if (duration >= 0) {
            return duration;
        }
        Iterator<Animator> it2 = animatorSet.getChildAnimations().iterator();
        while (it2.hasNext()) {
            duration = Math.max(duration, it2.next().getDuration());
        }
        return duration;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G */
    public Drawable m825G() {
        return this.f67144U;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public BasePopupHelper m800a(Drawable drawable) {
        this.f67144U = drawable;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: H */
    public boolean m824H() {
        return (this.f67125A & 1024) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public BasePopupHelper m760f(boolean z) {
        m803a(1024, z);
        if (!z) {
            m755h(0);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: I */
    public int m823I() {
        if (m824H() && this.f67145V == 0) {
            this.f67145V = 48;
        }
        return this.f67145V;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public BasePopupHelper m755h(int i) {
        this.f67145V = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: J */
    public boolean m822J() {
        C21685c cVar = this.f67143T;
        return cVar != null && cVar.m493h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: K */
    public boolean m821K() {
        return (this.f67125A & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: L */
    public ViewGroup.MarginLayoutParams m820L() {
        return this.f67153ad;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: M */
    public int m819M() {
        return f67121B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: N */
    public AbstractC21622a m818N() {
        return this.f67151ab;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BasePopupHelper m780b(View view) {
        if (view == null) {
            return this;
        }
        if (view.getId() == -1) {
            view.setId(f67124x);
        }
        this.f67161z = view.getId();
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: O */
    public int m817O() {
        return this.f67161z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: P */
    public int m816P() {
        return this.f67152ac;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: Q */
    public View m815Q() {
        return this.f67146W;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public BasePopupHelper m773c(View view) {
        this.f67146W = view;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: R */
    public int m814R() {
        return this.f67155af;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public BasePopupHelper m753i(int i) {
        this.f67155af = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: S */
    public int m813S() {
        return this.f67156ag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public BasePopupHelper m751j(int i) {
        this.f67156ag = i;
        return this;
    }

    /* renamed from: T */
    ShowMode m812T() {
        return this.f67160y;
    }

    /* renamed from: a */
    BasePopupHelper m793a(ShowMode showMode) {
        this.f67160y = showMode;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: U */
    public int m811U() {
        return this.f67157ah;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public BasePopupHelper m749k(int i) {
        this.f67157ah = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: V */
    public int m810V() {
        return this.f67158ai;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public BasePopupHelper m747l(int i) {
        this.f67158ai = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public BasePopupHelper m757g(boolean z) {
        m803a(2048, z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: W */
    public boolean m809W() {
        return (this.f67125A & 2048) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m798a(View view, boolean z) {
        this.f67159aj = new C21627a(view, z);
        if (z) {
            m793a(ShowMode.POSITION);
        } else {
            m793a(view == null ? ShowMode.SCREEN : ShowMode.RELATIVE_TO_ANCHOR);
        }
        m799a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: X */
    public void m808X() {
        if (Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22) {
            f67121B++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: Y */
    public void m807Y() {
        if (Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22) {
            f67121B--;
            f67121B = Math.max(0, f67121B);
        }
    }

    /* renamed from: a */
    private void m803a(int i, boolean z) {
        if (!z) {
            this.f67125A = (i ^ (-1)) & this.f67125A;
            return;
        }
        this.f67125A |= i;
        if (i == 128) {
            this.f67125A |= 256;
        }
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onBeforeDismiss() {
        return this.f67147X.onBeforeDismiss();
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean callDismissAtOnce() {
        return this.f67147X.callDismissAtOnce();
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onDispatchKeyEvent(KeyEvent keyEvent) {
        return this.f67147X.onDispatchKeyEvent(keyEvent);
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f67147X.onInterceptTouchEvent(motionEvent);
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f67147X.onTouchEvent(motionEvent);
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onBackPressed() {
        return this.f67147X.onBackPressed();
    }

    @Override // razerdp.basepopup.AbstractC21664j
    public boolean onOutSideTouch() {
        return this.f67147X.onOutSideTouch();
    }

    @Override // razerdp.basepopup.AbstractC21665k
    /* renamed from: h */
    public void mo634h(boolean z) {
        AbstractC21665k kVar = this.f67148Y;
        if (kVar != null) {
            kVar.mo634h(z);
        }
    }

    @Override // razerdp.basepopup.AbstractC21665k
    /* renamed from: i */
    public void mo633i(boolean z) {
        AbstractC21665k kVar = this.f67148Y;
        if (kVar != null) {
            kVar.mo633i(z);
        }
    }

    @Override // razerdp.basepopup.AbstractC21666l
    public void onAnchorTop() {
        AbstractC21666l lVar = this.f67149Z;
        if (lVar != null) {
            lVar.onAnchorTop();
        }
    }

    @Override // razerdp.basepopup.AbstractC21666l
    public void onAnchorBottom() {
        AbstractC21666l lVar = this.f67149Z;
        if (lVar != null) {
            lVar.onAnchorBottom();
        }
    }

    @Override // razerdp.basepopup.AbstractC21659h
    /* renamed from: a */
    public void mo641a(int i, int i2, boolean z, boolean z2) {
        AbstractC21659h hVar = this.f67150aa;
        if (hVar != null) {
            hVar.mo641a(i, i2, z, z2);
        }
    }

    @Override // razerdp.basepopup.AbstractC21665k
    /* renamed from: Z */
    public boolean mo635Z() {
        C21627a aVar = this.f67159aj;
        if (aVar == null) {
            return false;
        }
        m798a(aVar.f67163a == null ? null : this.f67159aj.f67163a.get(), this.f67159aj.f67164b);
        return false;
    }
}
