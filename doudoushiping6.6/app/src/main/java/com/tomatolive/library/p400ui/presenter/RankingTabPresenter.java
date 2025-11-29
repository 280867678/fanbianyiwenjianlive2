package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.LabelEntity;
import com.tomatolive.library.p400ui.view.iview.IRankingTabView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.ConstantUtils;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.RankingTabPresenter */
/* loaded from: classes5.dex */
public class RankingTabPresenter extends C14432a<IRankingTabView> {
    public RankingTabPresenter(Context context, IRankingTabView iRankingTabView) {
        super(context, iRankingTabView);
    }

    public void getRankConfig(StateView stateView) {
        this.mApiService.getIndexRankConfigService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<List<String>>() { // from class: com.tomatolive.library.ui.presenter.RankingTabPresenter.3
        }).m15097o(new AbstractC17774h<List<String>, AbstractC17740ae<List<LabelEntity>>>() { // from class: com.tomatolive.library.ui.presenter.RankingTabPresenter.2
            public AbstractC17740ae<List<LabelEntity>> apply(List<String> list) throws Exception {
                ArrayList arrayList = new ArrayList();
                boolean isShowAllRanking = RankingTabPresenter.this.isShowAllRanking(list);
                for (String str : list) {
                    char c = 65535;
                    int hashCode = str.hashCode();
                    if (hashCode != 99228) {
                        if (hashCode != 3645428) {
                            if (hashCode == 104080000 && str.equals(ConstantUtils.TOP_MONTH)) {
                                c = 2;
                            }
                        } else if (str.equals(ConstantUtils.TOP_WEEK)) {
                            c = 1;
                        }
                    } else if (str.equals(ConstantUtils.TOP_DAY)) {
                        c = 0;
                    }
                    if (c == 0) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_DAY, RankingTabPresenter.this.getContext().getString(C14375R.string.fq_top_day), isShowAllRanking));
                    } else if (c == 1) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_WEEK, RankingTabPresenter.this.getContext().getString(C14375R.string.fq_top_week), isShowAllRanking));
                    } else if (c == 2) {
                        arrayList.add(new LabelEntity(ConstantUtils.TOP_MONTH, RankingTabPresenter.this.getContext().getString(C14375R.string.fq_top_month), isShowAllRanking));
                    }
                }
                return AbstractC18590z.m15369a(arrayList);
            }
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).subscribe(new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<List<LabelEntity>>() { // from class: com.tomatolive.library.ui.presenter.RankingTabPresenter.1
            public void onSuccess(List<LabelEntity> list) {
                ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigSuccess(list);
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((IRankingTabView) RankingTabPresenter.this.getView()).onRankConfigFail();
            }
        }, stateView, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowAllRanking(List<String> list) {
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (TextUtils.equals(str, "all")) {
                    z = true;
                }
            }
        }
        return z;
    }
}
