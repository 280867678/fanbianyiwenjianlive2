package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LivePreNoticeEntity;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ILivePreNoticeView;

/* renamed from: e.t.a.h.e.i0 */
/* loaded from: classes2.dex */
public class LivePreNoticePresenter extends BasePresenter<ILivePreNoticeView> {

    /* compiled from: LivePreNoticePresenter.java */
    /* renamed from: e.t.a.h.e.i0$a */
    /* loaded from: classes2.dex */
    public class C5370a implements ResultCallBack<LivePreNoticeEntity> {
        public C5370a() {
        }

        /* renamed from: a */
        public void onSuccess(LivePreNoticeEntity livePreNoticeEntity) {
            if (livePreNoticeEntity != null) {
                ((ILivePreNoticeView) LivePreNoticePresenter.this.m4430e()).mo3160a(livePreNoticeEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: LivePreNoticePresenter.java */
    /* renamed from: e.t.a.h.e.i0$b */
    /* loaded from: classes2.dex */
    public class C5371b implements ResultCallBack<Object> {
        public C5371b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((ILivePreNoticeView) LivePreNoticePresenter.this.m4430e()).mo3159p();
        }
    }

    public LivePreNoticePresenter(Context context, ILivePreNoticeView c0Var) {
        super(context, c0Var);
    }

    /* renamed from: i */
    public void m3883i() {
        m4435a(this.f17605a.getLivePreNoticeService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5370a()));
    }

    /* renamed from: a */
    public void m3885a(String str) {
        m4435a(this.f17605a.getAddLivePreNoticeService(new RequestParams().getLivePreNoticeParams(str)), new HttpRxObserver(m4432c(), new C5371b(), true));
    }
}
