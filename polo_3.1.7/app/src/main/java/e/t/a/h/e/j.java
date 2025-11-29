package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.c;

/* compiled from: AnchorGradePresenter.java */
/* loaded from: classes2.dex */
public class j extends e.t.a.e.a<c> {

    /* compiled from: AnchorGradePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<AnchorEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((c) j.this.e()).b(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public j(Context context, c cVar) {
        super(context, cVar);
    }

    public void a(StateView stateView, boolean z) {
        a(this.f11813a.getAnchorInfoService(new RequestParams().getPreStartLiveInfoParams()), new HttpRxObserver(c(), new a(), stateView, z));
    }
}
