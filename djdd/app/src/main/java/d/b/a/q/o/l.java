package d.b.a.q.o;

import a.b.a.g0;
import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.a;
import d.b.a.q.o.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: LocalUriFetcher.java */
/* loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f6449d = "LocalUriFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final Uri f6450a;

    /* renamed from: b  reason: collision with root package name */
    private final ContentResolver f6451b;

    /* renamed from: c  reason: collision with root package name */
    private T f6452c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f6451b = contentResolver;
        this.f6450a = uri;
    }

    protected abstract T a(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // d.b.a.q.o.d
    public final void a(@g0 i iVar, @g0 d.a<? super T> aVar) {
        try {
            this.f6452c = a(this.f6450a, this.f6451b);
            aVar.a((d.a<? super T>) ((T) this.f6452c));
        } catch (FileNotFoundException e2) {
            if (Log.isLoggable(f6449d, 3)) {
                Log.d(f6449d, "Failed to open Uri", e2);
            }
            aVar.a((Exception) e2);
        }
    }

    protected abstract void a(T t) throws IOException;

    @Override // d.b.a.q.o.d
    public void b() {
        T t = this.f6452c;
        if (t != null) {
            try {
                a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // d.b.a.q.o.d
    @g0
    public a c() {
        return a.LOCAL;
    }

    @Override // d.b.a.q.o.d
    public void cancel() {
    }
}
