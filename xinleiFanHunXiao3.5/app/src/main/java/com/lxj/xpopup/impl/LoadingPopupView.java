package com.lxj.xpopup.impl;

import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.lxj.xpopup.C3278R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;

/* loaded from: classes7.dex */
public class LoadingPopupView extends CenterPopupView {
    private CharSequence title;
    private TextView tv_title;

    public LoadingPopupView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.bindLayoutId;
        return i != 0 ? i : C3278R.C3285layout._xpopup_center_impl_loading;
    }

    public LoadingPopupView bindLayout(int i) {
        this.bindLayoutId = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void initPopupContent() {
        super.initPopupContent();
        this.tv_title = (TextView) findViewById(C3278R.C3283id.tv_title);
        if (Build.VERSION.SDK_INT >= 21) {
            getPopupImplView().setElevation(10.0f);
        }
        setup();
    }

    protected void setup() {
        CharSequence charSequence = this.title;
        if (charSequence != null && charSequence.length() != 0 && this.tv_title != null) {
            post(new Runnable() { // from class: com.lxj.xpopup.impl.LoadingPopupView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (LoadingPopupView.this.tv_title.getText().length() != 0) {
                        TransitionManager.beginDelayedTransition((ViewGroup) LoadingPopupView.this.tv_title.getParent(), new TransitionSet().setDuration(XPopup.getAnimationDuration()).addTransition(new ChangeBounds()));
                    }
                    LoadingPopupView.this.tv_title.setVisibility(0);
                    LoadingPopupView.this.tv_title.setText(LoadingPopupView.this.title);
                }
            });
        }
    }

    public LoadingPopupView setTitle(CharSequence charSequence) {
        this.title = charSequence;
        setup();
        return this;
    }
}
