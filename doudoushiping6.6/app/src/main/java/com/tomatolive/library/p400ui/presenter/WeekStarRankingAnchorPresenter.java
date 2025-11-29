package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpResultModel;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import com.tomatolive.library.p400ui.view.iview.IWeekStarRankingAnchorView;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter */
/* loaded from: classes5.dex */
public class WeekStarRankingAnchorPresenter extends C14432a<IWeekStarRankingAnchorView> {
    private int defListCount = 5;

    public WeekStarRankingAnchorPresenter(Context context, IWeekStarRankingAnchorView iWeekStarRankingAnchorView) {
        super(context, iWeekStarRankingAnchorView);
    }

    public void getDataList(final boolean z, boolean z2, String str, final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z3, final boolean z4) {
        AbstractC18590z<HttpResultModel<List<WeekStarAnchorEntity>>> zVar;
        if (z2) {
            zVar = this.mApiService.getStarGiftUserListService(new RequestParams().getStarGiftAnchorListParams(str));
        } else {
            zVar = this.mApiService.getStarGiftAnchorListService(new RequestParams().getStarGiftAnchorListParams(str));
        }
        zVar.m15073u(new ServerResultFunction<List<WeekStarAnchorEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.3
        }).m15097o(new AbstractC17774h<List<WeekStarAnchorEntity>, AbstractC17740ae<List<WeekStarAnchorEntity>>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.2
            public AbstractC17740ae<List<WeekStarAnchorEntity>> apply(List<WeekStarAnchorEntity> list) throws Exception {
                return AbstractC18590z.m15369a(WeekStarRankingAnchorPresenter.this.formatDataList(z, list));
            }
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.1
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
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
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z3);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onComplete() {
                super.onComplete();
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z3);
                textView.setVisibility(4);
                textView2.setVisibility(0);
                linearLayout.setVisibility(4);
            }
        });
    }

    public void getUserRanking(boolean z, String str, String str2) {
        AbstractC18590z<HttpResultModel<WeekStarAnchorEntity>> zVar;
        if (z) {
            zVar = this.mApiService.getStarGiftUserRankService(new RequestParams().getStarGiftUserRankParams(str));
        } else {
            zVar = this.mApiService.getStarGiftAnchorRankService(new RequestParams().getStarGiftAnchorRankParams(str, str2));
        }
        zVar.m15073u(new ServerResultFunction<WeekStarAnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.5
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<WeekStarAnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.4
            public void accept(WeekStarAnchorEntity weekStarAnchorEntity) {
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingSuccess(weekStarAnchorEntity);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onUserRankingFail();
            }
        });
    }

    public void getDefaultHomeStarRanking(final LinearLayout linearLayout, final TextView textView, final TextView textView2, final boolean z, final boolean z2) {
        AbstractC18590z.m15369a(getDefaultList(this.defListCount)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new SimpleRxObserver<List<WeekStarAnchorEntity>>() { // from class: com.tomatolive.library.ui.presenter.WeekStarRankingAnchorPresenter.6
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onSubscribe(AbstractC17789b bVar) {
                super.onSubscribe(bVar);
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
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListSuccess(list, z);
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onComplete() {
                super.onComplete();
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                ((IWeekStarRankingAnchorView) WeekStarRankingAnchorPresenter.this.getView()).onDataListFail(z);
                textView.setVisibility(4);
                textView2.setVisibility(0);
                linearLayout.setVisibility(4);
            }
        });
    }

    private List<WeekStarAnchorEntity> getDefaultList(int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            WeekStarAnchorEntity weekStarAnchorEntity = new WeekStarAnchorEntity();
            weekStarAnchorEntity.anchorName = getContext().getString(C14375R.string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.name = getContext().getString(C14375R.string.fq_text_list_empty_waiting);
            weekStarAnchorEntity.userStarGiftNum = "0";
            weekStarAnchorEntity.anchorStarGiftNum = "0";
            weekStarAnchorEntity.giftNum = "0";
            arrayList.add(weekStarAnchorEntity);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<WeekStarAnchorEntity> formatDataList(boolean z, List<WeekStarAnchorEntity> list) {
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
        return (size2 <= i2 || z) ? list : list.subList(0, i2);
    }
}
