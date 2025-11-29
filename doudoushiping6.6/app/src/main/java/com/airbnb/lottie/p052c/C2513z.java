package com.airbnb.lottie.p052c;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.z */
/* loaded from: classes2.dex */
public class C2513z implements AbstractC2486ak<PointF> {

    /* renamed from: a */
    public static final C2513z f4776a = new C2513z();

    private C2513z() {
    }

    /* renamed from: a */
    public PointF mo67579b(JsonReader jsonReader, float f) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.BEGIN_ARRAY) {
            return C2503q.m67603b(jsonReader, f);
        }
        if (peek == JsonToken.BEGIN_OBJECT) {
            return C2503q.m67603b(jsonReader, f);
        }
        if (peek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + peek);
    }
}
