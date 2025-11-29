package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.p095ui.view.iview.IHJApplyOpenView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.BiFunction;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.presenter.HJApplyOpenPresenter */
public class HJApplyOpenPresenter extends BasePresenter<IHJApplyOpenView> {
    public HJApplyOpenPresenter(Context context, IHJApplyOpenView iHJApplyOpenView) {
        super(context, iHJApplyOpenView);
    }

    public void sendShopAuthInfoRequest(StateView stateView, boolean z) {
        Observable.zip(this.mApiService.shopAuthInfoService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJShopEntity>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HJApplyOpenPresenter.C32481 */
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.shopApplyRecordService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJShopEntity>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HJApplyOpenPresenter.C32492 */
        }).onErrorResumeNext(new HttpResultFunction()), new BiFunction<HJShopEntity, HJShopEntity, HJShopEntity>(this) {
            /* class com.slzhibo.library.p095ui.presenter.HJApplyOpenPresenter.C32503 */

            public HJShopEntity apply(HJShopEntity hJShopEntity, HJShopEntity hJShopEntity2) throws Exception {
                if (hJShopEntity == null || hJShopEntity2 == null) {
                    return new HJShopEntity();
                }
                hJShopEntity.f1883id = hJShopEntity2.f1883id;
                hJShopEntity.status = hJShopEntity2.status;
                return hJShopEntity;
            }
        }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<HJShopEntity>() {
            /* class com.slzhibo.library.p095ui.presenter.HJApplyOpenPresenter.C32514 */

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                HJApplyOpenPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(HJShopEntity hJShopEntity) {
                if (!HJApplyOpenPresenter.this.isViewNull() && hJShopEntity != null && !HJApplyOpenPresenter.this.isViewNull()) {
                    ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onShopAuthInfoSuccess(hJShopEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (!HJApplyOpenPresenter.this.isViewNull()) {
                    ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onShopAuthInfoFail();
                }
            }
        }, stateView, z));
    }

    public void sendApplyOpenShopRequest() {
        addMapSubscription(this.mApiService.openShopApplyService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.p095ui.presenter.HJApplyOpenPresenter.C32525 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onApplyOpenSuccess();
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.getView()).onApplyOpenFail();
            }
        }, true));
    }
}
