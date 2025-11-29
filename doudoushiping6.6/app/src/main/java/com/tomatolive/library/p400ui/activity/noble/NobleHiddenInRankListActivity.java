package com.tomatolive.library.p400ui.activity.noble;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import com.blankj.utilcode.util.C3654ba;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseActivity;
import com.tomatolive.library.model.event.NobilityOpenEvent;
import com.tomatolive.library.p400ui.presenter.RankHiddenPresenter;
import com.tomatolive.library.p400ui.view.iview.IHiddenInRankListView;
import com.tomatolive.library.utils.ConstantUtils;
import org.greenrobot.eventbus.C21094c;

/* renamed from: com.tomatolive.library.ui.activity.noble.NobleHiddenInRankListActivity */
/* loaded from: classes5.dex */
public class NobleHiddenInRankListActivity extends BaseActivity<RankHiddenPresenter> implements IHiddenInRankListView {
    private CheckBox checkBox;

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseActivity
    public RankHiddenPresenter createPresenter() {
        return new RankHiddenPresenter(this, this);
    }

    @Override // com.tomatolive.library.base.BaseActivity
    protected int getLayoutId() {
        return C14375R.C14379layout.fq_activity_nobility_rank_hidden;
    }

    @Override // com.tomatolive.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C14375R.string.fq_nobility_privilege_hidden_in_rank_list);
        this.checkBox = (CheckBox) findViewById(C14375R.C14378id.cb_box);
        this.checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.activity.noble.-$$Lambda$NobleHiddenInRankListActivity$uIe11EHH6P0fFaQ8tliKyVK1rvs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NobleHiddenInRankListActivity.this.lambda$initView$0$NobleHiddenInRankListActivity(view);
            }
        });
        this.checkBox.setChecked(getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false));
    }

    public /* synthetic */ void lambda$initView$0$NobleHiddenInRankListActivity(View view) {
        ((RankHiddenPresenter) this.mPresenter).setHiddenInRankList(this.checkBox.isChecked());
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHiddenInRankListView
    public void onModifySuccess() {
        C21094c.m2907a().m2886d(new NobilityOpenEvent());
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHiddenInRankListView
    public void onModifyFail(String str) {
        C3654ba.m58857a(str);
        this.checkBox.toggle();
    }
}
