package com.lxj.xpopup.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.lxj.xpopup.d.j;
import com.lxj.xpopup.e.b;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes2.dex */
public abstract class BasePopupView extends FrameLayout implements com.lxj.xpopup.e.d.c {
    private static Stack<BasePopupView> B0 = new Stack<>();
    private float A0;
    public com.lxj.xpopup.core.a o0;
    protected com.lxj.xpopup.c.b p0;
    protected com.lxj.xpopup.c.e q0;
    private int r0;
    public PopupStatus s0;
    private boolean t0;
    private boolean u0;
    private Runnable v0;
    private i w0;
    private Runnable x0;
    Runnable y0;
    private float z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.c(false);
            BasePopupView.this.getPopupContentView().setAlpha(1.0f);
            BasePopupView.this.u();
            j jVar = BasePopupView.this.o0.n;
            if (jVar != null) {
                jVar.d();
            }
            BasePopupView.this.h();
            BasePopupView.this.f();
            BasePopupView basePopupView = BasePopupView.this;
            if (!(basePopupView instanceof FullScreenPopupView)) {
                basePopupView.i();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements b.AbstractC0274b {
        b() {
        }

        @Override // com.lxj.xpopup.e.b.AbstractC0274b
        public void a(int i) {
            if (i == 0) {
                com.lxj.xpopup.e.c.c(BasePopupView.this);
                BasePopupView.this.u0 = false;
                return;
            }
            com.lxj.xpopup.e.c.a(i, BasePopupView.this);
            BasePopupView.this.u0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BasePopupView.this.getParent() != null) {
                ((ViewGroup) BasePopupView.this.getParent()).removeView(BasePopupView.this);
            }
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.o0.o.addView(basePopupView, new FrameLayout.LayoutParams(-1, -1));
            BasePopupView.this.k();
        }
    }

    /* loaded from: classes2.dex */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.s0 = PopupStatus.Show;
            basePopupView.q();
            BasePopupView basePopupView2 = BasePopupView.this;
            if (basePopupView2 instanceof FullScreenPopupView) {
                basePopupView2.i();
            }
            com.lxj.xpopup.core.a aVar = BasePopupView.this.o0;
            if (!(aVar == null || (jVar = aVar.n) == null)) {
                jVar.b();
            }
            if (com.lxj.xpopup.e.c.a((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.u0) {
                com.lxj.xpopup.e.c.a(com.lxj.xpopup.e.c.a((Activity) BasePopupView.this.getContext()), BasePopupView.this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePopupView.this.c();
        }
    }

    /* loaded from: classes2.dex */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar;
            BasePopupView.this.p();
            com.lxj.xpopup.core.a aVar = BasePopupView.this.o0;
            if (!(aVar == null || (jVar = aVar.n) == null)) {
                jVar.onDismiss();
            }
            Runnable runnable = BasePopupView.this.y0;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.y0 = null;
            }
            BasePopupView.this.s0 = PopupStatus.Dismiss;
            com.lxj.xpopup.e.d.a.a().b(BasePopupView.this);
            if (!BasePopupView.B0.isEmpty()) {
                BasePopupView.B0.pop();
            }
            com.lxj.xpopup.core.a aVar2 = BasePopupView.this.o0;
            if (aVar2 != null && aVar2.w) {
                if (!BasePopupView.B0.isEmpty()) {
                    ((BasePopupView) BasePopupView.B0.get(BasePopupView.B0.size() - 1)).i();
                } else {
                    View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                    findViewById.setFocusable(true);
                    findViewById.setFocusableInTouchMode(true);
                }
            }
            BasePopupView basePopupView = BasePopupView.this;
            ViewGroup viewGroup = basePopupView.o0.o;
            if (viewGroup != null) {
                viewGroup.removeView(basePopupView);
                BasePopupView basePopupView2 = BasePopupView.this;
                com.lxj.xpopup.e.b.a(basePopupView2.o0.o, basePopupView2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8076a = new int[PopupAnimation.values().length];

        static {
            try {
                f8076a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8076a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8076a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8076a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8076a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8076a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8076a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8076a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8076a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8076a[PopupAnimation.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8076a[PopupAnimation.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8076a[PopupAnimation.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8076a[PopupAnimation.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f8076a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f8076a[PopupAnimation.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class h implements View.OnKeyListener {
        h() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            j jVar;
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.o0.f8082b.booleanValue() && ((jVar = BasePopupView.this.o0.n) == null || !jVar.c())) {
                BasePopupView.this.d();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class i implements Runnable {
        View o0;
        boolean p0 = false;

        public i(View view) {
            this.o0 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.o0;
            if (view != null && !this.p0) {
                this.p0 = true;
                com.lxj.xpopup.e.b.b(view);
            }
        }
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.s0 = PopupStatus.Dismiss;
        this.t0 = false;
        this.u0 = false;
        this.v0 = new d();
        this.x0 = new f();
        this.r0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.q0 = new com.lxj.xpopup.c.e(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.p0 == null) {
            com.lxj.xpopup.c.b bVar = this.o0.i;
            if (bVar != null) {
                this.p0 = bVar;
                this.p0.f8061a = getPopupContentView();
            } else {
                this.p0 = j();
                if (this.p0 == null) {
                    this.p0 = getPopupAnimator();
                }
            }
            this.q0.d();
            com.lxj.xpopup.c.b bVar2 = this.p0;
            if (bVar2 != null) {
                bVar2.d();
            }
        }
    }

    protected void c(boolean z) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        int i2 = 0;
        boolean z2 = z || com.lxj.xpopup.e.c.c(getContext());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            if (z2) {
                i2 = com.lxj.xpopup.e.c.a();
            }
            layoutParams.bottomMargin = i2;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = z2 ? com.lxj.xpopup.e.c.a() : 0;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (z2) {
                i2 = com.lxj.xpopup.e.c.a();
            }
            layoutParams.rightMargin = i2;
        }
        setLayoutParams(layoutParams);
    }

    protected void d() {
        if (com.lxj.xpopup.e.b.f8090a == 0) {
            c();
        } else {
            com.lxj.xpopup.e.b.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        if (this.o0.m.booleanValue()) {
            com.lxj.xpopup.e.b.a(this);
        }
        removeCallbacks(this.x0);
        postDelayed(this.x0, getAnimationDuration());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
        removeCallbacks(this.v0);
        postDelayed(this.v0, getAnimationDuration());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g() {
        if (this.o0.e.booleanValue()) {
            this.q0.a();
        }
        com.lxj.xpopup.c.b bVar = this.p0;
        if (bVar != null) {
            bVar.a();
        }
    }

    public int getAnimationDuration() {
        if (this.o0.h == PopupAnimation.NoAnimation) {
            return 10;
        }
        return com.lxj.xpopup.b.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getImplLayoutId() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxHeight() {
        return this.o0.l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxWidth() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.lxj.xpopup.c.b getPopupAnimator() {
        return null;
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    protected int getPopupHeight() {
        return 0;
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    protected abstract int getPopupLayoutId();

    protected int getPopupWidth() {
        return 0;
    }

    protected View getTargetSizeView() {
        return getPopupContentView();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        if (this.o0.e.booleanValue()) {
            this.q0.e = this.o0.h == PopupAnimation.NoAnimation;
            this.q0.b();
        }
        com.lxj.xpopup.c.b bVar = this.p0;
        if (bVar != null) {
            bVar.b();
        }
    }

    public void i() {
        if (this.o0.w) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!B0.contains(this)) {
                B0.push(this);
            }
        }
        setOnKeyListener(new h());
        if (!this.o0.x) {
            a((View) this);
        }
        ArrayList arrayList = new ArrayList();
        com.lxj.xpopup.e.c.a(arrayList, (ViewGroup) getPopupContentView());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            EditText editText = (EditText) arrayList.get(i2);
            editText.setOnKeyListener(new h());
            if (i2 == 0 && this.o0.x) {
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                a(editText);
            }
        }
    }

    protected com.lxj.xpopup.c.b j() {
        PopupAnimation popupAnimation;
        com.lxj.xpopup.core.a aVar = this.o0;
        if (aVar == null || (popupAnimation = aVar.h) == null) {
            return null;
        }
        switch (g.f8076a[popupAnimation.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return new com.lxj.xpopup.c.c(getPopupContentView(), this.o0.h);
            case 6:
            case 7:
            case 8:
            case 9:
                return new com.lxj.xpopup.c.f(getPopupContentView(), this.o0.h);
            case 10:
            case 11:
            case 12:
            case 13:
                return new com.lxj.xpopup.c.g(getPopupContentView(), this.o0.h);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return new com.lxj.xpopup.c.d(getPopupContentView(), this.o0.h);
            case 22:
                return new com.lxj.xpopup.c.a();
            default:
                return null;
        }
    }

    protected void k() {
        PopupStatus popupStatus = this.s0;
        PopupStatus popupStatus2 = PopupStatus.Showing;
        if (popupStatus != popupStatus2) {
            this.s0 = popupStatus2;
            com.lxj.xpopup.e.d.a.a().a(getContext());
            com.lxj.xpopup.e.d.a.a().a(this);
            if (!this.t0) {
                l();
            }
            if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
                com.lxj.xpopup.e.c.a(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
            }
            if (!this.t0) {
                this.t0 = true;
                o();
                j jVar = this.o0.n;
                if (jVar != null) {
                    jVar.a();
                }
            }
            postDelayed(new a(), 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
    }

    public boolean m() {
        return this.s0 == PopupStatus.Dismiss;
    }

    public boolean n() {
        return this.s0 != PopupStatus.Dismiss;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B0.clear();
        removeCallbacks(this.v0);
        removeCallbacks(this.x0);
        com.lxj.xpopup.e.b.a(this.o0.o, this);
        i iVar = this.w0;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
        this.s0 = PopupStatus.Dismiss;
        this.w0 = null;
        this.u0 = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!com.lxj.xpopup.e.c.a(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.z0 = motionEvent.getX();
                this.A0 = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.z0, 2.0d) + Math.pow(motionEvent.getY() - this.A0, 2.0d))) < this.r0 && this.o0.f8083c.booleanValue()) {
                    c();
                }
                this.z0 = 0.0f;
                this.A0 = 0.0f;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p() {
    }

    protected void q() {
    }

    public BasePopupView r() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.o0.o = (ViewGroup) activity.getWindow().getDecorView();
        com.lxj.xpopup.e.b.a(activity, this, new b());
        this.o0.o.post(new c());
        return this;
    }

    public void s() {
        if (n()) {
            c();
        } else {
            r();
        }
    }

    @Override // com.lxj.xpopup.e.d.c
    public void b(boolean z) {
        if (!z) {
            b();
        } else {
            c(true);
        }
    }

    protected void a(View view) {
        if (this.o0.m.booleanValue()) {
            i iVar = this.w0;
            if (iVar == null) {
                this.w0 = new i(view);
            } else {
                removeCallbacks(iVar);
            }
            postDelayed(this.w0, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    public void a(long j) {
        if (j < 0) {
            j = 0;
        }
        postDelayed(new e(), j);
    }

    public void a(long j, Runnable runnable) {
        this.y0 = runnable;
        a(j);
    }

    public void a(Runnable runnable) {
        this.y0 = runnable;
        c();
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.s0 = PopupStatus.Dismiss;
        this.t0 = false;
        this.u0 = false;
        this.v0 = new d();
        this.x0 = new f();
    }

    public void c() {
        PopupStatus popupStatus = this.s0;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus != popupStatus2) {
            this.s0 = popupStatus2;
            if (this.o0.m.booleanValue()) {
                com.lxj.xpopup.e.b.a(this);
            }
            clearFocus();
            g();
            e();
        }
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.s0 = PopupStatus.Dismiss;
        this.t0 = false;
        this.u0 = false;
        this.v0 = new d();
        this.x0 = new f();
    }
}
