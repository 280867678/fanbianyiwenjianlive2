package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.m;

/* compiled from: ConsumePresenter.java */
/* loaded from: classes2.dex */
public class t extends e.t.a.e.a<m> {

    /* compiled from: ConsumePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<ExpenseMenuEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(ExpenseMenuEntity expenseMenuEntity) {
            if (expenseMenuEntity != null) {
                ((m) t.this.e()).a(expenseMenuEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public t(Context context, m mVar) {
        super(context, mVar);
    }

    public void a(StateView stateView, boolean z, String str) {
        a(this.f11813a.getExpenseStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(c(), new a(), stateView, z));
    }
}
