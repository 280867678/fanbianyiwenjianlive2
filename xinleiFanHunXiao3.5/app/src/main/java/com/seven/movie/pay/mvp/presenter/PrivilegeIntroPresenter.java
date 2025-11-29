package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import com.seven.movie.pay.mvp.p097ui.adapter.PrivilegeIntroAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class PrivilegeIntroPresenter extends HLWBasePagePresenter<PrivilegeIntroContract.Model, PrivilegeIntroContract.View, List<PrivilegeIntro>> {
    @Inject
    public PrivilegeIntroPresenter(PrivilegeIntroContract.Model model, PrivilegeIntroContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new PrivilegeIntroAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((PrivilegeIntroContract.Model) this.mModel).getVipAuthList();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public void loadPageEnd() {
        super.loadPageEnd();
    }
}
