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
import java.util.ArrayList;
import java.util.Stack;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p277b.EmptyAnimator;
import p067e.p273q.p276c.p277b.PopupAnimator;
import p067e.p273q.p276c.p277b.ScaleAlphaAnimator;
import p067e.p273q.p276c.p277b.ScrollScaleAnimator;
import p067e.p273q.p276c.p277b.ShadowBgAnimator;
import p067e.p273q.p276c.p277b.TranslateAlphaAnimator;
import p067e.p273q.p276c.p277b.TranslateAnimator;
import p067e.p273q.p276c.p278c.PopupInfo;
import p067e.p273q.p276c.p279d.XPopupCallback;
import p067e.p273q.p276c.p281f.C4757b;
import p067e.p273q.p276c.p281f.XPopupUtils;

/* loaded from: classes.dex */
public abstract class BasePopupView extends FrameLayout {

    /* renamed from: n */
    public static Stack<BasePopupView> f4067n = new Stack<>();

    /* renamed from: b */
    public PopupInfo f4068b;

    /* renamed from: c */
    public PopupAnimator f4069c;

    /* renamed from: d */
    public ShadowBgAnimator f4070d;

    /* renamed from: e */
    public int f4071e;

    /* renamed from: f */
    public PopupStatus f4072f;

    /* renamed from: g */
    public boolean f4073g;

    /* renamed from: h */
    public Runnable f4074h;

    /* renamed from: i */
    public RunnableC1743i f4075i;

    /* renamed from: j */
    public Runnable f4076j;

    /* renamed from: k */
    public Runnable f4077k;

    /* renamed from: l */
    public float f4078l;

    /* renamed from: m */
    public float f4079m;

    /* renamed from: com.lxj.xpopup.core.BasePopupView$a */
    /* loaded from: classes.dex */
    public class RunnableC1735a implements Runnable {
        public RunnableC1735a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) BasePopupView.this.getLayoutParams();
            int rotation = ((WindowManager) BasePopupView.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            int i = 0;
            if (rotation == 0) {
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                if (XPopupUtils.m4753d(BasePopupView.this.getContext())) {
                    i = XPopupUtils.m4760b();
                }
                layoutParams.bottomMargin = i;
            } else if (rotation == 1) {
                layoutParams.bottomMargin = 0;
                layoutParams.rightMargin = XPopupUtils.m4753d(BasePopupView.this.getContext()) ? XPopupUtils.m4760b() : 0;
                layoutParams.leftMargin = 0;
            } else if (rotation == 3) {
                layoutParams.bottomMargin = 0;
                layoutParams.leftMargin = 0;
                if (XPopupUtils.m4753d(BasePopupView.this.getContext())) {
                    i = XPopupUtils.m4760b();
                }
                layoutParams.rightMargin = i;
            }
            BasePopupView.this.setLayoutParams(layoutParams);
            BasePopupView.this.getPopupContentView().setAlpha(1.0f);
            BasePopupView basePopupView = BasePopupView.this;
            PopupAnimator bVar = basePopupView.f4068b.f17257h;
            if (bVar != null) {
                basePopupView.f4069c = bVar;
                basePopupView.f4069c.f17220a = basePopupView.getPopupContentView();
            } else {
                basePopupView.f4069c = basePopupView.m18628i();
                BasePopupView basePopupView2 = BasePopupView.this;
                if (basePopupView2.f4069c == null) {
                    basePopupView2.f4069c = basePopupView2.getPopupAnimator();
                }
            }
            BasePopupView.this.f4070d.mo4879c();
            PopupAnimator bVar2 = BasePopupView.this.f4069c;
            if (bVar2 != null) {
                bVar2.mo4879c();
            }
            BasePopupView.this.mo18609g();
            BasePopupView.this.mo18611e();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$b */
    /* loaded from: classes.dex */
    public class C1736b implements C4757b.AbstractC4759b {
        public C1736b() {
        }

        @Override // p067e.p273q.p276c.p281f.C4757b.AbstractC4759b
        /* renamed from: a */
        public void mo4778a(int i) {
            if (i == 0) {
                XPopupUtils.m4758b(BasePopupView.this);
            } else {
                XPopupUtils.m4775a(i, BasePopupView.this);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$c */
    /* loaded from: classes.dex */
    public class RunnableC1737c implements Runnable {
        public RunnableC1737c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BasePopupView.this.getParent() != null) {
                ((ViewGroup) BasePopupView.this.getParent()).removeView(BasePopupView.this);
            }
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f4068b.f17263n.addView(basePopupView, new FrameLayout.LayoutParams(-1, -1));
            BasePopupView.this.m18627j();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$d */
    /* loaded from: classes.dex */
    public class RunnableC1738d implements Runnable {
        public RunnableC1738d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XPopupCallback hVar;
            BasePopupView basePopupView = BasePopupView.this;
            basePopupView.f4072f = PopupStatus.Show;
            basePopupView.mo18625n();
            PopupInfo aVar = BasePopupView.this.f4068b;
            if (!(aVar == null || (hVar = aVar.f17262m) == null)) {
                hVar.m4869a();
            }
            if (XPopupUtils.m4774a((Activity) BasePopupView.this.getContext()) > 0) {
                XPopupUtils.m4775a(XPopupUtils.m4774a((Activity) BasePopupView.this.getContext()), BasePopupView.this);
            }
            BasePopupView.this.m18629h();
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$e */
    /* loaded from: classes.dex */
    public class View$OnKeyListenerC1739e implements View.OnKeyListener {
        public View$OnKeyListenerC1739e() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.f4068b.f17251b.booleanValue()) {
                BasePopupView.this.mo18613c();
            }
            return true;
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$f */
    /* loaded from: classes.dex */
    public class View$OnKeyListenerC1740f implements View.OnKeyListener {
        public View$OnKeyListenerC1740f() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            if (!BasePopupView.this.f4068b.f17251b.booleanValue()) {
                return true;
            }
            BasePopupView.this.mo18613c();
            return true;
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$g */
    /* loaded from: classes.dex */
    public class RunnableC1741g implements Runnable {
        public RunnableC1741g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            XPopupCallback hVar;
            BasePopupView.this.mo18608m();
            PopupInfo aVar = BasePopupView.this.f4068b;
            if (!(aVar == null || (hVar = aVar.f17262m) == null)) {
                hVar.onDismiss();
            }
            Runnable runnable = BasePopupView.this.f4077k;
            if (runnable != null) {
                runnable.run();
                BasePopupView.this.f4077k = null;
            }
            BasePopupView.this.f4072f = PopupStatus.Dismiss;
            if (!BasePopupView.f4067n.isEmpty()) {
                BasePopupView.f4067n.pop();
            }
            if (BasePopupView.this.f4068b.f17271v) {
                if (!BasePopupView.f4067n.isEmpty()) {
                    ((BasePopupView) BasePopupView.f4067n.get(BasePopupView.f4067n.size() - 1)).m18629h();
                } else {
                    View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                    findViewById.setFocusable(true);
                    findViewById.setFocusableInTouchMode(true);
                }
            }
            BasePopupView basePopupView = BasePopupView.this;
            ViewGroup viewGroup = basePopupView.f4068b.f17263n;
            if (viewGroup != null) {
                viewGroup.removeView(basePopupView);
                BasePopupView basePopupView2 = BasePopupView.this;
                C4757b.m4783a(basePopupView2.f4068b.f17263n, basePopupView2);
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$h */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1742h {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4087a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f4088b = new int[PopupType.values().length];

        static {
            try {
                f4088b[PopupType.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4088b[PopupType.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4088b[PopupType.AttachView.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4087a = new int[PopupAnimation.values().length];
            try {
                f4087a[PopupAnimation.ScaleAlphaFromCenter.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4087a[PopupAnimation.ScaleAlphaFromLeftTop.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4087a[PopupAnimation.ScaleAlphaFromRightTop.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4087a[PopupAnimation.ScaleAlphaFromLeftBottom.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4087a[PopupAnimation.ScaleAlphaFromRightBottom.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4087a[PopupAnimation.TranslateAlphaFromLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4087a[PopupAnimation.TranslateAlphaFromTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4087a[PopupAnimation.TranslateAlphaFromRight.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4087a[PopupAnimation.TranslateAlphaFromBottom.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4087a[PopupAnimation.TranslateFromLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4087a[PopupAnimation.TranslateFromTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f4087a[PopupAnimation.TranslateFromRight.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f4087a[PopupAnimation.TranslateFromBottom.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromLeft.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromLeftTop.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromTop.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromRightTop.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromRight.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromRightBottom.ordinal()] = 19;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromBottom.ordinal()] = 20;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f4087a[PopupAnimation.ScrollAlphaFromLeftBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f4087a[PopupAnimation.NoAnimation.ordinal()] = 22;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    /* renamed from: com.lxj.xpopup.core.BasePopupView$i */
    /* loaded from: classes.dex */
    public class RunnableC1743i implements Runnable {

        /* renamed from: b */
        public View f4089b;

        /* renamed from: c */
        public boolean f4090c = false;

        public RunnableC1743i(BasePopupView basePopupView, View view) {
            this.f4089b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f4089b;
            if (view != null && !this.f4090c) {
                this.f4090c = true;
                C4757b.m4780b(view);
            }
        }
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.f4072f = PopupStatus.Dismiss;
        this.f4073g = false;
        this.f4074h = new RunnableC1738d();
        this.f4076j = new RunnableC1741g();
        this.f4071e = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f4070d = new ShadowBgAnimator(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    /* renamed from: b */
    public void mo18620b() {
    }

    /* renamed from: c */
    public void mo18613c() {
        PopupStatus popupStatus = this.f4072f;
        PopupStatus popupStatus2 = PopupStatus.Dismissing;
        if (popupStatus != popupStatus2) {
            this.f4072f = popupStatus2;
            clearFocus();
            mo18610f();
            m18630d();
        }
    }

    /* renamed from: d */
    public void m18630d() {
        if (this.f4068b.f17271v) {
            C4757b.m4784a(this);
        }
        removeCallbacks(this.f4076j);
        postDelayed(this.f4076j, getAnimationDuration());
    }

    /* renamed from: e */
    public void mo18611e() {
        removeCallbacks(this.f4074h);
        postDelayed(this.f4074h, getAnimationDuration());
    }

    /* renamed from: f */
    public void mo18610f() {
        if (this.f4068b.f17254e.booleanValue()) {
            this.f4070d.mo4881a();
        }
        PopupAnimator bVar = this.f4069c;
        if (bVar != null) {
            bVar.mo4881a();
        }
    }

    /* renamed from: g */
    public void mo18609g() {
        if (this.f4068b.f17254e.booleanValue()) {
            this.f4070d.mo4880b();
        }
        PopupAnimator bVar = this.f4069c;
        if (bVar != null) {
            bVar.mo4880b();
        }
    }

    public int getAnimationDuration() {
        return XPopup.m4898a();
    }

    public int getImplLayoutId() {
        return -1;
    }

    public int getMaxHeight() {
        return this.f4068b.f17260k;
    }

    public int getMaxWidth() {
        return 0;
    }

    public PopupAnimator getPopupAnimator() {
        PopupType popupType;
        PopupInfo aVar = this.f4068b;
        if (aVar == null || (popupType = aVar.f17250a) == null) {
            return null;
        }
        int i = C1742h.f4088b[popupType.ordinal()];
        if (i == 1) {
            return new ScaleAlphaAnimator(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
        }
        if (i == 2) {
            return new TranslateAnimator(getPopupContentView(), PopupAnimation.TranslateFromBottom);
        }
        if (i != 3) {
            return null;
        }
        return new ScrollScaleAnimator(getPopupContentView(), PopupAnimation.ScrollAlphaFromLeftTop);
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

    /* renamed from: h */
    public void m18629h() {
        if (this.f4068b.f17271v) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!f4067n.contains(this)) {
                f4067n.push(this);
            }
        }
        setOnKeyListener(new View$OnKeyListenerC1739e());
        ArrayList arrayList = new ArrayList();
        XPopupUtils.m4761a(arrayList, (ViewGroup) getPopupContentView());
        for (int i = 0; i < arrayList.size(); i++) {
            View view = (View) arrayList.get(i);
            if (i == 0) {
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                view.requestFocus();
                if (this.f4068b.f17261l.booleanValue()) {
                    RunnableC1743i iVar = this.f4075i;
                    if (iVar == null) {
                        this.f4075i = new RunnableC1743i(this, view);
                    } else {
                        removeCallbacks(iVar);
                    }
                    postDelayed(this.f4075i, 10L);
                }
            }
            view.setOnKeyListener(new View$OnKeyListenerC1740f());
        }
    }

    /* renamed from: i */
    public PopupAnimator m18628i() {
        PopupAnimation popupAnimation;
        PopupInfo aVar = this.f4068b;
        if (aVar == null || (popupAnimation = aVar.f17256g) == null) {
            return null;
        }
        switch (C1742h.f4087a[popupAnimation.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return new ScaleAlphaAnimator(getPopupContentView(), this.f4068b.f17256g);
            case 6:
            case 7:
            case 8:
            case 9:
                return new TranslateAlphaAnimator(getPopupContentView(), this.f4068b.f17256g);
            case 10:
            case 11:
            case 12:
            case 13:
                return new TranslateAnimator(getPopupContentView(), this.f4068b.f17256g);
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                return new ScrollScaleAnimator(getPopupContentView(), this.f4068b.f17256g);
            case 22:
                return new EmptyAnimator();
            default:
                return null;
        }
    }

    /* renamed from: j */
    public void m18627j() {
        PopupStatus popupStatus = this.f4072f;
        PopupStatus popupStatus2 = PopupStatus.Showing;
        if (popupStatus != popupStatus2) {
            this.f4072f = popupStatus2;
            mo18620b();
            mo18592k();
            if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
                XPopupUtils.m4768a(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
            }
            if (!this.f4073g) {
                this.f4073g = true;
                mo18626l();
            }
            postDelayed(new RunnableC1735a(), 50L);
        }
    }

    /* renamed from: k */
    public void mo18592k() {
    }

    /* renamed from: l */
    public void mo18626l() {
    }

    /* renamed from: m */
    public void mo18608m() {
    }

    /* renamed from: n */
    public void mo18625n() {
    }

    /* renamed from: o */
    public BasePopupView m18624o() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.f4068b.f17263n = (ViewGroup) activity.getWindow().getDecorView();
        C4757b.m4785a(activity, this, new C1736b());
        this.f4068b.f17263n.post(new RunnableC1737c());
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f4074h);
        removeCallbacks(this.f4076j);
        C4757b.m4783a(this.f4068b.f17263n, this);
        RunnableC1743i iVar = this.f4075i;
        if (iVar != null) {
            removeCallbacks(iVar);
        }
        this.f4072f = PopupStatus.Dismiss;
        this.f4075i = null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (!XPopupUtils.m4776a(motionEvent.getX(), motionEvent.getY(), rect)) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f4078l = motionEvent.getX();
                this.f4079m = motionEvent.getY();
            } else if (action == 1) {
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f4078l, 2.0d) + Math.pow(motionEvent.getY() - this.f4079m, 2.0d))) < this.f4071e && this.f4068b.f17252c.booleanValue()) {
                    mo18613c();
                }
                this.f4078l = 0.0f;
                this.f4079m = 0.0f;
            }
        }
        return true;
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4072f = PopupStatus.Dismiss;
        this.f4073g = false;
        this.f4074h = new RunnableC1738d();
        this.f4076j = new RunnableC1741g();
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4072f = PopupStatus.Dismiss;
        this.f4073g = false;
        this.f4074h = new RunnableC1738d();
        this.f4076j = new RunnableC1741g();
    }
}
