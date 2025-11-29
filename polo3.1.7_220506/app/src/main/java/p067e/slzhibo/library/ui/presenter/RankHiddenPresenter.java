package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHiddenInRankListView;

/* renamed from: e.t.a.h.e.w0 */
/* loaded from: classes2.dex */
public class RankHiddenPresenter extends BasePresenter<IHiddenInRankListView> {

    /* compiled from: RankHiddenPresenter.java */
    /* renamed from: e.t.a.h.e.w0$a */
    /* loaded from: classes2.dex */
    public class C5465a implements ResultCallBack<Object> {
        public C5465a() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHiddenInRankListView) RankHiddenPresenter.this.m4430e()).mo3030b(str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((IHiddenInRankListView) RankHiddenPresenter.this.m4430e()).mo3031I();
            }
        }
    }

    public RankHiddenPresenter(Context context, IHiddenInRankListView tVar) {
        super(context, tVar);
    }

    /* renamed from: a */
    public void m3595a(boolean z) {
        m4435a(this.f17605a.setHiddenInRankList(new RequestParams().getRankHiddenParams(z)), new HttpRxObserver(m4432c(), new C5465a()));
    }
}
