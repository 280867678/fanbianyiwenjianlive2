package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import com.blankj.utilcode.util.ToastUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.presenter.RankHiddenPresenter;
import com.slzhibo.library.ui.view.iview.IHiddenInRankListView;
import com.slzhibo.library.utils.ConstantUtils;
import org.greenrobot.eventbus.EventBus;

public class NobleHiddenInRankListActivity extends BaseActivity<RankHiddenPresenter> implements IHiddenInRankListView {
    private CheckBox checkBox;

    public void onResultError(int i) {
    }

    protected RankHiddenPresenter createPresenter() {
        return new RankHiddenPresenter(this, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_nobility_rank_hidden;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_nobility_privilege_hidden_in_rank_list);
        this.checkBox = (CheckBox) findViewById(R.id.cb_box);
        this.checkBox.setOnClickListener(new -$$Lambda$NobleHiddenInRankListActivity$QkhplJIYt632D2F7wit7PRMtCWo());
        this.checkBox.setChecked(getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false));
    }

    public /* synthetic */ void lambda$initView$0$NobleHiddenInRankListActivity(View view) {
        ((RankHiddenPresenter) this.mPresenter).setHiddenInRankList(this.checkBox.isChecked());
    }

    public void onModifySuccess() {
        EventBus.getDefault().post(new NobilityOpenEvent());
    }

    public void onModifyFail(String str) {
        ToastUtils.showShort(str);
        this.checkBox.toggle();
    }
}
