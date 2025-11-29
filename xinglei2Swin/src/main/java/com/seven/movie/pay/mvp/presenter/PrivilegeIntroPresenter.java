package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.Model;
import com.seven.movie.pay.mvp.contract.PrivilegeIntroContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.PrivilegeIntro;
import com.seven.movie.pay.mvp.ui.adapter.PrivilegeIntroAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class PrivilegeIntroPresenter extends HLWBasePagePresenter<Model, View, List<PrivilegeIntro>> {
    @Inject
    public PrivilegeIntroPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
    }

    protected BaseQuickAdapter providerAdapter() {
        return new PrivilegeIntroAdapter();
    }

    protected Observable exePageRequest() {
        return ((Model) this.mModel).getVipAuthList();
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
    }
}
