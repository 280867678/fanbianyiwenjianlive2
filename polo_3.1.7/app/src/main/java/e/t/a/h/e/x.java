package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.h.f.g.q;

/* compiled from: HJProductBuyPresenter.java */
/* loaded from: classes2.dex */
public class x extends e.t.a.e.a<q> {

    /* compiled from: HJProductBuyPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<HJProductEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12635a;

        public a(boolean z) {
            this.f12635a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((q) x.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12635a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((q) x.this.e()).a(this.f12635a);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<HJProductDetailEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12637a;

        public b(boolean z) {
            this.f12637a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((q) x.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12637a, httpResultPageModel.totalRowsCount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((q) x.this.e()).e(this.f12637a);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<HJProductEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                ((q) x.this.e()).a(hJProductEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((q) x.this.e()).onResultError(i2);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<MyAccountEntity> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            ((q) x.this.e()).F();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (AppUtils.isBalanceNotEnoughToRecharge(x.this.c(), i2)) {
            }
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* loaded from: classes2.dex */
    public class e implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ HJProductEntity f12641a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f12642b;

        public e(HJProductEntity hJProductEntity, int i2) {
            this.f12641a = hJProductEntity;
            this.f12642b = i2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((q) x.this.e()).a(this.f12641a, this.f12642b);
        }
    }

    public x(Context context, q qVar) {
        super(context, qVar);
    }

    public void a(StateView stateView, boolean z, int i2, boolean z2) {
        a(this.f11813a.userProductPurchasedListService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public void a(StateView stateView, boolean z, int i2, boolean z2, String str, String str2) {
        a(this.f11813a.userProductDetailListService(new RequestParams().getProductDetailListParams(str, str2, i2)), new HttpRxObserver(c(), new b(z2), stateView, z));
    }

    public void a(String str) {
        a(this.f11813a.productInfoService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(c(), new c()));
    }

    public void a(String str, String str2) {
        a(this.f11813a.userProductBuyService(new RequestParams().getBuyProductParams(str, str2)), new HttpRxObserver(c(), new d(), true));
    }

    public void a(HJProductEntity hJProductEntity, int i2) {
        a(this.f11813a.removeIsUpdateStatusService(new RequestParams().getProductIdParams(hJProductEntity.productId)), new HttpRxObserver(c(), new e(hJProductEntity, i2), false));
    }
}
