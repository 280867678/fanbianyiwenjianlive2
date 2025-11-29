package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.C2590d;
import com.airbnb.lottie.model.content.C2587j;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.k */
/* loaded from: classes2.dex */
public class C2497k {
    private C2497k() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2590d m67614a(JsonReader jsonReader, C2535f fVar) throws IOException {
        char c;
        ArrayList arrayList = new ArrayList();
        jsonReader.beginObject();
        String str = null;
        double d = 0.0d;
        String str2 = null;
        double d2 = 0.0d;
        char c2 = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            switch (nextName.hashCode()) {
                case -1866931350:
                    if (nextName.equals("fFamily")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 119:
                    if (nextName.equals("w")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3173:
                    if (nextName.equals("ch")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3076010:
                    if (nextName.equals("data")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 3530753:
                    if (nextName.equals("size")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (nextName.equals(C6639b.f21512h)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                c2 = jsonReader.nextString().charAt(0);
            } else if (c == 1) {
                d = jsonReader.nextDouble();
            } else if (c == 2) {
                d2 = jsonReader.nextDouble();
            } else if (c == 3) {
                str = jsonReader.nextString();
            } else if (c == 4) {
                str2 = jsonReader.nextString();
            } else if (c != 5) {
                jsonReader.skipValue();
            } else {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    if ("shapes".equals(jsonReader.nextName())) {
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            arrayList.add((C2587j) C2494h.m67617a(jsonReader, fVar));
                        }
                        jsonReader.endArray();
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
            }
        }
        jsonReader.endObject();
        return new C2590d(arrayList, c2, d, d2, str, str2);
    }
}
