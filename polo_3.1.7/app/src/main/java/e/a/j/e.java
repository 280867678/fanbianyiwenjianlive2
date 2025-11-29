package e.a.j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import e.a.o.c;
import java.util.LinkedList;
import java.util.List;

/* compiled from: AWSCredentialsProviderChain.java */
/* loaded from: classes.dex */
public class e implements d {

    /* renamed from: d  reason: collision with root package name */
    public static final c f7556d = LogFactory.a(e.class);

    /* renamed from: a  reason: collision with root package name */
    public List<d> f7557a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    public boolean f7558b = true;

    /* renamed from: c  reason: collision with root package name */
    public d f7559c;

    public e(d... dVarArr) {
        if (dVarArr == null || dVarArr.length == 0) {
            throw new IllegalArgumentException("No credential providers specified");
        }
        for (d dVar : dVarArr) {
            this.f7557a.add(dVar);
        }
    }

    @Override // e.a.j.d
    public c getCredentials() {
        d dVar;
        if (this.f7558b && (dVar = this.f7559c) != null) {
            return dVar.getCredentials();
        }
        for (d dVar2 : this.f7557a) {
            try {
                c credentials = dVar2.getCredentials();
                if (!(credentials.a() == null || credentials.b() == null)) {
                    c cVar = f7556d;
                    cVar.a("Loading credentials from " + dVar2.toString());
                    this.f7559c = dVar2;
                    return credentials;
                }
            } catch (Exception e2) {
                c cVar2 = f7556d;
                cVar2.a("Unable to load credentials from " + dVar2.toString() + ": " + e2.getMessage());
            }
        }
        throw new AmazonClientException("Unable to load AWS credentials from any provider in the chain");
    }
}
