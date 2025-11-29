package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: x7  reason: default package */
/* loaded from: classes.dex */
public class x7 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ t7 b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x7(t7 t7Var, String str) {
        this.b = t7Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        LinkedBlockingQueue linkedBlockingQueue;
        Object obj;
        context = this.b.c;
        e8.a(context, "AliveLog.txt", this.a);
        linkedBlockingQueue = this.b.a;
        obj = this.b.e;
        linkedBlockingQueue.offer(obj);
    }
}
