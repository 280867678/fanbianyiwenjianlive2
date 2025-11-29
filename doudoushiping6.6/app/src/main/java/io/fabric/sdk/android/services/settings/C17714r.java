package io.fabric.sdk.android.services.settings;

import android.content.Context;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17617g;
import io.fabric.sdk.android.services.common.C17641t;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.common.DeliveryMechanism;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.fabric.sdk.android.services.settings.r */
/* loaded from: classes.dex */
public class C17714r {

    /* renamed from: a */
    public static final String f56251a = "com.crashlytics.settings.json";

    /* renamed from: b */
    private static final String f56252b = "https://settings.crashlytics.com/spi/v2/platforms/android/apps/%s/settings";

    /* renamed from: c */
    private final AtomicReference<C17719t> f56253c;

    /* renamed from: d */
    private final CountDownLatch f56254d;

    /* renamed from: e */
    private AbstractC17718s f56255e;

    /* renamed from: f */
    private boolean f56256f;

    /* renamed from: io.fabric.sdk.android.services.settings.r$b */
    /* loaded from: classes.dex */
    public interface AbstractC17717b<T> {
        /* renamed from: a */
        T m17431a(C17719t tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.fabric.sdk.android.services.settings.r$a */
    /* loaded from: classes.dex */
    public static class C17716a {

        /* renamed from: a */
        private static final C17714r f56257a = new C17714r();

        C17716a() {
        }
    }

    /* renamed from: a */
    public static C17714r m17441a() {
        return C17716a.f56257a;
    }

    private C17714r() {
        this.f56253c = new AtomicReference<>();
        this.f56254d = new CountDownLatch(1);
        this.f56256f = false;
    }

    /* renamed from: a */
    public synchronized C17714r m17440a(AbstractC17568i iVar, IdManager idManager, AbstractC17691c cVar, String str, String str2, String str3) {
        if (this.f56256f) {
            return this;
        }
        if (this.f56255e == null) {
            Context u = iVar.m18028u();
            String c = idManager.m17857c();
            String b = new C17617g().m17815b(u);
            String i = idManager.m17851i();
            this.f56255e = new C17707k(iVar, new C17722w(b, idManager.m17853g(), idManager.m17854f(), idManager.m17855e(), idManager.m17860b(), CommonUtils.m17896a(CommonUtils.m17869n(u)), str2, str, DeliveryMechanism.determineFrom(i).getId(), CommonUtils.m17871l(u)), new C17641t(), new C17708l(), new C17706j(iVar), new C17709m(iVar, str3, String.format(Locale.US, f56252b, c), cVar));
        }
        this.f56256f = true;
        return this;
    }

    /* renamed from: b */
    public void m17436b() {
        this.f56253c.set(null);
    }

    /* renamed from: a */
    public void m17438a(AbstractC17718s sVar) {
        this.f56255e = sVar;
    }

    /* renamed from: a */
    public <T> T m17439a(AbstractC17717b<T> bVar, T t) {
        C17719t tVar = this.f56253c.get();
        return tVar == null ? t : bVar.m17431a(tVar);
    }

    /* renamed from: c */
    public C17719t m17435c() {
        try {
            this.f56254d.await();
            return this.f56253c.get();
        } catch (InterruptedException unused) {
            C17558d.m18063i().mo17993e(C17558d.f55732a, "Interrupted while waiting for settings data.");
            return null;
        }
    }

    /* renamed from: d */
    public synchronized boolean m17434d() {
        C17719t a;
        a = this.f56255e.mo17430a();
        m17437a(a);
        return a != null;
    }

    /* renamed from: e */
    public synchronized boolean m17433e() {
        C17719t a;
        a = this.f56255e.mo17429a(SettingsCacheBehavior.SKIP_CACHE_LOOKUP);
        m17437a(a);
        if (a == null) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to force reload of settings from Crashlytics.", null);
        }
        return a != null;
    }

    /* renamed from: a */
    private void m17437a(C17719t tVar) {
        this.f56253c.set(tVar);
        this.f56254d.countDown();
    }
}
