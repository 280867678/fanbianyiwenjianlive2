package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import p067e.p068a.Request;
import p067e.p068a.p069j.AWSCredentials;
import p067e.p068a.p069j.AWSSessionCredentials;
import p067e.p068a.p069j.AbstractAWSSigner;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.HttpUtils;

/* renamed from: e.a.u.a.d.w */
/* loaded from: classes.dex */
public class S3Signer extends AbstractAWSSigner {

    /* renamed from: e */
    public static final Log f12038e = LogFactory.m21444a(S3Signer.class);

    /* renamed from: b */
    public final String f12039b;

    /* renamed from: c */
    public final String f12040c;

    /* renamed from: d */
    public final Set<String> f12041d;

    public S3Signer() {
        this.f12039b = null;
        this.f12040c = null;
        this.f12041d = null;
    }

    /* renamed from: a */
    public void m10579a(Request<?> fVar, AWSCredentials cVar, Date date) {
        if (this.f12040c == null) {
            throw new UnsupportedOperationException("Cannot sign a request using a dummy S3Signer instance with no resource path");
        } else if (cVar == null || cVar.mo10907b() == null) {
            f12038e.mo10792a("Canonical string will not be signed, as no AWS Secret Key was provided");
        } else {
            AWSCredentials a = m10937a(cVar);
            if (a instanceof AWSSessionCredentials) {
                m10578a(fVar, (AWSSessionCredentials) a);
            }
            String a2 = HttpUtils.m10483a(fVar.mo10968i().getPath(), this.f12040c, true);
            Date a3 = m10939a(m10919f(fVar));
            if (date == null) {
                date = a3;
            }
            fVar.mo10976b("Date", ServiceUtils.m10607a(date));
            String a4 = RestUtils.m10588a(this.f12039b, a2, fVar, null, this.f12041d);
            Log cVar2 = f12038e;
            cVar2.mo10792a("Calculated string to sign:\n\"" + a4 + "\"");
            String a5 = super.m10935a(a4, a.mo10907b(), SigningAlgorithm.HmacSHA1);
            fVar.mo10976b(HttpConstants.Header.AUTHORIZATION, "AWS " + a.mo10908a() + ":" + a5);
        }
    }

    public S3Signer(String str, String str2) {
        this(str, str2, null);
    }

    public S3Signer(String str, String str2, Collection<String> collection) {
        if (str2 != null) {
            this.f12039b = str;
            this.f12040c = str2;
            this.f12041d = collection == null ? null : Collections.unmodifiableSet(new HashSet(collection));
            return;
        }
        throw new IllegalArgumentException("Parameter resourcePath is empty");
    }

    @Override // p067e.p068a.p069j.Signer
    /* renamed from: a */
    public void mo10580a(Request<?> fVar, AWSCredentials cVar) {
        m10579a(fVar, cVar, (Date) null);
    }

    /* renamed from: a */
    public void m10578a(Request<?> fVar, AWSSessionCredentials fVar2) {
        fVar.mo10976b("x-amz-security-token", fVar2.getSessionToken());
    }
}
