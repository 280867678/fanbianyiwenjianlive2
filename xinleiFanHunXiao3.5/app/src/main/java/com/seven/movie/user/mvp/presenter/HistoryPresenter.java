package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.PVideoPage;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.adapter.HistoryAdapter;
import com.seven.movie.user.mvp.contract.HistoryContract;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.apache.commons.cli.HelpFormatter;
import org.simple.eventbus.EventBus;

@FragmentScope
/* loaded from: classes6.dex */
public class HistoryPresenter extends HLWBasePagePresenter<HistoryContract.Model, HistoryContract.View, List<PVideoPage>> {
    private HEditHelper<PVideoPage> hEditHelper;
    private int historyType = 1;
    private List<PVideoPage> historyInfos = new ArrayList();
    public int spanCount = 2;

    public int getListSize() {
        if (this.mAdapter.getData() == null) {
            return 0;
        }
        return this.mAdapter.getData().size();
    }

    public int getHistoryType() {
        return this.historyType;
    }

    @Inject
    public HistoryPresenter(HistoryContract.Model model, HistoryContract.View view) {
        super(model, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    public boolean loadPageBefore() {
        initEditHelper();
        return super.loadPageBefore();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        return new HistoryAdapter(C5753R.C5760layout.item_history_edit);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable<BaseRep<List<PVideoPage>>> exePageRequest() {
        this.mPageEngine.setParam(Integer.valueOf(this.historyType));
        return ((HistoryContract.Model) this.mModel).getHistoryInfo(this.mPageEngine.getmPage());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List convertPageData(List<PVideoPage> list) {
        int i = this.requestDataType;
        if (i == 1 || i == 2) {
            return this.hEditHelper.convertData(list);
        }
        return this.hEditHelper.addConvertData(list);
    }

    private void initEditHelper() {
        this.hEditHelper = new HEditHelper<>();
        ((HistoryContract.View) this.mRootView).setEditOperation(this.hEditHelper);
        this.hEditHelper.setEditListener(new HEditHelper.IEditListener() { // from class: com.seven.movie.user.mvp.presenter.HistoryPresenter.1
            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void deleteAll(List<HEditBean> list) {
                if (!(list == null || list.size() == 0)) {
                    ArrayList arrayList = new ArrayList();
                    for (HEditBean hEditBean : list) {
                        PVideoPage pVideoPage = (PVideoPage) hEditBean.getData();
                        if (pVideoPage != null) {
                            arrayList.add(Integer.valueOf(pVideoPage.getId()));
                        }
                    }
                    HistoryPresenter.this.deleteHistoryInfo(arrayList);
                }
            }

            @Override // com.seven.movie.common.helper.HEditHelper.IEditListener
            public void refresh() {
                ((HLWBasePagePresenter) HistoryPresenter.this).mAdapter.notifyDataSetChanged();
                if (((HLWBasePagePresenter) HistoryPresenter.this).mAdapter.getData().size() == 0) {
                    ((HistoryContract.View) ((BasePresenter) HistoryPresenter.this).mRootView).showEmptyView();
                    HistoryPresenter.this.setStatus();
                }
            }
        });
        this.hEditHelper.setOnItemClick(new HEditHelper.IOnItemClick() { // from class: com.seven.movie.user.mvp.presenter.HistoryPresenter.2
            @Override // com.seven.movie.common.helper.HEditHelper.IOnItemClick
            public void onItemClick() {
                ((HistoryContract.View) ((BasePresenter) HistoryPresenter.this).mRootView).showItemSelectState();
            }
        });
        ((HistoryAdapter) this.mAdapter).sethEditHelper(this.hEditHelper);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.historyType = bundle.getInt("type");
        }
        super.init(bundle);
    }

    public void deleteHistoryInfo(final List<Integer> list) {
        ((HistoryContract.Model) this.mModel).deleteHistoryInfo(StringUtils.listToString(list, HelpFormatter.DEFAULT_OPT_PREFIX)).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber() { // from class: com.seven.movie.user.mvp.presenter.HistoryPresenter.3
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                int i = 0;
                while (i < ((HLWBasePagePresenter) HistoryPresenter.this).mAdapter.getData().size()) {
                    if (((HEditBean) ((HLWBasePagePresenter) HistoryPresenter.this).mAdapter.getData().get(i)).isSelect()) {
                        ((HLWBasePagePresenter) HistoryPresenter.this).mAdapter.getData().remove(i);
                        i--;
                    }
                    i++;
                }
                ((HistoryContract.View) ((BasePresenter) HistoryPresenter.this).mRootView).showDeleteSuccess();
                for (int i2 = 0; i2 < list.size(); i2++) {
                    for (String str : SessionManager.getDefault().fetchCommonKey("vrecord_" + list.get(i2))) {
                        SessionManager.getDefault().putCommonCache(str, "0");
                    }
                }
            }
        });
    }

    public void setStatus() {
        EventBus.getDefault().post(0, EventBusHub.HISTORY_REFRESH);
    }
}
