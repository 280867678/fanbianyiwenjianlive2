package com.gg.ssp.net.x.d.d;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.n.db.sqlite.WhereBuilder;
import java.util.List;

/* access modifiers changed from: package-private */
/* compiled from: DbCookieStore */
public class d implements Runnable {
    final /* synthetic */ b a;

    d(b bVar) {
        this.a = bVar;
    }

    public void run() {
        List findAll;
        this.a.a();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.a.d >= 1000) {
            this.a.d = currentTimeMillis;
            try {
                this.a.b.delete(a.class, WhereBuilder.b("expiry", "<", Long.valueOf(System.currentTimeMillis())).and("expiry", "!=", -1L));
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
            try {
                int count = (int) this.a.b.selector(a.class).count();
                if (count > 5010 && (findAll = this.a.b.selector(a.class).where("expiry", "!=", -1L).orderBy("expiry").limit(count - 5000).findAll()) != null) {
                    this.a.b.delete(findAll);
                }
            } catch (Throwable th2) {
                f.b(th2.getMessage(), th2);
            }
        }
    }
}
