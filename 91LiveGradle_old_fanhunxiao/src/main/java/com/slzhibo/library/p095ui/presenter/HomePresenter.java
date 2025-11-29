package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p095ui.view.iview.IHomeView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import java.util.List;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.presenter.HomePresenter */
public class HomePresenter extends BasePresenter<IHomeView> {
    public HomePresenter(Context context, IHomeView iHomeView) {
        super(context, iHomeView);
    }

    public void sendInitRequest(final StateView stateView, final boolean z, final LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<UserEntity>(this) {
                /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32933 */
            }).onErrorResumeNext(new HttpResultFunction<UserEntity>(this) {
                /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32922 */
            }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<UserEntity>(getContext(), false) {
                /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32911 */

                @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    StateView stateView;
                    super.onSubscribe(disposable);
                    if (z && (stateView = stateView) != null) {
                        stateView.showLoading();
                    }
                }

                public void accept(UserEntity userEntity) {
                    if (userEntity != null) {
                        UserInfoManager.getInstance().setToken(userEntity.getToken());
                        HomePresenter.this.initRequest(stateView, false, lifecycleTransformer);
                    }
                }

                @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    HomePresenter.this.initRequest(stateView, false, lifecycleTransformer);
                }
            });
        } else if (stateView != null) {
            stateView.showRetry();
        }
    }

    public void getTagList(final StateView stateView, final boolean z, LifecycleTransformer lifecycleTransformer) {
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LabelEntity>>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32966 */
        }).onErrorResumeNext(new HttpResultFunction<List<LabelEntity>>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32955 */
        }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<List<LabelEntity>>(getContext(), false) {
            /* class com.slzhibo.library.p095ui.presenter.HomePresenter.C32944 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                StateView stateView;
                super.onSubscribe(disposable);
                if (z && (stateView = stateView) != null) {
                    stateView.showLoading();
                }
            }

            public void accept(List<LabelEntity> list) {
                StateView stateView = stateView;
                if (stateView != null) {
                    stateView.showContent();
                }
                if (!HomePresenter.this.isViewNull()) {
                    ((IHomeView) HomePresenter.this.getView()).onTagListSuccess(list);
                }
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                StateView stateView = stateView;
                if (stateView != null) {
                    stateView.showContent();
                }
                if (!HomePresenter.this.isViewNull()) {
                    ((IHomeView) HomePresenter.this.getView()).onTagListFail();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initRequest(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().initSysConfig();
        getTagList(stateView, z, lifecycleTransformer);
    }
}
