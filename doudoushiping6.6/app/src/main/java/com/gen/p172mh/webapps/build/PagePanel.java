package com.gen.p172mh.webapps.build;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.support.p019v4.widget.SwipeRefreshLayout;
import android.view.View;
import android.widget.LinearLayout;
import com.gen.p172mh.webapps.build.p180a.AbstractC5715a;
import com.gen.p172mh.webapps.webEngine.WebEngine;
import com.gen.p172mh.webapps.webEngine.WebEngineManager;

/* renamed from: com.gen.mh.webapps.build.PagePanel */
/* loaded from: classes4.dex */
class PagePanel extends LinearLayout implements AbstractC5719c {

    /* renamed from: a */
    AbstractC5715a f16673a;

    /* renamed from: b */
    SwipeRefreshLayout f16674b;

    /* renamed from: c */
    WebEngine f16675c;

    /* renamed from: d */
    View f16676d;

    /* renamed from: e */
    Context f16677e;

    /* renamed from: f */
    int f16678f;

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: e */
    public View mo51590e() {
        return this;
    }

    public PagePanel(Context context) {
        super(context);
        this.f16677e = context;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: a */
    public AbstractC5715a mo51598a() {
        return this.f16673a;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: a */
    public void mo51595a(AbstractC5715a aVar) {
        this.f16673a = aVar;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: b */
    public SwipeRefreshLayout mo51593b() {
        return this.f16674b;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: a */
    public void mo51596a(SwipeRefreshLayout swipeRefreshLayout) {
        this.f16674b = swipeRefreshLayout;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: c */
    public WebEngine mo51591c() {
        return this.f16675c;
    }

    /* renamed from: d */
    public void m51612d() {
        this.f16675c = WebEngineManager.getInstance().initWebEngine().init(this.f16677e);
        this.f16675c.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        this.f16675c.setBackgroundColor(Color.parseColor("#ffffffff"));
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: a */
    public void mo51594a(boolean z, Animator.AnimatorListener animatorListener) {
        ObjectAnimator ofFloat = z ? ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f) : ObjectAnimator.ofFloat(this, "translationX", this.f16678f, 0.0f);
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: b */
    public void mo51592b(boolean z, Animator.AnimatorListener animatorListener) {
        ObjectAnimator ofFloat = z ? ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f) : ObjectAnimator.ofFloat(this, "translationX", 0.0f, this.f16678f);
        if (animatorListener != null) {
            ofFloat.addListener(animatorListener);
        }
        ofFloat.start();
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: a */
    public void mo51597a(int i) {
        setOrientation(1);
        this.f16678f = i;
        m51612d();
        AbstractC5715a aVar = this.f16673a;
        if (aVar != null) {
            addView(aVar.mo51611a());
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f16674b;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.addView(this.f16675c.provideView());
            addView(this.f16674b);
        }
        View view = this.f16676d;
        if (view != null) {
            addView(view);
        }
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5719c
    /* renamed from: f */
    public void mo51589f() {
        AbstractC5715a aVar = this.f16673a;
        if (aVar != null) {
            aVar.mo51607b();
            this.f16673a = null;
        }
        if (this.f16677e != null) {
            this.f16677e = null;
        }
        WebEngine webEngine = this.f16675c;
        if (webEngine != null) {
            webEngine.destroy();
            this.f16675c = null;
        }
        if (this.f16674b != null) {
            this.f16674b = null;
        }
    }
}
