package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IIncomeDetailView;

/* renamed from: e.t.a.h.e.g0 */
/* loaded from: classes2.dex */
public class IncomeDetailPresenter extends BasePresenter<IIncomeDetailView> {

    /* compiled from: IncomeDetailPresenter.java */
    /* renamed from: e.t.a.h.e.g0$a */
    /* loaded from: classes2.dex */
    public class C5358a implements ResultCallBack<HttpResultPageModel<T>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18281a;

        /* renamed from: b */
        public final /* synthetic */ boolean f18282b;

        public C5358a(boolean z, boolean z2) {
            this.f18281a = z;
            this.f18282b = z2;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<T> httpResultPageModel) {
            if (httpResultPageModel != 0) {
                if (this.f18281a) {
                    ((IIncomeDetailView) IncomeDetailPresenter.this.m4430e()).mo3174a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18282b, httpResultPageModel.totalPrice);
                } else {
                    ((IIncomeDetailView) IncomeDetailPresenter.this.m4430e()).mo3174a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18282b, httpResultPageModel.totalGold);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IIncomeDetailView) IncomeDetailPresenter.this.m4430e()).mo3173a(this.f18282b);
        }
    }

    public IncomeDetailPresenter(Context context, IIncomeDetailView a0Var) {
        super(context, a0Var);
    }

    /* renamed from: a */
    public void m3932a(StateView stateView, int i, boolean z, boolean z2, String str, boolean z3) {
        if (z3) {
            m4435a(this.f17605a.getExpensePropsListService(new RequestParams().getIncomeConsumeDetailParams(i, str, z3)), m3930a(z2, true, stateView, z));
        } else {
            m4435a(this.f17605a.getExpensePropsPriceListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
        }
    }

    /* renamed from: b */
    public void m3928b(StateView stateView, int i, boolean z, boolean z2, String str, boolean z3) {
        if (z3) {
            m4435a(this.f17605a.getIncomePropsListService(new RequestParams().getIncomeConsumeDetailParams(i, str, z3)), m3930a(z2, true, stateView, z));
        } else {
            m4435a(this.f17605a.getIncomePropsPriceListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
        }
    }

    /* renamed from: a */
    public final <T extends IncomeEntity> HttpRxObserver m3930a(boolean z, boolean z2, StateView stateView, boolean z3) {
        return new HttpRxObserver(m4432c(), new C5358a(z2, z), stateView, z3);
    }

    /* renamed from: b */
    public void m3929b(StateView stateView, int i, boolean z, boolean z2, int i2, String str) {
        if (i2 == 1) {
            m4435a(this.f17605a.getIncomeGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
        } else if (i2 != 2) {
            switch (i2) {
                case 5:
                    m4435a(this.f17605a.getIncomeNobleListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                    return;
                case 6:
                    m4435a(this.f17605a.getIncomeTurntableGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                    return;
                case 7:
                    m4435a(this.f17605a.getIncomeScoreGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, false, stateView, z));
                    return;
                case 8:
                    m4435a(this.f17605a.getIncomePaidLiveService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                    return;
                case 9:
                    m4435a(this.f17605a.getIncomeProductService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                    return;
                default:
                    return;
            }
        } else {
            m4435a(this.f17605a.getIncomeGuardListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
        }
    }

    /* renamed from: a */
    public void m3933a(StateView stateView, int i, boolean z, boolean z2, int i2, String str) {
        switch (i2) {
            case 1:
                m4435a(this.f17605a.getExpenseGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 2:
                m4435a(this.f17605a.getExpenseGuardListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 3:
                m4435a(this.f17605a.getExpenseCarListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 4:
            default:
                return;
            case 5:
                m4435a(this.f17605a.getExpenseNobleListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 6:
                m4435a(this.f17605a.getExpenseTurntableGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 7:
                m4435a(this.f17605a.getExpenseScoreGiftListService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, false, stateView, z));
                return;
            case 8:
                m4435a(this.f17605a.getExpensePaidLiveService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
            case 9:
                m4435a(this.f17605a.getExpenseProductService(new RequestParams().getIncomeConsumeDetailParams(i, str)), m3930a(z2, true, stateView, z));
                return;
        }
    }
}
