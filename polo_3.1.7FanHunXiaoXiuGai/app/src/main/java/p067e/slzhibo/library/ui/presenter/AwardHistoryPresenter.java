package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAwardListView;

/* renamed from: e.t.a.h.e.o */
/* loaded from: classes2.dex */
public class AwardHistoryPresenter extends BasePresenter<IAwardListView> {

    /* compiled from: AwardHistoryPresenter.java */
    /* renamed from: e.t.a.h.e.o$a */
    /* loaded from: classes2.dex */
    public class C5419a implements ResultCallBack<HttpResultPageModel<AwardHistoryEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18364a;

        public C5419a(boolean z) {
            this.f18364a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IAwardListView) AwardHistoryPresenter.this.m4430e()).mo3121a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18364a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAwardListView) AwardHistoryPresenter.this.m4430e()).mo3120a(this.f18364a);
        }
    }

    /* compiled from: AwardHistoryPresenter.java */
    /* renamed from: e.t.a.h.e.o$b */
    /* loaded from: classes2.dex */
    public class C5420b implements ResultCallBack<HttpResultPageModel<AwardHistoryEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18366a;

        public C5420b(boolean z) {
            this.f18366a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IAwardListView) AwardHistoryPresenter.this.m4430e()).mo3121a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18366a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAwardListView) AwardHistoryPresenter.this.m4430e()).mo3120a(this.f18366a);
        }
    }

    public AwardHistoryPresenter(Context context, IAwardListView hVar) {
        super(context, hVar);
    }

    /* renamed from: a */
    public void m3740a(boolean z, String str, String str2, StateView stateView, int i, boolean z2, boolean z3) {
        if (z) {
            m4435a(this.f17605a.getAwardListService(new RequestParams().getAwardListParams(i)), new HttpRxObserver(m4432c(), new C5419a(z3), stateView, z2));
        } else {
            m4435a(this.f17605a.getGivenAwardListService(new RequestParams().getGivenAwardHistoryInfoParams(str, str2, i)), new HttpRxObserver(m4432c(), new C5420b(z3), stateView, z2));
        }
    }
}
