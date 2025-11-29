package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.CarEntity;
import com.slzhibo.library.model.CarHistoryRecordEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ICarMallView;

/* renamed from: e.t.a.h.e.s */
/* loaded from: classes2.dex */
public class CarMallPresenter extends BasePresenter<ICarMallView> {

    /* compiled from: CarMallPresenter.java */
    /* renamed from: e.t.a.h.e.s$a */
    /* loaded from: classes2.dex */
    public class C5437a implements ResultCallBack<List<CarEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18392a;

        public C5437a(boolean z) {
            this.f18392a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<CarEntity> list) {
            if (list != null) {
                ((ICarMallView) CarMallPresenter.this.m4430e()).mo3092a(list, true, this.f18392a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ICarMallView) CarMallPresenter.this.m4430e()).mo3091a(this.f18392a);
        }
    }

    /* compiled from: CarMallPresenter.java */
    /* renamed from: e.t.a.h.e.s$b */
    /* loaded from: classes2.dex */
    public class C5438b implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ CarEntity f18394a;

        /* renamed from: b */
        public final /* synthetic */ String f18395b;

        /* renamed from: c */
        public final /* synthetic */ String f18396c;

        public C5438b(CarEntity carEntity, String str, String str2) {
            this.f18394a = carEntity;
            this.f18395b = str;
            this.f18396c = str2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ICarMallView) CarMallPresenter.this.m4430e()).mo3090f(i);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((ICarMallView) CarMallPresenter.this.m4430e()).mo3093a(this.f18394a, this.f18395b, this.f18396c);
            }
        }
    }

    /* compiled from: CarMallPresenter.java */
    /* renamed from: e.t.a.h.e.s$c */
    /* loaded from: classes2.dex */
    public class C5439c implements ResultCallBack<List<CarHistoryRecordEntity>> {
        public C5439c() {
        }

        /* renamed from: a */
        public void onSuccess(List<CarHistoryRecordEntity> list) {
            if (list != null) {
                ((ICarMallView) CarMallPresenter.this.m4430e()).mo3089g(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ICarMallView) CarMallPresenter.this.m4430e()).mo3088m();
        }
    }

    public CarMallPresenter(Context context, ICarMallView lVar) {
        super(context, lVar);
    }

    /* renamed from: i */
    public void m3670i() {
        m4435a(this.f17605a.getCarHistoryRecordListService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5439c()));
    }

    /* renamed from: a */
    public void m3677a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getCarListService(new RequestParams().getScopeParams()), new HttpRxObserver(m4432c(), new C5437a(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3678a(CarEntity carEntity, String str, String str2) {
        m4435a(this.f17605a.getBuyCarService(new RequestParams().getBuyCarParams(carEntity.f4632id, str, str2)), new HttpRxObserver(m4432c(), new C5438b(carEntity, str, str2), true));
    }
}
