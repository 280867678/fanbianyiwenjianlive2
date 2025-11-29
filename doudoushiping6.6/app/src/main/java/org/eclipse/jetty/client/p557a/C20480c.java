package org.eclipse.jetty.client.p557a;

import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Map;
import kotlin.text.C19749ac;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.http.AbstractC20557o;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20976v;

/* renamed from: org.eclipse.jetty.client.a.c */
/* loaded from: classes.dex */
public class C20480c implements AbstractC20478a {

    /* renamed from: c */
    private static final String f63062c = "00000001";

    /* renamed from: a */
    AbstractC20483f f63063a;

    /* renamed from: b */
    Map f63064b;

    public C20480c(AbstractC20483f fVar, Map map) {
        this.f63063a = fVar;
        this.f63064b = map;
    }

    @Override // org.eclipse.jetty.client.p557a.AbstractC20478a
    /* renamed from: a */
    public void mo5985a(C20504k kVar) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Digest");
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append("username");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(this.f63063a.m5983b());
        sb.append(C19749ac.f60351a);
        sb.append(", ");
        sb.append("realm");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(String.valueOf(this.f63064b.get("realm")));
        sb.append(C19749ac.f60351a);
        sb.append(", ");
        sb.append("nonce");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(String.valueOf(this.f63064b.get("nonce")));
        sb.append(C19749ac.f60351a);
        sb.append(", ");
        sb.append("uri");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(kVar.getURI());
        sb.append(C19749ac.f60351a);
        sb.append(", ");
        sb.append("algorithm");
        sb.append('=');
        sb.append(String.valueOf(this.f63064b.get("algorithm")));
        String a = m5988a(kVar, this.f63063a, this.f63064b);
        sb.append(", ");
        sb.append("response");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(m5989a(a, kVar, this.f63063a, this.f63064b));
        sb.append(C19749ac.f60351a);
        sb.append(", ");
        sb.append("qop");
        sb.append('=');
        sb.append(String.valueOf(this.f63064b.get("qop")));
        sb.append(", ");
        sb.append("nc");
        sb.append('=');
        sb.append(f63062c);
        sb.append(", ");
        sb.append("cnonce");
        sb.append('=');
        sb.append(C19749ac.f60351a);
        sb.append(a);
        sb.append(C19749ac.f60351a);
        kVar.setRequestHeader("Authorization", new String(sb.toString().getBytes(C20975u.f65395d)));
    }

    /* renamed from: a */
    protected String m5989a(String str, C20504k kVar, AbstractC20483f fVar, Map map) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(fVar.m5983b().getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(String.valueOf(map.get("realm")).getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(fVar.m5982c().getBytes(C20975u.f65395d));
            byte[] digest = messageDigest.digest();
            messageDigest.reset();
            messageDigest.update(kVar.getMethod().getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(kVar.getURI().getBytes(C20975u.f65395d));
            byte[] digest2 = messageDigest.digest();
            messageDigest.update(C20976v.m2937a(digest, 16).getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(String.valueOf(map.get("nonce")).getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(f63062c.getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(str.getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(String.valueOf(map.get("qop")).getBytes(C20975u.f65395d));
            messageDigest.update(AbstractC20557o.f63714a);
            messageDigest.update(C20976v.m2937a(digest2, 16).getBytes(C20975u.f65395d));
            return m5987a(messageDigest.digest());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    protected String m5988a(C20504k kVar, AbstractC20483f fVar, Map map) {
        try {
            return m5987a(MessageDigest.getInstance("MD5").digest(String.valueOf(System.currentTimeMillis()).getBytes(C20975u.f65395d)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static String m5987a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            sb.append(Integer.toHexString((bArr[i] & 240) >>> 4));
            sb.append(Integer.toHexString(bArr[i] & C16075n.f50006m));
        }
        return sb.toString();
    }
}
