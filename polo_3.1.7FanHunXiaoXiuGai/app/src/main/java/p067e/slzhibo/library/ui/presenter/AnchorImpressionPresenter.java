package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IAnchorImpressionView;
import p067e.slzhibo.library.utils.DBUtils;

/* renamed from: e.t.a.h.e.k */
/* loaded from: classes2.dex */
public class AnchorImpressionPresenter extends BasePresenter<IAnchorImpressionView> {

    /* compiled from: AnchorImpressionPresenter.java */
    /* renamed from: e.t.a.h.e.k$a */
    /* loaded from: classes2.dex */
    public class C5380a implements ResultCallBack<List<ImpressionEntity>> {
        public C5380a() {
        }

        /* renamed from: a */
        public void onSuccess(List<ImpressionEntity> list) {
            ((IAnchorImpressionView) AnchorImpressionPresenter.this.m4430e()).mo3156f(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IAnchorImpressionView) AnchorImpressionPresenter.this.m4430e()).mo3158D();
        }
    }

    /* compiled from: AnchorImpressionPresenter.java */
    /* renamed from: e.t.a.h.e.k$b */
    /* loaded from: classes2.dex */
    public class C5381b implements ResultCallBack<List<ImpressionEntity>> {

        /* renamed from: a */
        public final /* synthetic */ String f18308a;

        public C5381b(String str) {
            this.f18308a = str;
        }

        /* renamed from: a */
        public void onSuccess(List<ImpressionEntity> list) {
            ((IAnchorImpressionView) AnchorImpressionPresenter.this.m4430e()).mo3157a(list, this.f18308a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public AnchorImpressionPresenter(Context context, IAnchorImpressionView dVar) {
        super(context, dVar);
    }

    /* renamed from: a */
    public void m3859a(String str, String str2, StateView stateView) {
        m4435a(this.f17605a.getImpressionListService(new RequestParams().getImpressionParams(str2, str)), new HttpRxObserver(m4432c(), (ResultCallBack) new C5380a(), stateView, true));
    }

    /* renamed from: a */
    public void m3858a(String str, String str2, String str3, String str4) {
        m4435a(this.f17605a.updateImpressionListService(new RequestParams().getUpdateImpressionParams(str2, str, str3, str4)), new HttpRxObserver(m4432c(), new C5381b(str3)));
    }

    /* renamed from: a */
    public List<String> m3860a(String str, String str2) {
        return DBUtils.m1533d(str, str2);
    }
}
