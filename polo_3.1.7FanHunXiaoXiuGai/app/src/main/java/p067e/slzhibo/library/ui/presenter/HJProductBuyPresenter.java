package p067e.slzhibo.library.ui.presenter;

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
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHJProductBuyView;

/* renamed from: e.t.a.h.e.x */
/* loaded from: classes2.dex */
public class HJProductBuyPresenter extends BasePresenter<IHJProductBuyView> {

    /* compiled from: HJProductBuyPresenter.java */
    /* renamed from: e.t.a.h.e.x$a */
    /* loaded from: classes2.dex */
    public class C5466a implements ResultCallBack<HttpResultPageModel<HJProductEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18427a;

        public C5466a(boolean z) {
            this.f18427a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3055a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18427a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3053a(this.f18427a);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* renamed from: e.t.a.h.e.x$b */
    /* loaded from: classes2.dex */
    public class C5467b implements ResultCallBack<HttpResultPageModel<HJProductDetailEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18429a;

        public C5467b(boolean z) {
            this.f18429a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductDetailEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3054a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18429a, httpResultPageModel.totalRowsCount);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3052e(this.f18429a);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* renamed from: e.t.a.h.e.x$c */
    /* loaded from: classes2.dex */
    public class C5468c implements ResultCallBack<HJProductEntity> {
        public C5468c() {
        }

        /* renamed from: a */
        public void onSuccess(HJProductEntity hJProductEntity) {
            if (hJProductEntity != null) {
                ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3057a(hJProductEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* renamed from: e.t.a.h.e.x$d */
    /* loaded from: classes2.dex */
    public class C5469d implements ResultCallBack<MyAccountEntity> {
        public C5469d() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3058F();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (AppUtils.isBalanceNotEnoughToRecharge(HJProductBuyPresenter.this.m4432c(), i)) {
            }
        }
    }

    /* compiled from: HJProductBuyPresenter.java */
    /* renamed from: e.t.a.h.e.x$e */
    /* loaded from: classes2.dex */
    public class C5470e implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ HJProductEntity f18433a;

        /* renamed from: b */
        public final /* synthetic */ int f18434b;

        public C5470e(HJProductEntity hJProductEntity, int i) {
            this.f18433a = hJProductEntity;
            this.f18434b = i;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJProductBuyView) HJProductBuyPresenter.this.m4430e()).mo3056a(this.f18433a, this.f18434b);
        }
    }

    public HJProductBuyPresenter(Context context, IHJProductBuyView qVar) {
        super(context, qVar);
    }

    /* renamed from: a */
    public void m3592a(StateView stateView, boolean z, int i, boolean z2) {
        m4435a(this.f17605a.userProductPurchasedListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5466a(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3591a(StateView stateView, boolean z, int i, boolean z2, String str, String str2) {
        m4435a(this.f17605a.userProductDetailListService(new RequestParams().getProductDetailListParams(str, str2, i)), new HttpRxObserver(m4432c(), new C5467b(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3589a(String str) {
        m4435a(this.f17605a.productInfoService(new RequestParams().getProductIdParams(str)), new HttpRxObserver(m4432c(), new C5468c()));
    }

    /* renamed from: a */
    public void m3588a(String str, String str2) {
        m4435a(this.f17605a.userProductBuyService(new RequestParams().getBuyProductParams(str, str2)), new HttpRxObserver(m4432c(), new C5469d(), true));
    }

    /* renamed from: a */
    public void m3593a(HJProductEntity hJProductEntity, int i) {
        m4435a(this.f17605a.removeIsUpdateStatusService(new RequestParams().getProductIdParams(hJProductEntity.productId)), new HttpRxObserver(m4432c(), new C5470e(hJProductEntity, i), false));
    }
}
