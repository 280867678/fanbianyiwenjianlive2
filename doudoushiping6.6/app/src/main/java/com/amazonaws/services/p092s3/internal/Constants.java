package com.amazonaws.services.p092s3.internal;

import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p092s3.AmazonS3Client;
import com.amazonaws.services.p092s3.model.SSEAlgorithm;

/* renamed from: com.amazonaws.services.s3.internal.Constants */
/* loaded from: classes2.dex */
public class Constants {

    /* renamed from: a */
    public static final String f8348a = "s3";

    /* renamed from: b */
    public static final String f8349b = "s3.amazonaws.com";

    /* renamed from: c */
    public static final String f8350c = "s3-external-1.amazonaws.com";

    /* renamed from: d */
    public static final String f8351d = "s3-accelerate.amazonaws.com";

    /* renamed from: e */
    public static final String f8352e = "s3-accelerate.dualstack.amazonaws.com";

    /* renamed from: f */
    public static final String f8353f = "DangerouslyConnectToHTTPEndpointForTesting";

    /* renamed from: g */
    public static final String f8354g = "http://10.0.2.2:20005";

    /* renamed from: h */
    public static final String f8355h = "dualstack";

    /* renamed from: i */
    public static final String f8356i = "Amazon S3";

    /* renamed from: j */
    public static final String f8357j = "UTF-8";

    /* renamed from: k */
    public static final String f8358k = "url";

    /* renamed from: l */
    public static final String f8359l = "HmacSHA1";

    /* renamed from: m */
    public static final String f8360m = "http://s3.amazonaws.com/doc/2006-03-01/";

    /* renamed from: n */
    public static final String f8361n = "null";

    /* renamed from: o */
    public static final int f8362o = 412;

    /* renamed from: p */
    public static final int f8363p = 1024;

    /* renamed from: q */
    public static final int f8364q = 1048576;

    /* renamed from: r */
    public static final long f8365r = 1073741824;

    /* renamed from: s */
    public static final int f8366s = 10000;

    /* renamed from: t */
    public static final int f8367t = 131073;

    /* renamed from: u */
    public static final int f8368u = 404;

    /* renamed from: v */
    public static final int f8369v = 403;

    /* renamed from: w */
    public static final int f8370w = 301;

    /* renamed from: x */
    public static final String f8371x = "requester";

    /* renamed from: z */
    private static Log f8373z = LogFactory.m65837a(AmazonS3Client.class);

    /* renamed from: y */
    public static final String f8372y = SSEAlgorithm.KMS.getAlgorithm();

    @Deprecated
    /* renamed from: a */
    public static int m63329a() {
        String property = System.getProperty(SDKGlobalConfiguration.f5939h);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (Exception unused) {
                Log log = f8373z;
                log.mo65844d("Unable to parse buffer size override from value: " + property);
            }
        }
        return 131073;
    }

    /* renamed from: b */
    public static Integer m63328b() {
        String property = System.getProperty(SDKGlobalConfiguration.f5939h);
        if (property == null) {
            return null;
        }
        try {
            return Integer.valueOf(property);
        } catch (Exception unused) {
            Log log = f8373z;
            log.mo65844d("Unable to parse buffer size override from value: " + property);
            return null;
        }
    }
}
