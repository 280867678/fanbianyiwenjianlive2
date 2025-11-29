package com.amazonaws.mobileconnectors.p091s3.transferutility;

import com.amazonaws.services.p092s3.AmazonS3;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.S3ClientReference */
/* loaded from: classes2.dex */
class S3ClientReference {

    /* renamed from: a */
    private static Map<Integer, AmazonS3> f7523a = new ConcurrentHashMap();

    S3ClientReference() {
    }

    /* renamed from: a */
    public static void m64769a(Integer num, AmazonS3 amazonS3) {
        f7523a.put(num, amazonS3);
    }

    /* renamed from: a */
    public static AmazonS3 m64770a(Integer num) {
        return f7523a.get(num);
    }

    /* renamed from: b */
    public static void m64768b(Integer num) {
        f7523a.remove(num);
    }

    /* renamed from: a */
    public static void m64771a() {
        f7523a.clear();
    }
}
