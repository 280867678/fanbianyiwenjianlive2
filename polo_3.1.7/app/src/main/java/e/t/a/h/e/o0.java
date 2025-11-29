package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.MyTicketEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.i0;

/* compiled from: MyTicketPresenter.java */
/* loaded from: classes2.dex */
public class o0 extends e.t.a.e.a<i0> {

    /* compiled from: MyTicketPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<MyTicketEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12576a;

        public a(boolean z) {
            this.f12576a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<MyTicketEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((i0) o0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12576a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((i0) o0.this.e()).a(this.f12576a);
        }
    }

    public o0(Context context, i0 i0Var) {
        super(context, i0Var);
    }

    public void a(StateView stateView, String str, int i2, int i3, boolean z, boolean z2) {
        a(this.f11813a.getLotteryTicketListService(new RequestParams().getLotteryTicketParams(i3, str, i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
