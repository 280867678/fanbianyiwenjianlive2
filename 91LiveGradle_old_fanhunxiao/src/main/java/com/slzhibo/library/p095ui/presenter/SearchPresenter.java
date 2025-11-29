package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.p095ui.view.iview.ISearchView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.presenter.SearchPresenter */
public class SearchPresenter extends BasePresenter<ISearchView> {
    public SearchPresenter(Context context, ISearchView iSearchView) {
        super(context, iSearchView);
    }

    public void getLiveEnjoyList(StateView stateView) {
        addMapSubscription(this.mApiService.getEnjoyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<List<LiveEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.SearchPresenter.C34731 */

            public void onSuccess(List<LiveEntity> list) {
                if (list != null) {
                    ((ISearchView) SearchPresenter.this.getView()).onLiveListSuccess(list);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((ISearchView) SearchPresenter.this.getView()).onResultError(i);
            }
        }, stateView, true));
    }

    public void getHotKeyList() {
        addMapSubscription(this.mApiService.getHotKeyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<List<LabelEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.SearchPresenter.C34742 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(List<LabelEntity> list) {
                if (list != null) {
                    ((ISearchView) SearchPresenter.this.getView()).onHotKeyListSuccess(list);
                }
            }
        }));
    }
}
