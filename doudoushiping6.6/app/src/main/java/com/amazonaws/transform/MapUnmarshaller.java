package com.amazonaws.transform;

import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.AwsJsonToken;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class MapUnmarshaller<V> implements Unmarshaller<Map<String, V>, JsonUnmarshallerContext> {

    /* renamed from: a */
    private final Unmarshaller<V, JsonUnmarshallerContext> f9067a;

    public MapUnmarshaller(Unmarshaller<V, JsonUnmarshallerContext> unmarshaller) {
        this.f9067a = unmarshaller;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Map<String, V> mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (a.mo61795i() == AwsJsonToken.VALUE_NULL) {
            a.mo61794j();
            return null;
        }
        HashMap hashMap = new HashMap();
        a.mo61801c();
        while (a.mo61798f()) {
            hashMap.put(a.mo61797g(), this.f9067a.mo62018a(jsonUnmarshallerContext));
        }
        a.mo61800d();
        return hashMap;
    }
}
