package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.p048a.p050b.C2460h;
import com.airbnb.lottie.p053d.C2520f;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.x */
/* loaded from: classes2.dex */
class C2511x {
    private C2511x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2460h m67582a(JsonReader jsonReader, C2535f fVar) throws IOException {
        return new C2460h(fVar, C2505r.m67595a(jsonReader, fVar, C2520f.m67533a(), C2512y.f4775a, jsonReader.peek() == JsonToken.BEGIN_OBJECT));
    }
}
