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
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.impl.FullScreenPopupView;
import com.lxj.xpopup.p251a.EmptyAnimator;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p251a.ScaleAlphaAnimator;
import com.lxj.xpopup.p251a.ScrollScaleAnimator;
import com.lxj.xpopup.p251a.ShadowBgAnimator;
import com.lxj.xpopup.p251a.TranslateAlphaAnimator;
import com.lxj.xpopup.p251a.TranslateAnimator;
import com.lxj.xpopup.p253c.C4517b;
import com.lxj.xpopup.p253c.XPopupUtils;
import com.lxj.xpopup.p253c.p254a.NavigationBarObserver;
import com.lxj.xpopup.p253c.p254a.OnNavigationBarListener;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes2.dex */
public abstract class BasePopupView extends FrameLayout implements OnNavigationBarListener {

    /* renamed from: a */
    private static Stack<BasePopupView> f25658a = new Stack<>();

    /* renamed from: b */
    private int f25659b;

    /* renamed from: c */
    private boolean f25660c;

    /* renamed from: d */
    private boolean f25661d;

    /* renamed from: e */
    private Runnable f25662e;

    /* renamed from: f */
    private RunnableC4533b f25663f;

    /* renamed from: g */
    private Runnable f25664g;

    /* renamed from: h */
    private float f25665h;

    /* renamed from: i */
    private float f25666i;

    /* renamed from: k */
    public PopupInfo f25667k;

    /* renamed from: l */
    protected PopupAnimator f25668l;

    /* renamed from: m */
    protected ShadowBgAnimator f25669m;

    /* renamed from: n */
    public PopupStatus f25670n;

    /* renamed from: o */
    Runnable f25671o;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo10540a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getImplLayoutId() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxWidth() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PopupAnimator getPopupAnimator() {
        return null;
    }

    protected int getPopupHeight() {
        return 0;
    }

    protected abstract int getPopupLayoutId();

    protected int getPopupWidth() {
        return 0;
    }

    /* renamed from: k */
    protected void m10657k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public void mo10587s() {
    }

    /* renamed from: t */
    protected void m10652t() {
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.f25670n = PopupStatus.Dismiss;
        this.f25660c = false;
        this.f25661d = false;
        this.f25662e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f25670n = PopupStatus.Show;
                BasePopupView.this.m10652t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m10660h();
                }
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10724c();
                }
                if (XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f25661d) {
                    XPopupUtils.m10693a(XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f25664g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo10587s();
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10723d();
                }
                if (BasePopupView.this.f25671o != null) {
                    BasePopupView.this.f25671o.run();
                    BasePopupView.this.f25671o = null;
                }
                BasePopupView.this.f25670n = PopupStatus.Dismiss;
                NavigationBarObserver.m10720a().m10717b(BasePopupView.this);
                if (!BasePopupView.f25658a.isEmpty()) {
                    BasePopupView.f25658a.pop();
                }
                if (BasePopupView.this.f25667k != null && BasePopupView.this.f25667k.f25805w) {
                    if (!BasePopupView.f25658a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f25658a.get(BasePopupView.f25658a.size() - 1)).m10660h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f25667k.f25797o != null) {
                    BasePopupView.this.f25667k.f25797o.removeView(BasePopupView.this);
                    C4517b.m10699a(BasePopupView.this.f25667k.f25797o, BasePopupView.this);
                }
            }
        };
        this.f25659b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f25669m = new ShadowBgAnimator(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25670n = PopupStatus.Dismiss;
        this.f25660c = false;
        this.f25661d = false;
        this.f25662e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f25670n = PopupStatus.Show;
                BasePopupView.this.m10652t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m10660h();
                }
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10724c();
                }
                if (XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f25661d) {
                    XPopupUtils.m10693a(XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f25664g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo10587s();
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10723d();
                }
                if (BasePopupView.this.f25671o != null) {
                    BasePopupView.this.f25671o.run();
                    BasePopupView.this.f25671o = null;
                }
                BasePopupView.this.f25670n = PopupStatus.Dismiss;
                NavigationBarObserver.m10720a().m10717b(BasePopupView.this);
                if (!BasePopupView.f25658a.isEmpty()) {
                    BasePopupView.f25658a.pop();
                }
                if (BasePopupView.this.f25667k != null && BasePopupView.this.f25667k.f25805w) {
                    if (!BasePopupView.f25658a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f25658a.get(BasePopupView.f25658a.size() - 1)).m10660h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f25667k.f25797o != null) {
                    BasePopupView.this.f25667k.f25797o.removeView(BasePopupView.this);
                    C4517b.m10699a(BasePopupView.this.f25667k.f25797o, BasePopupView.this);
                }
            }
        };
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25670n = PopupStatus.Dismiss;
        this.f25660c = false;
        this.f25661d = false;
        this.f25662e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f25670n = PopupStatus.Show;
                BasePopupView.this.m10652t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m10660h();
                }
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10724c();
                }
                if (XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f25661d) {
                    XPopupUtils.m10693a(XPopupUtils.m10677b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f25664g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo10587s();
                if (!(BasePopupView.this.f25667k == null || BasePopupView.this.f25667k.f25796n == null)) {
                    BasePopupView.this.f25667k.f25796n.mo10723d();
                }
                if (BasePopupView.this.f25671o != null) {
                    BasePopupView.this.f25671o.run();
                    BasePopupView.this.f25671o = null;
                }
                BasePopupView.this.f25670n = PopupStatus.Dismiss;
                NavigationBarObserver.m10720a().m10717b(BasePopupView.this);
                if (!BasePopupView.f25658a.isEmpty()) {
                    BasePopupView.f25658a.pop();
                }
                if (BasePopupView.this.f25667k != null && BasePopupView.this.f25667k.f25805w) {
                    if (!BasePopupView.f25658a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f25658a.get(BasePopupView.f25658a.size() - 1)).m10660h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f25667k.f25797o != null) {
                    BasePopupView.this.f25667k.f25797o.removeView(BasePopupView.this);
                    C4517b.m10699a(BasePopupView.this.f25667k.f25797o, BasePopupView.this);
                }
            }
        };
    }

    /* renamed from: d */
    protected void m10663d() {
        if (this.f25670n != PopupStatus.Showing) {
            this.f25670n = PopupStatus.Showing;
            NavigationBarObserver.m10720a().m10719a(getContext());
            NavigationBarObserver.m10720a().m10718a(this);
            if (!this.f25660c) {
                mo10540a();
            }
            if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
                XPopupUtils.m10686a(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
            }
            if (!this.f25660c) {
                this.f25660c = true;
                m10657k();
                if (this.f25667k.f25796n != null) {
                    this.f25667k.f25796n.mo10726a();
                }
            }
            postDelayed(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.1
                @Override // java.lang.Runnable
                public void run() {
                    BasePopupView.this.mo10548b(false);
                    BasePopupView.this.getPopupContentView().setAlpha(1.0f);
                    BasePopupView.this.m10665b();
                    if (BasePopupView.this.f25667k.f25796n != null) {
                        BasePopupView.this.f25667k.f25796n.mo10725b();
                    }
                    BasePopupView.this.mo10590l();
                    BasePopupView.this.mo10594g();
                    BasePopupView basePopupView = BasePopupView.this;
                    if (!(basePopupView instanceof FullScreenPopupView)) {
                        basePopupView.m10660h();
                    }
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m10665b() {
        if (this.f25668l == null) {
            if (this.f25667k.f25791i != null) {
                this.f25668l = this.f25667k.f25791i;
                this.f25668l.f25570a = getPopupContentView();
            } else {
                this.f25668l = m10658j();
                if (this.f25668l == null) {
                    this.f25668l = getPopupAnimator();
                }
            }
            this.f25669m.mo10790a();
            PopupAnimator bVar = this.f25668l;
            if (bVar != null) {
                bVar.mo10790a();
            }
        }
    }

    @Override // com.lxj.xpopup.p253c.p254a.OnNavigationBarListener
    /* renamed from: a */
    public void mo10539a(boolean z) {
        if (!z) {
            m10662e();
        } else {
            mo10548b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m10662e() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    protected void mo10548b(boolean z) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        int i = 0;
        boolean z2 = z || XPopupUtils.m10674c(getContext());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            if (z2) {
                i = XPopupUtils.m10678b();
            }
            layoutParams.bottomMargin = i;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = z2 ? XPopupUtils.m10678b() : 0;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (z2) {
                i = XPopupUtils.m10678b();
            }
            layoutParams.rightMargin = i;
        }
        setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    public BasePopupView m10661f() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.f25667k.f25797o = (ViewGroup) activity.getWindow().getDecorView();
        C4517b.m10701a(activity, this, new C4517b.AbstractC4519a() { // from class: com.lxj.xpopup.core.BasePopupView.2
            @Override // com.lxj.xpopup.p253c.C4517b.AbstractC4519a
            /* renamed from: a */
            public void mo10650a(int i) {
                if (i == 0) {
                    XPopupUtils.m10682a(BasePopupView.this);
                    BasePopupView.this.f25661d = false;
                    return;
                }
                XPopupUtils.m10693a(i, BasePopupView.this);
                BasePopupView.this.f25661d = true;
            }
        });
        this.f25667k.f25797o.post(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.3
            @Override // java.lang.Runnable
            public void run() {
                if (BasePopupView.this.getParent() != null) {
                    ((ViewGroup) BasePopupView.this.getParent()).removeView(BasePopupView.this);
                }
                BasePopupView.this.f25667k.f25797o.addView(BasePopupView.this, new FrameLayout.LayoutParams(-1, -1));
                BasePopupView.this.m10663d();
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo10594g() {
        removeCallbacks(this.f25662e);
        postDelayed(this.f25662e, getAnimationDuration());
    }

    /* renamed from: h */
    public void m10660h() {
        if (this.f25667k.f25805w) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!f25658a.contains(this)) {
                f25658a.push(this);
            }
        }
        setOnKeyListener(new View$OnKeyListenerC4532a());
        if (!this.f25667k.f25806x) {
            m10669a((View) this);
        }
        ArrayList arrayList = new ArrayList();
        XPopupUtils.m10679a(arrayList, (ViewGroup) getPopupContentView());
        for (int i = 0; i < arrayList.size(); i++) {
            EditText editText = (EditText) arrayList.get(i);
            editText.setOnKeyListener(new View$OnKeyListenerC4532a());
            if (i == 0 && this.f25667k.f25806x) {
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                m10669a(editText);
            }
        }
    }

    /* renamed from: a */
    protected void m10669a(View view) {
        if (this.f25667k.f25795m.booleanValue()) {
            RunnableC4533b bVar = this.f25663f;
            if (bVar == null) {
                this.f25663f = new RunnableC4533b(view);
            } else {
                removeCallbacks(bVar);
            }
            postDelayed(this.f25663f, 10L);
        }
    }

    /* renamed from: i */
    protected void m10659i() {
        if (C4517b.f25632a == 0) {
            mo10588n();
        } else {
            C4517b.m10696b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.core.BasePopupView$b */
    /* loaded from: classes2.dex */
    public class RunnableC4533b implements Runnable {

        /* renamed from: a */
        View f25680a;

        /* renamed from: b */
        boolean f25681b = false;

        public RunnableC4533b(View view) {
            this.f25680a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f25680a;
            if (view != null && !this.f25681b) {
                this.f25681b = true;
                C4517b.m10700a(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.core.BasePopupView$a */
    /* loaded from: classes2.dex */
    public class View$OnKeyListenerC4532a implements View.OnKeyListener {
        View$OnKeyListenerC4532a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.f25667k.f25784b.booleanValue() && (BasePopupView.this.f25667k.f25796n == null || !BasePopupView.this.f25667k.f25796n.mo10722e())) {
                BasePopupView.this.m10659i();
            }
            return true;
        }
    }

    /* renamed from: j */
    protected PopupAnimator m10658j() {
        PopupInfo aVar = this.f25667k;
        if (aVar == null || aVar.f25790h == null) {
            return null;
        }
        switch (this.f25667k.f25790h) {
            case ScaleAlphaFromCenter:
            case ScaleAlphaFromLeftTop:
            case ScaleAlphaFromRightTop:
            case ScaleAlphaFromLeftBottom:
            case ScaleAlphaFromRightBottom:
                return new ScaleAlphaAnimator(getPopupContentView(), this.f25667k.f25790h);
            case TranslateAlphaFromLeft:
            case TranslateAlphaFromTop:
            case TranslateAlphaFromRight:
            case TranslateAlphaFromBottom:
                return new TranslateAlphaAnimator(getPopupContentView(), this.f25667k.f25790h);
            case TranslateFromLeft:
            case TranslateFromTop:
            case TranslateFromRight:
            case TranslateFromBottom:
                return new TranslateAnimator(getPopupContentView(), this.f25667k.f25790h);
            case ScrollAlphaFromLeft:
            case ScrollAlphaFromLeftTop:
            case ScrollAlphaFromTop:
            case ScrollAlphaFromRightTop:
            case ScrollAlphaFromRight:
            case ScrollAlphaFromRightBottom:
            case ScrollAlphaFromBottom:
            case ScrollAlphaFromLeftBottom:
                return new ScrollScaleAnimator(getPopupContentView(), this.f25667k.f25790h);
            case NoAnimation:
                return new EmptyAnimator();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void mo10590l() {
        if (this.f25667k.f25787e.booleanValue()) {
            this.f25669m.f25587e = this.f25667k.f25790h == PopupAnimation.NoAnimation;
            this.f25669m.mo10789b();
        }
        PopupAnimator bVar = this.f25668l;
        if (bVar != null) {
            bVar.mo10789b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void mo10589m() {
        if (this.f25667k.f25787e.booleanValue()) {
            this.f25669m.mo10788c();
        }
        PopupAnimator bVar = this.f25668l;
        if (bVar != null) {
            bVar.mo10788c();
        }
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        if (this.f25667k.f25790h == PopupAnimation.NoAnimation) {
            return 10;
        }
        return XPopup.m10782c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxHeight() {
        return this.f25667k.f25794l;
    }

    protected View getTargetSizeView() {
        return getPopupContentView();
    }

    /* renamed from: n */
    public void mo10588n() {
        if (this.f25670n != PopupStatus.Dismissing) {
            this.f25670n = PopupStatus.Dismissing;
            if (this.f25667k.f25795m.booleanValue()) {
                C4517b.m10696b(this);
            }
            clearFocus();
            mo10589m();
            m10656o();
        }
    }

    /* renamed from: a */
    public void m10671a(long j) {
        if (j < 0) {
            j = 0;
        }
        postDelayed(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.5
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo10588n();
            }
        }, j);
    }

    /* renamed from: a */
    public void m10670a(long j, Runnable runnable) {
        this.f25671o = runnable;
        m10671a(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m10656o() {
        if (this.f25667k.f25795m.booleanValue()) {
            C4517b.m10696b(this);
        }
        removeCallbacks(this.f25664g);
        postDelayed(this.f25664g, getAnimationDuration());
    }

    /* renamed from: a */
    public void m10666a(Runnable runnable) {
        this.f25671o = runnable;
        mo10588n();
    }

    /* renamed from: p */
    public boolean m10655p() {
        return this.f25670n != PopupStatus.Dismiss;
    }

    /* renamed from: q */
    public boolean m10654q() {
        return this.f25670n == PopupStatus.Dismiss;
    }

    /* renamed from: r */
    public void m10653r() {
        if (m10655p()) {
            mo10588n();
        } else {
            m10661f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f25658a.clear();
        removeCallbacks(this.f25662e);
        removeCallbacks(this.f25664g);
        C4517b.m10699a(this.f25667k.f25797o, this);
        RunnableC4533b bVar = this.f25663f;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.f25670n = PopupStatus.Dismiss;
        this.f25663f = null;
        this.f25661d = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (XPopupUtils.m10694a(motionEvent.getX(), motionEvent.getY(), rect)) {
            return true;
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.f25665h = motionEvent.getX();
                this.f25666i = motionEvent.getY();
                return true;
            case 1:
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f25665h, 2.0d) + Math.pow(motionEvent.getY() - this.f25666i, 2.0d))) < this.f25659b && this.f25667k.f25785c.booleanValue()) {
                    mo10588n();
                }
                this.f25665h = 0.0f;
                this.f25666i = 0.0f;
                return true;
            default:
                return true;
        }
    }
}
