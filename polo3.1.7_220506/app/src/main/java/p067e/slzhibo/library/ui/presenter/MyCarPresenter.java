package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyCarView;

/* renamed from: e.t.a.h.e.k0 */
/* loaded from: classes2.dex */
public class MyCarPresenter extends BasePresenter<IMyCarView> {

    /* compiled from: MyCarPresenter.java */
    /* renamed from: e.t.a.h.e.k0$a */
    /* loaded from: classes2.dex */
    public class C5382a implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ MyCarEntity f18310a;

        public C5382a(MyCarEntity myCarEntity) {
            this.f18310a = myCarEntity;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyCarView) MyCarPresenter.this.m4430e()).mo3139w();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((IMyCarView) MyCarPresenter.this.m4430e()).mo3142a(this.f18310a);
            }
        }
    }

    /* compiled from: MyCarPresenter.java */
    /* renamed from: e.t.a.h.e.k0$b */
    /* loaded from: classes2.dex */
    public class C5383b implements ResultCallBack<List<MyCarEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18312a;

        public C5383b(boolean z) {
            this.f18312a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<MyCarEntity> list) {
            if (list != null) {
                ((IMyCarView) MyCarPresenter.this.m4430e()).mo3141a(list, true, this.f18312a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyCarView) MyCarPresenter.this.m4430e()).mo3140a(this.f18312a);
        }
    }

    public MyCarPresenter(Context context, IMyCarView e0Var) {
        super(context, e0Var);
    }

    /* renamed from: a */
    public void m3853a(MyCarEntity myCarEntity) {
        m4435a(this.f17605a.getUseCarService(new RequestParams().getUseCarParams(myCarEntity.uniqueId, myCarEntity.isUsed)), new HttpRxObserver(m4432c(), new C5382a(myCarEntity)));
    }

    /* renamed from: a */
    public void m3852a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getMyCarListService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5383b(z2), stateView, z));
    }
}
