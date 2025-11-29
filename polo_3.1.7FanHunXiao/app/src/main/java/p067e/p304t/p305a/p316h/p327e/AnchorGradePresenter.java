package p067e.p304t.p305a.p316h.p327e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.widget.StateView;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IAnchorGradeView;

/* renamed from: e.t.a.h.e.j */
/* loaded from: classes2.dex */
public class AnchorGradePresenter extends BasePresenter<IAnchorGradeView> {

    /* compiled from: AnchorGradePresenter.java */
    /* renamed from: e.t.a.h.e.j$a */
    /* loaded from: classes2.dex */
    public class C5373a implements ResultCallBack<AnchorEntity> {
        public C5373a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((IAnchorGradeView) AnchorGradePresenter.this.m4430e()).mo3161b(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public AnchorGradePresenter(Context context, IAnchorGradeView cVar) {
        super(context, cVar);
    }

    /* renamed from: a */
    public void m3878a(StateView stateView, boolean z) {
        m4435a(this.f17605a.getAnchorInfoService(new RequestParams().getPreStartLiveInfoParams()), new HttpRxObserver(m4432c(), new C5373a(), stateView, z));
    }
}
