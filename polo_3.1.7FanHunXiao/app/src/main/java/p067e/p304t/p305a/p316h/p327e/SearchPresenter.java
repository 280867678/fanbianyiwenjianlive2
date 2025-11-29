package p067e.p304t.p305a.p316h.p327e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.p018ui.view.widget.StateView;
import java.util.List;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ISearchView;

/* renamed from: e.t.a.h.e.g1 */
/* loaded from: classes2.dex */
public class SearchPresenter extends BasePresenter<ISearchView> {

    /* compiled from: SearchPresenter.java */
    /* renamed from: e.t.a.h.e.g1$a */
    /* loaded from: classes2.dex */
    public class C5359a implements ResultCallBack<List<LiveEntity>> {
        public C5359a() {
        }

        /* renamed from: a */
        public void onSuccess(List<LiveEntity> list) {
            if (list != null) {
                ((ISearchView) SearchPresenter.this.m4430e()).mo2964q(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISearchView) SearchPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: SearchPresenter.java */
    /* renamed from: e.t.a.h.e.g1$b */
    /* loaded from: classes2.dex */
    public class C5360b implements ResultCallBack<List<LabelEntity>> {
        public C5360b() {
        }

        /* renamed from: a */
        public void onSuccess(List<LabelEntity> list) {
            if (list != null) {
                ((ISearchView) SearchPresenter.this.m4430e()).mo2965h(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public SearchPresenter(Context context, ISearchView y0Var) {
        super(context, y0Var);
    }

    /* renamed from: i */
    public void m3920i() {
        m4435a(this.f17605a.getHotKeyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5360b()));
    }

    /* renamed from: a */
    public void m3924a(StateView stateView) {
        m4435a(this.f17605a.getEnjoyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) new C5359a(), stateView, true));
    }
}
