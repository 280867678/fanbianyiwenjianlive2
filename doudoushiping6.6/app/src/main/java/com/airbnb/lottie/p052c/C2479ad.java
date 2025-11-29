package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.p054e.C2533k;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.ad */
/* loaded from: classes2.dex */
public class C2479ad implements AbstractC2486ak<C2533k> {

    /* renamed from: a */
    public static final C2479ad f4763a = new C2479ad();

    private C2479ad() {
    }

    /* renamed from: a */
    public C2533k mo67579b(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new C2533k((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
    }
}
