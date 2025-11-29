package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import com.seven.movie.lvideo.mvp.p093ui.adapter.HotTopTagAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes14.dex */
public class HotTopListPresenter extends HLWBasePagePresenter<HotTopListContract.Model, HotTopListContract.View, List<LVideoPage>> {
    SortRankRule rule;

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public HotTopListPresenter(HotTopListContract.Model model, HotTopListContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new HotTopTagAdapter(this.rule);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        this.mPageEngine.setParam(this.rule);
        return ((HotTopListContract.Model) this.mModel).queryShortRank(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.rule = (SortRankRule) bundle.getParcelable(ApiConstant.DATA);
        }
        super.init(bundle);
    }
}
