package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.C2588k;
import com.airbnb.lottie.model.p055a.C2567h;
import java.io.IOException;

/* renamed from: com.airbnb.lottie.c.ah */
/* loaded from: classes2.dex */
class C2483ah {
    private C2483ah() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2588k m67639a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        C2567h hVar = null;
        int i = 0;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 3432) {
                if (hashCode != 3519) {
                    if (hashCode == 104415 && nextName.equals("ind")) {
                        c = 1;
                    }
                } else if (nextName.equals("nm")) {
                    c = 0;
                }
            } else if (nextName.equals("ks")) {
                c = 2;
            }
            if (c == 0) {
                str = jsonReader.nextString();
            } else if (c == 1) {
                i = jsonReader.nextInt();
            } else if (c != 2) {
                jsonReader.skipValue();
            } else {
                hVar = C2490d.m67625e(jsonReader, fVar);
            }
        }
        return new C2588k(str, i, hVar);
    }
}
