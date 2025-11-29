package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.BannedEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.z;
import java.util.List;

/* compiled from: HouseSettingPresenter.java */
/* loaded from: classes2.dex */
public class f0 extends e.t.a.e.a<z> {

    /* compiled from: HouseSettingPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<BannedEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12476a;

        public a(boolean z) {
            this.f12476a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<BannedEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((z) f0.this.e()).a(httpResultPageModel.totalRowsCount, httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12476a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HouseSettingPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<BannedEntity>> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(List<BannedEntity> list) {
            ((z) f0.this.e()).b(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HouseSettingPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12479a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ BannedEntity f12480b;

        public c(int i2, BannedEntity bannedEntity) {
            this.f12479a = i2;
            this.f12480b = bannedEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((z) f0.this.e()).a(this.f12479a, this.f12480b);
        }
    }

    public f0(Context context, z zVar) {
        super(context, zVar);
    }

    public void a(StateView stateView, boolean z, String str, int i2, boolean z2, boolean z3) {
        if (z) {
            a(stateView, str, z2);
        } else {
            a(this.f11813a.getHouseListService(new RequestParams().getAnchorIdParams(i2)), new HttpRxObserver(c(), new a(z3), stateView, z2));
        }
    }

    public void a(StateView stateView, String str, boolean z) {
        a(this.f11813a.getSearchUserListService(new RequestParams().getSearchUsersParams(str)), new HttpRxObserver(c(), new b(), stateView, z));
    }

    public void a(String str, int i2, int i3, BannedEntity bannedEntity) {
        a(this.f11813a.getHouseManagerSetService(new RequestParams().getHouseSettingParams(str, i2)), new HttpRxObserver(c(), new c(i3, bannedEntity), true));
    }
}
