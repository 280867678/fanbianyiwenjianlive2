package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHJProductConfigView;

/* renamed from: e.t.a.h.e.y */
/* loaded from: classes2.dex */
public class HJProductConfigPresenter extends BasePresenter<IHJProductConfigView> {

    /* compiled from: HJProductConfigPresenter.java */
    /* renamed from: e.t.a.h.e.y$a */
    /* loaded from: classes2.dex */
    public class C5474a implements ResultCallBack<HttpResultPageModel<HJProductEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18441a;

        public C5474a(boolean z) {
            this.f18441a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<HJProductEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3047a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18441a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3046a(this.f18441a);
        }
    }

    /* compiled from: HJProductConfigPresenter.java */
    /* renamed from: e.t.a.h.e.y$b */
    /* loaded from: classes2.dex */
    public class C5475b implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f18443a;

        /* renamed from: b */
        public final /* synthetic */ int f18444b;

        /* renamed from: c */
        public final /* synthetic */ HJProductEntity f18445c;

        public C5475b(int i, int i2, HJProductEntity hJProductEntity) {
            this.f18443a = i;
            this.f18444b = i2;
            this.f18445c = hJProductEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3045b(this.f18443a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3048a(this.f18443a, this.f18444b, this.f18445c);
        }
    }

    /* compiled from: HJProductConfigPresenter.java */
    /* renamed from: e.t.a.h.e.y$c */
    /* loaded from: classes2.dex */
    public class C5476c implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f18447a;

        public C5476c(int i) {
            this.f18447a = i;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3044c(this.f18447a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJProductConfigView) HJProductConfigPresenter.this.m4430e()).mo3049a(this.f18447a);
        }
    }

    public HJProductConfigPresenter(Context context, IHJProductConfigView rVar) {
        super(context, rVar);
    }

    /* renamed from: a */
    public void m3563a(StateView stateView, boolean z, int i, boolean z2) {
        m4435a(this.f17605a.productConfigListService(new RequestParams().getPageListParams(i, 100)), new HttpRxObserver(m4432c(), new C5474a(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3565a(int i, int i2, HJProductEntity hJProductEntity, List<String> list) {
        m4435a(this.f17605a.productBatchEditService(new RequestParams().getOperationProductParams(i, list)), new HttpRxObserver(m4432c(), new C5475b(i, i2, hJProductEntity), true));
    }

    /* renamed from: a */
    public void m3564a(int i, List<String> list) {
        m4435a(this.f17605a.productBatchEditService(new RequestParams().getOperationProductParams(i, list)), new HttpRxObserver(m4432c(), new C5476c(i), true));
    }
}
