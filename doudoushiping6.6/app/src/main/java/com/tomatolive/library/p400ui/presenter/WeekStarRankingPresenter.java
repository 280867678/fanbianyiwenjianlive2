package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.GiftDownloadItemEntity;
import com.tomatolive.library.model.MenuEntity;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import com.tomatolive.library.model.WeekStarRankingEntity;
import com.tomatolive.library.p400ui.view.iview.IWeekStarRankingView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.WeekStarRankingPresenter */
/* loaded from: classes5.dex */
public class WeekStarRankingPresenter extends C14432a<IWeekStarRankingView> {
    public WeekStarRankingPresenter(Context context, IWeekStarRankingView iWeekStarRankingView) {
        super(context, iWeekStarRankingView);
    }

    public void getDataList(StateView stateView, boolean z, final boolean z2) {
        AbstractC18590z.m15309b(this.mApiService.getStarGifListService(new RequestParams().getAppIdParams()).m15073u(new ServerResultFunction<List<GiftDownloadItemEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingPresenter.2
        }).m15070v(new HttpResultFunction()), this.mApiService.getLastStarGiftAnchorListService(new RequestParams().getAppIdParams()).m15073u(new ServerResultFunction<List<WeekStarAnchorEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingPresenter.1
        }).m15070v(new HttpResultFunction()), new AbstractC17769c<List<GiftDownloadItemEntity>, List<WeekStarAnchorEntity>, List<WeekStarRankingEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingPresenter.4
            public List<WeekStarRankingEntity> apply(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) throws Exception {
                return WeekStarRankingPresenter.this.getResultList(list, list2);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<List<WeekStarRankingEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingPresenter.3
            public void onSuccess(List<WeekStarRankingEntity> list) {
                ((IWeekStarRankingView) WeekStarRankingPresenter.this.getView()).onDataListSuccess(list, z2);
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IWeekStarRankingView) WeekStarRankingPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }

    private List<MenuEntity> getAnchorRewardList() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {C14375R.C14377drawable.fq_ic_week_star_rank_anchor_reward_1, C14375R.C14377drawable.fq_ic_week_star_rank_anchor_reward_2, C14375R.C14377drawable.fq_ic_week_star_rank_anchor_reward_3, C14375R.C14377drawable.fq_ic_week_star_rank_anchor_reward_4};
        String[] stringArray = getContext().getResources().getStringArray(C14375R.array.fq_week_star_anchor_reward);
        for (int i = 0; i < iArr.length; i++) {
            arrayList.add(new MenuEntity(stringArray[i], iArr[i]));
        }
        return arrayList;
    }

    private List<MenuEntity> getUserRewardList() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {C14375R.C14377drawable.fq_ic_week_star_rank_user_reward_1, C14375R.C14377drawable.fq_ic_week_star_rank_user_reward_2, C14375R.C14377drawable.fq_ic_week_star_rank_user_reward_3};
        String[] stringArray = getContext().getResources().getStringArray(C14375R.array.fq_week_star_user_reward);
        for (int i = 0; i < iArr.length; i++) {
            arrayList.add(new MenuEntity(stringArray[i], iArr[i]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<WeekStarRankingEntity> getResultList(List<GiftDownloadItemEntity> list, List<WeekStarAnchorEntity> list2) {
        ArrayList arrayList = new ArrayList();
        WeekStarRankingEntity weekStarRankingEntity = new WeekStarRankingEntity();
        weekStarRankingEntity.itemType = 1;
        weekStarRankingEntity.shineList = formatLastAnchorList(list2);
        arrayList.add(weekStarRankingEntity);
        WeekStarRankingEntity weekStarRankingEntity2 = new WeekStarRankingEntity();
        weekStarRankingEntity2.itemType = 2;
        weekStarRankingEntity2.giftLabelList = AppUtils.formatWeekStarGiftList(getContext(), list);
        arrayList.add(weekStarRankingEntity2);
        WeekStarRankingEntity weekStarRankingEntity3 = new WeekStarRankingEntity();
        weekStarRankingEntity3.itemType = 3;
        weekStarRankingEntity3.anchorRewardList = getAnchorRewardList();
        arrayList.add(weekStarRankingEntity3);
        WeekStarRankingEntity weekStarRankingEntity4 = new WeekStarRankingEntity();
        weekStarRankingEntity4.itemType = 4;
        weekStarRankingEntity4.userRewardList = getUserRewardList();
        arrayList.add(weekStarRankingEntity4);
        return arrayList;
    }

    private List<WeekStarAnchorEntity> formatLastAnchorList(List<WeekStarAnchorEntity> list) {
        if (!(list == null || list.isEmpty())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(C14375R.string.fq_week_star_no_one_ranking);
            weekStarAnchorEntity.giftName = getContext().getString(C14375R.string.fq_week_star_unspecified);
            weekStarAnchorEntity.avatar = "";
            weekStarAnchorEntity.imgurl = "";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }
}
