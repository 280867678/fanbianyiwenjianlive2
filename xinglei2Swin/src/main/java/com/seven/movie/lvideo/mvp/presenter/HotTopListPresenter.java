package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$Model;
import com.seven.movie.lvideo.mvp.contract.HotTopListContract$View;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import com.seven.movie.lvideo.mvp.ui.adapter.HotTopTagAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class HotTopListPresenter extends HLWBasePagePresenter<HotTopListContract$Model, HotTopListContract$View, List<LVideoPage>> {
    SortRankRule rule;

    protected boolean whileLoadMore() {
        return true;
    }

    @Inject
    public HotTopListPresenter(HotTopListContract$Model hotTopListContract$Model, HotTopListContract$View hotTopListContract$View) {
        super(hotTopListContract$Model, hotTopListContract$View);
    }

    protected BaseQuickAdapter providerAdapter() {
        return new HotTopTagAdapter(this.rule);
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(this.rule);
        return ((HotTopListContract$Model) this.mModel).queryShortRank(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return list;
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.rule = (SortRankRule) bundle.getParcelable(ApiConstant.DATA);
        }
        super.init(bundle);
    }
}
