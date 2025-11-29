package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* renamed from: com.xiaomi.push.v */
/* loaded from: classes2.dex */
public abstract class AbstractRunnableC6751v implements Runnable {

    /* renamed from: a */
    private Context f26118a;

    /* renamed from: a */
    private File f26119a;

    /* renamed from: a */
    private Runnable f26120a;

    private AbstractRunnableC6751v(Context context, File file) {
        this.f26118a = context;
        this.f26119a = file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractRunnableC6751v(Context context, File file, C6752w wVar) {
        this(context, file);
    }

    /* renamed from: a */
    public static void m410a(Context context, File file, Runnable runnable) {
        new C6752w(context, file, runnable).run();
    }

    /* renamed from: a */
    protected abstract void mo409a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        C6750u uVar = null;
        try {
            try {
                if (this.f26119a == null) {
                    this.f26119a = new File(this.f26118a.getFilesDir(), "default_locker");
                }
                uVar = C6750u.m411a(this.f26118a, this.f26119a);
                if (this.f26120a != null) {
                    this.f26120a.run();
                }
                mo409a(this.f26118a);
                if (uVar == null) {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                if (uVar == null) {
                    return;
                }
            }
            uVar.m412a();
        } catch (Throwable th) {
            if (uVar != null) {
                uVar.m412a();
            }
            throw th;
        }
    }
}
