package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.MLApiRetrofit;
import com.slzhibo.library.http.MLRequestParams;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.iview.ISLVideoCallingView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class SLVideoCallingPresenter extends BasePresenter<ISLVideoCallingView> {
    public SLVideoCallingPresenter(Context context, ISLVideoCallingView iSLVideoCallingView) {
        super(context, iSLVideoCallingView);
    }

    public void getGiftList() {
        this.mApiService.giftListV2(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
        }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
            public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                GiftDownLoadManager.getInstance().updateLocalDownloadList(list);
                List arrayList = new ArrayList();
                for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                    if (!giftDownloadItemEntity.isLuckyGift()) {
                        arrayList.add(giftDownloadItemEntity);
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<GiftDownloadItemEntity>>(getContext(), false) {
            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLVideoCallingPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(List<GiftDownloadItemEntity> list) {
                if (list != null) {
                    ((ISLVideoCallingView) SLVideoCallingPresenter.this.getView()).onGiftListSuccess(list);
                }
            }
        });
    }

    public void enterMLRTCSuccess(String str, String str2) {
        MLApiRetrofit.getInstance().getApiService().enterMLSuccessService(new MLRequestParams().getEnterMLRTCParams(str, str2)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext(), false) {
            public void accept(Object obj) {
            }

            public void onError(Throwable th) {
            }

            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLVideoCallingPresenter.this.baseCompositeDisposableAdd(disposable);
            }
        });
    }

    public void sendAttentionAnchorRequest(String str, final boolean z, final ResultCallBack<Boolean> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, z)).map(new ServerResultFunction<Object>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                SLVideoCallingPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(Object obj) {
                obj = resultCallBack;
                if (obj != null) {
                    obj.onSuccess(Boolean.valueOf(z));
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    public void sendCallKickRequest(String str, String str2) {
        addMapSubscription(MLApiRetrofit.getInstance().getApiService().callKick(new MLRequestParams().getKickParams(str, str2)), new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() {
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                SLVideoCallingPresenter.this.showLoadingDialog();
            }

            public void onSuccess(Object obj) {
                SLVideoCallingPresenter.this.dismissLoadingDialog();
                ((ISLVideoCallingView) SLVideoCallingPresenter.this.getView()).onEndVideoCallSuccess();
            }

            public void onError(int i, String str) {
                SLVideoCallingPresenter.this.dismissLoadingDialog();
                ((ISLVideoCallingView) SLVideoCallingPresenter.this.getView()).onEndVideoCallFail();
            }
        }));
    }

    public void sendUserOverRequest() {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<MyAccountEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<MyAccountEntity>(getContext(), false) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(MyAccountEntity myAccountEntity) {
                ((ISLVideoCallingView) SLVideoCallingPresenter.this.getView()).onUserOverSuccess(myAccountEntity);
            }

            public void onError(Throwable th) {
                ((ISLVideoCallingView) SLVideoCallingPresenter.this.getView()).onUserOverFail();
            }
        });
    }
}
