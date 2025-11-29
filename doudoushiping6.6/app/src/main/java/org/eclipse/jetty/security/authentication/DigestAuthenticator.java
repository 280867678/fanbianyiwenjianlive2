package org.eclipse.jetty.security.authentication;

import com.xiaomi.mipush.sdk.C16737c;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.BitSet;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.eclipse.jetty.http.AbstractC20557o;
import org.eclipse.jetty.security.AbstractC20616a;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20919e;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.security.Credential;

/* loaded from: classes.dex */
public class DigestAuthenticator extends AbstractC20629e {

    /* renamed from: b */
    private static final AbstractC20904e f64026b = C20902d.m3444a(DigestAuthenticator.class);

    /* renamed from: a */
    SecureRandom f64027a = new SecureRandom();

    /* renamed from: c */
    private long f64028c = 60000;

    /* renamed from: d */
    private int f64029d = 1024;

    /* renamed from: e */
    private ConcurrentMap<String, C20619a> f64030e = new ConcurrentHashMap();

    /* renamed from: f */
    private Queue<C20619a> f64031f = new ConcurrentLinkedQueue();

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public String mo5290a() {
        return "DIGEST";
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.security.authentication.DigestAuthenticator$a */
    /* loaded from: classes.dex */
    public static class C20619a {

        /* renamed from: a */
        final String f64033a;

        /* renamed from: b */
        final long f64034b;

        /* renamed from: c */
        final BitSet f64035c;

        public C20619a(String str, long j, int i) {
            this.f64033a = str;
            this.f64034b = j;
            this.f64035c = new BitSet(i);
        }

        /* renamed from: a */
        public boolean m5337a(int i) {
            synchronized (this) {
                if (i >= this.f64035c.size()) {
                    return true;
                }
                boolean z = this.f64035c.get(i);
                this.f64035c.set(i);
                return z;
            }
        }
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20629e, org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public void mo5302a(AbstractC20616a.AbstractC20617a aVar) {
        super.mo5302a(aVar);
        String d_ = aVar.mo5188d_("maxNonceAge");
        if (d_ != null) {
            this.f64028c = Long.valueOf(d_).longValue();
        }
    }

    /* renamed from: b */
    public int m5340b() {
        return this.f64029d;
    }

    /* renamed from: a */
    public void m5344a(int i) {
        this.f64029d = i;
    }

    /* renamed from: a */
    public void m5343a(long j) {
        this.f64028c = j;
    }

    /* renamed from: c */
    public long m5339c() {
        return this.f64028c;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2 A[Catch: IOException -> 0x0144, TryCatch #0 {IOException -> 0x0144, blocks: (B:7:0x0017, B:9:0x001f, B:10:0x0037, B:11:0x004a, B:13:0x0050, B:15:0x005a, B:24:0x006e, B:26:0x0076, B:27:0x0079, B:29:0x0081, B:30:0x0084, B:32:0x008c, B:33:0x008f, B:35:0x0097, B:36:0x009a, B:38:0x00a2, B:39:0x00a5, B:41:0x00ad, B:42:0x00b0, B:44:0x00b8, B:45:0x00bb, B:47:0x00c3, B:52:0x00cd, B:54:0x00d6, B:56:0x00de, B:61:0x00ec, B:63:0x00f2, B:66:0x00fa, B:68:0x0141), top: B:73:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141 A[Catch: IOException -> 0x0144, TRY_LEAVE, TryCatch #0 {IOException -> 0x0144, blocks: (B:7:0x0017, B:9:0x001f, B:10:0x0037, B:11:0x004a, B:13:0x0050, B:15:0x005a, B:24:0x006e, B:26:0x0076, B:27:0x0079, B:29:0x0081, B:30:0x0084, B:32:0x008c, B:33:0x008f, B:35:0x0097, B:36:0x009a, B:38:0x00a2, B:39:0x00a5, B:41:0x00ad, B:42:0x00b0, B:44:0x00b8, B:45:0x00bb, B:47:0x00c3, B:52:0x00cd, B:54:0x00d6, B:56:0x00de, B:61:0x00ec, B:63:0x00f2, B:66:0x00fa, B:68:0x0141), top: B:73:0x0017 }] */
    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.eclipse.jetty.server.AbstractC20727f mo5289a(javax.servlet.ServletRequest r11, javax.servlet.ServletResponse r12, boolean r13) throws org.eclipse.jetty.security.ServerAuthException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.security.authentication.DigestAuthenticator.mo5289a(javax.servlet.ServletRequest, javax.servlet.ServletResponse, boolean):org.eclipse.jetty.server.f");
    }

    /* renamed from: a */
    public String m5341a(C20801s sVar) {
        C20619a aVar;
        do {
            byte[] bArr = new byte[24];
            this.f64027a.nextBytes(bArr);
            aVar = new C20619a(new String(C20919e.m3369a(bArr)), sVar.m4156al(), this.f64029d);
        } while (this.f64030e.putIfAbsent(aVar.f64033a, aVar) != null);
        this.f64031f.add(aVar);
        return aVar.f64033a;
    }

    /* renamed from: a */
    private int m5342a(Digest digest, C20801s sVar) {
        long al = sVar.m4156al() - this.f64028c;
        C20619a peek = this.f64031f.peek();
        while (peek != null && peek.f64034b < al) {
            this.f64031f.remove(peek);
            this.f64030e.remove(peek.f64033a);
            peek = this.f64031f.peek();
        }
        try {
            C20619a aVar = this.f64030e.get(digest.nonce);
            if (aVar == null) {
                return 0;
            }
            long parseLong = Long.parseLong(digest.f64032nc, 16);
            if (parseLong >= this.f64029d) {
                return 0;
            }
            return aVar.m5337a((int) parseLong) ? -1 : 1;
        } catch (Exception e) {
            f64026b.mo3390d(e);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Digest extends Credential {
        private static final long serialVersionUID = -2484639019549527724L;
        final String method;
        String username = "";
        String realm = "";
        String nonce = "";

        /* renamed from: nc */
        String f64032nc = "";
        String cnonce = "";
        String qop = "";
        String uri = "";
        String response = "";

        Digest(String str) {
            this.method = str;
        }

        @Override // org.eclipse.jetty.util.security.Credential
        public boolean check(Object obj) {
            byte[] bArr;
            if (obj instanceof char[]) {
                obj = new String((char[]) obj);
            }
            String obj2 = obj instanceof String ? obj : obj.toString();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (obj instanceof Credential.MD5) {
                    bArr = ((Credential.MD5) obj).getDigest();
                } else {
                    messageDigest.update(this.username.getBytes(C20975u.f65395d));
                    messageDigest.update(AbstractC20557o.f63714a);
                    messageDigest.update(this.realm.getBytes(C20975u.f65395d));
                    messageDigest.update(AbstractC20557o.f63714a);
                    messageDigest.update(obj2.getBytes(C20975u.f65395d));
                    bArr = messageDigest.digest();
                }
                messageDigest.reset();
                messageDigest.update(this.method.getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(this.uri.getBytes(C20975u.f65395d));
                byte[] digest = messageDigest.digest();
                messageDigest.update(C20976v.m2937a(bArr, 16).getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(this.nonce.getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(this.f64032nc.getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(this.cnonce.getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(this.qop.getBytes(C20975u.f65395d));
                messageDigest.update(AbstractC20557o.f63714a);
                messageDigest.update(C20976v.m2937a(digest, 16).getBytes(C20975u.f65395d));
                return C20976v.m2937a(messageDigest.digest(), 16).equalsIgnoreCase(this.response);
            } catch (Exception e) {
                DigestAuthenticator.f64026b.mo3407a(e);
                return false;
            }
        }

        public String toString() {
            return this.username + C16737c.f52602r + this.response;
        }
    }
}
