package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.AbstractC2579b;
import com.airbnb.lottie.model.content.C2587j;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.ag */
/* loaded from: classes2.dex */
public class C2482ag {
    private C2482ag() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2587j m67640a(JsonReader jsonReader, C2535f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 3371) {
                if (hashCode == 3519 && nextName.equals("nm")) {
                    c = 0;
                }
            } else if (nextName.equals("it")) {
                c = 1;
            }
            if (c == 0) {
                str = jsonReader.nextString();
            } else if (c != 1) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    AbstractC2579b a = C2494h.m67617a(jsonReader, fVar);
                    if (a != null) {
                        arrayList.add(a);
                    }
                }
                jsonReader.endArray();
            }
        }
        return new C2587j(str, arrayList);
    }
}
