package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract$View;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;
import com.seven.movie.lvideo.mvp.ui.adapter.HotRankAdapter;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class LVHotRankPresenter extends HLWBasePagePresenter<LVHotRankContract$Model, LVHotRankContract$View, List<HotRankBean>> {
    int type;

    @Inject
    public LVHotRankPresenter(LVHotRankContract$Model lVHotRankContract$Model, LVHotRankContract$View lVHotRankContract$View) {
        super(lVHotRankContract$Model, lVHotRankContract$View);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        BaseQuickAdapter hotRankAdapter = new HotRankAdapter(this.mApplication, this.type);
        hotRankAdapter.addHeaderView(LayoutInflater.from(this.mApplication).inflate(R.layout.hot_rank_header, null));
        return hotRankAdapter;
    }

    protected Observable exePageRequest() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", Integer.valueOf(this.type));
        this.mPageEngine.setParam(hashMap);
        return ((LVHotRankContract$Model) this.mModel).queryShortUserRank(this.mPageEngine.getmPage());
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type", 1);
            ((LVHotRankContract$View) this.mRootView).setTitle(this.type == 1 ? "上传大神榜" : "点赞大神榜");
        }
        super.init(bundle);
    }
}
