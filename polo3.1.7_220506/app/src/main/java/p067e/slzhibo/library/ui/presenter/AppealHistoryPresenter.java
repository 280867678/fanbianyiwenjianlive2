package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAppealListView;

/* renamed from: e.t.a.h.e.m */
/* loaded from: classes2.dex */
public class AppealHistoryPresenter extends BasePresenter<IAppealListView> {

    /* compiled from: AppealHistoryPresenter.java */
    /* renamed from: e.t.a.h.e.m$a */
    /* loaded from: classes2.dex */
    public class C5397a implements ResultCallBack<HttpResultPageModel<AppealHistoryEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18329a;

        public C5397a(boolean z) {
            this.f18329a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AppealHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IAppealListView) AppealHistoryPresenter.this.m4430e()).mo3134a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18329a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAppealListView) AppealHistoryPresenter.this.m4430e()).mo3133a(this.f18329a);
        }
    }

    public AppealHistoryPresenter(Context context, IAppealListView fVar) {
        super(context, fVar);
    }

    /* renamed from: a */
    public void m3819a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getAppealListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5397a(z2), stateView, z));
    }
}
