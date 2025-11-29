package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.iview.IHomeView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class HomePresenter extends BasePresenter<IHomeView> {
    public HomePresenter(Context context, IHomeView iHomeView) {
        super(context, iHomeView);
    }

    public void sendInitRequest(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        sendInitRequest(true, stateView, z, lifecycleTransformer);
    }

    public void sendInitRequest(final boolean z, final StateView stateView, final boolean z2, final LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<UserEntity>() {
                /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass3 */
            }).onErrorResumeNext(new HttpResultFunction<UserEntity>() {
                /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass2 */
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<UserEntity>(getContext(), false) {
                /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass1 */

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onSubscribe(Disposable disposable) {
                    StateView stateView;
                    super.onSubscribe(disposable);
                    if (z2 && (stateView = stateView) != null) {
                        stateView.showLoading();
                    }
                }

                public void accept(UserEntity userEntity) {
                    if (userEntity == null) {
                        StateView stateView = stateView;
                        if (stateView != null) {
                            stateView.showRetry();
                            return;
                        }
                        return;
                    }
                    UserInfoManager.getInstance().setToken(userEntity.getToken());
                    HomePresenter.this.initRequest(z, stateView, false, lifecycleTransformer);
                }

                @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(Throwable th) {
                    super.onError(th);
                    HomePresenter.this.initRequest(z, stateView, false, lifecycleTransformer);
                }
            });
        } else if (stateView != null) {
            stateView.showRetry();
        }
    }

    public void getTagList(final StateView stateView, final boolean z, LifecycleTransformer lifecycleTransformer) {
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LabelEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass6 */
        }).onErrorResumeNext(new HttpResultFunction<List<LabelEntity>>() {
            /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass5 */
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<List<LabelEntity>>(getContext(), false) {
            /* class com.slzhibo.library.ui.presenter.HomePresenter.AnonymousClass4 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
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

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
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
    private void initRequest(boolean z, StateView stateView, boolean z2, LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().initSysConfig();
        SLLiveSDK.getSingleton().onSendMLCallUrlRequest();
        if (z) {
            getTagList(stateView, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null) {
            stateView.showContent();
        }
        if (!isViewNull()) {
            ((IHomeView) getView()).onTagListSuccess(new ArrayList());
        }
    }
}
