package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: y7  reason: default package */
/* loaded from: classes.dex */
public class y7 implements Runnable {
    final /* synthetic */ t7 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y7(t7 t7Var) {
        this.a = t7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.a.c;
        String a = e8.a(context, "AliveLog.txt");
        if (!TextUtils.isEmpty(a)) {
            m6.a().b(a, new z7(this));
        }
    }
}
