package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.ui.view.iview.IHJProductDynamicView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class HJProductDynamicPresenter extends BasePresenter<IHJProductDynamicView> {
    public HJProductDynamicPresenter(Context context, IHJProductDynamicView iHJProductDynamicView) {
        super(context, iHJProductDynamicView);
    }

    public void sendDataListRequest(StateView stateView, boolean z, int i, final boolean z2, final List<HJProductSectionEntity> list) {
        ApiRetrofit.getInstance().getApiService().productSubscribeListService(new RequestParams().getPageListParams(i)).map(new ServerResultFunction<HttpResultPageModel<HJProductEntity>>() {
        }).flatMap(new Function<HttpResultPageModel<HJProductEntity>, ObservableSource<List<HJProductSectionEntity>>>() {
            public ObservableSource<List<HJProductSectionEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
                boolean z = httpResultPageModel != null && httpResultPageModel.isMorePage();
                List arrayList = new ArrayList();
                httpResultPageModel = HJProductDynamicPresenter.this.formatDataList(list, httpResultPageModel.dataList);
                Map linkedHashMap = new LinkedHashMap();
                for (HJProductEntity hJProductEntity : httpResultPageModel) {
                    String sectionHeaderText = hJProductEntity.getSectionHeaderText();
                    if (linkedHashMap.containsKey(sectionHeaderText)) {
                        List list = (List) linkedHashMap.get(sectionHeaderText);
                        if (!list.contains(hJProductEntity)) {
                            list.add(hJProductEntity);
                        }
                    } else {
                        List arrayList2 = new ArrayList();
                        arrayList2.add(hJProductEntity);
                        linkedHashMap.put(sectionHeaderText, arrayList2);
                    }
                }
                httpResultPageModel = linkedHashMap.entrySet().iterator();
                while (httpResultPageModel.hasNext()) {
                    Entry entry = (Entry) httpResultPageModel.next();
                    List<HJProductEntity> list2 = (List) entry.getValue();
                    arrayList.add(new HJProductSectionEntity(true, (String) entry.getKey(), z, NumberUtils.string2long(((HJProductEntity) list2.get(0)).createTime, 0) * 1000));
                    for (HJProductEntity hJProductEntity2 : list2) {
                        arrayList.add(new HJProductSectionEntity(hJProductEntity2));
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<List<HJProductSectionEntity>>() {
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                if (z2) {
                    HJProductDynamicPresenter.this.baseCompositeDisposableAdd(disposable);
                }
            }

            public void onSuccess(List<HJProductSectionEntity> list) {
                if (!HJProductDynamicPresenter.this.isViewNull()) {
                    ((IHJProductDynamicView) HJProductDynamicPresenter.this.getView()).onDataListSuccess(list, ((HJProductSectionEntity) list.get(0)).isMorePage, z2);
                }
            }

            public void onError(int i, String str) {
                if (HJProductDynamicPresenter.this.isViewNull() == 0) {
                    ((IHJProductDynamicView) HJProductDynamicPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z));
    }

    private List<HJProductEntity> formatDataList(List<HJProductSectionEntity> list, List<HJProductEntity> list2) {
        List<HJProductEntity> arrayList = new ArrayList();
        for (HJProductSectionEntity hJProductSectionEntity : list) {
            if (!hJProductSectionEntity.isHeader) {
                Object obj = hJProductSectionEntity.t;
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        if (list2 != null) {
            arrayList.addAll(list2);
        }
        return arrayList;
    }
}
