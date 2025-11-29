package f.d.g;

import android.content.Context;
import f.b.c.e;
import f.d.c;
import java.util.concurrent.ExecutorService;
import mtopsdk.network.domain.d;

/* compiled from: DefaultCallFactory.java */
/* loaded from: classes.dex */
public class a implements c.a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f11671b = "mtopsdk.DefaultCallFactory";

    /* renamed from: a  reason: collision with root package name */
    ExecutorService f11672a;

    public a(Context context, ExecutorService executorService) {
        this.f11672a = executorService;
        try {
            f.d.f.a.a(context);
        } catch (Exception e2) {
            e.a(f11671b, "call CookieManager.setup error.", e2);
        }
    }

    @Override // f.d.c.a
    public c a(d dVar) {
        return new c(dVar, this.f11672a);
    }
}
