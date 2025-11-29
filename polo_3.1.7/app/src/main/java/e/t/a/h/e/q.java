package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.j;
import java.util.Map;

/* compiled from: BusinessIncomePresenter.java */
/* loaded from: classes2.dex */
public class q extends e.t.a.e.a<j> {

    /* compiled from: BusinessIncomePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<GameEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12587a;

        public a(boolean z) {
            this.f12587a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((j) q.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12587a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j) q.this.e()).a(this.f12587a);
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<GameEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12589a;

        public b(boolean z) {
            this.f12589a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((j) q.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12589a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j) q.this.e()).a(this.f12589a);
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<GameEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(GameEntity gameEntity) {
            if (gameEntity != null) {
                ((j) q.this.e()).g(gameEntity.incomeAmount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j) q.this.e()).Z();
        }
    }

    /* compiled from: BusinessIncomePresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<GameEntity> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(GameEntity gameEntity) {
            if (gameEntity != null) {
                ((j) q.this.e()).g(gameEntity.incomeAmount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j) q.this.e()).Z();
        }
    }

    public q(Context context, j jVar) {
        super(context, jVar);
    }

    public void a(StateView stateView, boolean z, String str, String str2, int i2, boolean z2, boolean z3) {
        Map<String, Object> datePageParams = new RequestParams().getDatePageParams(str, str2, i2, 100);
        if (z3) {
            a(this.f11813a.gameClanAdminIncomeListService(datePageParams), new HttpRxObserver(c(), new a(z2), stateView, z));
        } else {
            a(this.f11813a.gameAnchorIncomeListService(datePageParams), new HttpRxObserver(c(), new b(z2), stateView, z));
        }
    }

    public void a(String str, String str2, boolean z) {
        Map<String, Object> dateParams = new RequestParams().getDateParams(str, str2);
        if (z) {
            a(this.f11813a.gameClanAdminIncomeService(dateParams), new HttpRxObserver(c(), new c()));
        } else {
            a(this.f11813a.gameAnchorIncomeService(dateParams), new HttpRxObserver(c(), new d()));
        }
    }
}
