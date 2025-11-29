package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.enums.PopupPosition;
import com.lxj.xpopup.widget.PopupDrawerLayout;

/* loaded from: classes2.dex */
public abstract class DrawerPopupView extends BasePopupView {

    /* renamed from: a */
    PopupDrawerLayout f25689a = (PopupDrawerLayout) findViewById(C4496R.C4498id.drawerLayout);

    /* renamed from: b */
    protected FrameLayout f25690b = (FrameLayout) findViewById(C4496R.C4498id.drawerContentContainer);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo10594g() {
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        return 0;
    }

    public DrawerPopupView(@NonNull Context context) {
        super(context);
        this.f25690b.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25690b, false));
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_drawer_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25689a.f26015k = this.f25667k.f25787e.booleanValue();
        this.f25689a.f26026v = this.f25667k.f25785c.booleanValue();
        this.f25689a.setOnCloseListener(new PopupDrawerLayout.AbstractC4592a() { // from class: com.lxj.xpopup.core.DrawerPopupView.1
            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4592a
            /* renamed from: a */
            public void mo10399a() {
                DrawerPopupView.super.mo10588n();
            }

            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4592a
            /* renamed from: b */
            public void mo10397b() {
                DrawerPopupView.super.mo10594g();
            }

            @Override // com.lxj.xpopup.widget.PopupDrawerLayout.AbstractC4592a
            /* renamed from: a */
            public void mo10398a(float f) {
                DrawerPopupView.this.f25689a.f26013i = DrawerPopupView.this.f25667k.f25800r.booleanValue();
            }
        });
        getPopupImplView().setTranslationX(this.f25667k.f25801s);
        getPopupImplView().setTranslationY(this.f25667k.f25802t);
        this.f25689a.setDrawerPosition(this.f25667k.f25799q == null ? PopupPosition.Left : this.f25667k.f25799q);
        this.f25689a.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.DrawerPopupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DrawerPopupView.this.f25689a.m10406b();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo10590l() {
        this.f25689a.m10412a();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo10589m() {
        this.f25689a.m10406b();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo10588n() {
        this.f25689a.m10406b();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected View getTargetSizeView() {
        return getPopupImplView();
    }
}
