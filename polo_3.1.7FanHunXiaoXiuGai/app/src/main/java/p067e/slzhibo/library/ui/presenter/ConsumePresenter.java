package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IConsumeView;

/* renamed from: e.t.a.h.e.t */
/* loaded from: classes2.dex */
public class ConsumePresenter extends BasePresenter<IConsumeView> {

    /* compiled from: ConsumePresenter.java */
    /* renamed from: e.t.a.h.e.t$a */
    /* loaded from: classes2.dex */
    public class C5442a implements ResultCallBack<ExpenseMenuEntity> {
        public C5442a() {
        }

        /* renamed from: a */
        public void onSuccess(ExpenseMenuEntity expenseMenuEntity) {
            if (expenseMenuEntity != null) {
                ((IConsumeView) ConsumePresenter.this.m4430e()).mo3085a(expenseMenuEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public ConsumePresenter(Context context, IConsumeView mVar) {
        super(context, mVar);
    }

    /* renamed from: a */
    public void m3660a(StateView stateView, boolean z, String str) {
        m4435a(this.f17605a.getExpenseStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(m4432c(), new C5442a(), stateView, z));
    }
}
