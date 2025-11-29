package g.a.a;

import g.a.a.h.a;
import g.a.a.k.f;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import rx.schedulers.Schedulers;

/* loaded from: classes.dex */
public class c {
    private final a db;
    private final Map<Class<?>, a<?, ?>> entityToDao = new HashMap();
    private volatile g.a.a.l.c rxTxIo;
    private volatile g.a.a.l.c rxTxPlain;

    public c(a aVar) {
        this.db = aVar;
    }

    public <V> V callInTx(Callable<V> callable) {
        this.db.c();
        try {
            V call = callable.call();
            this.db.e();
            return call;
        } finally {
            this.db.b();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.db.c();
        try {
            try {
                V call = callable.call();
                this.db.e();
                return call;
            } catch (Exception e2) {
                throw new d("Callable failed", e2);
            }
        } finally {
            this.db.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t) {
        getDao(t.getClass()).delete(t);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    public Collection<a<?, ?>> getAllDaos() {
        return Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public a<?, ?> getDao(Class<? extends Object> cls) {
        a<?, ?> aVar = this.entityToDao.get(cls);
        if (aVar != null) {
            return aVar;
        }
        throw new d("No DAO registered for " + cls);
    }

    public a getDatabase() {
        return this.db;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t) {
        return getDao(t.getClass()).insert(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t) {
        return getDao(t.getClass()).insertOrReplace(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T, K> T load(Class<T> cls, K k) {
        return (T) getDao(cls).load(k);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return (List<T>) getDao(cls).loadAll();
    }

    public <T> f<T> queryBuilder(Class<T> cls) {
        return (f<T>) getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return (List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t) {
        getDao(t.getClass()).refresh(t);
    }

    public <T> void registerDao(Class<T> cls, a<T, ?> aVar) {
        this.entityToDao.put(cls, aVar);
    }

    public void runInTx(Runnable runnable) {
        this.db.c();
        try {
            runnable.run();
            this.db.e();
        } finally {
            this.db.b();
        }
    }

    public g.a.a.l.c rxTx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new g.a.a.l.c(this, Schedulers.io());
        }
        return this.rxTxIo;
    }

    public g.a.a.l.c rxTxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new g.a.a.l.c(this);
        }
        return this.rxTxPlain;
    }

    public g.a.a.g.c startAsyncSession() {
        return new g.a.a.g.c(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t) {
        getDao(t.getClass()).update(t);
    }
}
