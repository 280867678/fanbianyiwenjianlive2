package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.d;
import e.t.a.i.h;
import java.util.List;

/* compiled from: AnchorImpressionPresenter.java */
/* loaded from: classes2.dex */
public class k extends e.t.a.e.a<d> {

    /* compiled from: AnchorImpressionPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<ImpressionEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(List<ImpressionEntity> list) {
            ((d) k.this.e()).f(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((d) k.this.e()).D();
        }
    }

    /* compiled from: AnchorImpressionPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<ImpressionEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12516a;

        public b(String str) {
            this.f12516a = str;
        }

        /* renamed from: a */
        public void onSuccess(List<ImpressionEntity> list) {
            ((d) k.this.e()).a(list, this.f12516a);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public k(Context context, d dVar) {
        super(context, dVar);
    }

    public void a(String str, String str2, StateView stateView) {
        a(this.f11813a.getImpressionListService(new RequestParams().getImpressionParams(str2, str)), new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }

    public void a(String str, String str2, String str3, String str4) {
        a(this.f11813a.updateImpressionListService(new RequestParams().getUpdateImpressionParams(str2, str, str3, str4)), new HttpRxObserver(c(), new b(str3)));
    }

    public List<String> a(String str, String str2) {
        return h.d(str, str2);
    }
}
