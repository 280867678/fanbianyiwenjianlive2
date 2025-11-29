package p067e.p304t.p305a.p316h.p327e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.p018ui.view.widget.StateView;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IIncomeView;

/* renamed from: e.t.a.h.e.h0 */
/* loaded from: classes2.dex */
public class IncomePresenter extends BasePresenter<IIncomeView> {

    /* compiled from: IncomePresenter.java */
    /* renamed from: e.t.a.h.e.h0$a */
    /* loaded from: classes2.dex */
    public class C5365a implements ResultCallBack<IncomeMenuEntity> {
        public C5365a() {
        }

        /* renamed from: a */
        public void onSuccess(IncomeMenuEntity incomeMenuEntity) {
            if (incomeMenuEntity != null) {
                ((IIncomeView) IncomePresenter.this.m4430e()).mo3165a(incomeMenuEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public IncomePresenter(Context context, IIncomeView b0Var) {
        super(context, b0Var);
    }

    /* renamed from: a */
    public void m3904a(StateView stateView, boolean z, String str) {
        m4435a(this.f17605a.getIncomeStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(m4432c(), new C5365a(), stateView, z));
    }
}
