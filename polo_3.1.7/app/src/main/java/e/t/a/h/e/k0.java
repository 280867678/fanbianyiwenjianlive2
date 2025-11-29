package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.e0;
import java.util.List;

/* compiled from: MyCarPresenter.java */
/* loaded from: classes2.dex */
public class k0 extends e.t.a.e.a<e0> {

    /* compiled from: MyCarPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ MyCarEntity f12518a;

        public a(MyCarEntity myCarEntity) {
            this.f12518a = myCarEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e0) k0.this.e()).w();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((e0) k0.this.e()).a(this.f12518a);
            }
        }
    }

    /* compiled from: MyCarPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<MyCarEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12520a;

        public b(boolean z) {
            this.f12520a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<MyCarEntity> list) {
            if (list != null) {
                ((e0) k0.this.e()).a(list, true, this.f12520a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e0) k0.this.e()).a(this.f12520a);
        }
    }

    public k0(Context context, e0 e0Var) {
        super(context, e0Var);
    }

    public void a(MyCarEntity myCarEntity) {
        a(this.f11813a.getUseCarService(new RequestParams().getUseCarParams(myCarEntity.uniqueId, myCarEntity.isUsed)), new HttpRxObserver(c(), new a(myCarEntity)));
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getMyCarListService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new b(z2), stateView, z));
    }
}
