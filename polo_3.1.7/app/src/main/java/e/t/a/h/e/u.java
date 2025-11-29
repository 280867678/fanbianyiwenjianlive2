package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.n;
import java.util.List;

/* compiled from: DedicateTopPresenter.java */
/* loaded from: classes2.dex */
public class u extends e.t.a.e.a<n> {

    /* compiled from: DedicateTopPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12613a;

        public a(boolean z) {
            this.f12613a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((n) u.this.e()).a(list, false, this.f12613a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public u(Context context, n nVar) {
        super(context, nVar);
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getDedicateTopListService(new RequestParams().getContributionListParams(str)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
