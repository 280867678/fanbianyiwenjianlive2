package com.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.ui.view.iview.IRankingTabView;
import com.slzhibo.library.ui.view.widget.StateView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class RankingTabPresenter extends BasePresenter<IRankingTabView> {
    public RankingTabPresenter(Context context, IRankingTabView iRankingTabView) {
        super(context, iRankingTabView);
    }

    public void getRankConfig(StateView stateView) {
        this.mApiService.getIndexRankConfigService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<String>>() {
        }).flatMap(new Function<List<String>, ObservableSource<List<LabelEntity>>>() {
            public ObservableSource<List<LabelEntity>> apply(List<String> list) throws Exception {
                List arrayList = new ArrayList();
                boolean access$400 = RankingTabPresenter.this.isShowAllRanking(list);
                for (String str : list) {
                    int i = -1;
                    int hashCode = str.hashCode();
                    String str2 = "month";
                    String str3 = "week";
                    String str4 = "day";
                    if (hashCode != 99228) {
                        if (hashCode != 3645428) {
                            if (hashCode == 104080000) {
                                if (str.equals(str2)) {
                                    i = 2;
                                }
                            }
                        } else if (str.equals(str3)) {
                            i = 1;
                        }
                    } else if (str.equals(str4)) {
                        i = 0;
                    }
                    if (i == 0) {
                        arrayList.add(new LabelEntity(str4, RankingTabPresenter.this.getContext().getString(R.string.fq_top_day), access$400));
                    } else if (i == 1) {
                        arrayList.add(new LabelEntity(str3, RankingTabPresenter.this.getContext().getString(R.string.fq_top_week), access$400));
                    } else if (i == 2) {
                        arrayList.add(new LabelEntity(str2, RankingTabPresenter.this.getContext().getString(R.string.fq_top_month), access$400));
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<List<LabelEntity>>() {
            public void onSuccess(List<LabelEntity> list) {
                if (!RankingTabPresenter.this.isViewNull()) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigSuccess(list);
                }
            }

            public void onError(int i, String str) {
                if (RankingTabPresenter.this.isViewNull() == 0) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigFail();
                }
            }
        }, stateView, true));
    }

    public void getMLRankConfig(StateView stateView) {
        this.mApiService.getMLIndexRankConfigService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<String>>() {
        }).flatMap(new Function<List<String>, ObservableSource<List<LabelEntity>>>() {
            public ObservableSource<List<LabelEntity>> apply(List<String> list) throws Exception {
                List arrayList = new ArrayList();
                boolean access$400 = RankingTabPresenter.this.isShowAllRanking(list);
                for (String str : list) {
                    int i = -1;
                    int hashCode = str.hashCode();
                    String str2 = "month";
                    String str3 = "week";
                    String str4 = "day";
                    if (hashCode != 99228) {
                        if (hashCode != 3645428) {
                            if (hashCode == 104080000) {
                                if (str.equals(str2)) {
                                    i = 2;
                                }
                            }
                        } else if (str.equals(str3)) {
                            i = 1;
                        }
                    } else if (str.equals(str4)) {
                        i = 0;
                    }
                    if (i == 0) {
                        arrayList.add(new LabelEntity(str4, RankingTabPresenter.this.getContext().getString(R.string.fq_top_day), access$400));
                    } else if (i == 1) {
                        arrayList.add(new LabelEntity(str3, RankingTabPresenter.this.getContext().getString(R.string.fq_top_week), access$400));
                    } else if (i == 2) {
                        arrayList.add(new LabelEntity(str2, RankingTabPresenter.this.getContext().getString(R.string.fq_top_month), access$400));
                    }
                }
                return Observable.just(arrayList);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<List<LabelEntity>>() {
            public void onSuccess(List<LabelEntity> list) {
                if (!RankingTabPresenter.this.isViewNull()) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigSuccess(list);
                }
            }

            public void onError(int i, String str) {
                if (RankingTabPresenter.this.isViewNull() == 0) {
                    ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigFail();
                }
            }
        }, stateView, true));
    }

    private boolean isShowAllRanking(List<String> list) {
        boolean z = false;
        if (list != null) {
            if (!list.isEmpty()) {
                for (String equals : list) {
                    if (TextUtils.equals(equals, "all")) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }
}
