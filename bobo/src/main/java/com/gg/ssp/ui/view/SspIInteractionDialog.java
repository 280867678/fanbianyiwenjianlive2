package com.gg.ssp.ui.view;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.gg.ssp.R;
import com.gg.ssp.config.d;
import com.gg.ssp.ggs.entity.SspEntity;
import com.gg.ssp.ggs.listener.OnSspInteractionListener;
import com.gg.ssp.ui.widget.SspImageView;
import com.gg.ssp.ui.widget.skip.a;
import com.gg.ssp.ui.widget.skip.b;
import com.gg.ssp.ui.widget.xpopup.core.CenterPopupView;
import com.gg.ssp.ui.widget.xpopup.widget.LoadingView;

public class SspIInteractionDialog extends CenterPopupView implements View.OnClickListener, b {
    private SspImageView h;
    private LoadingView i;
    private ImageView j;
    private SspEntity.BidsBean k;
    private OnSspInteractionListener l;

    public SspIInteractionDialog(@NonNull Context context, SspEntity.BidsBean bidsBean, OnSspInteractionListener onSspInteractionListener) {
        super(context);
        this.k = bidsBean;
        this.l = onSspInteractionListener;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView, com.gg.ssp.ui.widget.xpopup.core.CenterPopupView
    public int getImplLayoutId() {
        return R.layout.ssp_insertscreen_layout;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    public void a() {
        super.a();
        q();
        r();
    }

    @Override // com.gg.ssp.ui.widget.xpopup.core.BasePopupView
    private void q() {
        this.i = (LoadingView) findViewById(R.id.ssp_insert_loadingview);
        this.h = (SspImageView) findViewById(R.id.ssp_insert_imageview);
        this.h.setOnTouchListener(new a(this));
        this.j = (ImageView) findViewById(R.id.ssp_insert_closeview);
        this.j.setOnClickListener(this);
    }

    private void r() {
        SspEntity.BidsBean.NativeBean nativeX = this.k.getNativeX();
        String g = d.g(nativeX.getAssets());
        if (TextUtils.isEmpty(g)) {
            l();
        } else {
            com.gg.ssp.net.x.a.e().a(this.h, g, null, new b(this, nativeX));
        }
    }

    @Override // com.gg.ssp.ui.widget.skip.b
    public void click(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.k != null) {
            d.a().a(getContext(), this.k, str, str2, str3, str4, str5, str6);
            OnSspInteractionListener onSspInteractionListener = this.l;
            if (onSspInteractionListener != null) {
                onSspInteractionListener.onClicked();
            }
        }
    }

    public void onClick(View view) {
        l();
    }
}
