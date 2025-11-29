package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.ui.view.iview.IWeekStarRankingAnchorView;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingAnchorPresenter extends BasePresenter<IWeekStarRankingAnchorView> {
    private int defListCount = 5;

    public WeekStarRankingAnchorPresenter(Context context, IWeekStarRankingAnchorView iWeekStarRankingAnchorView) {
        super(context, iWeekStarRankingAnchorView);
    }

    public void getDataList(final boolean z, boolean z2, String str, LinearLayout linearLayout, TextView textView, TextView textView2, boolean z3, boolean z4) {
        Observable starGiftUserListService;
        BasePresenter basePresenter = this;
        String str2 = str;
        if (z2) {
            starGiftUserListService = basePresenter.mApiService.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            starGiftUserListService = basePresenter.mApiService.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        boolean z5 = z;
        final boolean z6 = z4;
        final TextView textView3 = textView;
        final TextView textView4 = textView2;
        final LinearLayout linearLayout2 = linearLayout;
        final boolean z7 = z3;
        starGiftUserListService.map(new ServerResultFunction<List<WeekStarAnchorEntity>>() {
        }).flatMap(new Function<List<WeekStarAnchorEntity>, ObservableSource<List<WeekStarAnchorEntity>>>() {
            public ObservableSource<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
                return Observable.just(WeekStarRankingAnchorPresenter.this.formatDataList(z, list));
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z6 != null) {
                    textView3.setVisibility(0);
                    textView4.setVisibility(4);
                    linearLayout2.setVisibility(4);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView3.setVisibility(4);
                textView4.setVisibility(4);
                linearLayout2.setVisibility(0);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z7);
                }
            }

            public void onComplete() {
                super.onComplete();
            }

            public void onError(Throwable th) {
                super.onError(th);
                if (WeekStarRankingAnchorPresenter.this.isViewNull() == null) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z7);
                    textView3.setVisibility(4);
                    textView4.setVisibility(0);
                    linearLayout2.setVisibility(4);
                }
            }
        });
    }

    public void getUserRanking(boolean z, String str, String str2) {
        if (z) {
            z = this.mApiService.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            z = this.mApiService.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        z.map(new ServerResultFunction<WeekStarAnchorEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<WeekStarAnchorEntity>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingSuccess(weekStarAnchorEntity);
            }

            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingFail();
            }
        });
    }

    public void getDefaultHomeStarRanking(LinearLayout linearLayout, TextView textView, TextView textView2, boolean z, boolean z2) {
        final boolean z3 = z2;
        final TextView textView3 = textView;
        final TextView textView4 = textView2;
        final LinearLayout linearLayout2 = linearLayout;
        final boolean z4 = z;
        Observable.just(getDefaultList(this.defListCount)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>(getContext()) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                WeekStarRankingAnchorPresenter.this.baseCompositeDisposableAdd(disposable);
                if (z3 != null) {
                    textView3.setVisibility(0);
                    textView4.setVisibility(4);
                    linearLayout2.setVisibility(4);
                }
            }

            public void accept(List<WeekStarAnchorEntity> list) {
                textView3.setVisibility(4);
                textView4.setVisibility(4);
                linearLayout2.setVisibility(0);
                if (!WeekStarRankingAnchorPresenter.this.isViewNull()) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z4);
                }
            }

            public void onComplete() {
                super.onComplete();
            }

            public void onError(Throwable th) {
                super.onError(th);
                if (WeekStarRankingAnchorPresenter.this.isViewNull() == null) {
                    ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z4);
                    textView3.setVisibility(4);
                    textView4.setVisibility(0);
                    linearLayout2.setVisibility(4);
                }
            }
        });
    }

    private List<WeekStarAnchorEntity> getDefaultList(int i) {
        List<WeekStarAnchorEntity> arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            BaseUserEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(R.string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = getContext().getString(R.string.fq_text_list_empty_waiting);
            String str = "0";
            weekStarAnchorEntity.userStarGiftNum = str;
            weekStarAnchorEntity.anchorStarGiftNum = str;
            weekStarAnchorEntity.giftNum = str;
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    private List<WeekStarAnchorEntity> formatDataList(boolean z, List<WeekStarAnchorEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                int size = list.size();
                int i = this.defListCount;
                if (size < i) {
                    list.addAll(getDefaultList(i - list.size()));
                    return list;
                }
                size = list.size();
                i = this.defListCount;
                if (size <= i || z) {
                    return list;
                }
                return list.subList(false, i);
            }
        }
        return getDefaultList(this.defListCount);
    }
}
