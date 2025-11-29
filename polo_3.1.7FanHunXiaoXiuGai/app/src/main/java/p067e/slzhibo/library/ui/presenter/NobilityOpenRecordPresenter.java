package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityOpenRecordView;

/* renamed from: e.t.a.h.e.r0 */
/* loaded from: classes2.dex */
public class NobilityOpenRecordPresenter extends BasePresenter<INobilityOpenRecordView> {

    /* compiled from: NobilityOpenRecordPresenter.java */
    /* renamed from: e.t.a.h.e.r0$a */
    /* loaded from: classes2.dex */
    public class C5436a implements ResultCallBack<HttpResultPageModel<NobilityOpenRecordEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18390a;

        public C5436a(boolean z) {
            this.f18390a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<NobilityOpenRecordEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((INobilityOpenRecordView) NobilityOpenRecordPresenter.this.m4430e()).mo3095a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18390a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityOpenRecordView) NobilityOpenRecordPresenter.this.m4430e()).mo3094a(this.f18390a);
        }
    }

    public NobilityOpenRecordPresenter(Context context, INobilityOpenRecordView k0Var) {
        super(context, k0Var);
    }

    /* renamed from: a */
    public void m3682a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getNobilityOpenRecordListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5436a(z2), stateView, z));
    }
}
