package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IRankingFragmentView;

/* renamed from: e.t.a.h.e.x0 */
/* loaded from: classes2.dex */
public class RankingFragmentPresenter extends BasePresenter<IRankingFragmentView> {

    /* compiled from: RankingFragmentPresenter.java */
    /* renamed from: e.t.a.h.e.x0$a */
    /* loaded from: classes2.dex */
    public class C5471a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18436a;

        public C5471a(boolean z) {
            this.f18436a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((IRankingFragmentView) RankingFragmentPresenter.this.m4430e()).mo3059a(list, this.f18436a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRankingFragmentView) RankingFragmentPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: RankingFragmentPresenter.java */
    /* renamed from: e.t.a.h.e.x0$b */
    /* loaded from: classes2.dex */
    public class C5472b implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18438a;

        public C5472b(boolean z) {
            this.f18438a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((IRankingFragmentView) RankingFragmentPresenter.this.m4430e()).mo3059a(list, this.f18438a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRankingFragmentView) RankingFragmentPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: RankingFragmentPresenter.java */
    /* renamed from: e.t.a.h.e.x0$c */
    /* loaded from: classes2.dex */
    public class C5473c implements ResultCallBack<Object> {
        public C5473c() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IRankingFragmentView) RankingFragmentPresenter.this.m4430e()).mo3060a();
        }
    }

    public RankingFragmentPresenter(Context context, IRankingFragmentView p0Var) {
        super(context, p0Var);
    }

    /* renamed from: a */
    public void m3575a(StateView stateView, String str, boolean z, boolean z2) {
        m4435a(this.f17605a.getCharmTopListService(new RequestParams().getHomeTopParams(str)), new HttpRxObserver(m4432c(), new C5471a(z2), stateView, z));
    }

    /* renamed from: b */
    public void m3572b(StateView stateView, String str, boolean z, boolean z2) {
        m4435a(this.f17605a.getStrengthTopListService(new RequestParams().getHomeStrengthTopParams(str)), new HttpRxObserver(m4432c(), new C5472b(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3573a(String str, int i) {
        m4435a(this.f17605a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(m4432c(), new C5473c()));
    }
}
