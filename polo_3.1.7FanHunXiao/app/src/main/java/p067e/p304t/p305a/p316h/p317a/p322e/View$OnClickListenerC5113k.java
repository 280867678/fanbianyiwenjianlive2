package p067e.p304t.p305a.p316h.p317a.p322e;

import android.view.View;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.p018ui.activity.shelf.ProductContentActivity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.List;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Function;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* compiled from: ProductContentActivity.java */
/* renamed from: e.t.a.h.a.e.k */
/* loaded from: classes2.dex */
public class View$OnClickListenerC5113k implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ ProductContentActivity f18013b;

    /* compiled from: ProductContentActivity.java */
    /* renamed from: e.t.a.h.a.e.k$a */
    /* loaded from: classes2.dex */
    public class C5114a extends SimpleRxObserver<List<HJProductContentEntity>> {
        public C5114a() {
        }

        public void accept(List<HJProductContentEntity> list) {
            View$OnClickListenerC5113k.this.f18013b.f5619v.removeAll(list);
            View$OnClickListenerC5113k.this.f18013b.f5617t = false;
            View$OnClickListenerC5113k.this.f18013b.m17122f(false);
        }
    }

    /* compiled from: ProductContentActivity.java */
    /* renamed from: e.t.a.h.a.e.k$b */
    /* loaded from: classes2.dex */
    public class C5115b implements Function<List<HJProductContentEntity>, ObservableSource<List<HJProductContentEntity>>> {
        public C5115b() {
        }

        /* renamed from: a */
        public ObservableSource<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
            for (HJProductContentEntity hJProductContentEntity : list) {
                View$OnClickListenerC5113k.this.f18013b.m17127d(hJProductContentEntity);
            }
            return Observable.m503a(list);
        }
    }

    public View$OnClickListenerC5113k(ProductContentActivity productContentActivity) {
        this.f18013b = productContentActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        List list;
        list = this.f18013b.f5618u;
        Observable.m503a(list).m522a((Function) new C5115b()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5114a());
    }
}
