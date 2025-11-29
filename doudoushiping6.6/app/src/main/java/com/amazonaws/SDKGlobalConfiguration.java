package com.amazonaws;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class SDKGlobalConfiguration {

    /* renamed from: a */
    public static final String f5932a = "com.amazonaws.sdk.disableCertChecking";

    /* renamed from: b */
    public static final String f5933b = "com.amazonaws.sdk.enableDefaultMetrics";

    /* renamed from: c */
    public static final String f5934c = "aws.accessKeyId";

    /* renamed from: d */
    public static final String f5935d = "aws.secretKey";

    /* renamed from: e */
    public static final String f5936e = "com.amazonaws.sdk.ec2MetadataServiceEndpointOverride";
    @Deprecated

    /* renamed from: f */
    public static final String f5937f = "com.amazonaws.regions.RegionUtils.fileOverride";

    /* renamed from: g */
    public static final String f5938g = "com.amazonaws.regions.RegionUtils.disableRemote";

    /* renamed from: h */
    public static final String f5939h = "com.amazonaws.sdk.s3.defaultStreamBufferSize";
    @Deprecated

    /* renamed from: i */
    public static final String f5940i = "com.amazonaws.sdk.enableRuntimeProfiling";

    /* renamed from: j */
    public static final String f5941j = "AWS_ACCESS_KEY_ID";

    /* renamed from: k */
    public static final String f5942k = "AWS_ACCESS_KEY";

    /* renamed from: l */
    public static final String f5943l = "AWS_SECRET_KEY";

    /* renamed from: m */
    public static final String f5944m = "AWS_SECRET_ACCESS_KEY";

    /* renamed from: n */
    public static final String f5945n = "AWS_SESSION_TOKEN";

    /* renamed from: o */
    private static final AtomicInteger f5946o = new AtomicInteger(0);

    /* renamed from: a */
    public static void m66302a(int i) {
        f5946o.set(i);
    }

    /* renamed from: a */
    public static int m66303a() {
        return f5946o.get();
    }
}
