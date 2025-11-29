package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.b.c.f;

/* loaded from: classes.dex */
public class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private f f10200a;

    /* renamed from: b  reason: collision with root package name */
    private Context f10201b;

    public f0(Context context, f fVar) {
        this.f10201b = context;
        this.f10200a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f10200a != null) {
                this.f10200a.b();
            }
        } catch (Exception e2) {
            c.a(e2);
        }
    }
}
