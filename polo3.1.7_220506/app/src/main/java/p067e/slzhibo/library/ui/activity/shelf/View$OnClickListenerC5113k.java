package p067e.slzhibo.library.ui.activity.shelf;

import android.view.View;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.ProductContentActivity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.List;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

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
