package com.huawei.hms.update.p347a;

import android.os.Handler;
import android.os.Looper;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.update.p347a.p348a.IOtaUpdate;
import com.huawei.hms.update.p347a.p348a.IUpdateCallback;
import com.huawei.hms.update.p347a.p348a.UpdateInfo;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: com.huawei.hms.update.a.c */
/* loaded from: classes.dex */
public class ThreadWrapper implements IOtaUpdate {

    /* renamed from: a */
    private static final Executor f16309a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private final IOtaUpdate f16310b;

    public ThreadWrapper(IOtaUpdate aVar) {
        Checker.m8318a(aVar, "update must not be null.");
        this.f16310b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static IUpdateCallback m7945b(final IUpdateCallback bVar) {
        return new IUpdateCallback() { // from class: com.huawei.hms.update.a.c.1
            @Override // com.huawei.hms.update.p347a.p348a.IUpdateCallback
            /* renamed from: a */
            public void mo7834a(final int i, final UpdateInfo cVar) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.hms.update.a.c.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IUpdateCallback.this.mo7834a(i, cVar);
                    }
                });
            }

            @Override // com.huawei.hms.update.p347a.p348a.IUpdateCallback
            /* renamed from: a */
            public void mo7837a(final int i, final int i2, final int i3, final File file) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.hms.update.a.c.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        IUpdateCallback.this.mo7837a(i, i2, i3, file);
                    }
                });
            }
        };
    }

    @Override // com.huawei.hms.update.p347a.p348a.IOtaUpdate
    /* renamed from: a */
    public void mo7944a() {
        this.f16310b.mo7944a();
    }

    @Override // com.huawei.hms.update.p347a.p348a.IOtaUpdate
    /* renamed from: a */
    public void mo7941a(final IUpdateCallback bVar, final UpdateInfo cVar) {
        f16309a.execute(new Runnable() { // from class: com.huawei.hms.update.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                ThreadWrapper.this.f16310b.mo7941a(ThreadWrapper.m7945b(bVar), cVar);
            }
        });
    }
}
