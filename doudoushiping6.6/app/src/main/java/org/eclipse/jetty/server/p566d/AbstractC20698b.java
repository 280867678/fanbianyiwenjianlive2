package org.eclipse.jetty.server.p566d;

import java.security.SecureRandom;
import java.util.Random;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.AbstractC20814z;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.d.b */
/* loaded from: classes.dex */
public abstract class AbstractC20698b extends AbstractC20884a implements AbstractC20814z {

    /* renamed from: e */
    private static final AbstractC20904e f64331e = C20902d.m3444a(AbstractC20698b.class);

    /* renamed from: f */
    private static final String f64332f = "org.eclipse.jetty.server.newSessionId";

    /* renamed from: a */
    protected Random f64333a;

    /* renamed from: b */
    protected boolean f64334b;

    /* renamed from: c */
    protected String f64335c;

    /* renamed from: d */
    protected long f64336d = 100000;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
    }

    public AbstractC20698b() {
    }

    public AbstractC20698b(Random random) {
        this.f64333a = random;
    }

    /* renamed from: b */
    public long m4899b() {
        return this.f64336d;
    }

    /* renamed from: a */
    public void m4901a(long j) {
        this.f64336d = j;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public String mo3943a() {
        return this.f64335c;
    }

    /* renamed from: d */
    public void m4896d(String str) {
        if (!str.contains(".")) {
            this.f64335c = str;
            return;
        }
        throw new IllegalArgumentException("Name cannot contain '.'");
    }

    /* renamed from: c */
    public Random m4898c() {
        return this.f64333a;
    }

    /* renamed from: a */
    public synchronized void m4900a(Random random) {
        this.f64333a = random;
        this.f64334b = false;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public String mo3940a(HttpServletRequest httpServletRequest, long j) {
        synchronized (this) {
            if (httpServletRequest != null) {
                try {
                    String L = httpServletRequest.mo3983L();
                    if (L != null) {
                        String c = mo3936c(L);
                        if (mo3942a(c)) {
                            return c;
                        }
                    }
                    String str = (String) httpServletRequest.mo3907a(f64332f);
                    if (str != null && mo3942a(str)) {
                        return str;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            String str2 = null;
            while (true) {
                if (!(str2 == null || str2.length() == 0 || mo3942a(str2))) {
                    httpServletRequest.mo4182a(f64332f, (Object) str2);
                    return str2;
                }
                long hashCode = this.f64334b ? ((hashCode() ^ Runtime.getRuntime().freeMemory()) ^ this.f64333a.nextInt()) ^ (httpServletRequest.hashCode() << 32) : this.f64333a.nextLong();
                if (hashCode < 0) {
                    hashCode = -hashCode;
                }
                if (this.f64336d > 0 && hashCode % this.f64336d == 1) {
                    f64331e.mo3394c("Reseeding {}", this);
                    if (this.f64333a instanceof SecureRandom) {
                        SecureRandom secureRandom = (SecureRandom) this.f64333a;
                        secureRandom.setSeed(secureRandom.generateSeed(8));
                    } else {
                        this.f64333a.setSeed(((this.f64333a.nextLong() ^ System.currentTimeMillis()) ^ httpServletRequest.hashCode()) ^ Runtime.getRuntime().freeMemory());
                    }
                }
                long hashCode2 = this.f64334b ? (httpServletRequest.hashCode() << 32) ^ ((hashCode() ^ Runtime.getRuntime().freeMemory()) ^ this.f64333a.nextInt()) : this.f64333a.nextLong();
                if (hashCode2 < 0) {
                    hashCode2 = -hashCode2;
                }
                str2 = Long.toString(hashCode, 36) + Long.toString(hashCode2, 36);
                if (this.f64335c != null) {
                    str2 = this.f64335c + str2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        m4897d();
    }

    /* renamed from: d */
    public void m4897d() {
        Random random = this.f64333a;
        if (random == null) {
            try {
                this.f64333a = new SecureRandom();
            } catch (Exception e) {
                f64331e.mo3415a("Could not generate SecureRandom for session-id randomness", e);
                this.f64333a = new Random();
                this.f64334b = true;
            }
        } else {
            random.setSeed(((random.nextLong() ^ System.currentTimeMillis()) ^ hashCode()) ^ Runtime.getRuntime().freeMemory());
        }
    }
}
