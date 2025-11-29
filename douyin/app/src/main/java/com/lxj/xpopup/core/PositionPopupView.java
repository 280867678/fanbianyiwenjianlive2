package com.lxj.xpopup.core;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.lxj.xpopup.R;
import com.lxj.xpopup.c.b;
import com.lxj.xpopup.c.d;
import com.lxj.xpopup.e.c;
import com.lxj.xpopup.enums.PopupAnimation;
import com.lxj.xpopup.widget.PartShadowContainer;

/* loaded from: classes2.dex */
public class PositionPopupView extends BasePopupView {
    PartShadowContainer C0 = (PartShadowContainer) findViewById(R.id.attachPopupContainer);

    /* loaded from: classes2.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PositionPopupView positionPopupView = PositionPopupView.this;
            com.lxj.xpopup.core.a aVar = positionPopupView.o0;
            if (aVar.v) {
                PositionPopupView.this.C0.setTranslationX((c.b(positionPopupView.getContext()) - PositionPopupView.this.C0.getMeasuredWidth()) / 2.0f);
            } else {
                positionPopupView.C0.setTranslationX(aVar.s);
            }
            PositionPopupView positionPopupView2 = PositionPopupView.this;
            positionPopupView2.C0.setTranslationY(positionPopupView2.o0.t);
        }
    }

    public PositionPopupView(@NonNull Context context) {
        super(context);
        this.C0.addView(LayoutInflater.from(getContext()).inflate(getImplLayoutId(), (ViewGroup) this.C0, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public b getPopupAnimator() {
        return new d(getPopupContentView(), PopupAnimation.ScaleAlphaFromCenter);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    protected int getPopupLayoutId() {
        return R.layout._xpopup_attach_popup_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        c.a((ViewGroup) getPopupContentView(), getMaxWidth(), getMaxHeight(), new a());
    }
}
