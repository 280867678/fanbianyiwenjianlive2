package org.xutils.http.cookie;

import android.text.TextUtils;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.LogUtil;
import org.xutils.config.DbConfigs;
import org.xutils.p602db.Selector;
import org.xutils.p602db.sqlite.WhereBuilder;
import org.xutils.p602db.table.DbModel;

/* loaded from: classes.dex */
public enum DbCookieStore implements CookieStore {
    INSTANCE;
    

    /* renamed from: a */
    private static final int f66968a = 5000;

    /* renamed from: b */
    private static final long f66969b = 1000;
    private final Executor trimExecutor = new PriorityExecutor(1, true);
    private long lastTrimTime = 0;

    /* renamed from: db */
    private final DbManager f66971db = C21620x.getDb(DbConfigs.COOKIE.getConfig());

    DbCookieStore() {
        try {
            this.f66971db.delete(C21598a.class, WhereBuilder.m942b("expiry", "=", -1L));
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    @Override // java.net.CookieStore
    public void add(URI uri, HttpCookie httpCookie) {
        if (httpCookie != null) {
            try {
                this.f66971db.replace(new C21598a(m904a(uri), httpCookie));
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
            m905a();
        }
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        if (uri != null) {
            URI a = m904a(uri);
            ArrayList arrayList = new ArrayList();
            try {
                Selector selector = this.f66971db.selector(C21598a.class);
                WhereBuilder b = WhereBuilder.m943b();
                String host = a.getHost();
                if (!TextUtils.isEmpty(host)) {
                    WhereBuilder b2 = WhereBuilder.m942b("domain", "=", host);
                    WhereBuilder or = b2.m941or("domain", "=", "." + host);
                    int indexOf = host.indexOf(".");
                    int lastIndexOf = host.lastIndexOf(".");
                    if (indexOf > 0 && lastIndexOf > indexOf) {
                        String substring = host.substring(indexOf, host.length());
                        if (!TextUtils.isEmpty(substring)) {
                            or.m941or("domain", "=", substring);
                        }
                    }
                    b.and(or);
                }
                String path = a.getPath();
                if (!TextUtils.isEmpty(path)) {
                    WhereBuilder or2 = WhereBuilder.m942b("path", "=", path).m941or("path", "=", "/").m941or("path", "=", null);
                    int lastIndexOf2 = path.lastIndexOf("/");
                    while (lastIndexOf2 > 0) {
                        path = path.substring(0, lastIndexOf2);
                        or2.m941or("path", "=", path);
                        lastIndexOf2 = path.lastIndexOf("/");
                    }
                    b.and(or2);
                }
                b.m941or("uri", "=", a.toString());
                List<C21598a> findAll = selector.where(b).findAll();
                if (findAll != null) {
                    for (C21598a aVar : findAll) {
                        if (!aVar.isExpired()) {
                            arrayList.add(aVar.toHttpCookie());
                        }
                    }
                }
            } catch (Throwable th) {
                LogUtil.m973e(th.getMessage(), th);
            }
            return arrayList;
        }
        throw new NullPointerException("uri is null");
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        ArrayList arrayList = new ArrayList();
        try {
            List<C21598a> findAll = this.f66971db.findAll(C21598a.class);
            if (findAll != null) {
                for (C21598a aVar : findAll) {
                    if (!aVar.isExpired()) {
                        arrayList.add(aVar.toHttpCookie());
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        ArrayList arrayList = new ArrayList();
        try {
            List<DbModel> findAll = this.f66971db.selector(C21598a.class).select("uri").findAll();
            if (findAll != null) {
                for (DbModel dbModel : findAll) {
                    String string = dbModel.getString("uri");
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(new URI(string));
                    }
                }
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public boolean remove(URI uri, HttpCookie httpCookie) {
        if (httpCookie == null) {
            return true;
        }
        try {
            WhereBuilder b = WhereBuilder.m942b("name", "=", httpCookie.getName());
            String domain = httpCookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                b.and("domain", "=", domain);
            }
            String path = httpCookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith("/")) {
                    path = path.substring(0, path.length() - 1);
                }
                b.and("path", "=", path);
            }
            this.f66971db.delete(C21598a.class, b);
            return true;
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
            return false;
        }
    }

    @Override // java.net.CookieStore
    public boolean removeAll() {
        try {
            this.f66971db.delete(C21598a.class);
            return true;
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
            return true;
        }
    }

    /* renamed from: a */
    private void m905a() {
        this.trimExecutor.execute(new Runnable() { // from class: org.xutils.http.cookie.DbCookieStore.1
            @Override // java.lang.Runnable
            public void run() {
                List findAll;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - DbCookieStore.this.lastTrimTime >= 1000) {
                    DbCookieStore.this.lastTrimTime = currentTimeMillis;
                    try {
                        DbCookieStore.this.f66971db.delete(C21598a.class, WhereBuilder.m942b("expiry", "<", Long.valueOf(System.currentTimeMillis())).and("expiry", "!=", -1L));
                    } catch (Throwable th) {
                        LogUtil.m973e(th.getMessage(), th);
                    }
                    try {
                        int count = (int) DbCookieStore.this.f66971db.selector(C21598a.class).count();
                        if (count > 5010 && (findAll = DbCookieStore.this.f66971db.selector(C21598a.class).where("expiry", "!=", -1L).orderBy("expiry", false).limit(count - 5000).findAll()) != null) {
                            DbCookieStore.this.f66971db.delete(findAll);
                        }
                    } catch (Throwable th2) {
                        LogUtil.m973e(th2.getMessage(), th2);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    private URI m904a(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (Throwable unused) {
            return uri;
        }
    }
}
