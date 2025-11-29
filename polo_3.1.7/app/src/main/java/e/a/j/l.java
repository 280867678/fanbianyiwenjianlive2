package e.a.j;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ClasspathPropertiesFileCredentialsProvider.java */
@Deprecated
/* loaded from: classes.dex */
public class l implements d {

    /* renamed from: b  reason: collision with root package name */
    public static String f7576b = "AwsCredentials.properties";

    /* renamed from: a  reason: collision with root package name */
    public final String f7577a;

    public l() {
        this(f7576b);
    }

    @Override // e.a.j.d
    public c getCredentials() {
        InputStream resourceAsStream = l.class.getResourceAsStream(this.f7577a);
        if (resourceAsStream != null) {
            try {
                return new q(resourceAsStream);
            } catch (IOException e2) {
                throw new AmazonClientException("Unable to load AWS credentials from the " + this.f7577a + " file on the classpath", e2);
            }
        } else {
            throw new AmazonClientException("Unable to load AWS credentials from the " + this.f7577a + " file on the classpath");
        }
    }

    public String toString() {
        return l.class.getSimpleName() + "(" + this.f7577a + ")";
    }

    public l(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Credentials file path cannot be null");
        } else if (!str.startsWith("/")) {
            this.f7577a = "/" + str;
        } else {
            this.f7577a = str;
        }
    }
}
