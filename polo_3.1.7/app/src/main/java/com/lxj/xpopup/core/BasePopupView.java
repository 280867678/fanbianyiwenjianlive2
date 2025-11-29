package com.lxj.xpopup.core;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.enums.PopupType;
import com.lxj.xpopup.impl.FullScreenPopupView;
import e.q.c.f.b;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes.dex */
public abstract class BasePopupView extends FrameLayout {
    public static Stack<BasePopupView> n = new Stack<>();

    /* renamed from: b  reason: collision with root package name */
    public e.q.c.c.a f2849b;

    /* renamed from: c  reason: collision with root package name */
    public e.q.c.b.b f2850c;

    /* renamed from: d  reason: collision with root package name */
    public e.q.c.b.e f2851d;

    /* renamed from: e  reason: collision with root package name */
    public int f2852e;

    /* renamed from: f  reason: collision with root package name */
    public PopupStatus f2853f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2854g;

    /* renamed from: h  reason: collision with root package name */
    public Runnable f2855h;

    /* renamed from: i  reason: collision with root package name */
    public i f2856i;
    public Runnable j;
    public Runnable k;
    public float l;
    public float m;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) BasePopupView.this.getLayoutParams();
            int rotation = ((WindowManager) BasePopupView.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            int i2 = 0;
            if (rotation == 0) {
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                if (e.q.c.f.c.d(BasePopupView.this.getContext())) {
                    i2 = e.q.c.f.c.b();
                }
                layoutParams.bottomMargin = i2;
            } else if (rotation == 1) {
                layoutParams.bottomMargin = 0;
                layoutParams.rightMargin = e.q.c.f.c.d(BasePopupView.this.getContext()) ? e.q.c.f.c.b() : 0;
                layoutParams.leftMargin = 0;
            } else if (rotation == 3) {
                layoutParams.bottomMargin = 0;
                layoutParams.leftMargin = 0;
                if (e.q.c.f.c.d(BasePopupView.this.getContext())) {
                    i2 = e.q.c.f.c.b();
                }
                layoutParams.rightMargin = i2;
            }
            BasePopupView.this.setLayoutParams(layoutParams);
            BasePopupView.this.getPopupContentView().setAlpha(1.0f);
            BasePopupView basePopupView = BasePopupView.this;
            e.q.c.b.b bVar = basePopupView.f2849b.f11560h;
            if (bVar != null) {
                basePopupView.f2850c = bVar;
                basePopupView.f2850c.f11523a = basePopupView.getPopupContentView();
            } else {
                basePopupView.f2850c = basePopupView.i();
                BasePopupView basePopupView2 = BasePopupView.this;
                if (basePopupView2.f2850c == null) {
                    basePopupView2.f2850c = basePopupView2.getPopupAnimator();
                }
            }
            BasePopupView.this.f2851d.c();
            e.q.c.b.b bVar2 = BasePopupView.this.f2850c;
            if (bVar2 != null) {
                bVar2.c();
            }
            BasePopupView.this.g();
            BasePopupView.this.e();
        }
    }

    /* loaded from: classes.dex */
    public class b implements b.AbstractC0117b {
        public b() {
        }

        @Override // e.q.c.f.b.AbstractC0117b
        public void a(int i2) {
            if (i2 == 0) {
                e.q.c.f.c.b(BasePopupView.this);
            } else {
                e.q.c.f.c.a(i2, BasePopupView.this);
            }
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BasePopupView.this.getParent() != null) {
                ((ViewGroup) BasePopupView.this.getParent()).removeView(BasePopupView.this);
            }
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f2849b.n.addView(basePopupView, new FrameLayout.LayoutParams(-1, -1));
            BasePopupView.this.j();
        }
    }

    /* loaded from: classes.dex */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.q.c.d.h hVar;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f2853f = PopupStatus.Show;
            basePopupView.n();
            e.q.c.c.a aVar = BasePopupView.this.f2849b;
            if (!(aVar == null || (hVar = aVar.m) == null)) {
                hVar.a();
            }
            if (e.q.c.f.c.a((Activity) BasePopupView.this.getContext()) > 0) {
                e.q.c.f.c.a(e.q.c.f.c.a((Activity) BasePopupView.this.getContext()), BasePopupView.this);
            }
            BasePopupView.this.h();
        }
    }

    /* loaded from: classes.dex */
    public class e implements View.OnKeyListener {
        public e() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i2, KeyEvent keyEvent) {
            if (i2 != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.f2849b.f11554b.booleanValue()) {
                BasePopupView.this.c();
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class f implements View.OnKeyListener {
        public f() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i2, KeyEvent keyEvent) {
            if (i2 != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            if (!BasePopupView.this.f2849b.f11554b.booleanValue()) {
                return true;
            }
            BasePopupView.this.c();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.q.c.d.h hVar;
            BasePopupView.this.m();
            e.q.c.c.a aVar = BasePopupView.this.f2849b;
            if (!(aVar == null || (hVar = aVar.m) == null)) {
                hVar.onDismiss();
            }
            Runnable runnable = BasePopupView.this.k;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.k = null;
            }
            BasePopupView.this.f2853f = PopupStatus.Dismiss;
            if (!BasePopupView.n.isEmpty()) {
                BasePopupView.n.pop();
            }
            if (BasePopupView.this.f2849b.v) {
                if (!BasePopupView.n.isEmpty()) {
                    ((BasePopupView) BasePopupView.n.get(BasePopupView.n.size() - 1)).h();
                } else {
                    View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                    findViewById.setFocusable(true);
                    findViewById.setFocusableInTouchMode(true);
                }
            }
            BasePopupView basePopupView = BasePopupView.this;
            ViewGroup viewGroup = basePopupView.f2849b.n;
            if (viewGroup != null) {
                viewGroup.removeView(basePopupView);
                BasePopupView basePopupView2 = BasePopupView.this;
                e.q.c.f.b.a(basePopupView2.f2849b.n, basePopupView2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2864a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f2865b = new int[PopupType.values().length];

        static {
            try {
                f2865b[PopupType.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2865b[PopupType.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2865b[PopupType.AttachView.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2864a = new int[PopupAnimation.values().length];
            try {
                f2864a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2864a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2864a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2864a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2864a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2864a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f2864a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2864a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f2864a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f2864a[PopupAnimation.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f2864a[PopupAnimation.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f2864a[PopupAnimation.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f2864a[PopupAnimation.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f2864a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f2864a[PopupAnimation.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class i implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public View f2866b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2867c = false;

        public i(BasePopupView basePopupView, View view) {
            this.f2866b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f2866b;
            if (view != null && !this.f2867c) {
                this.f2867c = true;
                e.q.c.f.b.b(view);
            }
        }
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.f2853f = PopupStatus.Dismiss;
        this.f2854g = false;
        this.f2855h = new d();
        this.j = new g();
        this.f2852e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f2851d = new e.q.c.b.e(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    public void b() {
    }

    public void c() {
        PopupStatus popupStatus = this.f2853f;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus != popupStatus2) {
            this.f2853f = popupStatus2;
            clearFocus();
            f();
            d();
        }
    }

    public void d() {
        if (this.f2849b.v) {
            e.q.c.f.b.a(this);
        }
        removeCallbacks(this.j);
        postDelayed(this.j, getAnimationDuration());
    }

    public void e() {
        removeCallbacks(this.f2855h);
        postDelayed(this.f2855h, getAnimationDuration());
    }

    public void f() {
        if (this.f2849b.f11557e.booleanValue()) {
            this.f2851d.a();
        }
        e.q.c.b.b bVar = this.f2850c;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void g() {
        if (this.f2849b.f11557e.booleanValue()) {
            this.f2851d.b();
        }
        e.q.c.b.b bVar = this.f2850c;
        if (bVar != null) {
            bVar.b();
        }
    }

    public int getAnimationDuration() {
        return e.q.c.a.a();
    }

    public int getImplLayoutId() {
        return -1;
    }

    public int getMaxHeight() {
        return this.f2849b.k;
    }

    public int getMaxWidth() {
        return 0;
    }

    public e.q.c.b.b getPopupAnimator() {
        PopupType popupType;
        e.q.c.c.a aVar = this.f2849b;
        if (aVar == null || (popupType = aVar.f11553a) == null) {
            return null;
        }
        int i2 = h.f2865b[popupType.ordinal()];
        if (i2 == 1) {
            return new e.q.c.b.c(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
        }
        if (i2 == 2) {
            return new e.q.c.b.g(getPopupContentView(), PopupAnimation.TranslateFromBottom);
        }
        if (i2 != 3) {
            return null;
        }
        return new e.q.c.b.d(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public int getPopupHeight() {
        return 0;
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public abstract int getPopupLayoutId();

    public int getPopupWidth() {
        return 0;
    }

    public View getTargetSizeView() {
        return getPopupContentView();
    }

    public void h() {
        if (this.f2849b.v) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!n.contains(this)) {
                n.push(this);
            }
        }
        setOnKeyListener(new e());
        ArrayList arrayList = new ArrayList();
        e.q.c.f.c.a(arrayList, (ViewGroup) getPopupContentView());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View view = (View) arrayList.get(i2);
            if (i2 == 0) {
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                view.requestFocus();
                if (this.f2849b.l.booleanValue()) {
                    i iVar = this.f2856i;
                    if (iVar == null) {
                        this.f2856i = new i(this, view);
                    } else {
                        removeCallbacks(iVar);
                    }
                    postDelayed(this.f2856i, 10L);
                }
            }
            view.setOnKeyListener(new f());
        }
    }

    public e.q.c.b.b i() {
        PopupAnimation popupAnimation;
        e.q.c.c.a aVar = this.f2849b;
        if (aVar == null || (popupAnimation = aVar.f11559g) == null) {
            return null;
        }
        switch (h.f2864a[popupAnimation.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return new e.q.c.b.c(getPopupContentView(), this.f2849b.f11559g);
            case 6:
            case 7:
            case 8:
            case 9:
                return new e.q.c.b.f(getPopupContentView(), this.f2849b.f11559g);
            case 10:
            case 11:
            case 12:
            case 13:
                return new e.q.c.b.g(getPopupContentView(), this.f2849b.f11559g);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return new e.q.c.b.d(getPopupContentView(), this.f2849b.f11559g);
            case 22:
                return new e.q.c.b.a();
            default:
                return null;
        }
    }

    public void j() {
        PopupStatus popupStatus = this.f2853f;
        PopupStatus popupStatus2 = PopupStatus.Showing;
        if (popupStatus != popupStatus2) {
            this.f2853f = popupStatus2;
            b();
            k();
            if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
                e.q.c.f.c.a(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
            }
            if (!this.f2854g) {
                this.f2854g = true;
                l();
            }
            postDelayed(new a(), 50L);
        }
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }

    public void n() {
    }

    public BasePopupView o() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.f2849b.n = (ViewGroup) activity.getWindow().getDecorView();
        e.q.c.f.b.a(activity, this, new b());
        this.f2849b.n.post(new c());
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f2855h);
        removeCallbacks(this.j);
        e.q.c.f.b.a(this.f2849b.n, this);
        i iVar = this.f2856i;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
        this.f2853f = PopupStatus.Dismiss;
        this.f2856i = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!e.q.c.f.c.a(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.l = motionEvent.getX();
                this.m = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.l, 2.0d) + Math.pow(motionEvent.getY() - this.m, 2.0d))) < this.f2852e && this.f2849b.f11555c.booleanValue()) {
                    c();
                }
                this.l = 0.0f;
                this.m = 0.0f;
            }
        }
        return true;
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2853f = PopupStatus.Dismiss;
        this.f2854g = false;
        this.f2855h = new d();
        this.j = new g();
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f2853f = PopupStatus.Dismiss;
        this.f2854g = false;
        this.f2855h = new d();
        this.j = new g();
    }
}
