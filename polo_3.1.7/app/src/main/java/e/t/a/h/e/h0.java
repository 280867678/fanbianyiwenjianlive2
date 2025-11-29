package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.b0;

/* compiled from: IncomePresenter.java */
/* loaded from: classes2.dex */
public class h0 extends e.t.a.e.a<b0> {

    /* compiled from: IncomePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<IncomeMenuEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(IncomeMenuEntity incomeMenuEntity) {
            if (incomeMenuEntity != null) {
                ((b0) h0.this.e()).a(incomeMenuEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public h0(Context context, b0 b0Var) {
        super(context, b0Var);
    }

    public void a(StateView stateView, boolean z, String str) {
        a(this.f11813a.getIncomeStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(c(), new a(), stateView, z));
    }
}
