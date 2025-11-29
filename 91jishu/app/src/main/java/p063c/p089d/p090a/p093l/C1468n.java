package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.p280q.p283f.C3821c;
import p063c.p219j.p220a.p223m.AbstractC3116a;

/* renamed from: c.d.a.l.n */
/* loaded from: classes.dex */
public class C1468n implements AbstractC3116a {

    /* renamed from: a */
    private static C1468n f6867a;

    /* renamed from: e */
    public static C1468n m20648e() {
        if (f6867a == null) {
            synchronized (C1468n.class) {
                if (f6867a == null) {
                    f6867a = new C1468n();
                }
            }
        }
        return f6867a;
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3116a
    /* renamed from: a */
    public Bitmap mo15044a(Context context, Uri uri, int i, int i2) {
        return null;
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3116a
    /* renamed from: b */
    public void mo15043b(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3436c.m14172u(context).mo7553n().mo7622B0(uri).mo7617K0(C3821c.m13406h()).m14006z0(imageView);
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3116a
    /* renamed from: c */
    public void mo15042c(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3436c.m14172u(context).mo7552t(uri).mo7617K0(C3821c.m13406h()).m14006z0(imageView);
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3116a
    /* renamed from: d */
    public void mo15041d(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3436c.m14172u(context).mo7555h().mo7622B0(uri).m14006z0(imageView);
    }
}
