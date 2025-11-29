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
import com.lxj.xpopup.p275a.EmptyAnimator;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p275a.ScaleAlphaAnimator;
import com.lxj.xpopup.p275a.ScrollScaleAnimator;
import com.lxj.xpopup.p275a.ShadowBgAnimator;
import com.lxj.xpopup.p275a.TranslateAlphaAnimator;
import com.lxj.xpopup.p275a.TranslateAnimator;
import com.lxj.xpopup.p277c.C4906b;
import com.lxj.xpopup.p277c.XPopupUtils;
import com.lxj.xpopup.p277c.p278a.NavigationBarObserver;
import com.lxj.xpopup.p277c.p278a.OnNavigationBarListener;
import java.util.ArrayList;
import java.util.Stack;

/* loaded from: classes2.dex */
public abstract class BasePopupView extends FrameLayout implements OnNavigationBarListener {

    /* renamed from: a */
    private static Stack<BasePopupView> f27842a = new Stack<>();

    /* renamed from: b */
    private int f27843b;

    /* renamed from: c */
    private boolean f27844c;

    /* renamed from: d */
    private boolean f27845d;

    /* renamed from: e */
    private Runnable f27846e;

    /* renamed from: f */
    private RunnableC4922b f27847f;

    /* renamed from: g */
    private Runnable f27848g;

    /* renamed from: h */
    private float f27849h;

    /* renamed from: i */
    private float f27850i;

    /* renamed from: k */
    public PopupInfo f27851k;

    /* renamed from: l */
    protected PopupAnimator f27852l;

    /* renamed from: m */
    protected ShadowBgAnimator f27853m;

    /* renamed from: n */
    public PopupStatus f27854n;

    /* renamed from: o */
    Runnable f27855o;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo6314a() {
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

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public void mo7160k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public void mo6284s() {
    }

    /* renamed from: t */
    protected void m13055t() {
    }

    public BasePopupView(@NonNull Context context) {
        super(context);
        this.f27854n = PopupStatus.Dismiss;
        this.f27844c = false;
        this.f27845d = false;
        this.f27846e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f27854n = PopupStatus.Show;
                BasePopupView.this.m13055t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m13062h();
                }
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13126c();
                }
                if (XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f27845d) {
                    XPopupUtils.m13095a(XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f27848g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo6284s();
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13125d();
                }
                if (BasePopupView.this.f27855o != null) {
                    BasePopupView.this.f27855o.run();
                    BasePopupView.this.f27855o = null;
                }
                BasePopupView.this.f27854n = PopupStatus.Dismiss;
                NavigationBarObserver.m13122a().m13119b(BasePopupView.this);
                if (!BasePopupView.f27842a.isEmpty()) {
                    BasePopupView.f27842a.pop();
                }
                if (BasePopupView.this.f27851k != null && BasePopupView.this.f27851k.f27989w) {
                    if (!BasePopupView.f27842a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f27842a.get(BasePopupView.f27842a.size() - 1)).m13062h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f27851k.f27981o != null) {
                    BasePopupView.this.f27851k.f27981o.removeView(BasePopupView.this);
                    C4906b.m13101a(BasePopupView.this.f27851k.f27981o, BasePopupView.this);
                }
            }
        };
        this.f27843b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f27853m = new ShadowBgAnimator(this);
        View inflate = LayoutInflater.from(context).inflate(getPopupLayoutId(), (ViewGroup) this, false);
        inflate.setAlpha(0.0f);
        addView(inflate);
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27854n = PopupStatus.Dismiss;
        this.f27844c = false;
        this.f27845d = false;
        this.f27846e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f27854n = PopupStatus.Show;
                BasePopupView.this.m13055t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m13062h();
                }
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13126c();
                }
                if (XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f27845d) {
                    XPopupUtils.m13095a(XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f27848g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo6284s();
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13125d();
                }
                if (BasePopupView.this.f27855o != null) {
                    BasePopupView.this.f27855o.run();
                    BasePopupView.this.f27855o = null;
                }
                BasePopupView.this.f27854n = PopupStatus.Dismiss;
                NavigationBarObserver.m13122a().m13119b(BasePopupView.this);
                if (!BasePopupView.f27842a.isEmpty()) {
                    BasePopupView.f27842a.pop();
                }
                if (BasePopupView.this.f27851k != null && BasePopupView.this.f27851k.f27989w) {
                    if (!BasePopupView.f27842a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f27842a.get(BasePopupView.f27842a.size() - 1)).m13062h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f27851k.f27981o != null) {
                    BasePopupView.this.f27851k.f27981o.removeView(BasePopupView.this);
                    C4906b.m13101a(BasePopupView.this.f27851k.f27981o, BasePopupView.this);
                }
            }
        };
    }

    public BasePopupView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27854n = PopupStatus.Dismiss;
        this.f27844c = false;
        this.f27845d = false;
        this.f27846e = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.4
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.f27854n = PopupStatus.Show;
                BasePopupView.this.m13055t();
                BasePopupView basePopupView = BasePopupView.this;
                if (basePopupView instanceof FullScreenPopupView) {
                    basePopupView.m13062h();
                }
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13126c();
                }
                if (XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()) > 0 && !BasePopupView.this.f27845d) {
                    XPopupUtils.m13095a(XPopupUtils.m13079b((Activity) BasePopupView.this.getContext()), BasePopupView.this);
                }
            }
        };
        this.f27848g = new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.6
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo6284s();
                if (!(BasePopupView.this.f27851k == null || BasePopupView.this.f27851k.f27980n == null)) {
                    BasePopupView.this.f27851k.f27980n.mo13125d();
                }
                if (BasePopupView.this.f27855o != null) {
                    BasePopupView.this.f27855o.run();
                    BasePopupView.this.f27855o = null;
                }
                BasePopupView.this.f27854n = PopupStatus.Dismiss;
                NavigationBarObserver.m13122a().m13119b(BasePopupView.this);
                if (!BasePopupView.f27842a.isEmpty()) {
                    BasePopupView.f27842a.pop();
                }
                if (BasePopupView.this.f27851k != null && BasePopupView.this.f27851k.f27989w) {
                    if (!BasePopupView.f27842a.isEmpty()) {
                        ((BasePopupView) BasePopupView.f27842a.get(BasePopupView.f27842a.size() - 1)).m13062h();
                    } else {
                        View findViewById = ((Activity) BasePopupView.this.getContext()).findViewById(16908290);
                        findViewById.setFocusable(true);
                        findViewById.setFocusableInTouchMode(true);
                    }
                }
                if (BasePopupView.this.f27851k.f27981o != null) {
                    BasePopupView.this.f27851k.f27981o.removeView(BasePopupView.this);
                    C4906b.m13101a(BasePopupView.this.f27851k.f27981o, BasePopupView.this);
                }
            }
        };
    }

    /* renamed from: d */
    protected void m13065d() {
        if (this.f27854n != PopupStatus.Showing) {
            this.f27854n = PopupStatus.Showing;
            NavigationBarObserver.m13122a().m13121a(getContext());
            NavigationBarObserver.m13122a().m13120a(this);
            if (!this.f27844c) {
                mo6314a();
            }
            if (!(this instanceof FullScreenPopupView) && !(this instanceof ImageViewerPopupView)) {
                XPopupUtils.m13088a(getTargetSizeView(), (getMaxWidth() == 0 || getPopupWidth() <= getMaxWidth()) ? getPopupWidth() : getMaxWidth(), (getMaxHeight() == 0 || getPopupHeight() <= getMaxHeight()) ? getPopupHeight() : getMaxHeight());
            }
            if (!this.f27844c) {
                this.f27844c = true;
                mo7160k();
                if (this.f27851k.f27980n != null) {
                    this.f27851k.f27980n.mo13128a();
                }
            }
            postDelayed(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.1
                @Override // java.lang.Runnable
                public void run() {
                    BasePopupView.this.mo12960b(false);
                    BasePopupView.this.getPopupContentView().setAlpha(1.0f);
                    BasePopupView.this.m13067b();
                    if (BasePopupView.this.f27851k.f27980n != null) {
                        BasePopupView.this.f27851k.f27980n.mo13127b();
                    }
                    BasePopupView.this.mo6287l();
                    BasePopupView.this.mo6290g();
                    BasePopupView basePopupView = BasePopupView.this;
                    if (!(basePopupView instanceof FullScreenPopupView)) {
                        basePopupView.m13062h();
                    }
                }
            }, 50L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13067b() {
        if (this.f27852l == null) {
            if (this.f27851k.f27975i != null) {
                this.f27852l = this.f27851k.f27975i;
                this.f27852l.f27754a = getPopupContentView();
            } else {
                this.f27852l = m13060j();
                if (this.f27852l == null) {
                    this.f27852l = getPopupAnimator();
                }
            }
            this.f27853m.mo13192a();
            PopupAnimator bVar = this.f27852l;
            if (bVar != null) {
                bVar.mo13192a();
            }
        }
    }

    @Override // com.lxj.xpopup.p277c.p278a.OnNavigationBarListener
    /* renamed from: a */
    public void mo12952a(boolean z) {
        if (!z) {
            m13064e();
        } else {
            mo12960b(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m13064e() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.leftMargin = 0;
        layoutParams.bottomMargin = 0;
        layoutParams.rightMargin = 0;
        setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    protected void mo12960b(boolean z) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        int rotation = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation();
        int i = 0;
        boolean z2 = z || XPopupUtils.m13076c(getContext());
        if (rotation == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            if (z2) {
                i = XPopupUtils.m13080b();
            }
            layoutParams.bottomMargin = i;
        } else if (rotation == 1) {
            layoutParams.bottomMargin = 0;
            layoutParams.rightMargin = z2 ? XPopupUtils.m13080b() : 0;
            layoutParams.leftMargin = 0;
        } else if (rotation == 3) {
            layoutParams.bottomMargin = 0;
            layoutParams.leftMargin = 0;
            if (z2) {
                i = XPopupUtils.m13080b();
            }
            layoutParams.rightMargin = i;
        }
        setLayoutParams(layoutParams);
    }

    /* renamed from: f */
    public BasePopupView m13063f() {
        if (getParent() != null) {
            return this;
        }
        Activity activity = (Activity) getContext();
        this.f27851k.f27981o = (ViewGroup) activity.getWindow().getDecorView();
        C4906b.m13103a(activity, this, new C4906b.AbstractC4908a() { // from class: com.lxj.xpopup.core.BasePopupView.2
            @Override // com.lxj.xpopup.p277c.C4906b.AbstractC4908a
            /* renamed from: a */
            public void mo13053a(int i) {
                if (i == 0) {
                    XPopupUtils.m13084a(BasePopupView.this);
                    BasePopupView.this.f27845d = false;
                    return;
                }
                XPopupUtils.m13095a(i, BasePopupView.this);
                BasePopupView.this.f27845d = true;
            }
        });
        this.f27851k.f27981o.post(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.3
            @Override // java.lang.Runnable
            public void run() {
                if (BasePopupView.this.getParent() != null) {
                    ((ViewGroup) BasePopupView.this.getParent()).removeView(BasePopupView.this);
                }
                BasePopupView.this.f27851k.f27981o.addView(BasePopupView.this, new FrameLayout.LayoutParams(-1, -1));
                BasePopupView.this.m13065d();
            }
        });
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo6290g() {
        removeCallbacks(this.f27846e);
        postDelayed(this.f27846e, getAnimationDuration());
    }

    /* renamed from: h */
    public void m13062h() {
        if (this.f27851k.f27989w) {
            setFocusableInTouchMode(true);
            requestFocus();
            if (!f27842a.contains(this)) {
                f27842a.push(this);
            }
        }
        setOnKeyListener(new View$OnKeyListenerC4921a());
        if (!this.f27851k.f27990x) {
            m13071a((View) this);
        }
        ArrayList arrayList = new ArrayList();
        XPopupUtils.m13081a(arrayList, (ViewGroup) getPopupContentView());
        for (int i = 0; i < arrayList.size(); i++) {
            EditText editText = (EditText) arrayList.get(i);
            editText.setOnKeyListener(new View$OnKeyListenerC4921a());
            if (i == 0 && this.f27851k.f27990x) {
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                m13071a(editText);
            }
        }
    }

    /* renamed from: a */
    protected void m13071a(View view) {
        if (this.f27851k.f27979m.booleanValue()) {
            RunnableC4922b bVar = this.f27847f;
            if (bVar == null) {
                this.f27847f = new RunnableC4922b(view);
            } else {
                removeCallbacks(bVar);
            }
            postDelayed(this.f27847f, 10L);
        }
    }

    /* renamed from: i */
    protected void m13061i() {
        if (C4906b.f27816a == 0) {
            mo6285n();
        } else {
            C4906b.m13098b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.core.BasePopupView$b */
    /* loaded from: classes2.dex */
    public class RunnableC4922b implements Runnable {

        /* renamed from: a */
        View f27864a;

        /* renamed from: b */
        boolean f27865b = false;

        public RunnableC4922b(View view) {
            this.f27864a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.f27864a;
            if (view != null && !this.f27865b) {
                this.f27865b = true;
                C4906b.m13102a(view);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.lxj.xpopup.core.BasePopupView$a */
    /* loaded from: classes2.dex */
    public class View$OnKeyListenerC4921a implements View.OnKeyListener {
        View$OnKeyListenerC4921a() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            if (BasePopupView.this.f27851k.f27968b.booleanValue() && (BasePopupView.this.f27851k.f27980n == null || !BasePopupView.this.f27851k.f27980n.mo13124e())) {
                BasePopupView.this.m13061i();
            }
            return true;
        }
    }

    /* renamed from: j */
    protected PopupAnimator m13060j() {
        PopupInfo aVar = this.f27851k;
        if (aVar == null || aVar.f27974h == null) {
            return null;
        }
        switch (this.f27851k.f27974h) {
            case ScaleAlphaFromCenter:
            case ScaleAlphaFromLeftTop:
            case ScaleAlphaFromRightTop:
            case ScaleAlphaFromLeftBottom:
            case ScaleAlphaFromRightBottom:
                return new ScaleAlphaAnimator(getPopupContentView(), this.f27851k.f27974h);
            case TranslateAlphaFromLeft:
            case TranslateAlphaFromTop:
            case TranslateAlphaFromRight:
            case TranslateAlphaFromBottom:
                return new TranslateAlphaAnimator(getPopupContentView(), this.f27851k.f27974h);
            case TranslateFromLeft:
            case TranslateFromTop:
            case TranslateFromRight:
            case TranslateFromBottom:
                return new TranslateAnimator(getPopupContentView(), this.f27851k.f27974h);
            case ScrollAlphaFromLeft:
            case ScrollAlphaFromLeftTop:
            case ScrollAlphaFromTop:
            case ScrollAlphaFromRightTop:
            case ScrollAlphaFromRight:
            case ScrollAlphaFromRightBottom:
            case ScrollAlphaFromBottom:
            case ScrollAlphaFromLeftBottom:
                return new ScrollScaleAnimator(getPopupContentView(), this.f27851k.f27974h);
            case NoAnimation:
                return new EmptyAnimator();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void mo6287l() {
        if (this.f27851k.f27971e.booleanValue()) {
            this.f27853m.f27771e = this.f27851k.f27974h == PopupAnimation.NoAnimation;
            this.f27853m.mo13191b();
        }
        PopupAnimator bVar = this.f27852l;
        if (bVar != null) {
            bVar.mo13191b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public void mo6286m() {
        if (this.f27851k.f27971e.booleanValue()) {
            this.f27853m.mo13190c();
        }
        PopupAnimator bVar = this.f27852l;
        if (bVar != null) {
            bVar.mo13190c();
        }
    }

    public View getPopupContentView() {
        return getChildAt(0);
    }

    public View getPopupImplView() {
        return ((ViewGroup) getPopupContentView()).getChildAt(0);
    }

    public int getAnimationDuration() {
        if (this.f27851k.f27974h == PopupAnimation.NoAnimation) {
            return 10;
        }
        return XPopup.m13184c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxHeight() {
        return this.f27851k.f27978l;
    }

    protected View getTargetSizeView() {
        return getPopupContentView();
    }

    /* renamed from: n */
    public void mo6285n() {
        if (this.f27854n != PopupStatus.Dismissing) {
            this.f27854n = PopupStatus.Dismissing;
            if (this.f27851k.f27979m.booleanValue()) {
                C4906b.m13098b(this);
            }
            clearFocus();
            mo6286m();
            m13059o();
        }
    }

    /* renamed from: a */
    public void m13073a(long j) {
        if (j < 0) {
            j = 0;
        }
        postDelayed(new Runnable() { // from class: com.lxj.xpopup.core.BasePopupView.5
            @Override // java.lang.Runnable
            public void run() {
                BasePopupView.this.mo6285n();
            }
        }, j);
    }

    /* renamed from: a */
    public void m13072a(long j, Runnable runnable) {
        this.f27855o = runnable;
        m13073a(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public void m13059o() {
        if (this.f27851k.f27979m.booleanValue()) {
            C4906b.m13098b(this);
        }
        removeCallbacks(this.f27848g);
        postDelayed(this.f27848g, getAnimationDuration());
    }

    /* renamed from: a */
    public void m13068a(Runnable runnable) {
        this.f27855o = runnable;
        mo6285n();
    }

    /* renamed from: p */
    public boolean m13058p() {
        return this.f27854n != PopupStatus.Dismiss;
    }

    /* renamed from: q */
    public boolean m13057q() {
        return this.f27854n == PopupStatus.Dismiss;
    }

    /* renamed from: r */
    public void m13056r() {
        if (m13058p()) {
            mo6285n();
        } else {
            m13063f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f27842a.clear();
        removeCallbacks(this.f27846e);
        removeCallbacks(this.f27848g);
        C4906b.m13101a(this.f27851k.f27981o, this);
        RunnableC4922b bVar = this.f27847f;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.f27854n = PopupStatus.Dismiss;
        this.f27847f = null;
        this.f27845d = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect = new Rect();
        getPopupContentView().getGlobalVisibleRect(rect);
        if (XPopupUtils.m13096a(motionEvent.getX(), motionEvent.getY(), rect)) {
            return true;
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.f27849h = motionEvent.getX();
                this.f27850i = motionEvent.getY();
                return true;
            case 1:
                if (((float) Math.sqrt(Math.pow(motionEvent.getX() - this.f27849h, 2.0d) + Math.pow(motionEvent.getY() - this.f27850i, 2.0d))) < this.f27843b && this.f27851k.f27969c.booleanValue()) {
                    mo6285n();
                }
                this.f27849h = 0.0f;
                this.f27850i = 0.0f;
                return true;
            default:
                return true;
        }
    }
}
