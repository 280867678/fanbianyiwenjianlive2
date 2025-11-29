package com.one.tomato.mvp.p080ui.peripheral.view;

import android.widget.TextView;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeriCollectActivity */
/* compiled from: PeriCollectActivity.kt */
public final class PeriCollectActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_peri_collect;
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
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(AppUtil.getString(R.string.my_collect_title));
        }
        getSupportFragmentManager().beginTransaction().add(R.id.content_container, PeripheralHomeFragment.Companion.getInstance("peri_collect")).commitAllowingStateLoss();
    }
}
