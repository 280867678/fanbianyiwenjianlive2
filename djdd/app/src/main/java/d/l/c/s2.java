package d.l.c;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
class s2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Context f10813a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Intent f10814b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ r2 f10815c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s2(r2 r2Var, Context context, Intent intent) {
        this.f10815c = r2Var;
        this.f10813a = context;
        this.f10814b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f10815c.b(this.f10813a, this.f10814b);
    }
}
