package com.airbnb.lottie.p052c;

import android.graphics.Path;
import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.C2586i;
import com.airbnb.lottie.model.p055a.C2560a;
import com.airbnb.lottie.model.p055a.C2563d;
import com.one.cucumber.constants.C8899c;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.af */
/* loaded from: classes2.dex */
public class C2481af {
    private C2481af() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2586i m67641a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        C2560a aVar = null;
        C2563d dVar = null;
        int i = 1;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != -396065730) {
                if (hashCode != 99) {
                    if (hashCode != 111) {
                        if (hashCode != 114) {
                            if (hashCode == 3519 && nextName.equals("nm")) {
                                c = 0;
                            }
                        } else if (nextName.equals("r")) {
                            c = 4;
                        }
                    } else if (nextName.equals("o")) {
                        c = 2;
                    }
                } else if (nextName.equals(C8899c.C8901b.f28958c)) {
                    c = 1;
                }
            } else if (nextName.equals("fillEnabled")) {
                c = 3;
            }
            if (c == 0) {
                str = jsonReader.nextString();
            } else if (c == 1) {
                aVar = C2490d.m67623g(jsonReader, fVar);
            } else if (c == 2) {
                dVar = C2490d.m67628b(jsonReader, fVar);
            } else if (c == 3) {
                z = jsonReader.nextBoolean();
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                i = jsonReader.nextInt();
            }
        }
        return new C2586i(str, z, i == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVar, dVar);
    }
}
