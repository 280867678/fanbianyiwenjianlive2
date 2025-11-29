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

    public void sendInitRequest(boolean z, StateView stateView, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            final boolean z3 = z2;
            final StateView stateView2 = stateView;
            final boolean z4 = z;
            final LifecycleTransformer lifecycleTransformer2 = lifecycleTransformer;
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<UserEntity>() {
            }).onErrorResumeNext(new HttpResultFunction<UserEntity>() {
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<UserEntity>(getContext(), false) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    if (z3 != null) {
                        disposable = stateView2;
                        if (disposable != null) {
                            disposable.showLoading();
                        }
                    }
                }

                public void accept(UserEntity userEntity) {
                    if (userEntity == null) {
                        userEntity = stateView2;
                        if (userEntity != null) {
                            userEntity.showRetry();
                        }
                        return;
                    }
                    UserInfoManager.getInstance().setToken(userEntity.getToken());
                    HomePresenter.this.initRequest(z4, stateView2, false, lifecycleTransformer2);
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    HomePresenter.this.initRequest(z4, stateView2, false, lifecycleTransformer2);
                }
            });
            return;
        }
        if (stateView != null) {
            stateView.showRetry();
        }
    }

    public void getTagList(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        final boolean z2 = z;
        final StateView stateView2 = stateView;
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LabelEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction<List<LabelEntity>>() {
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new SimpleRxObserver<List<LabelEntity>>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                if (z2 != null) {
                    disposable = stateView2;
                    if (disposable != null) {
                        disposable.showLoading();
                    }
                }
            }

            public void accept(List<LabelEntity> list) {
                StateView stateView = stateView2;
                if (stateView != null) {
                    stateView.showContent();
                }
                if (!HomePresenter.this.isViewNull()) {
                    ((IHomeView) HomePresenter.this.getView()).onTagListSuccess(list);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                th = stateView2;
                if (th != null) {
                    th.showContent();
                }
                if (HomePresenter.this.isViewNull() == null) {
                    ((IHomeView) HomePresenter.this.getView()).onTagListFail();
                }
            }
        });
    }

    private void initRequest(boolean z, StateView stateView, boolean z2, LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().initSysConfig();
        SLLiveSDK.getSingleton().onSendMLCallUrlRequest();
        if (z) {
            getTagList(stateView, z2, lifecycleTransformer);
        } else {
            if (stateView != null) {
                stateView.showContent();
            }
            if (!isViewNull()) {
                ((IHomeView) getView()).onTagListSuccess(new ArrayList());
            }
        }
    }
}
