package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;
import com.amazonaws.logging.LogFactory;
import java.util.LinkedList;
import java.util.List;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.j.e */
/* loaded from: classes.dex */
public class AWSCredentialsProviderChain implements AWSCredentialsProvider {

    /* renamed from: d */
    public static final Log f11770d = LogFactory.m21444a(AWSCredentialsProviderChain.class);

    /* renamed from: a */
    public List<AWSCredentialsProvider> f11771a = new LinkedList();

    /* renamed from: b */
    public boolean f11772b = true;

    /* renamed from: c */
    public AWSCredentialsProvider f11773c;

    public AWSCredentialsProviderChain(AWSCredentialsProvider... dVarArr) {
        if (dVarArr == null || dVarArr.length == 0) {
            throw new IllegalArgumentException("No credential providers specified");
        }
        for (AWSCredentialsProvider dVar : dVarArr) {
            this.f11771a.add(dVar);
        }
    }

    @Override // p067e.p068a.p069j.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        AWSCredentialsProvider dVar;
        if (this.f11772b && (dVar = this.f11773c) != null) {
            return dVar.getCredentials();
        }
        for (AWSCredentialsProvider dVar2 : this.f11771a) {
            try {
                AWSCredentials credentials = dVar2.getCredentials();
                if (!(credentials.mo10908a() == null || credentials.mo10907b() == null)) {
                    Log cVar = f11770d;
                    cVar.mo10792a("Loading credentials from " + dVar2.toString());
                    this.f11773c = dVar2;
                    return credentials;
                }
            } catch (Exception e) {
                Log cVar2 = f11770d;
                cVar2.mo10792a("Unable to load credentials from " + dVar2.toString() + ": " + e.getMessage());
            }
        }
        throw new AmazonClientException("Unable to load AWS credentials from any provider in the chain");
    }
}
