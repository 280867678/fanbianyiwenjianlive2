package com.airbnb.lottie.p052c;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.airbnb.lottie.model.C2559a;
import com.airbnb.lottie.model.content.C2585h;
import com.airbnb.lottie.p053d.C2519e;
import com.one.cucumber.constants.C8899c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.airbnb.lottie.c.ae */
/* loaded from: classes2.dex */
public class C2480ae implements AbstractC2486ak<C2585h> {

    /* renamed from: a */
    public static final C2480ae f4764a = new C2480ae();

    private C2480ae() {
    }

    /* renamed from: a */
    public C2585h mo67579b(JsonReader jsonReader, float f) throws IOException {
        if (jsonReader.peek() == JsonToken.BEGIN_ARRAY) {
            jsonReader.beginArray();
        }
        jsonReader.beginObject();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 99) {
                if (hashCode != 105) {
                    if (hashCode != 111) {
                        if (hashCode == 118 && nextName.equals("v")) {
                            c = 1;
                        }
                    } else if (nextName.equals("o")) {
                        c = 3;
                    }
                } else if (nextName.equals("i")) {
                    c = 2;
                }
            } else if (nextName.equals(C8899c.C8901b.f28958c)) {
                c = 0;
            }
            if (c == 0) {
                z = jsonReader.nextBoolean();
            } else if (c == 1) {
                list = C2503q.m67605a(jsonReader, f);
            } else if (c == 2) {
                list2 = C2503q.m67605a(jsonReader, f);
            } else if (c == 3) {
                list3 = C2503q.m67605a(jsonReader, f);
            }
        }
        jsonReader.endObject();
        if (jsonReader.peek() == JsonToken.END_ARRAY) {
            jsonReader.endArray();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty()) {
            return new C2585h(new PointF(), false, Collections.emptyList());
        } else {
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = list.get(i);
                int i2 = i - 1;
                arrayList.add(new C2559a(C2519e.m67539a(list.get(i2), list3.get(i2)), C2519e.m67539a(pointF2, list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = list.get(0);
                int i3 = size - 1;
                arrayList.add(new C2559a(C2519e.m67539a(list.get(i3), list3.get(i3)), C2519e.m67539a(pointF3, list2.get(0)), pointF3));
            }
            return new C2585h(pointF, z, arrayList);
        }
    }
}
