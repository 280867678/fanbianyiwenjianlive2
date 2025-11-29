package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.p095ui.view.iview.IWeekStarRankingAnchorView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.presenter.WeekStarRankingAnchorPresenter */
public class WeekStarRankingAnchorPresenter extends BasePresenter<IWeekStarRankingAnchorView> {
    private int defListCount = 5;

    public WeekStarRankingAnchorPresenter(Context context, IWeekStarRankingAnchorView iWeekStarRankingAnchorView) {
        super(context, iWeekStarRankingAnchorView);
    }

    public void getDataList(final boolean z, boolean z2, String str, final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z3, final boolean z4) {
        Observable<HttpResultModel<List<WeekStarAnchorEntity>>> observable;
        if (z2) {
            observable = this.mApiService.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            observable = this.mApiService.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        observable.map(new ServerResultFunction<List<WeekStarAnchorEntity>>(this) {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34953 */
        }).flatMap(new Function<List<WeekStarAnchorEntity>, ObservableSource<List<WeekStarAnchorEntity>>>() {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34942 */

            public ObservableSource<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
                return Observable.just(WeekStarRankingAnchorPresenter.this.formatDataList(z, list));
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34931 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z4) {
                    textView.setVisibility(0);
                    textView2.setVisibility(4);
                    linearLayout.setVisibility(4);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView.setVisibility(4);
                textView2.setVisibility(4);
                linearLayout.setVisibility(0);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z3);
                }
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onComplete() {
                super.onComplete();
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z3);
                    textView.setVisibility(4);
                    textView2.setVisibility(0);
                    linearLayout.setVisibility(4);
                }
            }
        });
    }

    public void getUserRanking(boolean z, String str, String str2) {
        Observable<HttpResultModel<WeekStarAnchorEntity>> observable;
        if (z) {
            observable = this.mApiService.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            observable = this.mApiService.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        observable.map(new ServerResultFunction<WeekStarAnchorEntity>(this) {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34975 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<WeekStarAnchorEntity>(getContext()) {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34964 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingSuccess(weekStarAnchorEntity);
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingFail();
            }
        });
    }

    public void getDefaultHomeStarRanking(final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z, final boolean z2) {
        Observable.just(getDefaultList(this.defListCount)).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            /* class com.slzhibo.library.p095ui.presenter.WeekStarRankingAnchorPresenter.C34986 */

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z2) {
                    textView.setVisibility(0);
                    textView2.setVisibility(4);
                    linearLayout.setVisibility(4);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView.setVisibility(4);
                textView2.setVisibility(4);
                linearLayout.setVisibility(0);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z);
                }
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onComplete() {
                super.onComplete();
            }

            @Override // p114io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z);
                    textView.setVisibility(4);
                    textView2.setVisibility(0);
                    linearLayout.setVisibility(4);
                }
            }
        });
    }

    private List<WeekStarAnchorEntity> getDefaultList(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = getContext().getString(R$string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.userStarGiftNum = "0";
            weekStarAnchorEntity.anchorStarGiftNum = "0";
            weekStarAnchorEntity.giftNum = "0";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<WeekStarAnchorEntity> formatDataList(boolean z, List<WeekStarAnchorEntity> list) {
        if (list == null || list.isEmpty()) {
            return getDefaultList(this.defListCount);
        }
        int size = list.size();
        int i = this.defListCount;
        if (size < i) {
            list.addAll(getDefaultList(i - list.size()));
            return list;
        }
        int size2 = list.size();
        int i2 = this.defListCount;
        if (size2 <= i2 || z) {
            return list;
        }
        return list.subList(0, i2);
    }
}
