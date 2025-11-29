package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IBannedView;

/* renamed from: e.t.a.h.e.p */
/* loaded from: classes2.dex */
public class BannedPresenter extends BasePresenter<IBannedView> {

    /* compiled from: BannedPresenter.java */
    /* renamed from: e.t.a.h.e.p$a */
    /* loaded from: classes2.dex */
    public class C5422a implements ResultCallBack<HttpResultPageModel<BannedEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18370a;

        public C5422a(boolean z) {
            this.f18370a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<BannedEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IBannedView) BannedPresenter.this.m4430e()).mo3113a(httpResultPageModel.totalRowsCount, httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18370a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: BannedPresenter.java */
    /* renamed from: e.t.a.h.e.p$b */
    /* loaded from: classes2.dex */
    public class C5423b implements ResultCallBack<List<BannedEntity>> {
        public C5423b() {
        }

        /* renamed from: a */
        public void onSuccess(List<BannedEntity> list) {
            ((IBannedView) BannedPresenter.this.m4430e()).mo3111b(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: BannedPresenter.java */
    /* renamed from: e.t.a.h.e.p$c */
    /* loaded from: classes2.dex */
    public class C5424c implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f18373a;

        /* renamed from: b */
        public final /* synthetic */ BannedEntity f18374b;

        public C5424c(int i, BannedEntity bannedEntity) {
            this.f18373a = i;
            this.f18374b = bannedEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IBannedView) BannedPresenter.this.m4430e()).mo3112b(this.f18373a, this.f18374b);
        }
    }

    public BannedPresenter(Context context, IBannedView iVar) {
        super(context, iVar);
    }

    /* renamed from: a */
    public void m3729a(StateView stateView, boolean z, String str, int i, boolean z2, boolean z3) {
        if (z) {
            m3730a(stateView, str, z2);
        } else {
            m4435a(this.f17605a.getBannedListService(new RequestParams().getAnchorIdParams(i)), new HttpRxObserver(m4432c(), new C5422a(z3), stateView, z2));
        }
    }

    /* renamed from: a */
    public void m3730a(StateView stateView, String str, boolean z) {
        m4435a(this.f17605a.getSearchUserListService(new RequestParams().getSearchUsersParams(str)), new HttpRxObserver(m4432c(), new C5423b(), stateView, z));
    }

    /* renamed from: a */
    public void m3727a(String str, int i, String str2, int i2, BannedEntity bannedEntity) {
        m4435a(this.f17605a.getBannedSetService(new RequestParams().getBannedSettingParams(str, str2, i)), new HttpRxObserver(m4432c(), new C5424c(i2, bannedEntity), true));
    }
}
