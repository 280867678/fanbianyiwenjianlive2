package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.p054e.C2523a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.c.s */
/* loaded from: classes2.dex */
class C2506s {
    private C2506s() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> List<C2523a<T>> m67593a(JsonReader jsonReader, C2535f fVar, float f, AbstractC2486ak<T> akVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.STRING) {
            fVar.m67490a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            if (nextName.hashCode() == 107 && nextName.equals("k")) {
                c = 0;
            }
            if (c != 0) {
                jsonReader.skipValue();
            } else if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                if (jsonReader.peek() == JsonToken.NUMBER) {
                    arrayList.add(C2505r.m67595a(jsonReader, fVar, f, akVar, false));
                } else {
                    while (jsonReader.hasNext()) {
                        arrayList.add(C2505r.m67595a(jsonReader, fVar, f, akVar, true));
                    }
                }
                jsonReader.endArray();
            } else {
                arrayList.add(C2505r.m67595a(jsonReader, fVar, f, akVar, false));
            }
        }
        jsonReader.endObject();
        m67592a(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static void m67592a(List<? extends C2523a<?>> list) {
        int i;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            i2++;
            list.get(i2).f4809e = Float.valueOf(list.get(i2).f4808d);
        }
        C2523a<?> aVar = list.get(i);
        if (aVar.f4805a == 0) {
            list.remove(aVar);
        }
    }
}
