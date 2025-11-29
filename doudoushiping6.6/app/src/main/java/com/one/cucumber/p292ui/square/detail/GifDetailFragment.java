package com.one.cucumber.p292ui.square.detail;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.RequestOptions;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10708m;
import java.util.List;

/* renamed from: com.one.cucumber.ui.square.detail.GifDetailFragment */
/* loaded from: classes4.dex */
public class GifDetailFragment extends BaseSquareDetailFragment {

    /* renamed from: a */
    private ImageView f34148a;

    /* renamed from: b */
    private TextView f34149b;

    @Override // com.one.cucumber.base.BaseLazyFragment
    /* renamed from: f */
    protected int mo37950f() {
        return C8607R.C8611layout.fragment_square_gif_detail;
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
        this.f34148a = (ImageView) m41497c(C8607R.C8610id.iv_image);
        this.f34149b = (TextView) m41497c(C8607R.C8610id.tv_content);
        float f = getResources().getDisplayMetrics().widthPixels;
        this.f34148a.setMaxHeight((int) (1.0f * f));
        this.f34148a.setMinimumHeight((int) (f * 0.5f));
    }

    @Override // com.one.cucumber.p292ui.square.detail.BaseSquareDetailFragment
    /* renamed from: a */
    protected void mo37995a(@AbstractC0208af SquareBean squareBean) {
        this.f34149b.setText(C10708m.m36146b(squareBean.getTitle()));
        List<String> cover = squareBean.getCover();
        if (cover == null || cover.isEmpty()) {
            C8930b.m41347a(this.f34148a, C8607R.C8609drawable.img_placeholder);
        } else {
            C8930b.m41335b(this.f34148a, cover.get(0), (RequestOptions) null);
        }
    }
}
