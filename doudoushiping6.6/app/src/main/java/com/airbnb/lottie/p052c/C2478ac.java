package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.C2584g;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2571l;
import com.one.cucumber.constants.C8899c;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.ac */
/* loaded from: classes2.dex */
public class C2478ac {
    private C2478ac() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2584g m67644a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        C2561b bVar = null;
        C2561b bVar2 = null;
        C2571l lVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 99) {
                if (hashCode != 111) {
                    if (hashCode != 3519) {
                        if (hashCode == 3710 && nextName.equals("tr")) {
                            c = 3;
                        }
                    } else if (nextName.equals("nm")) {
                        c = 0;
                    }
                } else if (nextName.equals("o")) {
                    c = 2;
                }
            } else if (nextName.equals(C8899c.C8901b.f28958c)) {
                c = 1;
            }
            if (c == 0) {
                str = jsonReader.nextString();
            } else if (c == 1) {
                bVar = C2490d.m67629a(jsonReader, fVar, false);
            } else if (c == 2) {
                bVar2 = C2490d.m67629a(jsonReader, fVar, false);
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                lVar = C2489c.m67634a(jsonReader, fVar);
            }
        }
        return new C2584g(str, bVar, bVar2, lVar);
    }
}
