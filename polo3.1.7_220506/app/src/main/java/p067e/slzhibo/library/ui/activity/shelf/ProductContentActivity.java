package p067e.slzhibo.library.ui.activity.shelf;

import android.view.View;
import com.slzhibo.library.model.HJProductContentEntity;

/* renamed from: e.t.a.h.a.e.j */
/* loaded from: classes2.dex */
public class ProductContentActivity implements View.OnClickListener {

    /* renamed from: b */
    public final /* synthetic */ HJProductContentEntity f18010b;

    /* renamed from: c */
    public final /* synthetic */ int f18011c;

    /* renamed from: d */
    public final /* synthetic */ com.slzhibo.library.ui.activity.shelf.ProductContentActivity f18012d;

    public ProductContentActivity(com.slzhibo.library.ui.activity.shelf.ProductContentActivity productContentActivity, HJProductContentEntity hJProductContentEntity, int i) {
        this.f18012d = productContentActivity;
        this.f18010b = hJProductContentEntity;
        this.f18011c = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f18012d.m17140a(this.f18010b, this.f18011c);
    }
}
