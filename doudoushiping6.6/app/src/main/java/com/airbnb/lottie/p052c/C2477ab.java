package com.airbnb.lottie.p052c;

import android.graphics.PointF;
import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.C2583f;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2561b;
import com.airbnb.lottie.model.p055a.C2565f;
import com.umeng.commonsdk.proguard.C16041ao;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.ab */
/* loaded from: classes2.dex */
public class C2477ab {
    private C2477ab() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2583f m67645a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        AbstractC2572m<PointF, PointF> mVar = null;
        C2565f fVar2 = null;
        C2561b bVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 112) {
                if (hashCode != 3519) {
                    if (hashCode != 114) {
                        if (hashCode == 115 && nextName.equals(C16041ao.f49863ap)) {
                            c = 2;
                        }
                    } else if (nextName.equals("r")) {
                        c = 3;
                    }
                } else if (nextName.equals("nm")) {
                    c = 0;
                }
            } else if (nextName.equals("p")) {
                c = 1;
            }
            if (c == 0) {
                str = jsonReader.nextString();
            } else if (c == 1) {
                mVar = C2475a.m67647b(jsonReader, fVar);
            } else if (c == 2) {
                fVar2 = C2490d.m67627c(jsonReader, fVar);
            } else if (c != 3) {
                jsonReader.skipValue();
            } else {
                bVar = C2490d.m67632a(jsonReader, fVar);
            }
        }
        return new C2583f(str, mVar, fVar2, bVar);
    }
}
