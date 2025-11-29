package com.amazonaws.internal.config;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.ServiceAbbreviations;
import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InternalConfig {
    private static final String SERVICE_REGION_DELIMITOR = "/";
    private static final Log log = LogFactory.getLog(InternalConfig.class);
    private final SignerConfig defaultSignerConfig = getDefaultSigner();
    private final List<HostRegexToRegionMapping> hostRegexToRegionMappings = getDefaultHostRegexToRegionMappings();
    private final Map<String, HttpClientConfig> httpClients = getDefaultHttpClients();
    private final Map<String, SignerConfig> regionSigners = getDefaultRegionSigners();
    private final Map<String, SignerConfig> serviceRegionSigners = getDefaultServiceRegionSigners();
    private final Map<String, SignerConfig> serviceSigners = getDefaultServiceSigners();

    public static class Factory {
        private static final InternalConfig SINGELTON = new InternalConfig();

        static {
            try {
            } catch (RuntimeException e) {
                throw e;
            } catch (Throwable e2) {
                throw new IllegalStateException("Fatal: Failed to load the internal config for AWS Android SDK", e2);
            }
        }

        public static InternalConfig getInternalConfig() {
            return SINGELTON;
        }
    }

    InternalConfig() {
    }

    public SignerConfig getSignerConfig(String str) {
        return getSignerConfig(str, null);
    }

    public HttpClientConfig getHttpClientConfig(String str) {
        return (HttpClientConfig) this.httpClients.get(str);
    }

    public SignerConfig getSignerConfig(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append("/");
                stringBuilder.append(str2);
                SignerConfig signerConfig = (SignerConfig) this.serviceRegionSigners.get(stringBuilder.toString());
                if (signerConfig != null) {
                    return signerConfig;
                }
                SignerConfig signerConfig2 = (SignerConfig) this.regionSigners.get(str2);
                if (signerConfig2 != null) {
                    return signerConfig2;
                }
            }
            str = (SignerConfig) this.serviceSigners.get(str);
            if (str == null) {
                str = this.defaultSignerConfig;
            }
            return str;
        }
        throw new IllegalArgumentException();
    }

    public List<HostRegexToRegionMapping> getHostRegexToRegionMappings() {
        return Collections.unmodifiableList(this.hostRegexToRegionMappings);
    }

    private static Map<String, HttpClientConfig> getDefaultHttpClients() {
        Map<String, HttpClientConfig> hashMap = new HashMap();
        hashMap.put("AmazonCloudWatchClient", new HttpClientConfig(ServiceAbbreviations.CloudWatch));
        hashMap.put("AmazonCloudWatchLogsClient", new HttpClientConfig("logs"));
        hashMap.put("AmazonCognitoIdentityClient", new HttpClientConfig("cognito-identity"));
        hashMap.put("AmazonCognitoIdentityProviderClient", new HttpClientConfig("cognito-idp"));
        hashMap.put("AmazonCognitoSyncClient", new HttpClientConfig("cognito-sync"));
        hashMap.put("AmazonComprehendClient", new HttpClientConfig("comprehend"));
        hashMap.put("AmazonConnectClient", new HttpClientConfig("connect"));
        hashMap.put("AmazonKinesisFirehoseClient", new HttpClientConfig("firehose"));
        String str = "kinesisvideo";
        hashMap.put("AWSKinesisVideoArchivedMediaClient", new HttpClientConfig(str));
        hashMap.put("AWSKinesisVideoSignalingClient", new HttpClientConfig(str));
        hashMap.put("AWSIotClient", new HttpClientConfig("execute-api"));
        hashMap.put("AmazonLexRuntimeClient", new HttpClientConfig("runtime.lex"));
        hashMap.put("AmazonPinpointClient", new HttpClientConfig("mobiletargeting"));
        hashMap.put("AmazonPinpointAnalyticsClient", new HttpClientConfig("mobileanalytics"));
        hashMap.put("AmazonSageMakerRuntimeClient", new HttpClientConfig("sagemaker"));
        hashMap.put("AmazonSimpleDBClient", new HttpClientConfig(ServiceAbbreviations.SimpleDB));
        hashMap.put("AmazonSimpleEmailServiceClient", new HttpClientConfig("email"));
        hashMap.put("AWSSecurityTokenServiceClient", new HttpClientConfig(ServiceAbbreviations.STS));
        hashMap.put("AmazonTextractClient", new HttpClientConfig("textract"));
        hashMap.put("AmazonTranscribeClient", new HttpClientConfig("transcribe"));
        hashMap.put("AmazonTranslateClient", new HttpClientConfig("translate"));
        return hashMap;
    }

    private static Map<String, SignerConfig> getDefaultRegionSigners() {
        Map<String, SignerConfig> hashMap = new HashMap();
        String str = "AWS4SignerType";
        hashMap.put("eu-central-1", new SignerConfig(str));
        hashMap.put("cn-north-1", new SignerConfig(str));
        return hashMap;
    }

    private static Map<String, SignerConfig> getDefaultServiceRegionSigners() {
        Map<String, SignerConfig> hashMap = new HashMap();
        String str = "AWSS3V4SignerType";
        hashMap.put("s3/eu-central-1", new SignerConfig(str));
        hashMap.put("s3/cn-north-1", new SignerConfig(str));
        hashMap.put("s3/us-east-2", new SignerConfig(str));
        hashMap.put("s3/ca-central-1", new SignerConfig(str));
        hashMap.put("s3/ap-south-1", new SignerConfig(str));
        hashMap.put("s3/ap-northeast-2", new SignerConfig(str));
        hashMap.put("s3/eu-west-2", new SignerConfig(str));
        return hashMap;
    }

    private static Map<String, SignerConfig> getDefaultServiceSigners() {
        Map<String, SignerConfig> hashMap = new HashMap();
        String str = "QueryStringSignerType";
        hashMap.put(ServiceAbbreviations.EC2, new SignerConfig(str));
        hashMap.put("email", new SignerConfig("AWS3SignerType"));
        hashMap.put("s3", new SignerConfig("S3SignerType"));
        hashMap.put(ServiceAbbreviations.SimpleDB, new SignerConfig(str));
        hashMap.put("runtime.lex", new SignerConfig("AmazonLexV4Signer"));
        hashMap.put("polly", new SignerConfig("AmazonPollyCustomPresigner"));
        return hashMap;
    }

    private static SignerConfig getDefaultSigner() {
        return new SignerConfig("AWS4SignerType");
    }

    private static List<HostRegexToRegionMapping> getDefaultHostRegexToRegionMappings() {
        List<HostRegexToRegionMapping> arrayList = new ArrayList();
        String str = "us-east-1";
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3\\.amazonaws\\.com", str));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-external-1\\.amazonaws\\.com", str));
        arrayList.add(new HostRegexToRegionMapping("(.+\\.)?s3-fips-us-gov-west-1\\.amazonaws\\.com", "us-gov-west-1"));
        return arrayList;
    }

    void dump() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("defaultSignerConfig: ");
        stringBuilder.append(this.defaultSignerConfig);
        String str = IOUtils.LINE_SEPARATOR_UNIX;
        stringBuilder.append(str);
        stringBuilder.append("serviceRegionSigners: ");
        stringBuilder.append(this.serviceRegionSigners);
        stringBuilder.append(str);
        stringBuilder.append("regionSigners: ");
        stringBuilder.append(this.regionSigners);
        stringBuilder.append(str);
        stringBuilder.append("serviceSigners: ");
        stringBuilder.append(this.serviceSigners);
        stringBuilder.append(str);
        stringBuilder.append("hostRegexToRegionMappings: ");
        stringBuilder.append(this.hostRegexToRegionMappings);
        log.debug(stringBuilder.toString());
    }
}
