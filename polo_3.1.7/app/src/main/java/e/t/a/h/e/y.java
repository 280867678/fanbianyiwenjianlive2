package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.r;
import java.util.List;

/* compiled from: HJProductConfigPresenter.java */
/* loaded from: classes2.dex */
public class y extends e.t.a.e.a<r> {

    /* compiled from: HJProductConfigPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<HJProductEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12649a;

        public a(boolean z) {
            this.f12649a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((r) y.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12649a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r) y.this.e()).a(this.f12649a);
        }
    }

    /* compiled from: HJProductConfigPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12651a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f12652b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ HJProductEntity f12653c;

        public b(int i2, int i3, HJProductEntity hJProductEntity) {
            this.f12651a = i2;
            this.f12652b = i3;
            this.f12653c = hJProductEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r) y.this.e()).b(this.f12651a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((r) y.this.e()).a(this.f12651a, this.f12652b, this.f12653c);
        }
    }

    /* compiled from: HJProductConfigPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12655a;

        public c(int i2) {
            this.f12655a = i2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r) y.this.e()).c(this.f12655a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((r) y.this.e()).a(this.f12655a);
        }
    }

    public y(Context context, r rVar) {
        super(context, rVar);
    }

    public void a(StateView stateView, boolean z, int i2, boolean z2) {
        a(this.f11813a.productConfigListService(new RequestParams().getPageListParams(i2, 100)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public void a(int i2, int i3, HJProductEntity hJProductEntity, List<String> list) {
        a(this.f11813a.productBatchEditService(new RequestParams().getOperationProductParams(i2, list)), new HttpRxObserver(c(), new b(i2, i3, hJProductEntity), true));
    }

    public void a(int i2, List<String> list) {
        a(this.f11813a.productBatchEditService(new RequestParams().getOperationProductParams(i2, list)), new HttpRxObserver(c(), new c(i2), true));
    }
}
