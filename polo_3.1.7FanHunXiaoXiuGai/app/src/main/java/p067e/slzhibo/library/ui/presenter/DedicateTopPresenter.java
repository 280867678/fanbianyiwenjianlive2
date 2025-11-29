package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IDedicateTopView;

/* renamed from: e.t.a.h.e.u */
/* loaded from: classes2.dex */
public class DedicateTopPresenter extends BasePresenter<IDedicateTopView> {

    /* compiled from: DedicateTopPresenter.java */
    /* renamed from: e.t.a.h.e.u$a */
    /* loaded from: classes2.dex */
    public class C5444a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18405a;

        public C5444a(boolean z) {
            this.f18405a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((IDedicateTopView) DedicateTopPresenter.this.m4430e()).mo3080a(list, false, this.f18405a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public DedicateTopPresenter(Context context, IDedicateTopView nVar) {
        super(context, nVar);
    }

    /* renamed from: a */
    public void m3653a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getDedicateTopListService(new RequestParams().getContributionListParams(str)), new HttpRxObserver(m4432c(), new C5444a(z2), stateView, z));
    }
}
