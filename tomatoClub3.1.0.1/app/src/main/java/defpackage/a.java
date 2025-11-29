package defpackage;

import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;
import java.util.concurrent.Executor;

/* compiled from: ArchTaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: a  reason: default package */
/* loaded from: classes.dex */
public class a extends c {
    private static volatile a c;
    @NonNull
    private c b = new defpackage.b();
    @NonNull
    private c a = this.b;

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class ExecutorC0000a implements Executor {
        ExecutorC0000a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.b().b(runnable);
        }
    }

    /* compiled from: ArchTaskExecutor.java */
    /* renamed from: a$b */
    /* loaded from: classes.dex */
    static class b implements Executor {
        b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.b().a(runnable);
        }
    }

    static {
        new ExecutorC0000a();
        new b();
    }

    private a() {
    }

    @NonNull
    public static a b() {
        if (c != null) {
            return c;
        }
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
        }
        return c;
    }

    @Override // defpackage.c
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.c
    public boolean a() {
        return this.a.a();
    }

    @Override // defpackage.c
    public void b(Runnable runnable) {
        this.a.b(runnable);
    }
}
