package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyTicketView;

/* renamed from: e.t.a.h.e.o0 */
/* loaded from: classes2.dex */
public class MyTicketPresenter extends BasePresenter<IMyTicketView> {

    /* compiled from: MyTicketPresenter.java */
    /* renamed from: e.t.a.h.e.o0$a */
    /* loaded from: classes2.dex */
    public class C5421a implements ResultCallBack<HttpResultPageModel<MyTicketEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18368a;

        public C5421a(boolean z) {
            this.f18368a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<MyTicketEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IMyTicketView) MyTicketPresenter.this.m4430e()).mo3110a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18368a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyTicketView) MyTicketPresenter.this.m4430e()).mo3109a(this.f18368a);
        }
    }

    public MyTicketPresenter(Context context, IMyTicketView i0Var) {
        super(context, i0Var);
    }

    /* renamed from: a */
    public void m3734a(StateView stateView, String str, int i, int i2, boolean z, boolean z2) {
        m4435a(this.f17605a.getLotteryTicketListService(new RequestParams().getLotteryTicketParams(i2, str, i)), new HttpRxObserver(m4432c(), new C5421a(z2), stateView, z));
    }
}
