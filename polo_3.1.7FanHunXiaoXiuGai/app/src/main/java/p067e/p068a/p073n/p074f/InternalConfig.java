package p067e.p068a.p073n.p074f;

import android.support.p001v4.app.NotificationCompat;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: e.a.n.f.c */
/* loaded from: classes.dex */
public class InternalConfig {

    /* renamed from: a */
    public final SignerConfig f11855a = m10798g();

    /* renamed from: c */
    public final Map<String, SignerConfig> f11857c = m10801d();

    /* renamed from: d */
    public final Map<String, SignerConfig> f11858d = m10799f();

    /* renamed from: b */
    public final Map<String, SignerConfig> f11856b = m10800e();

    /* renamed from: e */
    public final Map<String, HttpClientConfig> f11859e = m10802c();

    /* renamed from: f */
    public final List<HostRegexToRegionMapping> f11860f = m10803b();

    /* compiled from: InternalConfig.java */
    /* renamed from: e.a.n.f.c$a */
    /* loaded from: classes.dex */
    public static class C3920a {

        /* renamed from: a */
        public static final InternalConfig f11861a;

        static {
            try {
                f11861a = new InternalConfig();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new IllegalStateException("Fatal: Failed to load the internal config for AWS Android SDK", e2);
            }
        }

        /* renamed from: a */
        public static InternalConfig m10797a() {
            return f11861a;
        }
    }

    static {
        LogFactory.m21444a(InternalConfig.class);
    }

    /* renamed from: b */
    public static List<HostRegexToRegionMapping> m10803b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-external-1\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-fips-us-gov-west-1\\.amazonaws\\.com", "us-gov-west-1"));
        return arrayList;
    }

    /* renamed from: c */
    public static Map<String, HttpClientConfig> m10802c() {
        HashMap hashMap = new HashMap();
        hashMap.put("AmazonCloudWatchClient", new HttpClientConfig("monitoring"));
        hashMap.put("AmazonCloudWatchLogsClient", new HttpClientConfig("logs"));
        hashMap.put("AmazonCognitoIdentityClient", new HttpClientConfig("cognito-identity"));
        hashMap.put("AmazonCognitoIdentityProviderClient", new HttpClientConfig("cognito-idp"));
        hashMap.put("AmazonCognitoSyncClient", new HttpClientConfig("cognito-sync"));
        hashMap.put("AmazonComprehendClient", new HttpClientConfig("comprehend"));
        hashMap.put("AmazonConnectClient", new HttpClientConfig("connect"));
        hashMap.put("AmazonKinesisFirehoseClient", new HttpClientConfig("firehose"));
        hashMap.put("AWSKinesisVideoArchivedMediaClient", new HttpClientConfig("kinesisvideo"));
        hashMap.put("AWSKinesisVideoSignalingClient", new HttpClientConfig("kinesisvideo"));
        hashMap.put("AWSIotClient", new HttpClientConfig("execute-api"));
        hashMap.put("AmazonLexRuntimeClient", new HttpClientConfig("runtime.lex"));
        hashMap.put("AmazonPinpointClient", new HttpClientConfig("mobiletargeting"));
        hashMap.put("AmazonPinpointAnalyticsClient", new HttpClientConfig("mobileanalytics"));
        hashMap.put("AmazonSageMakerRuntimeClient", new HttpClientConfig("sagemaker"));
        hashMap.put("AmazonSimpleDBClient", new HttpClientConfig("sdb"));
        hashMap.put("AmazonSimpleEmailServiceClient", new HttpClientConfig(NotificationCompat.CATEGORY_EMAIL));
        hashMap.put("AWSSecurityTokenServiceClient", new HttpClientConfig("sts"));
        hashMap.put("AmazonTextractClient", new HttpClientConfig("textract"));
        hashMap.put("AmazonTranscribeClient", new HttpClientConfig("transcribe"));
        hashMap.put("AmazonTranslateClient", new HttpClientConfig("translate"));
        return hashMap;
    }

    /* renamed from: d */
    public static Map<String, SignerConfig> m10801d() {
        HashMap hashMap = new HashMap();
        hashMap.put("eu-central-1", new SignerConfig("AWS4SignerType"));
        hashMap.put("cn-north-1", new SignerConfig("AWS4SignerType"));
        return hashMap;
    }

    /* renamed from: e */
    public static Map<String, SignerConfig> m10800e() {
        HashMap hashMap = new HashMap();
        hashMap.put("s3/eu-central-1", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/cn-north-1", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/us-east-2", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/ca-central-1", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/ap-south-1", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/ap-northeast-2", new SignerConfig("AWSS3V4SignerType"));
        hashMap.put("s3/eu-west-2", new SignerConfig("AWSS3V4SignerType"));
        return hashMap;
    }

    /* renamed from: f */
    public static Map<String, SignerConfig> m10799f() {
        HashMap hashMap = new HashMap();
        hashMap.put("ec2", new SignerConfig("QueryStringSignerType"));
        hashMap.put(NotificationCompat.CATEGORY_EMAIL, new SignerConfig("AWS3SignerType"));
        hashMap.put("s3", new SignerConfig("S3SignerType"));
        hashMap.put("sdb", new SignerConfig("QueryStringSignerType"));
        hashMap.put("runtime.lex", new SignerConfig("AmazonLexV4Signer"));
        hashMap.put("polly", new SignerConfig("AmazonPollyCustomPresigner"));
        return hashMap;
    }

    /* renamed from: g */
    public static SignerConfig m10798g() {
        return new SignerConfig("AWS4SignerType");
    }

    /* renamed from: a */
    public HttpClientConfig m10805a(String str) {
        return this.f11859e.get(str);
    }

    /* renamed from: a */
    public SignerConfig m10804a(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                SignerConfig dVar = this.f11856b.get(str + "/" + str2);
                if (dVar != null) {
                    return dVar;
                }
                SignerConfig dVar2 = this.f11857c.get(str2);
                if (dVar2 != null) {
                    return dVar2;
                }
            }
            SignerConfig dVar3 = this.f11858d.get(str);
            return dVar3 == null ? this.f11855a : dVar3;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public List<HostRegexToRegionMapping> m10806a() {
        return Collections.unmodifiableList(this.f11860f);
    }
}
