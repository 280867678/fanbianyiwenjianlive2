package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.x;

/* compiled from: HomeSortPresenter.java */
/* loaded from: classes2.dex */
public class e0 extends e.t.a.e.a<x> {

    /* compiled from: HomeSortPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12466a;

        public a(boolean z) {
            this.f12466a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!e0.this.h() && httpResultPageModel != null) {
                ((x) e0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12466a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!e0.this.h()) {
                ((x) e0.this.e()).a(this.f12466a);
            }
        }
    }

    /* compiled from: HomeSortPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12468a;

        public b(boolean z) {
            this.f12468a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!e0.this.h() && httpResultPageModel != null) {
                ((x) e0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12468a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!e0.this.h()) {
                ((x) e0.this.e()).a(this.f12468a);
            }
        }
    }

    /* compiled from: HomeSortPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12470a;

        public c(boolean z) {
            this.f12470a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!e0.this.h() && httpResultPageModel != null) {
                ((x) e0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12470a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!e0.this.h()) {
                ((x) e0.this.e()).a(this.f12470a);
            }
        }
    }

    public e0(Context context, x xVar) {
        super(context, xVar);
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getSortListService(new RequestParams().getTagPageListParams(str, i2)), new HttpRxObserver(c(), new a(z2), stateView, z, false));
    }

    public void b(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getFeeTagListService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new b(z2), stateView, z, false));
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getBluetoothListTagListService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new c(z2), stateView, z, false));
    }
}
