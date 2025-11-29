package defpackage;

import android.app.ActivityManager;
import android.content.Context;

/* renamed from: r7  reason: default package */
/* loaded from: classes.dex */
public class r7 extends o7 {
    private int c = 0;
    private volatile boolean d = true;

    public r7(Context context, t7 t7Var) {
        super(context, t7Var);
        c8.a(r7.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) this.a.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equals(this.a.getPackageName())) {
                if (runningAppProcessInfo.importance == 100) {
                    if (this.c != 1) {
                        j = 0;
                        this.c = 1;
                    } else {
                        j++;
                    }
                } else if (this.c != -1) {
                    this.c = -1;
                    this.b.b(j);
                }
            }
        }
    }

    @Override // defpackage.o7
    public void a() {
        this.d = true;
        Thread thread = new Thread(new s7(this));
        thread.setName("LoopAliveTask");
        thread.start();
    }

    @Override // defpackage.o7
    public void b() {
        this.d = false;
    }
}
