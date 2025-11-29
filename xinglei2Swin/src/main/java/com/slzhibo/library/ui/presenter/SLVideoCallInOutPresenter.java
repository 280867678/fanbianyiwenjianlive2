package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.MLApiRetrofit;
import com.slzhibo.library.http.MLApiService;
import com.slzhibo.library.http.MLRequestParams;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.http.utils.RetryWithDelayUtils;
import com.slzhibo.library.model.MLIMEntity;
import com.slzhibo.library.model.MLPlayEntity;
import com.slzhibo.library.model.MLRTCEntity;
import com.slzhibo.library.ui.view.iview.ISLVideoCallInOutView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class SLVideoCallInOutPresenter extends BasePresenter<ISLVideoCallInOutView> {
    protected MLApiService mVideoCallApiService = MLApiRetrofit.getInstance().getApiService();

    public SLVideoCallInOutPresenter(Context context, ISLVideoCallInOutView iSLVideoCallInOutView) {
        super(context, iSLVideoCallInOutView);
    }

    public void dealCall(String str, String str2, String str3, boolean z, String str4) {
        if (isEnableVideoCallUrl()) {
            final String str5 = str4;
            final boolean z2 = z;
            final String str6 = str;
            this.mVideoCallApiService.dealCallService(new MLRequestParams().getDealCall(str, str2, str3, z, str5)).map(new ServerResultFunction<MLRTCEntity>() {
            }).onErrorResumeNext(new HttpResultFunction()).retryWhen(new RetryWithDelayUtils(3, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<MLRTCEntity>(getContext(), true) {
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    SLVideoCallInOutPresenter.this.showLoadingDialog();
                    SLVideoCallInOutPresenter.this.baseCompositeDisposableAdd(disposable);
                }

                public void accept(MLRTCEntity mLRTCEntity) {
                    SLVideoCallInOutPresenter.this.dismissLoadingDialog();
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).dealCallDone(z2, mLRTCEntity);
                }

                public void onError(Throwable th) {
                    super.onError(th);
                    SLVideoCallInOutPresenter.this.dismissLoadingDialog();
                }

                public void onError(int i, String str) {
                    super.onError(i, str);
                    SLVideoCallInOutPresenter.this.dismissLoadingDialog();
                    if (i == ConstantUtils.ML_CALL_DEAL_ERROR_CODE) {
                        SLVideoCallInOutPresenter.this.callKick(str6, str5, false);
                    } else {
                        ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).dealCallFail(i);
                    }
                }
            });
        }
    }

    public void sendVideoUrlRequest(String str) {
        if (!TextUtils.isEmpty(str)) {
            addMapSubscription(this.mApiService.getMLPlayUrlService(new RequestParams().getMLVideoUrlParams(str)), new HttpRxObserver(getContext(), new ResultCallBackImpl<List<MLPlayEntity>>() {
                public void onSubscribeCallBack(Disposable disposable) {
                    super.onSubscribeCallBack(disposable);
                    SLVideoCallInOutPresenter.this.baseCompositeDisposableAdd(disposable);
                }

                public void onSuccess(List<MLPlayEntity> list) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onVideoUrlSuccess(list);
                }

                public void onError(int i, String str) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onVideoUrlFail();
                }
            }));
        }
    }

    public void getMLInviterAddress(final boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        if (isEnableVideoCallUrl()) {
            addMapSubscription(this.mVideoCallApiService.getMLInviterAddress(new MLRequestParams().getMLInviterAddressParams(str, str2, str3, str4, str5, str6)), new HttpRxObserver(getContext(), new ResultCallBack<MLIMEntity>() {
                public void onSuccess(MLIMEntity mLIMEntity) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onInviterAddressSuccess(z, mLIMEntity);
                }

                public void onError(int i, String str) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onInviterAddressFail();
                }
            }));
        }
    }

    public void getMLBeInviterAddress(final boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        if (isEnableVideoCallUrl()) {
            addMapSubscription(this.mVideoCallApiService.getMLBeInviterAddress(new MLRequestParams().getMLBeInviterAddressParams(str, str2, str3, str4, str5, str6)), new HttpRxObserver(getContext(), new ResultCallBack<MLIMEntity>() {
                public void onSuccess(MLIMEntity mLIMEntity) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onBeInviterAddressSuccess(z, mLIMEntity);
                }

                public void onError(int i, String str) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).onBeInviterAddressFail();
                }
            }));
        }
    }

    public void callKick(String str, String str2, final boolean z) {
        if (isEnableVideoCallUrl()) {
            addMapSubscription(this.mVideoCallApiService.callKick(new MLRequestParams().getKickParams(str, str2)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
                public void onSuccess(Object obj) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).callOutSuccess(z);
                }

                public void onError(int i, String str) {
                    ((ISLVideoCallInOutView) SLVideoCallInOutPresenter.this.getView()).callOutFail(z);
                }
            }));
        }
    }

    private boolean isEnableVideoCallUrl() {
        return AppUtils.isEnableVideoCallUrl();
    }
}
