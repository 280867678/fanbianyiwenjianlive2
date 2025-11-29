package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAnchorAuthResultView;

/* renamed from: e.t.a.h.e.i */
/* loaded from: classes2.dex */
public class AnchorAuthResultPresenter extends BasePresenter<IAnchorAuthResultView> {

    /* compiled from: AnchorAuthResultPresenter.java */
    /* renamed from: e.t.a.h.e.i$a */
    /* loaded from: classes2.dex */
    public class C5368a implements ResultCallBack<AnchorEntity> {
        public C5368a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((IAnchorAuthResultView) AnchorAuthResultPresenter.this.m4430e()).mo3178a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorAuthResultView) AnchorAuthResultPresenter.this.m4430e()).mo3176k();
        }
    }

    /* compiled from: AnchorAuthResultPresenter.java */
    /* renamed from: e.t.a.h.e.i$b */
    /* loaded from: classes2.dex */
    public class C5369b implements ResultCallBack<LiveHelperAppConfigEntity> {
        public C5369b() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            ((IAnchorAuthResultView) AnchorAuthResultPresenter.this.m4430e()).mo3177b(liveHelperAppConfigEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorAuthResultView) AnchorAuthResultPresenter.this.m4430e()).mo3175r();
        }
    }

    public AnchorAuthResultPresenter(Context context, IAnchorAuthResultView aVar) {
        super(context, aVar);
    }

    /* renamed from: i */
    public void m3890i() {
        m4435a(this.f17605a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5368a()));
    }

    /* renamed from: j */
    public void m3889j() {
        m4435a(this.f17605a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5369b()));
    }
}
