package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.model.WeekStarRankingEntity;
import com.slzhibo.library.ui.view.iview.IWeekStarRankingView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class WeekStarRankingPresenter extends BasePresenter<IWeekStarRankingView> {
    public WeekStarRankingPresenter(Context context, IWeekStarRankingView iWeekStarRankingView) {
        super(context, iWeekStarRankingView);
    }

    public void getDataList(StateView stateView, boolean z, final boolean z2) {
        Observable.zip(this.mApiService.getStarGifListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), this.mApiService.getLastStarGiftAnchorListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<WeekStarAnchorEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), new BiFunction<List<GiftDownloadItemEntity>, List<WeekStarAnchorEntity>, List<WeekStarRankingEntity>>() {
            public List<WeekStarRankingEntity> apply(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) throws Exception {
                return WeekStarRankingPresenter.this.getResultList(list, list2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<List<WeekStarRankingEntity>>() {
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                WeekStarRankingPresenter.this.baseCompositeDisposableAdd(disposable);
            }

            public void onSuccess(List<WeekStarRankingEntity> list) {
                if (!WeekStarRankingPresenter.this.isViewNull()) {
                    ((IWeekStarRankingView) WeekStarRankingPresenter.this.getView()).onDataListSuccess(list, z2);
                }
            }

            public void onError(int i, String str) {
                if (WeekStarRankingPresenter.this.isViewNull() == 0) {
                    ((IWeekStarRankingView) WeekStarRankingPresenter.this.getView()).onDataListFail(z2);
                }
            }
        }, stateView, z));
    }

    private List<MenuEntity> getAnchorRewardList() {
        List<MenuEntity> arrayList = new ArrayList();
        r1 = new int[4];
        int i = 0;
        r1[0] = R.drawable.fq_ic_week_star_rank_anchor_reward_1;
        r1[1] = R.drawable.fq_ic_week_star_rank_anchor_reward_2;
        r1[2] = R.drawable.fq_ic_week_star_rank_anchor_reward_3;
        r1[3] = R.drawable.fq_ic_week_star_rank_anchor_reward_4;
        String[] stringArray = getContext().getResources().getStringArray(R.array.fq_week_star_anchor_reward);
        while (i < r1.length) {
            arrayList.add(new MenuEntity(stringArray[i], r1[i]));
            i++;
        }
        return arrayList;
    }

    private List<MenuEntity> getUserRewardList() {
        List<MenuEntity> arrayList = new ArrayList();
        r1 = new int[3];
        int i = 0;
        r1[0] = R.drawable.fq_ic_week_star_rank_user_reward_1;
        r1[1] = R.drawable.fq_ic_week_star_rank_user_reward_2;
        r1[2] = R.drawable.fq_ic_week_star_rank_user_reward_3;
        String[] stringArray = getContext().getResources().getStringArray(R.array.fq_week_star_user_reward);
        while (i < r1.length) {
            arrayList.add(new MenuEntity(stringArray[i], r1[i]));
            i++;
        }
        return arrayList;
    }

    private List<WeekStarRankingEntity> getResultList(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) {
        List<WeekStarRankingEntity> arrayList = new ArrayList();
        WeekStarRankingEntity weekStarRankingEntity = new WeekStarRankingEntity();
        weekStarRankingEntity.itemType = 1;
        weekStarRankingEntity.shineList = formatLastAnchorList(list2);
        arrayList.add(weekStarRankingEntity);
        list2 = new WeekStarRankingEntity();
        list2.itemType = 2;
        list2.giftLabelList = AppUtils.formatWeekStarGiftList(getContext(), list);
        arrayList.add(list2);
        list = new WeekStarRankingEntity();
        list.itemType = 3;
        list.anchorRewardList = getAnchorRewardList();
        arrayList.add(list);
        list = new WeekStarRankingEntity();
        list.itemType = 4;
        list.userRewardList = getUserRewardList();
        arrayList.add(list);
        return arrayList;
    }

    private List<WeekStarAnchorEntity> formatLastAnchorList(List<WeekStarAnchorEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                return list;
            }
        }
        list = new ArrayList();
        for (int i = 0; i < 5; i++) {
            BaseUserEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(R.string.fq_week_star_no_one_ranking);
            weekStarAnchorEntity.giftName = getContext().getString(R.string.fq_week_star_unspecified);
            String str = "";
            weekStarAnchorEntity.avatar = str;
            weekStarAnchorEntity.imgurl = str;
            list.add(weekStarAnchorEntity);
        }
        return list;
    }
}
