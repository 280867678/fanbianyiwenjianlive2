package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.p275a.PopupAnimator;
import com.lxj.xpopup.p277c.C4906b;
import com.lxj.xpopup.p277c.XPopupUtils;
import com.lxj.xpopup.widget.SmartDragLayout;

/* loaded from: classes2.dex */
public class BottomPopupView extends BasePopupView {

    /* renamed from: a */
    protected SmartDragLayout f27867a;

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
        return C4885R.C4888layout._xpopup_bottom_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27867a = (SmartDragLayout) findViewById(C4885R.C4887id.bottomPopupContainer);
        this.f27867a.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.f27867a, false));
        this.f27867a.m12807a(this.f27851k.f27987u.booleanValue());
        this.f27867a.m12805b(this.f27851k.f27969c.booleanValue());
        this.f27867a.m12803c(this.f27851k.f27971e.booleanValue());
        getPopupImplView().setTranslationX(this.f27851k.f27985s);
        getPopupImplView().setTranslationY(this.f27851k.f27986t);
        XPopupUtils.m13087a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight());
        this.f27867a.setOnCloseListener(new SmartDragLayout.AbstractC4985a() { // from class: com.lxj.xpopup.core.BottomPopupView.1
            @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC4985a
            /* renamed from: a */
            public void mo12802a() {
                BottomPopupView.this.m13059o();
            }

            @Override // com.lxj.xpopup.widget.SmartDragLayout.AbstractC4985a
            /* renamed from: b */
            public void mo12801b() {
                BottomPopupView.super.mo6290g();
            }
        });
        this.f27867a.setOnClickListener(new View.OnClickListener() { // from class: com.lxj.xpopup.core.BottomPopupView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomPopupView.this.mo6285n();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: g */
    public void mo6290g() {
        if (!this.f27851k.f27987u.booleanValue()) {
            super.mo6290g();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: l */
    public void mo6287l() {
        if (this.f27851k.f27987u.booleanValue()) {
            this.f27867a.m12809a();
        } else {
            super.mo6287l();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: m */
    public void mo6286m() {
        if (this.f27851k.f27987u.booleanValue()) {
            this.f27867a.m12806b();
        } else {
            super.mo6286m();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getAnimationDuration() {
        if (this.f27851k.f27987u.booleanValue()) {
            return 0;
        }
        return super.getAnimationDuration();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public PopupAnimator getPopupAnimator() {
        if (this.f27851k.f27987u.booleanValue()) {
            return null;
        }
        return super.getPopupAnimator();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: n */
    public void mo6285n() {
        if (!this.f27851k.f27987u.booleanValue()) {
            super.mo6285n();
        } else if (this.f27854n != PopupStatus.Dismissing) {
            this.f27854n = PopupStatus.Dismissing;
            if (this.f27851k.f27979m.booleanValue()) {
                C4906b.m13098b(this);
            }
            clearFocus();
            this.f27867a.m12806b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.f27851k.f27977k == 0 ? XPopupUtils.m13093a(getContext()) : this.f27851k.f27977k;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected View getTargetSizeView() {
        return getPopupImplView();
    }
}
