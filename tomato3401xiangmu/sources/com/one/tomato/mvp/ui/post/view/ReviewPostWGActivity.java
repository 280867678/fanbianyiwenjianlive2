package com.one.tomato.mvp.ui.post.view;

import android.view.View;
import android.widget.ImageView;
import com.broccoli.bh.R;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;

/* compiled from: ReviewPostWGActivity.kt */
/* loaded from: classes3.dex */
public final class ReviewPostWGActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_review_post_wg;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        ImageView backImg = getBackImg();
        if (backImg != null) {
            backImg.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.post.view.ReviewPostWGActivity$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReviewPostWGActivity.this.onBackPressed();
                }
            });
        }
    }
}
