package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* renamed from: com.xiaomi.push.jg */
/* loaded from: classes3.dex */
public abstract class AbstractRunnableC17078jg implements Runnable {

    /* renamed from: a */
    private Context f54418a;

    /* renamed from: b */
    private File f54419b;

    /* renamed from: c */
    private Runnable f54420c;

    private AbstractRunnableC17078jg(Context context, File file) {
        this.f54418a = context;
        this.f54419b = file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractRunnableC17078jg(Context context, File file, C17081ji jiVar) {
        this(context, file);
    }

    /* renamed from: a */
    public static void m19635a(Context context, File file, Runnable runnable) {
        new C17081ji(context, file, runnable).run();
    }

    /* renamed from: a */
    protected abstract void mo19628a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        C17077jf jfVar = null;
        try {
            try {
                if (this.f54419b == null) {
                    this.f54419b = new File(this.f54418a.getFilesDir(), "default_locker");
                }
                jfVar = C17077jf.m19636a(this.f54418a, this.f54419b);
                if (this.f54420c != null) {
                    this.f54420c.run();
                }
                mo19628a(this.f54418a);
                if (jfVar == null) {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (jfVar == null) {
                    return;
                }
            }
            jfVar.m19637a();
        } catch (Throwable th) {
            if (jfVar != null) {
                jfVar.m19637a();
            }
            throw th;
        }
    }
}
