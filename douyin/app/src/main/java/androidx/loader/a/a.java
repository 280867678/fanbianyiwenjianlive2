package androidx.loader.a;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.i;
import androidx.lifecycle.v;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: LoaderManager.java */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: LoaderManager.java */
    /* renamed from: androidx.loader.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0043a<D> {
        @NonNull
        @MainThread
        c<D> a(int i, @Nullable Bundle bundle);

        @MainThread
        void a(@NonNull c<D> cVar);

        @MainThread
        void a(@NonNull c<D> cVar, D d2);
    }

    @NonNull
    public static <T extends i & v> a a(@NonNull T t) {
        return new b(t, t.getViewModelStore());
    }

    @NonNull
    @MainThread
    public abstract <D> c<D> a(int i, @Nullable Bundle bundle, @NonNull AbstractC0043a<D> aVar);

    @MainThread
    public abstract void a(int i);

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public boolean a() {
        return false;
    }

    @Nullable
    public abstract <D> c<D> b(int i);

    @NonNull
    @MainThread
    public abstract <D> c<D> b(int i, @Nullable Bundle bundle, @NonNull AbstractC0043a<D> aVar);

    public abstract void b();

    public static void a(boolean z) {
        b.f1419d = z;
    }
}
