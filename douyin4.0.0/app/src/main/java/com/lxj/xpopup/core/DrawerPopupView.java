package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PopupDrawerLayout;

/* loaded from: classes2.dex */
public abstract class DrawerPopupView extends BasePopupView {

    /* renamed from: a */
    PopupDrawerLayout f27873a = (PopupDrawerLayout) findViewById(C4885R.C4887id.drawerLayout);

    /* renamed from: b */
    protected FrameLayout f27874b = (FrameLayout) findViewById(C4885R.C4887id.drawerContentContainer);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo6290g() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    public DrawerPopupView(@NonNull Context context) {
        super(context);
        this.f27874b.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27874b, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4885R.C4888layout._xpopup_drawer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27873a.f28199k = this.f27851k.f27971e.booleanValue();
        this.f27873a.f28210v = this.f27851k.f27969c.booleanValue();
        this.f27873a.setOnCloseListener(new PopupDrawerLayout.AbstractC4981a() { // from class: com.lxj.xpopup.core.DrawerPopupView.1
            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4981a
            /* renamed from: a */
            public void mo12812a() {
                DrawerPopupView.super.mo6285n();
            }

            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4981a
            /* renamed from: b */
            public void mo12810b() {
                DrawerPopupView.super.mo6290g();
            }

            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4981a
            /* renamed from: a */
            public void mo12811a(float f) {
                DrawerPopupView.this.f27873a.f28197i = DrawerPopupView.this.f27851k.f27984r.booleanValue();
            }
        });
        getPopupImplView().setTranslationX(this.f27851k.f27985s);
        getPopupImplView().setTranslationY(this.f27851k.f27986t);
        this.f27873a.setDrawerPosition(this.f27851k.f27983q == null ? PopupPosition.Left : this.f27851k.f27983q);
        this.f27873a.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.DrawerPopupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DrawerPopupView.this.f27873a.m12819b();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo6287l() {
        this.f27873a.m12825a();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo6286m() {
        this.f27873a.m12819b();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo6285n() {
        this.f27873a.m12819b();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected View getTargetSizeView() {
        return getPopupImplView();
    }
}
