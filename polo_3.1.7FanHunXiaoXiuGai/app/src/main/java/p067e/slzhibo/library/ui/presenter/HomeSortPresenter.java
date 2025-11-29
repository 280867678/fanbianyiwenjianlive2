package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHomeSortView;

/* renamed from: e.t.a.h.e.e0 */
/* loaded from: classes2.dex */
public class HomeSortPresenter extends BasePresenter<IHomeSortView> {

    /* compiled from: HomeSortPresenter.java */
    /* renamed from: e.t.a.h.e.e0$a */
    /* loaded from: classes2.dex */
    public class C5347a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18258a;

        public C5347a(boolean z) {
            this.f18258a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeSortPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2969a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18258a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeSortPresenter.this.m4427h()) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2968a(this.f18258a);
            }
        }
    }

    /* compiled from: HomeSortPresenter.java */
    /* renamed from: e.t.a.h.e.e0$b */
    /* loaded from: classes2.dex */
    public class C5348b implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18260a;

        public C5348b(boolean z) {
            this.f18260a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeSortPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2969a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18260a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeSortPresenter.this.m4427h()) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2968a(this.f18260a);
            }
        }
    }

    /* compiled from: HomeSortPresenter.java */
    /* renamed from: e.t.a.h.e.e0$c */
    /* loaded from: classes2.dex */
    public class C5349c implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18262a;

        public C5349c(boolean z) {
            this.f18262a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeSortPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2969a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18262a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeSortPresenter.this.m4427h()) {
                ((IHomeSortView) HomeSortPresenter.this.m4430e()).mo2968a(this.f18262a);
            }
        }
    }

    public HomeSortPresenter(Context context, IHomeSortView xVar) {
        super(context, xVar);
    }

    /* renamed from: a */
    public void m3968a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getSortListService(new RequestParams().getTagPageListParams(str, i)), new HttpRxObserver(m4432c(), new C5347a(z2), stateView, z, false));
    }

    /* renamed from: b */
    public void m3966b(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getFeeTagListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5348b(z2), stateView, z, false));
    }

    /* renamed from: a */
    public void m3969a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getBluetoothListTagListService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5349c(z2), stateView, z, false));
    }
}
