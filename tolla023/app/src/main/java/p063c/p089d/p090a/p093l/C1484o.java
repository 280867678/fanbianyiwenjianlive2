package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.p285q.p288f.C3894c;
import p063c.p221k.p222a.p225m.AbstractC3140a;

/* renamed from: c.d.a.l.o */
/* loaded from: classes.dex */
public class C1484o implements AbstractC3140a {

    /* renamed from: a */
    private static C1484o f6874a;

    /* renamed from: e */
    public static C1484o m21662e() {
        if (f6874a == null) {
            synchronized (C1484o.class) {
                if (f6874a == null) {
                    f6874a = new C1484o();
                }
            }
        }
        return f6874a;
    }

    @Override // p063c.p221k.p222a.p225m.AbstractC3140a
    /* renamed from: a */
    public Bitmap mo16045a(Context context, Uri uri, int i, int i2) {
        return null;
    }

    @Override // p063c.p221k.p222a.p225m.AbstractC3140a
    /* renamed from: b */
    public void mo16044b(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3509c.m15083u(context).mo8362n().mo8435D0(uri).mo8430M0(C3894c.m14317h()).m14929B0(imageView);
    }

    @Override // p063c.p221k.p222a.p225m.AbstractC3140a
    /* renamed from: c */
    public void mo16043c(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3509c.m15083u(context).mo8361t(uri).mo8430M0(C3894c.m14317h()).m14929B0(imageView);
    }

    @Override // p063c.p221k.p222a.p225m.AbstractC3140a
    /* renamed from: d */
    public void mo16042d(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3509c.m15083u(context).mo8364h().mo8435D0(uri).m14929B0(imageView);
    }
}
