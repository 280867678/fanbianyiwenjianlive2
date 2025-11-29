package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.l;
import java.util.List;

/* compiled from: CarMallPresenter.java */
/* loaded from: classes2.dex */
public class s extends e.t.a.e.a<l> {

    /* compiled from: CarMallPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<CarEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12600a;

        public a(boolean z) {
            this.f12600a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<CarEntity> list) {
            if (list != null) {
                ((l) s.this.e()).a(list, true, this.f12600a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((l) s.this.e()).a(this.f12600a);
        }
    }

    /* compiled from: CarMallPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CarEntity f12602a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12603b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f12604c;

        public b(CarEntity carEntity, String str, String str2) {
            this.f12602a = carEntity;
            this.f12603b = str;
            this.f12604c = str2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((l) s.this.e()).f(i2);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((l) s.this.e()).a(this.f12602a, this.f12603b, this.f12604c);
            }
        }
    }

    /* compiled from: CarMallPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<List<CarHistoryRecordEntity>> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(List<CarHistoryRecordEntity> list) {
            if (list != null) {
                ((l) s.this.e()).g(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((l) s.this.e()).m();
        }
    }

    public s(Context context, l lVar) {
        super(context, lVar);
    }

    public void i() {
        a(this.f11813a.getCarHistoryRecordListService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new c()));
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getCarListService(new RequestParams().getScopeParams()), new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public void a(CarEntity carEntity, String str, String str2) {
        a(this.f11813a.getBuyCarService(new RequestParams().getBuyCarParams(carEntity.id, str, str2)), new HttpRxObserver(c(), new b(carEntity, str, str2), true));
    }
}
