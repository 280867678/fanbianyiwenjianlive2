package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import e.t.a.h.f.g.t;

/* compiled from: RankHiddenPresenter.java */
/* loaded from: classes2.dex */
public class w0 extends e.t.a.e.a<t> {

    /* compiled from: RankHiddenPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {
        public a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((t) w0.this.e()).b(str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((t) w0.this.e()).I();
            }
        }
    }

    public w0(Context context, t tVar) {
        super(context, tVar);
    }

    public void a(boolean z) {
        a(this.f11813a.setHiddenInRankList(new RequestParams().getRankHiddenParams(z)), new HttpRxObserver(c(), new a()));
    }
}
