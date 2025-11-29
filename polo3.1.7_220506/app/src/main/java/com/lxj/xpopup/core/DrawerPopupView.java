package com.lxj.xpopup.core;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PopupDrawerLayout;

/* loaded from: classes.dex */
public abstract class DrawerPopupView extends BasePopupView {

    /* renamed from: o */
    public PopupDrawerLayout f4095o = (PopupDrawerLayout) findViewById(R$id.drawerLayout);

    /* renamed from: p */
    public FrameLayout f4096p = (FrameLayout) findViewById(R$id.drawerContentContainer);

    /* renamed from: com.lxj.xpopup.core.DrawerPopupView$a */
    /* loaded from: classes.dex */
    public class C1746a implements PopupDrawerLayout.AbstractC1771d {
        public C1746a() {
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC1771d
        /* renamed from: a */
        public void mo18571a() {
            DrawerPopupView.super.mo18611e();
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC1771d
        public void onClose() {
            DrawerPopupView.super.mo18613c();
        }

        @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC1771d
        /* renamed from: a */
        public void mo18570a(float f) {
            DrawerPopupView drawerPopupView = DrawerPopupView.this;
            drawerPopupView.f4095o.f4230j = drawerPopupView.f4068b.f17266q.booleanValue();
        }
    }

    /* renamed from: com.lxj.xpopup.core.DrawerPopupView$b */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC1747b implements View.OnClickListener {
        public View$OnClickListenerC1747b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DrawerPopupView.this.f4095o.m18579a();
        }
    }

    public DrawerPopupView(@NonNull Context context) {
        super(context);
        this.f4096p.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f4096p, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: c */
    public void mo18613c() {
        this.f4095o.m18579a();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: e */
    public void mo18611e() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: f */
    public void mo18610f() {
        this.f4095o.m18579a();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo18609g() {
        this.f4095o.m18573b();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupLayoutId() {
        return R$layout._xpopup_drawer_popup_view;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public View getTargetSizeView() {
        return getPopupImplView();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4095o.f4232l = this.f4068b.f17254e.booleanValue();
        this.f4095o.setOnCloseListener(new C1746a());
        PopupDrawerLayout popupDrawerLayout = this.f4095o;
        PopupPosition popupPosition = this.f4068b.f17265p;
        if (popupPosition == null) {
            popupPosition = PopupPosition.Left;
        }
        popupDrawerLayout.setDrawerPosition(popupPosition);
        this.f4095o.setOnClickListener(new View$OnClickListenerC1747b());
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: b */
    public void mo18620b() {
        getPopupImplView().setTranslationX(this.f4068b.f17267r);
        getPopupImplView().setTranslationY(this.f4068b.f17268s);
    }
}
