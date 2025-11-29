package com.amazonaws.transform;

import com.amazonaws.util.json.AwsJsonReader;
import com.amazonaws.util.json.AwsJsonToken;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ListUnmarshaller<T> implements Unmarshaller<List<T>, JsonUnmarshallerContext> {

    /* renamed from: a */
    private final Unmarshaller<T, JsonUnmarshallerContext> f9064a;

    public ListUnmarshaller(Unmarshaller<T, JsonUnmarshallerContext> unmarshaller) {
        this.f9064a = unmarshaller;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public List<T> mo62018a(JsonUnmarshallerContext jsonUnmarshallerContext) throws Exception {
        AwsJsonReader a = jsonUnmarshallerContext.m62088a();
        if (a.mo61795i() == AwsJsonToken.VALUE_NULL) {
            a.mo61794j();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        a.mo61804a();
        while (a.mo61798f()) {
            arrayList.add(this.f9064a.mo62018a(jsonUnmarshallerContext));
        }
        a.mo61802b();
        return arrayList;
    }
}
