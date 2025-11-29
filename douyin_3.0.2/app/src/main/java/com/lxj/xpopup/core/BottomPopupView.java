package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p251a.PopupAnimator;
import com.lxj.xpopup.p253c.C4517b;
import com.lxj.xpopup.p253c.XPopupUtils;
import com.lxj.xpopup.widget.SmartDragLayout;

/* loaded from: classes2.dex */
public class BottomPopupView extends BasePopupView {

    /* renamed from: a */
    protected SmartDragLayout f25683a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return 0;
    }

    public BottomPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return C4496R.C4499layout._xpopup_bottom_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25683a = (SmartDragLayout) findViewById(C4496R.C4498id.bottomPopupContainer);
        this.f25683a.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f25683a, false));
        this.f25683a.m10394a(this.f25667k.f25803u.booleanValue());
        this.f25683a.m10392b(this.f25667k.f25785c.booleanValue());
        this.f25683a.m10390c(this.f25667k.f25787e.booleanValue());
        getPopupImplView().setTranslationX(this.f25667k.f25801s);
        getPopupImplView().setTranslationY(this.f25667k.f25802t);
        XPopupUtils.m10685a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
        this.f25683a.setOnCloseListener(new SmartDragLayout.AbstractC4596a() { // from class: com.lxj.xpopup.core.BottomPopupView.1
            @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC4596a
            /* renamed from: a */
            public void mo10389a() {
                BottomPopupView.this.m10656o();
            }

            @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC4596a
            /* renamed from: b */
            public void mo10388b() {
                BottomPopupView.super.mo10594g();
            }
        });
        this.f25683a.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.BottomPopupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomPopupView.this.mo10588n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo10594g() {
        if (!this.f25667k.f25803u.booleanValue()) {
            super.mo10594g();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo10590l() {
        if (this.f25667k.f25803u.booleanValue()) {
            this.f25683a.m10396a();
        } else {
            super.mo10590l();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo10589m() {
        if (this.f25667k.f25803u.booleanValue()) {
            this.f25683a.m10393b();
        } else {
            super.mo10589m();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        if (this.f25667k.f25803u.booleanValue()) {
            return 0;
        }
        return super.getAnimationDuration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (this.f25667k.f25803u.booleanValue()) {
            return null;
        }
        return super.getPopupAnimator();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo10588n() {
        if (!this.f25667k.f25803u.booleanValue()) {
            super.mo10588n();
        } else if (this.f25670n != PopupStatus.Dismissing) {
            this.f25670n = PopupStatus.Dismissing;
            if (this.f25667k.f25795m.booleanValue()) {
                C4517b.m10696b(this);
            }
            clearFocus();
            this.f25683a.m10393b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.f25667k.f25793k == 0 ? XPopupUtils.m10691a(getContext()) : this.f25667k.f25793k;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected View getTargetSizeView() {
        return getPopupImplView();
    }
}
