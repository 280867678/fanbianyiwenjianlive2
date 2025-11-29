package defpackage;

import com.fm.openinstall.c.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: a7  reason: default package */
/* loaded from: classes.dex */
public class a7 implements Runnable {
    final /* synthetic */ b a;
    final /* synthetic */ y6 b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a7(y6 y6Var, b bVar) {
        this.b = y6Var;
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w6 w6Var;
        w6Var = this.b.c;
        w6Var.a(this.a);
    }
}
