package p067e.p068a.p069j;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* renamed from: e.a.j.l */
/* loaded from: classes.dex */
public class ClasspathPropertiesFileCredentialsProvider implements AWSCredentialsProvider {

    /* renamed from: b */
    public static String f11796b = "AwsCredentials.properties";

    /* renamed from: a */
    public final String f11797a;

    public ClasspathPropertiesFileCredentialsProvider() {
        this(f11796b);
    }

    @Override // p067e.p068a.p069j.AWSCredentialsProvider
    public AWSCredentials getCredentials() {
        InputStream resourceAsStream = ClasspathPropertiesFileCredentialsProvider.class.getResourceAsStream(this.f11797a);
        if (resourceAsStream != null) {
            try {
                return new PropertiesCredentials(resourceAsStream);
            } catch (IOException e) {
                throw new AmazonClientException("Unable to load AWS credentials from the " + this.f11797a + " file on the classpath", e);
            }
        } else {
            throw new AmazonClientException("Unable to load AWS credentials from the " + this.f11797a + " file on the classpath");
        }
    }

    public String toString() {
        return ClasspathPropertiesFileCredentialsProvider.class.getSimpleName() + "(" + this.f11797a + ")";
    }

    public ClasspathPropertiesFileCredentialsProvider(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Credentials file path cannot be null");
        } else if (!str.startsWith("/")) {
            this.f11797a = "/" + str;
        } else {
            this.f11797a = str;
        }
    }
}
