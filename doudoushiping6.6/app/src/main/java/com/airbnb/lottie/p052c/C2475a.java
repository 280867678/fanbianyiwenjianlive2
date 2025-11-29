package com.airbnb.lottie.p052c;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2564e;
import com.airbnb.lottie.model.p055a.C2568i;
import com.airbnb.lottie.p053d.C2520f;
import com.airbnb.lottie.p054e.C2523a;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.airbnb.lottie.c.a */
/* loaded from: classes2.dex */
public class C2475a {
    private C2475a() {
    }

    /* renamed from: a */
    public static C2564e m67648a(JsonReader jsonReader, C2535f fVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                arrayList.add(C2511x.m67582a(jsonReader, fVar));
            }
            jsonReader.endArray();
            C2506s.m67592a(arrayList);
        } else {
            arrayList.add(new C2523a(C2503q.m67603b(jsonReader, C2520f.m67533a())));
        }
        return new C2564e(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC2572m<PointF, PointF> m67647b(JsonReader jsonReader, C2535f fVar) throws IOException {
        jsonReader.beginObject();
        C2564e eVar = null;
        C2561b bVar = null;
        C2561b bVar2 = null;
        boolean z = false;
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 107) {
                if (hashCode != 120) {
                    if (hashCode == 121 && nextName.equals("y")) {
                        c = 2;
                    }
                } else if (nextName.equals("x")) {
                    c = 1;
                }
            } else if (nextName.equals("k")) {
                c = 0;
            }
            if (c == 0) {
                eVar = m67648a(jsonReader, fVar);
            } else if (c != 1) {
                if (c != 2) {
                    jsonReader.skipValue();
                } else if (jsonReader.peek() == JsonToken.STRING) {
                    jsonReader.skipValue();
                    z = true;
                } else {
                    bVar2 = C2490d.m67632a(jsonReader, fVar);
                }
            } else if (jsonReader.peek() == JsonToken.STRING) {
                jsonReader.skipValue();
                z = true;
            } else {
                bVar = C2490d.m67632a(jsonReader, fVar);
            }
        }
        jsonReader.endObject();
        if (z) {
            fVar.m67490a("Lottie doesn't support expressions.");
        }
        return eVar != null ? eVar : new C2568i(bVar, bVar2);
    }
}
