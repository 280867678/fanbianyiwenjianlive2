package e.a.n.f;

import android.support.v4.app.NotificationCompat;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: InternalConfig.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final d f7635a = g();

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, d> f7637c = d();

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, d> f7638d = f();

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, d> f7636b = e();

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, b> f7639e = c();

    /* renamed from: f  reason: collision with root package name */
    public final List<e.a.n.f.a> f7640f = b();

    /* compiled from: InternalConfig.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f7641a;

        static {
            try {
                f7641a = new c();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
                throw new IllegalStateException("Fatal: Failed to load the internal config for AWS Android SDK", e3);
            }
        }

        public static c a() {
            return f7641a;
        }
    }

    static {
        LogFactory.a(c.class);
    }

    public static List<e.a.n.f.a> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e.a.n.f.a("(.+\\.)?s3\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new e.a.n.f.a("(.+\\.)?s3-external-1\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new e.a.n.f.a("(.+\\.)?s3-fips-us-gov-west-1\\.amazonaws\\.com", "us-gov-west-1"));
        return arrayList;
    }

    public static Map<String, b> c() {
        HashMap hashMap = new HashMap();
        hashMap.put("AmazonCloudWatchClient", new b("monitoring"));
        hashMap.put("AmazonCloudWatchLogsClient", new b("logs"));
        hashMap.put("AmazonCognitoIdentityClient", new b("cognito-identity"));
        hashMap.put("AmazonCognitoIdentityProviderClient", new b("cognito-idp"));
        hashMap.put("AmazonCognitoSyncClient", new b("cognito-sync"));
        hashMap.put("AmazonComprehendClient", new b("comprehend"));
        hashMap.put("AmazonConnectClient", new b("connect"));
        hashMap.put("AmazonKinesisFirehoseClient", new b("firehose"));
        hashMap.put("AWSKinesisVideoArchivedMediaClient", new b("kinesisvideo"));
        hashMap.put("AWSKinesisVideoSignalingClient", new b("kinesisvideo"));
        hashMap.put("AWSIotClient", new b("execute-api"));
        hashMap.put("AmazonLexRuntimeClient", new b("runtime.lex"));
        hashMap.put("AmazonPinpointClient", new b("mobiletargeting"));
        hashMap.put("AmazonPinpointAnalyticsClient", new b("mobileanalytics"));
        hashMap.put("AmazonSageMakerRuntimeClient", new b("sagemaker"));
        hashMap.put("AmazonSimpleDBClient", new b("sdb"));
        hashMap.put("AmazonSimpleEmailServiceClient", new b(NotificationCompat.CATEGORY_EMAIL));
        hashMap.put("AWSSecurityTokenServiceClient", new b("sts"));
        hashMap.put("AmazonTextractClient", new b("textract"));
        hashMap.put("AmazonTranscribeClient", new b("transcribe"));
        hashMap.put("AmazonTranslateClient", new b("translate"));
        return hashMap;
    }

    public static Map<String, d> d() {
        HashMap hashMap = new HashMap();
        hashMap.put("eu-central-1", new d("AWS4SignerType"));
        hashMap.put("cn-north-1", new d("AWS4SignerType"));
        return hashMap;
    }

    public static Map<String, d> e() {
        HashMap hashMap = new HashMap();
        hashMap.put("s3/eu-central-1", new d("AWSS3V4SignerType"));
        hashMap.put("s3/cn-north-1", new d("AWSS3V4SignerType"));
        hashMap.put("s3/us-east-2", new d("AWSS3V4SignerType"));
        hashMap.put("s3/ca-central-1", new d("AWSS3V4SignerType"));
        hashMap.put("s3/ap-south-1", new d("AWSS3V4SignerType"));
        hashMap.put("s3/ap-northeast-2", new d("AWSS3V4SignerType"));
        hashMap.put("s3/eu-west-2", new d("AWSS3V4SignerType"));
        return hashMap;
    }

    public static Map<String, d> f() {
        HashMap hashMap = new HashMap();
        hashMap.put("ec2", new d("QueryStringSignerType"));
        hashMap.put(NotificationCompat.CATEGORY_EMAIL, new d("AWS3SignerType"));
        hashMap.put("s3", new d("S3SignerType"));
        hashMap.put("sdb", new d("QueryStringSignerType"));
        hashMap.put("runtime.lex", new d("AmazonLexV4Signer"));
        hashMap.put("polly", new d("AmazonPollyCustomPresigner"));
        return hashMap;
    }

    public static d g() {
        return new d("AWS4SignerType");
    }

    public b a(String str) {
        return this.f7639e.get(str);
    }

    public d a(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                d dVar = this.f7636b.get(str + "/" + str2);
                if (dVar != null) {
                    return dVar;
                }
                d dVar2 = this.f7637c.get(str2);
                if (dVar2 != null) {
                    return dVar2;
                }
            }
            d dVar3 = this.f7638d.get(str);
            return dVar3 == null ? this.f7635a : dVar3;
        }
        throw new IllegalArgumentException();
    }

    public List<e.a.n.f.a> a() {
        return Collections.unmodifiableList(this.f7640f);
    }
}
