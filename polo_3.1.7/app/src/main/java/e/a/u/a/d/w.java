package e.a.u.a.d;

import com.amazonaws.auth.SigningAlgorithm;
import com.amazonaws.logging.LogFactory;
import com.tencent.qcloud.core.http.HttpConstants;
import e.a.f;
import e.a.j.g;
import e.a.o.c;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/* compiled from: S3Signer.java */
/* loaded from: classes.dex */
public class w extends g {

    /* renamed from: e  reason: collision with root package name */
    public static final c f7796e = LogFactory.a(w.class);

    /* renamed from: b  reason: collision with root package name */
    public final String f7797b;

    /* renamed from: c  reason: collision with root package name */
    public final String f7798c;

    /* renamed from: d  reason: collision with root package name */
    public final Set<String> f7799d;

    public w() {
        this.f7797b = null;
        this.f7798c = null;
        this.f7799d = null;
    }

    public void a(f<?> fVar, e.a.j.c cVar, Date date) {
        if (this.f7798c == null) {
            throw new UnsupportedOperationException("Cannot sign a request using a dummy S3Signer instance with no resource path");
        } else if (cVar == null || cVar.b() == null) {
            f7796e.a("Canonical string will not be signed, as no AWS Secret Key was provided");
        } else {
            e.a.j.c a2 = a(cVar);
            if (a2 instanceof e.a.j.f) {
                a(fVar, (e.a.j.f) a2);
            }
            String a3 = e.a.w.g.a(fVar.i().getPath(), this.f7798c, true);
            Date a4 = a(f(fVar));
            if (date == null) {
                date = a4;
            }
            fVar.b("Date", d0.a(date));
            String a5 = n.a(this.f7797b, a3, fVar, null, this.f7799d);
            c cVar2 = f7796e;
            cVar2.a("Calculated string to sign:\n\"" + a5 + "\"");
            String a6 = super.a(a5, a2.b(), SigningAlgorithm.HmacSHA1);
            fVar.b(HttpConstants.Header.AUTHORIZATION, "AWS " + a2.a() + ":" + a6);
        }
    }

    public w(String str, String str2) {
        this(str, str2, null);
    }

    public w(String str, String str2, Collection<String> collection) {
        if (str2 != null) {
            this.f7797b = str;
            this.f7798c = str2;
            this.f7799d = collection == null ? null : Collections.unmodifiableSet(new HashSet(collection));
            return;
        }
        throw new IllegalArgumentException("Parameter resourcePath is empty");
    }

    @Override // e.a.j.u
    public void a(f<?> fVar, e.a.j.c cVar) {
        a(fVar, cVar, (Date) null);
    }

    public void a(f<?> fVar, e.a.j.f fVar2) {
        fVar.b("x-amz-security-token", fVar2.getSessionToken());
    }
}
