package com.amazonaws.services.p092s3;

import com.amazonaws.ResponseMetadata;
import java.util.Map;

/* renamed from: com.amazonaws.services.s3.S3ResponseMetadata */
/* loaded from: classes2.dex */
public class S3ResponseMetadata extends ResponseMetadata {

    /* renamed from: c */
    public static final String f8321c = "HOST_ID";

    /* renamed from: d */
    public static final String f8322d = "CLOUD_FRONT_ID";

    public S3ResponseMetadata(Map<String, String> map) {
        super(map);
    }

    public S3ResponseMetadata(ResponseMetadata responseMetadata) {
        super(responseMetadata);
    }

    /* renamed from: b */
    public String m63358b() {
        return this.f5931b.get(f8321c);
    }

    /* renamed from: c */
    public String m63357c() {
        return this.f5931b.get(f8322d);
    }
}
