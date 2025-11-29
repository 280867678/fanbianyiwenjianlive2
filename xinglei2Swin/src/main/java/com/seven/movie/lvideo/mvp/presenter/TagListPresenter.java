package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.GsonUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.contract.TagListContract$Model;
import com.seven.movie.lvideo.mvp.contract.TagListContract$View;
import com.seven.movie.lvideo.mvp.model.data.SVideoAdDataManager;
import com.seven.movie.lvideo.mvp.model.entity.SortRule;
import com.seven.movie.lvideo.mvp.ui.adapter.BaseCardAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class TagListPresenter extends HLWBasePagePresenter<TagListContract$Model, TagListContract$View, List<LVideoPage>> {
    private SVideoAdDataManager sVideoAdDataManager;
    String tagName;
    int type;

    @Inject
    public TagListPresenter(TagListContract$Model tagListContract$Model, TagListContract$View tagListContract$View) {
        super(tagListContract$Model, tagListContract$View);
        this.mPageEngine.newBuilder().setPageSize(10).builder();
    }

    protected BaseQuickAdapter providerAdapter() {
        return new BaseCardAdapter(2, true);
    }

    protected Observable exePageRequest() {
        this.mPageEngine.setParam(new SortRule(this.type, this.tagName));
        return ((TagListContract$Model) this.mModel).tagVideoList(this.mPageEngine.getmPage());
    }

    protected List convertPageHiddenData(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((LVideoPage) list.get(size)).getShowState() == 0) {
                list.remove(size);
            }
        }
        return this.sVideoAdDataManager.getLVideoAdsVideoData(list);
    }

    public void init(Bundle bundle) {
        this.sVideoAdDataManager = new SVideoAdDataManager();
        if (bundle != null) {
            this.type = bundle.getInt("type");
            this.tagName = bundle.getString(ApiConstant.DATA);
        }
        super.init(bundle);
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$TagListPresenter$waz3c6p2QNmd_uVPWgZOMRNtbyI());
    }

    public /* synthetic */ void lambda$init$0$TagListPresenter(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.layout_main) {
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putInt(ApiConstant.VIDEO_ID, ((LVideoPage) this.mAdapter.getData().get(i)).getId());
            baseQuickAdapter.putString("type", "tagVideoList");
            baseQuickAdapter.putInt("position", i);
            baseQuickAdapter.putParcelable(ApiConstant.DATA_EX, new SortRule(this.type, this.tagName));
            SessionManager.getDefault().putCommonCache(ApiConstant.TAG_LIST, GsonUtils.toJson(this.mAdapter.getData()));
            Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_INFO_ACTIVITY, baseQuickAdapter);
        }
    }
}
