package com.gg.ssp.net.x.d.d;

import android.text.TextUtils;
import com.RNFetchBlob.RNFetchBlobConst;
import com.gg.ssp.net.x.a.a.d;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.f.a;
import com.gg.ssp.net.x.n.db.Selector;
import com.gg.ssp.net.x.n.db.sqlite.WhereBuilder;
import com.gg.ssp.net.x.n.db.table.DbModel;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public enum b implements CookieStore {
    INSTANCE;
    
    private a b;
    private final Executor c = new d(1, true);
    private long d = 0;

    private b() {
        com.gg.ssp.net.x.a.c().b(new c(this));
    }

    /* access modifiers changed from: public */
    private void a() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    try {
                        this.b = com.gg.ssp.net.x.a.a(com.gg.ssp.net.x.b.a.COOKIE.a());
                        this.b.delete(a.class, WhereBuilder.b("expiry", "=", -1L));
                    } catch (Throwable th) {
                        f.b(th.getMessage(), th);
                    }
                }
            }
        }
    }

    public void add(URI uri, HttpCookie httpCookie) {
        if (httpCookie != null) {
            a();
            try {
                this.b.replace(new a(a(uri), httpCookie));
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
            b();
        }
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        if (uri != null) {
            a();
            URI a = a(uri);
            ArrayList arrayList = new ArrayList();
            try {
                Selector selector = this.b.selector(a.class);
                WhereBuilder b2 = WhereBuilder.b();
                String host = a.getHost();
                if (!TextUtils.isEmpty(host)) {
                    WhereBuilder b3 = WhereBuilder.b("domain", "=", host);
                    WhereBuilder or = b3.or("domain", "=", "." + host);
                    int indexOf = host.indexOf(".");
                    int lastIndexOf = host.lastIndexOf(".");
                    if (indexOf > 0 && lastIndexOf > indexOf) {
                        String substring = host.substring(indexOf, host.length());
                        if (!TextUtils.isEmpty(substring)) {
                            or.or("domain", "=", substring);
                        }
                    }
                    b2.and(or);
                }
                String path = a.getPath();
                if (!TextUtils.isEmpty(path)) {
                    WhereBuilder or2 = WhereBuilder.b(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", path).or(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", "/").or(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", null);
                    int lastIndexOf2 = path.lastIndexOf("/");
                    while (lastIndexOf2 > 0) {
                        path = path.substring(0, lastIndexOf2);
                        or2.or(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", path);
                        lastIndexOf2 = path.lastIndexOf("/");
                    }
                    b2.and(or2);
                }
                b2.or("uri", "=", a.toString());
                List<a> findAll = selector.where(b2).findAll();
                if (findAll != null) {
                    for (a aVar : findAll) {
                        if (!aVar.b()) {
                            arrayList.add(aVar.a());
                        }
                    }
                }
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
            return arrayList;
        }
        throw new NullPointerException("uri is null");
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        a();
        ArrayList arrayList = new ArrayList();
        try {
            List<a> findAll = this.b.findAll(a.class);
            if (findAll != null) {
                for (a aVar : findAll) {
                    if (!aVar.b()) {
                        arrayList.add(aVar.a());
                    }
                }
            }
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
        }
        return arrayList;
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        a();
        ArrayList arrayList = new ArrayList();
        try {
            List<DbModel> findAll = this.b.selector(a.class).select("uri").findAll();
            if (findAll != null) {
                for (DbModel dbModel : findAll) {
                    String string = dbModel.getString("uri");
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            arrayList.add(new URI(string));
                        } catch (Throwable th) {
                            f.b(th.getMessage(), th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            f.b(th2.getMessage(), th2);
        }
        return arrayList;
    }

    public boolean remove(URI uri, HttpCookie httpCookie) {
        if (httpCookie == null) {
            return true;
        }
        a();
        try {
            WhereBuilder b2 = WhereBuilder.b("name", "=", httpCookie.getName());
            String domain = httpCookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                b2.and("domain", "=", domain);
            }
            String path = httpCookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith("/")) {
                    path = path.substring(0, path.length() - 1);
                }
                b2.and(RNFetchBlobConst.RNFB_RESPONSE_PATH, "=", path);
            }
            this.b.delete(a.class, b2);
            return true;
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return false;
        }
    }

    public boolean removeAll() {
        a();
        try {
            this.b.delete(a.class);
            return true;
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return true;
        }
    }

    private void b() {
        this.c.execute(new d(this));
    }

    private URI a(URI uri) {
        try {
            return new URI("http", uri.getHost(), uri.getPath(), null, null);
        } catch (Throwable th) {
            f.c(th.getMessage(), th);
            return uri;
        }
    }
}
