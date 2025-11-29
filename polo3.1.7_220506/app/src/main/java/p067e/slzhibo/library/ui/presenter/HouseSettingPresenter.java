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
import p067e.slzhibo.library.ui.view.iview.IHouseSettingView;

/* renamed from: e.t.a.h.e.f0 */
/* loaded from: classes2.dex */
public class HouseSettingPresenter extends BasePresenter<IHouseSettingView> {

    /* compiled from: HouseSettingPresenter.java */
    /* renamed from: e.t.a.h.e.f0$a */
    /* loaded from: classes2.dex */
    public class C5353a implements ResultCallBack<HttpResultPageModel<BannedEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18268a;

        public C5353a(boolean z) {
            this.f18268a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<BannedEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IHouseSettingView) HouseSettingPresenter.this.m4430e()).mo2962a(httpResultPageModel.totalRowsCount, httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18268a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HouseSettingPresenter.java */
    /* renamed from: e.t.a.h.e.f0$b */
    /* loaded from: classes2.dex */
    public class C5354b implements ResultCallBack<List<BannedEntity>> {
        public C5354b() {
        }

        /* renamed from: a */
        public void onSuccess(List<BannedEntity> list) {
            ((IHouseSettingView) HouseSettingPresenter.this.m4430e()).mo2961b(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HouseSettingPresenter.java */
    /* renamed from: e.t.a.h.e.f0$c */
    /* loaded from: classes2.dex */
    public class C5355c implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f18271a;

        /* renamed from: b */
        public final /* synthetic */ BannedEntity f18272b;

        public C5355c(int i, BannedEntity bannedEntity) {
            this.f18271a = i;
            this.f18272b = bannedEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHouseSettingView) HouseSettingPresenter.this.m4430e()).mo2963a(this.f18271a, this.f18272b);
        }
    }

    public HouseSettingPresenter(Context context, IHouseSettingView zVar) {
        super(context, zVar);
    }

    /* renamed from: a */
    public void m3944a(StateView stateView, boolean z, String str, int i, boolean z2, boolean z3) {
        if (z) {
            m3945a(stateView, str, z2);
        } else {
            m4435a(this.f17605a.getHouseListService(new RequestParams().getAnchorIdParams(i)), new HttpRxObserver(m4432c(), new C5353a(z3), stateView, z2));
        }
    }

    /* renamed from: a */
    public void m3945a(StateView stateView, String str, boolean z) {
        m4435a(this.f17605a.getSearchUserListService(new RequestParams().getSearchUsersParams(str)), new HttpRxObserver(m4432c(), new C5354b(), stateView, z));
    }

    /* renamed from: a */
    public void m3942a(String str, int i, int i2, BannedEntity bannedEntity) {
        m4435a(this.f17605a.getHouseManagerSetService(new RequestParams().getHouseSettingParams(str, i)), new HttpRxObserver(m4432c(), new C5355c(i2, bannedEntity), true));
    }
}
