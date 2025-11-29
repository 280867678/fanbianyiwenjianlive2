package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.iview.IHomeAttentionView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class HomeAttentionPresenter extends BasePresenter<IHomeAttentionView> {
    public HomeAttentionPresenter(Context context, IHomeAttentionView iHomeAttentionView) {
        super(context, iHomeAttentionView);
    }

    public void getAttentionAnchorListList(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (isApiService()) {
            initObservableZip(stateView, z, z2, this.mApiService.getAttentionAnchorListService(new RequestParams().getAdvChannelPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<LiveEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.productSubscribeListService(new RequestParams().getPageListParams(1)).map(new ServerResultFunction<HttpResultPageModel<HJProductEntity>>() {
            }).flatMap(new Function<HttpResultPageModel<HJProductEntity>, ObservableSource<List<BannerEntity>>>() {
                public ObservableSource<List<BannerEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
                    List arrayList = new ArrayList();
                    if (httpResultPageModel != null) {
                        httpResultPageModel = httpResultPageModel.dataList;
                        if (httpResultPageModel != null) {
                            for (HJProductEntity hJProductEntity : httpResultPageModel) {
                                BannerEntity bannerEntity = new BannerEntity();
                                bannerEntity.id = hJProductEntity.productId;
                                bannerEntity.content = HomeAttentionPresenter.this.getContext().getString(R.string.fq_hj_attention_dynamic_subscribe_tips, new Object[]{hJProductEntity.anchorName, DateUtils.getShortTime(NumberUtils.string2long(hJProductEntity.createTime) * 1000), hJProductEntity.productName});
                                arrayList.add(bannerEntity);
                            }
                        }
                    }
                    return Observable.just(arrayList);
                }
            }).onErrorResumeNext(new HttpResultFunction()), lifecycleTransformer);
        }
    }

    public void getRecommendAnchorList(StateView stateView, boolean z) {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getRecommendAnchorService(new RequestParams().getPageListParams(1, 3)), new HttpRxObserver(getContext(), new ResultCallBack<List<AnchorEntity>>() {
                public void onSuccess(List<AnchorEntity> list) {
                    if (!HomeAttentionPresenter.this.isViewNull() && list != null) {
                        ((IHomeAttentionView) HomeAttentionPresenter.this.getView()).onRecommendListSuccess(list);
                    }
                }

                public void onError(int i, String str) {
                    if (HomeAttentionPresenter.this.isViewNull() == 0) {
                        ((IHomeAttentionView) HomeAttentionPresenter.this.getView()).onRecommendListFail();
                    }
                }
            }, stateView, z, false));
        }
    }

    public void attentionAnchor(String str, int i) {
        if (isApiService()) {
            addMapSubscription(this.mApiService.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(Object obj) {
                    if (HomeAttentionPresenter.this.isViewNull() == null) {
                        ((IHomeAttentionView) HomeAttentionPresenter.this.getView()).onAttentionSuccess();
                    }
                }
            }));
        }
    }

    private void initObservableZip(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> observable, Observable<List<BannerEntity>> observable2, LifecycleTransformer lifecycleTransformer) {
        Observable.zip(observable, observable2, new -$$Lambda$HomeAttentionPresenter$LSS_j7UNJ5Ik-UMVjpRO2HD8UfI(this, z2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(lifecycleTransformer).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<LiveEntity>>() {
            public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
                if (!HomeAttentionPresenter.this.isViewNull() && httpResultPageModel != null) {
                    ((IHomeAttentionView) HomeAttentionPresenter.this.getView()).onAttentionListSuccess(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), z2, httpResultPageModel.adapterSpanPosition);
                }
            }

            public void onError(int i, String str) {
                if (HomeAttentionPresenter.this.isViewNull() == 0) {
                    ((IHomeAttentionView) HomeAttentionPresenter.this.getView()).onAttentionListFail(z2);
                }
            }
        }, stateView, z, false));
    }

    public /* synthetic */ HttpResultPageModel lambda$initObservableZip$0$HomeAttentionPresenter(boolean z, HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List list2 = httpResultPageModel.dataList;
        boolean adapterSpanPosition = getAdapterSpanPosition(list2);
        if (z && list2 != null && adapterSpanPosition > true) {
            z = formatSpanPositionList(list2);
            httpResultPageModel.isHasBanner = true;
            httpResultPageModel.adapterSpanPosition = adapterSpanPosition;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 3;
            liveEntity.bannerList = list;
            z.add(adapterSpanPosition, liveEntity);
            httpResultPageModel.dataList = z;
        }
        return httpResultPageModel;
    }

    private int getAdapterSpanPosition(List<LiveEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                list = list.size();
                if (list <= 2) {
                    return 2;
                }
                if (list > 4 && list < 4) {
                    return -1;
                }
                return 4;
            }
        }
        return -1;
    }

    private List<LiveEntity> formatSpanPositionList(List<LiveEntity> list) {
        int size = list.size();
        int adapterSpanPosition = getAdapterSpanPosition(list);
        if (size >= 4) {
            return list;
        }
        List<LiveEntity> arrayList = new ArrayList(list);
        list = arrayList.size() % adapterSpanPosition;
        if (list <= null) {
            return arrayList;
        }
        adapterSpanPosition -= list;
        for (list = null; list < adapterSpanPosition; list++) {
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 4;
            arrayList.add(liveEntity);
        }
        return arrayList;
    }
}
