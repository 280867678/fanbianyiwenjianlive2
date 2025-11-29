package org.xutils.http.cookie;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.C5236x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.LogUtil;
import org.xutils.config.DbConfigs;
import org.xutils.p121db.Selector;
import org.xutils.p121db.sqlite.WhereBuilder;
import org.xutils.p121db.table.DbModel;

public enum DbCookieStore implements CookieStore {
    INSTANCE;
    
    private static final int LIMIT_COUNT = 5000;
    private static final long TRIM_TIME_SPAN = 1000;

    /* renamed from: db */
    private final DbManager f3065db = C5236x.getDb(DbConfigs.COOKIE.getConfig());
    private long lastTrimTime = 0;
    private final Executor trimExecutor = new PriorityExecutor(1, true);

    private DbCookieStore() {
        try {
            this.f3065db.delete(CookieEntity.class, WhereBuilder.m3366b("expiry", SimpleComparison.EQUAL_TO_OPERATION, -1L));
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
        }
    }

    public void add(URI uri, HttpCookie httpCookie) {
        if (httpCookie != null) {
            try {
                this.f3065db.replace(new CookieEntity(getEffectiveURI(uri), httpCookie));
            } catch (Throwable th) {
                LogUtil.m3353e(th.getMessage(), th);
            }
            trimSize();
        }
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        if (uri != null) {
            URI effectiveURI = getEffectiveURI(uri);
            ArrayList arrayList = new ArrayList();
            try {
                Selector selector = this.f3065db.selector(CookieEntity.class);
                WhereBuilder b = WhereBuilder.m3365b();
                String host = effectiveURI.getHost();
                if (!TextUtils.isEmpty(host)) {
                    WhereBuilder b2 = WhereBuilder.m3366b("domain", SimpleComparison.EQUAL_TO_OPERATION, host);
                    WhereBuilder or = b2.mo60282or("domain", SimpleComparison.EQUAL_TO_OPERATION, "." + host);
                    int indexOf = host.indexOf(".");
                    int lastIndexOf = host.lastIndexOf(".");
                    if (indexOf > 0 && lastIndexOf > indexOf) {
                        String substring = host.substring(indexOf, host.length());
                        if (!TextUtils.isEmpty(substring)) {
                            or.mo60282or("domain", SimpleComparison.EQUAL_TO_OPERATION, substring);
                        }
                    }
                    b.and(or);
                }
                String path = effectiveURI.getPath();
                if (!TextUtils.isEmpty(path)) {
                    WhereBuilder or2 = WhereBuilder.m3366b("path", SimpleComparison.EQUAL_TO_OPERATION, path).mo60282or("path", SimpleComparison.EQUAL_TO_OPERATION, "/").mo60282or("path", SimpleComparison.EQUAL_TO_OPERATION, null);
                    int lastIndexOf2 = path.lastIndexOf("/");
                    while (lastIndexOf2 > 0) {
                        path = path.substring(0, lastIndexOf2);
                        or2.mo60282or("path", SimpleComparison.EQUAL_TO_OPERATION, path);
                        lastIndexOf2 = path.lastIndexOf("/");
                    }
                    b.and(or2);
                }
                b.mo60282or("uri", SimpleComparison.EQUAL_TO_OPERATION, effectiveURI.toString());
                List<CookieEntity> findAll = selector.where(b).findAll();
                if (findAll != null) {
                    for (CookieEntity cookieEntity : findAll) {
                        if (!cookieEntity.isExpired()) {
                            arrayList.add(cookieEntity.toHttpCookie());
                        }
                    }
                }
            } catch (Throwable th) {
                LogUtil.m3353e(th.getMessage(), th);
            }
            return arrayList;
        }
        throw new NullPointerException("uri is null");
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        ArrayList arrayList = new ArrayList();
        try {
            List<CookieEntity> findAll = this.f3065db.findAll(CookieEntity.class);
            if (findAll != null) {
                for (CookieEntity cookieEntity : findAll) {
                    if (!cookieEntity.isExpired()) {
                        arrayList.add(cookieEntity.toHttpCookie());
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        ArrayList arrayList = new ArrayList();
        try {
            List<DbModel> findAll = this.f3065db.selector(CookieEntity.class).select("uri").findAll();
            if (findAll != null) {
                for (DbModel dbModel : findAll) {
                    String string = dbModel.getString("uri");
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            arrayList.add(new URI(string));
                        } catch (Throwable th) {
                            LogUtil.m3353e(th.getMessage(), th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            LogUtil.m3353e(th2.getMessage(), th2);
        }
        return arrayList;
    }

    public boolean remove(URI uri, HttpCookie httpCookie) {
        if (httpCookie == null) {
            return true;
        }
        try {
            WhereBuilder b = WhereBuilder.m3366b("name", SimpleComparison.EQUAL_TO_OPERATION, httpCookie.getName());
            String domain = httpCookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                b.and("domain", SimpleComparison.EQUAL_TO_OPERATION, domain);
            }
            String path = httpCookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith("/")) {
                    path = path.substring(0, path.length() - 1);
                }
                b.and("path", SimpleComparison.EQUAL_TO_OPERATION, path);
            }
            this.f3065db.delete(CookieEntity.class, b);
            return true;
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
            return false;
        }
    }

    public boolean removeAll() {
        try {
            this.f3065db.delete(CookieEntity.class);
            return true;
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
            return true;
        }
    }

    private void trimSize() {
        this.trimExecutor.execute(new Runnable() {
            /* class org.xutils.http.cookie.DbCookieStore.RunnableC52261 */

            public void run() {
                List findAll;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - DbCookieStore.this.lastTrimTime >= DbCookieStore.TRIM_TIME_SPAN) {
                    DbCookieStore.this.lastTrimTime = currentTimeMillis;
                    try {
                        DbCookieStore.this.f3065db.delete(CookieEntity.class, WhereBuilder.m3366b("expiry", SimpleComparison.LESS_THAN_OPERATION, Long.valueOf(System.currentTimeMillis())).and("expiry", "!=", -1L));
                    } catch (Throwable th) {
                        LogUtil.m3353e(th.getMessage(), th);
                    }
                    try {
                        int count = (int) DbCookieStore.this.f3065db.selector(CookieEntity.class).count();
                        if (count > 5010 && (findAll = DbCookieStore.this.f3065db.selector(CookieEntity.class).where("expiry", "!=", -1L).orderBy("expiry", false).limit(count - 5000).findAll()) != null) {
                            DbCookieStore.this.f3065db.delete(findAll);
                        }
                    } catch (Throwable th2) {
                        LogUtil.m3353e(th2.getMessage(), th2);
                    }
                }
            }
        });
    }

    private URI getEffectiveURI(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (Throwable unused) {
            return uri;
        }
    }
}
