package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.p055a.C2560a;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2570k;
import com.one.cucumber.constants.C8911g;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.b */
/* loaded from: classes2.dex */
public class C2488b {
    private C2488b() {
    }

    /* renamed from: a */
    public static C2570k m67636a(JsonReader jsonReader, C2535f fVar) throws IOException {
        jsonReader.beginObject();
        C2570k kVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            if (nextName.hashCode() == 97 && nextName.equals("a")) {
                c = 0;
            }
            if (c != 0) {
                jsonReader.skipValue();
            } else {
                kVar = m67635b(jsonReader, fVar);
            }
        }
        jsonReader.endObject();
        return kVar == null ? new C2570k(null, null, null, null) : kVar;
    }

    /* renamed from: b */
    private static C2570k m67635b(JsonReader jsonReader, C2535f fVar) throws IOException {
        jsonReader.beginObject();
        C2560a aVar = null;
        C2560a aVar2 = null;
        C2561b bVar = null;
        C2561b bVar2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 116) {
                if (hashCode != 3261) {
                    if (hashCode != 3664) {
                        if (hashCode == 3684 && nextName.equals("sw")) {
                            c = 2;
                        }
                    } else if (nextName.equals(C8911g.f29079o)) {
                        c = 1;
                    }
                } else if (nextName.equals("fc")) {
                    c = 0;
                }
            } else if (nextName.equals("t")) {
                c = 3;
            }
            if (c == 0) {
                aVar = C2490d.m67623g(jsonReader, fVar);
            } else if (c == 1) {
                aVar2 = C2490d.m67623g(jsonReader, fVar);
            } else if (c == 2) {
                bVar = C2490d.m67632a(jsonReader, fVar);
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                bVar2 = C2490d.m67632a(jsonReader, fVar);
            }
        }
        jsonReader.endObject();
        return new C2570k(aVar, aVar2, bVar, bVar2);
    }
}
