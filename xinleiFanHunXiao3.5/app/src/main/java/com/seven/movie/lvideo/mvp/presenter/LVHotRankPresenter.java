package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LVHotRankContract;
import com.seven.movie.lvideo.mvp.model.entity.HotRankBean;
import com.seven.movie.lvideo.mvp.p093ui.adapter.HotRankAdapter;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class LVHotRankPresenter extends HLWBasePagePresenter<LVHotRankContract.Model, LVHotRankContract.View, List<HotRankBean>> {
    int type;

    @Inject
    public LVHotRankPresenter(LVHotRankContract.Model model, LVHotRankContract.View view) {
        super(model, view);
        this.mPageEngine.newBuilder().setPageSize(20).builder();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        HotRankAdapter hotRankAdapter = new HotRankAdapter(this.mApplication, this.type);
        hotRankAdapter.addHeaderView(LayoutInflater.from(this.mApplication).inflate(C4717R.C4724layout.hot_rank_header, (ViewGroup) null));
        return hotRankAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        HashMap hashMap = new HashMap();
        hashMap.put("type", Integer.valueOf(this.type));
        this.mPageEngine.setParam(hashMap);
        return ((LVHotRankContract.Model) this.mModel).queryShortUserRank(this.mPageEngine.getmPage());
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type", 1);
            ((LVHotRankContract.View) this.mRootView).setTitle(this.type == 1 ? "上传大神榜" : "点赞大神榜");
        }
        super.init(bundle);
    }
}
