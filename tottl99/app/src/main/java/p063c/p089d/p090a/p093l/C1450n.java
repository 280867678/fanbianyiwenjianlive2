package p063c.p089d.p090a.p093l;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.p281q.p284f.C3803c;
import p063c.p219j.p220a.p223m.AbstractC3098a;

/* renamed from: c.d.a.l.n */
/* loaded from: classes.dex */
public class C1450n implements AbstractC3098a {

    /* renamed from: a */
    private static C1450n f6861a;

    /* renamed from: e */
    public static C1450n m7392e() {
        if (f6861a == null) {
            synchronized (C1450n.class) {
                if (f6861a == null) {
                    f6861a = new C1450n();
                }
            }
        }
        return f6861a;
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3098a
    /* renamed from: a */
    public Bitmap mo6771a(Context context, Uri uri, int i, int i2) {
        return null;
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3098a
    /* renamed from: b */
    public void mo6772b(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3418c.m15647u(context).mo12918n().mo12891B0(uri).mo12898K0(C3803c.m16848h()).mo12907z0(imageView);
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3098a
    /* renamed from: c */
    public void mo6773c(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3418c.m15647u(context).mo12928t(uri).mo12898K0(C3803c.m16848h()).mo12907z0(imageView);
    }

    @Override // p063c.p219j.p220a.p223m.AbstractC3098a
    /* renamed from: d */
    public void mo6774d(Context context, Uri uri, ImageView imageView) {
        ComponentCallbacks2C3418c.m15647u(context).mo12916h().mo12891B0(uri).mo12907z0(imageView);
    }
}
