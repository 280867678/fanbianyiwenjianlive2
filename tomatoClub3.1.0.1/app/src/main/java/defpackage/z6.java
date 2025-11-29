package defpackage;

import com.fm.openinstall.c.b;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: z6  reason: default package */
/* loaded from: classes.dex */
public class z6 implements Callable {
    final /* synthetic */ y6 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z6(y6 y6Var) {
        this.a = y6Var;
    }

    /* renamed from: a */
    public b call() {
        long j;
        y6 y6Var = this.a;
        j = y6Var.d;
        return y6Var.a(j);
    }
}
