package d.l.c;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class j9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Context f10505a;

    /* renamed from: b  reason: collision with root package name */
    private File f10506b;

    /* renamed from: c  reason: collision with root package name */
    private Runnable f10507c;

    private j9(Context context, File file) {
        this.f10505a = context;
        this.f10506b = file;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ j9(Context context, File file, k9 k9Var) {
        this(context, file);
    }

    public static void a(Context context, File file, Runnable runnable) {
        new k9(context, file, runnable).run();
    }

    protected abstract void a(Context context);

    @Override // java.lang.Runnable
    public final void run() {
        i9 i9Var = null;
        try {
            try {
                if (this.f10506b == null) {
                    this.f10506b = new File(this.f10505a.getFilesDir(), "default_locker");
                }
                i9Var = i9.a(this.f10505a, this.f10506b);
                if (this.f10507c != null) {
                    this.f10507c.run();
                }
                a(this.f10505a);
                if (i9Var == null) {
                    return;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (i9Var == null) {
                    return;
                }
            }
            i9Var.a();
        } catch (Throwable th) {
            if (i9Var != null) {
                i9Var.a();
            }
            throw th;
        }
    }
}
