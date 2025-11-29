package com.amazonaws.transform;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.util.json.AwsJsonReader;

/* loaded from: classes2.dex */
public class JsonUnmarshallerContext {

    /* renamed from: a */
    private final AwsJsonReader f9061a;

    /* renamed from: b */
    private final HttpResponse f9062b;

    public JsonUnmarshallerContext(AwsJsonReader awsJsonReader) {
        this(awsJsonReader, null);
    }

    public JsonUnmarshallerContext(AwsJsonReader awsJsonReader, HttpResponse httpResponse) {
        this.f9061a = awsJsonReader;
        this.f9062b = httpResponse;
    }

    /* renamed from: a */
    public AwsJsonReader m62088a() {
        return this.f9061a;
    }

    /* renamed from: a */
    public String m62087a(String str) {
        HttpResponse httpResponse = this.f9062b;
        if (httpResponse == null) {
            return null;
        }
        return httpResponse.m65963a().get(str);
    }

    /* renamed from: b */
    public HttpResponse m62086b() {
        return this.f9062b;
    }
}
