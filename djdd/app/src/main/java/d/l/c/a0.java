package d.l.c;

import android.content.Context;
import d.l.b.a.d;
import d.l.b.c.f;

/* loaded from: classes.dex */
public class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Context f10038a;

    /* renamed from: b  reason: collision with root package name */
    private d f10039b;

    /* renamed from: c  reason: collision with root package name */
    private f f10040c;

    public a0(Context context, d dVar, f fVar) {
        this.f10038a = context;
        this.f10039b = dVar;
        this.f10040c = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f10040c;
        if (fVar != null) {
            fVar.mo5606a(this.f10039b);
        }
    }
}
