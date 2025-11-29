package e.t.a.h.a.e;

import android.view.View;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.activity.shelf.ProductContentActivity;

/* compiled from: ProductContentActivity.java */
/* loaded from: classes2.dex */
public class j implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HJProductContentEntity f12218b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f12219c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ProductContentActivity f12220d;

    public j(ProductContentActivity productContentActivity, HJProductContentEntity hJProductContentEntity, int i2) {
        this.f12220d = productContentActivity;
        this.f12218b = hJProductContentEntity;
        this.f12219c = i2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f12220d.a(this.f12218b, this.f12219c);
    }
}
