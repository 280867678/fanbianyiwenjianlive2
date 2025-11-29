package com.amazonaws.internal.config;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.ServiceAbbreviations;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class InternalConfig {

    /* renamed from: a */
    private static final Log f6361a = LogFactory.m65837a(InternalConfig.class);

    /* renamed from: b */
    private static final String f6362b = "/";

    /* renamed from: c */
    private final SignerConfig f6363c = m65884g();

    /* renamed from: e */
    private final Map<String, SignerConfig> f6365e = m65887d();

    /* renamed from: f */
    private final Map<String, SignerConfig> f6366f = m65885f();

    /* renamed from: d */
    private final Map<String, SignerConfig> f6364d = m65886e();

    /* renamed from: g */
    private final Map<String, HttpClientConfig> f6367g = m65888c();

    /* renamed from: h */
    private final List<HostRegexToRegionMapping> f6368h = m65883h();

    InternalConfig() {
    }

    /* renamed from: a */
    public SignerConfig m65892a(String str) {
        return m65891a(str, null);
    }

    /* renamed from: b */
    public HttpClientConfig m65889b(String str) {
        return this.f6367g.get(str);
    }

    /* renamed from: a */
    public SignerConfig m65891a(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                SignerConfig signerConfig = this.f6364d.get(str + "/" + str2);
                if (signerConfig != null) {
                    return signerConfig;
                }
                SignerConfig signerConfig2 = this.f6365e.get(str2);
                if (signerConfig2 != null) {
                    return signerConfig2;
                }
            }
            SignerConfig signerConfig3 = this.f6366f.get(str);
            return signerConfig3 == null ? this.f6363c : signerConfig3;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public List<HostRegexToRegionMapping> m65893a() {
        return Collections.unmodifiableList(this.f6368h);
    }

    /* renamed from: c */
    private static Map<String, HttpClientConfig> m65888c() {
        HashMap hashMap = new HashMap();
        hashMap.put("AmazonCloudWatchClient", new HttpClientConfig(ServiceAbbreviations.f7759d));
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
        hashMap.put("AmazonSimpleDBClient", new HttpClientConfig(ServiceAbbreviations.f7767l));
        hashMap.put("AmazonSimpleEmailServiceClient", new HttpClientConfig("email"));
        hashMap.put("AWSSecurityTokenServiceClient", new HttpClientConfig(ServiceAbbreviations.f7775t));
        hashMap.put("AmazonTextractClient", new HttpClientConfig("textract"));
        hashMap.put("AmazonTranscribeClient", new HttpClientConfig("transcribe"));
        hashMap.put("AmazonTranslateClient", new HttpClientConfig("translate"));
        return hashMap;
    }

    /* renamed from: d */
    private static Map<String, SignerConfig> m65887d() {
        HashMap hashMap = new HashMap();
        hashMap.put("eu-central-1", new SignerConfig("AWS4SignerType"));
        hashMap.put("cn-north-1", new SignerConfig("AWS4SignerType"));
        return hashMap;
    }

    /* renamed from: e */
    private static Map<String, SignerConfig> m65886e() {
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
    private static Map<String, SignerConfig> m65885f() {
        HashMap hashMap = new HashMap();
        hashMap.put(ServiceAbbreviations.f7761f, new SignerConfig("QueryStringSignerType"));
        hashMap.put("email", new SignerConfig("AWS3SignerType"));
        hashMap.put("s3", new SignerConfig("S3SignerType"));
        hashMap.put(ServiceAbbreviations.f7767l, new SignerConfig("QueryStringSignerType"));
        hashMap.put("runtime.lex", new SignerConfig("AmazonLexV4Signer"));
        hashMap.put("polly", new SignerConfig("AmazonPollyCustomPresigner"));
        return hashMap;
    }

    /* renamed from: g */
    private static SignerConfig m65884g() {
        return new SignerConfig("AWS4SignerType");
    }

    /* renamed from: h */
    private static List<HostRegexToRegionMapping> m65883h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-external-1\\.amazonaws\\.com", "us-east-1"));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-fips-us-gov-west-1\\.amazonaws\\.com", "us-gov-west-1"));
        return arrayList;
    }

    /* renamed from: b */
    void m65890b() {
        f6361a.mo65850b("defaultSignerConfig: " + this.f6363c + "\nserviceRegionSigners: " + this.f6364d + "\nregionSigners: " + this.f6365e + "\nserviceSigners: " + this.f6366f + "\nhostRegexToRegionMappings: " + this.f6368h);
    }

    /* loaded from: classes2.dex */
    public static class Factory {

        /* renamed from: a */
        private static final InternalConfig f6369a;

        static {
            try {
                f6369a = new InternalConfig();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                throw new IllegalStateException("Fatal: Failed to load the internal config for AWS Android SDK", e2);
            }
        }

        /* renamed from: a */
        public static InternalConfig m65882a() {
            return f6369a;
        }
    }
}
