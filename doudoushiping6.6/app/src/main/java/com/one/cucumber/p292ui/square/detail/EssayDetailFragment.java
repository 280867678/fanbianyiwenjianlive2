package com.one.cucumber.p292ui.square.detail;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.widget.AppThemeWebView;

/* renamed from: com.one.cucumber.ui.square.detail.EssayDetailFragment */
/* loaded from: classes4.dex */
public class EssayDetailFragment extends BaseSquareDetailFragment {

    /* renamed from: a */
    private TextView f34146a;

    /* renamed from: b */
    private AppThemeWebView f34147b;

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_essay_detail;
    }

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: b */
    public void mo37964b(@AbstractC0209ag Bundle bundle) {
        super.mo37964b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment, com.one.cucumber.base.BaseLazyFragment
    /* renamed from: g */
    public void mo37949g() {
        super.mo37949g();
        this.f34146a = (TextView) m41497c(C8607R.C8610id.tv_title);
        this.f34147b = (AppThemeWebView) m41497c(C8607R.C8610id.web_content);
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment
    /* renamed from: a */
    protected void mo37995a(@AbstractC0208af SquareBean squareBean) {
        this.f34146a.setText(C10708m.m36146b(squareBean.getTitle()));
        this.f34147b.m35621a(squareBean.getContent());
    }
}
