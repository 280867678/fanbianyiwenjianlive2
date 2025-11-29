package f.c.g;

import android.content.Context;
import f.b.a.a;

/* compiled from: MtopSetting.java */
/* loaded from: classes.dex */
final class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ a f11605a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(a aVar) {
        this.f11605a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        if (this.f11605a != null && (context = e.a((String) null).f11558e) != null) {
            this.f11605a.a(context);
        }
    }
}
