package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.TomatoLiveSDK;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.LabelEntity;
import com.tomatolive.library.model.UserEntity;
import com.tomatolive.library.p400ui.view.iview.IHomeView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.UserInfoManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.HomePresenter */
/* loaded from: classes5.dex */
public class HomePresenter extends C14432a<IHomeView> {
    public HomePresenter(Context context, IHomeView iHomeView) {
        super(context, iHomeView);
    }

    public void sendInitRequest(final StateView stateView, final boolean z) {
        if (isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<UserEntity>() { // from class: com.tomatolive.library.ui.presenter.HomePresenter.3
            }).m15070v(new HttpResultFunction<UserEntity>() { // from class: com.tomatolive.library.ui.presenter.HomePresenter.2
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<UserEntity>(false) { // from class: com.tomatolive.library.ui.presenter.HomePresenter.1
                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onSubscribe(AbstractC17789b bVar) {
                    StateView stateView2;
                    super.onSubscribe(bVar);
                    if (z && (stateView2 = stateView) != null) {
                        stateView2.showLoading();
                    }
                }

                public void accept(UserEntity userEntity) {
                    if (userEntity != null) {
                        UserInfoManager.getInstance().setToken(userEntity.getToken());
                        HomePresenter.this.initRequest(stateView, false);
                    }
                }

                @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                    super.onError(th);
                    HomePresenter.this.initRequest(stateView, false);
                }
            });
        } else if (stateView != null) {
            stateView.showRetry();
        }
    }

    public void getTagList(final StateView stateView, final boolean z) {
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<LabelEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomePresenter.6
        }).m15070v(new HttpResultFunction<List<LabelEntity>>() { // from class: com.tomatolive.library.ui.presenter.HomePresenter.5
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<LabelEntity>>(false) { // from class: com.tomatolive.library.ui.presenter.HomePresenter.4
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                StateView stateView2;
                super.onSubscribe(bVar);
                if (z && (stateView2 = stateView) != null) {
                    stateView2.showLoading();
                }
            }

            public void accept(List<LabelEntity> list) {
                StateView stateView2 = stateView;
                if (stateView2 != null) {
                    stateView2.showContent();
                }
                ((IHomeView) HomePresenter.this.getView()).onTagListSuccess(list);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                StateView stateView2 = stateView;
                if (stateView2 != null) {
                    stateView2.showContent();
                }
                ((IHomeView) HomePresenter.this.getView()).onTagListFail();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initRequest(StateView stateView, boolean z) {
        TomatoLiveSDK.getSingleton().initSysConfig();
        getTagList(stateView, z);
    }
}
