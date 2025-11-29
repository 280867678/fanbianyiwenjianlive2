package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.p400ui.view.iview.IAnchorGradeView;
import com.tomatolive.library.p400ui.view.widget.StateView;

/* renamed from: com.tomatolive.library.ui.presenter.AnchorGradePresenter */
/* loaded from: classes5.dex */
public class AnchorGradePresenter extends C14432a<IAnchorGradeView> {
    public AnchorGradePresenter(Context context, IAnchorGradeView iAnchorGradeView) {
        super(context, iAnchorGradeView);
    }

    public void getData(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getAnchorInfoService(new RequestParams().getPreStartLiveInfoParams()), new HttpRxObserver(getContext(), new ResultCallBack<AnchorEntity>() { // from class: com.tomatolive.library.ui.presenter.AnchorGradePresenter.1
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(AnchorEntity anchorEntity) {
                if (anchorEntity != null) {
                    ((IAnchorGradeView) AnchorGradePresenter.this.getView()).onDataSuccess(anchorEntity);
                }
            }
        }, stateView, z));
    }
}
