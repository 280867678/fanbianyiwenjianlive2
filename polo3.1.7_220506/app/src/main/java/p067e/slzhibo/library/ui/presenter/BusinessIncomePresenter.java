package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.Map;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IBusinessIncomeView;

/* renamed from: e.t.a.h.e.q */
/* loaded from: classes2.dex */
public class BusinessIncomePresenter extends BasePresenter<IBusinessIncomeView> {

    /* compiled from: BusinessIncomePresenter.java */
    /* renamed from: e.t.a.h.e.q$a */
    /* loaded from: classes2.dex */
    public class C5428a implements ResultCallBack<HttpResultPageModel<GameEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18379a;

        public C5428a(boolean z) {
            this.f18379a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3107a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18379a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3106a(this.f18379a);
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* renamed from: e.t.a.h.e.q$b */
    /* loaded from: classes2.dex */
    public class C5429b implements ResultCallBack<HttpResultPageModel<GameEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18381a;

        public C5429b(boolean z) {
            this.f18381a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3107a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18381a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3106a(this.f18381a);
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* renamed from: e.t.a.h.e.q$c */
    /* loaded from: classes2.dex */
    public class C5430c implements ResultCallBack<GameEntity> {
        public C5430c() {
        }

        /* renamed from: a */
        public void onSuccess(GameEntity gameEntity) {
            if (gameEntity != null) {
                ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3105g(gameEntity.incomeAmount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3108Z();
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* renamed from: e.t.a.h.e.q$d */
    /* loaded from: classes2.dex */
    public class C5431d implements ResultCallBack<GameEntity> {
        public C5431d() {
        }

        /* renamed from: a */
        public void onSuccess(GameEntity gameEntity) {
            if (gameEntity != null) {
                ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3105g(gameEntity.incomeAmount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IBusinessIncomeView) BusinessIncomePresenter.this.m4430e()).mo3108Z();
        }
    }

    public BusinessIncomePresenter(Context context, IBusinessIncomeView jVar) {
        super(context, jVar);
    }

    /* renamed from: a */
    public void m3709a(StateView stateView, boolean z, String str, String str2, int i, boolean z2, boolean z3) {
        Map<String, Object> datePageParams = new RequestParams().getDatePageParams(str, str2, i, 100);
        if (z3) {
            m4435a(this.f17605a.gameClanAdminIncomeListService(datePageParams), new HttpRxObserver(m4432c(), new C5428a(z2), stateView, z));
        } else {
            m4435a(this.f17605a.gameAnchorIncomeListService(datePageParams), new HttpRxObserver(m4432c(), new C5429b(z2), stateView, z));
        }
    }

    /* renamed from: a */
    public void m3707a(String str, String str2, boolean z) {
        Map<String, Object> dateParams = new RequestParams().getDateParams(str, str2);
        if (z) {
            m4435a(this.f17605a.gameClanAdminIncomeService(dateParams), new HttpRxObserver(m4432c(), new C5430c()));
        } else {
            m4435a(this.f17605a.gameAnchorIncomeService(dateParams), new HttpRxObserver(m4432c(), new C5431d()));
        }
    }
}
