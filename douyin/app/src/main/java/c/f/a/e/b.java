package c.f.a.e;

import android.graphics.Bitmap;
import android.widget.ImageView;
import c.f.a.f.a;
import okhttp3.d0;

/* compiled from: BitmapCallback.java */
/* loaded from: classes2.dex */
public abstract class b extends a<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private a f2794a;

    public b() {
        this.f2794a = new a();
    }

    @Override // c.f.a.f.b
    public Bitmap convertResponse(d0 d0Var) throws Throwable {
        Bitmap convertResponse = this.f2794a.convertResponse(d0Var);
        d0Var.close();
        return convertResponse;
    }

    public b(int i, int i2) {
        this.f2794a = new a(i, i2);
    }

    public b(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f2794a = new a(i, i2, config, scaleType);
    }
}
