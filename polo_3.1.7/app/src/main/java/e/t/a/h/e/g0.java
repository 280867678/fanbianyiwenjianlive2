package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.a0;

/* compiled from: IncomeDetailPresenter.java */
/* loaded from: classes2.dex */
public class g0 extends e.t.a.e.a<a0> {

    /* compiled from: IncomeDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<T>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12489a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12490b;

        public a(boolean z, boolean z2) {
            this.f12489a = z;
            this.f12490b = z2;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<T> httpResultPageModel) {
            if (httpResultPageModel != 0) {
                if (this.f12489a) {
                    ((a0) g0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12490b, httpResultPageModel.totalPrice);
                } else {
                    ((a0) g0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12490b, httpResultPageModel.totalGold);
                }
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((a0) g0.this.e()).a(this.f12490b);
        }
    }

    public g0(Context context, a0 a0Var) {
        super(context, a0Var);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2, String str, boolean z3) {
        if (z3) {
            a(this.f11813a.getExpensePropsListService(new RequestParams().getIncomeConsumeDetailParams(i2, str, z3)), a(z2, true, stateView, z));
        } else {
            a(this.f11813a.getExpensePropsPriceListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
        }
    }

    public void b(StateView stateView, int i2, boolean z, boolean z2, String str, boolean z3) {
        if (z3) {
            a(this.f11813a.getIncomePropsListService(new RequestParams().getIncomeConsumeDetailParams(i2, str, z3)), a(z2, true, stateView, z));
        } else {
            a(this.f11813a.getIncomePropsPriceListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
        }
    }

    public final <T extends IncomeEntity> HttpRxObserver a(boolean z, boolean z2, StateView stateView, boolean z3) {
        return new HttpRxObserver(c(), new a(z2, z), stateView, z3);
    }

    public void b(StateView stateView, int i2, boolean z, boolean z2, int i3, String str) {
        if (i3 == 1) {
            a(this.f11813a.getIncomeGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
        } else if (i3 != 2) {
            switch (i3) {
                case 5:
                    a(this.f11813a.getIncomeNobleListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                    return;
                case 6:
                    a(this.f11813a.getIncomeTurntableGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                    return;
                case 7:
                    a(this.f11813a.getIncomeScoreGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, false, stateView, z));
                    return;
                case 8:
                    a(this.f11813a.getIncomePaidLiveService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                    return;
                case 9:
                    a(this.f11813a.getIncomeProductService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                    return;
                default:
                    return;
            }
        } else {
            a(this.f11813a.getIncomeGuardListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
        }
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2, int i3, String str) {
        switch (i3) {
            case 1:
                a(this.f11813a.getExpenseGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 2:
                a(this.f11813a.getExpenseGuardListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 3:
                a(this.f11813a.getExpenseCarListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 4:
            default:
                return;
            case 5:
                a(this.f11813a.getExpenseNobleListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 6:
                a(this.f11813a.getExpenseTurntableGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 7:
                a(this.f11813a.getExpenseScoreGiftListService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, false, stateView, z));
                return;
            case 8:
                a(this.f11813a.getExpensePaidLiveService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
            case 9:
                a(this.f11813a.getExpenseProductService(new RequestParams().getIncomeConsumeDetailParams(i2, str)), a(z2, true, stateView, z));
                return;
        }
    }
}
