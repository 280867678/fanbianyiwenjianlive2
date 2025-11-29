package e.t.a.d.v.g;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* compiled from: PersistentIdentity.java */
@SuppressLint({"CommitPrefEdits"})
/* loaded from: classes2.dex */
public abstract class d<T> {

    /* renamed from: a  reason: collision with root package name */
    public final Future<SharedPreferences> f11802a;

    /* renamed from: b  reason: collision with root package name */
    public final a f11803b;

    /* renamed from: c  reason: collision with root package name */
    public final String f11804c;

    /* renamed from: d  reason: collision with root package name */
    public T f11805d;

    /* compiled from: PersistentIdentity.java */
    /* loaded from: classes2.dex */
    public interface a<T> {
        String a(T t);

        T create();

        T load(String str);
    }

    public d(Future<SharedPreferences> future, String str, a<T> aVar) {
        this.f11802a = future;
        this.f11803b = aVar;
        this.f11804c = str;
    }

    public T a() {
        if (this.f11805d == null) {
            synchronized (this.f11802a) {
                String str = null;
                try {
                    SharedPreferences sharedPreferences = this.f11802a.get();
                    if (sharedPreferences != null) {
                        str = sharedPreferences.getString(this.f11804c, null);
                    }
                } catch (InterruptedException | ExecutionException unused) {
                }
                if (str == null) {
                    this.f11805d = (T) this.f11803b.create();
                } else {
                    this.f11805d = (T) this.f11803b.load(str);
                }
            }
        }
        return this.f11805d;
    }

    public void a(T t) {
        this.f11805d = t;
        synchronized (this.f11802a) {
            SharedPreferences sharedPreferences = null;
            try {
                sharedPreferences = this.f11802a.get();
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (sharedPreferences != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                if (this.f11805d == null) {
                    this.f11805d = (T) this.f11803b.create();
                }
                edit.putString(this.f11804c, this.f11803b.a(this.f11805d));
                edit.apply();
            }
        }
    }
}
