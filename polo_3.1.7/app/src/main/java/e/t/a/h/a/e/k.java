package e.t.a.h.a.e;

import android.view.View;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.ProductContentActivity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.r;
import java.util.List;

/* compiled from: ProductContentActivity.java */
/* loaded from: classes2.dex */
public class k implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ProductContentActivity f12221b;

    /* compiled from: ProductContentActivity.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<List<HJProductContentEntity>> {
        public a() {
        }

        public void accept(List<HJProductContentEntity> list) {
            k.this.f12221b.v.removeAll(list);
            k.this.f12221b.t = false;
            k.this.f12221b.f(false);
        }
    }

    /* compiled from: ProductContentActivity.java */
    /* loaded from: classes2.dex */
    public class b implements h<List<HJProductContentEntity>, p<List<HJProductContentEntity>>> {
        public b() {
        }

        /* renamed from: a */
        public p<List<HJProductContentEntity>> apply(List<HJProductContentEntity> list) throws Exception {
            for (HJProductContentEntity hJProductContentEntity : list) {
                k.this.f12221b.d(hJProductContentEntity);
            }
            return m.a(list);
        }
    }

    public k(ProductContentActivity productContentActivity) {
        this.f12221b = productContentActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        List list;
        list = this.f12221b.u;
        m.a(list).a((h) new b()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a());
    }
}
