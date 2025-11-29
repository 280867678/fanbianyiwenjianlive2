package d.b.a.q.o;

import a.b.a.g0;
import android.content.res.AssetManager;
import android.util.Log;
import d.b.a.i;
import d.b.a.q.a;
import d.b.a.q.o.d;
import java.io.IOException;

/* compiled from: AssetPathFetcher.java */
/* loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* renamed from: d  reason: collision with root package name */
    private static final String f6419d = "AssetPathFetcher";

    /* renamed from: a  reason: collision with root package name */
    private final String f6420a;

    /* renamed from: b  reason: collision with root package name */
    private final AssetManager f6421b;

    /* renamed from: c  reason: collision with root package name */
    private T f6422c;

    public b(AssetManager assetManager, String str) {
        this.f6421b = assetManager;
        this.f6420a = str;
    }

    protected abstract T a(AssetManager assetManager, String str) throws IOException;

    @Override // d.b.a.q.o.d
    public void a(@g0 i iVar, @g0 d.a<? super T> aVar) {
        try {
            this.f6422c = a(this.f6421b, this.f6420a);
            aVar.a((d.a<? super T>) ((T) this.f6422c));
        } catch (IOException e2) {
            if (Log.isLoggable(f6419d, 3)) {
                Log.d(f6419d, "Failed to load data from asset manager", e2);
            }
            aVar.a((Exception) e2);
        }
    }

    protected abstract void a(T t) throws IOException;

    @Override // d.b.a.q.o.d
    public void b() {
        T t = this.f6422c;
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
