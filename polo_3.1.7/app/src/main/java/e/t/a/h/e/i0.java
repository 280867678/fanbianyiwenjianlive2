package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LivePreNoticeEntity;
import e.t.a.h.f.g.c0;

/* compiled from: LivePreNoticePresenter.java */
/* loaded from: classes2.dex */
public class i0 extends e.t.a.e.a<c0> {

    /* compiled from: LivePreNoticePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<LivePreNoticeEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(LivePreNoticeEntity livePreNoticeEntity) {
            if (livePreNoticeEntity != null) {
                ((c0) i0.this.e()).a(livePreNoticeEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: LivePreNoticePresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((c0) i0.this.e()).p();
        }
    }

    public i0(Context context, c0 c0Var) {
        super(context, c0Var);
    }

    public void i() {
        a(this.f11813a.getLivePreNoticeService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new a()));
    }

    public void a(String str) {
        a(this.f11813a.getAddLivePreNoticeService(new RequestParams().getLivePreNoticeParams(str)), new HttpRxObserver(c(), new b(), true));
    }
}
