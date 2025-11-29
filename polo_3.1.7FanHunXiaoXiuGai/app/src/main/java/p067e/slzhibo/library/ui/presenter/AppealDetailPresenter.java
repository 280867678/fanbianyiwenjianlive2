package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAppealInfoView;

/* renamed from: e.t.a.h.e.l */
/* loaded from: classes2.dex */
public class AppealDetailPresenter extends BasePresenter<IAppealInfoView> {

    /* compiled from: AppealDetailPresenter.java */
    /* renamed from: e.t.a.h.e.l$a */
    /* loaded from: classes2.dex */
    public class C5384a implements ResultCallBack<AppealInfoEntity> {
        public C5384a() {
        }

        /* renamed from: a */
        public void onSuccess(AppealInfoEntity appealInfoEntity) {
            ((IAppealInfoView) AppealDetailPresenter.this.m4430e()).mo3144a(appealInfoEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAppealInfoView) AppealDetailPresenter.this.m4430e()).mo3143b(i, str);
        }
    }

    /* compiled from: AppealDetailPresenter.java */
    /* renamed from: e.t.a.h.e.l$b */
    /* loaded from: classes2.dex */
    public class C5385b implements ResultCallBack<Object> {
        public C5385b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAppealInfoView) AppealDetailPresenter.this.m4430e()).mo3146L();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IAppealInfoView) AppealDetailPresenter.this.m4430e()).mo3145X();
        }
    }

    public AppealDetailPresenter(Context context, IAppealInfoView eVar) {
        super(context, eVar);
    }

    /* renamed from: a */
    public void m3846a(StateView stateView, String str, boolean z) {
        m4435a(this.f17605a.getAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(m4432c(), new C5384a(), stateView, z));
    }

    /* renamed from: a */
    public void m3844a(String str) {
        m4435a(this.f17605a.cancelAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(m4432c(), new C5385b()));
    }
}
