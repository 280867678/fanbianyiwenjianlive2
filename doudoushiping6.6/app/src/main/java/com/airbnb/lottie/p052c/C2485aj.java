package com.airbnb.lottie.p052c;

import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.p055a.C2561b;
import com.one.cucumber.constants.C8899c;
import com.umeng.commonsdk.proguard.C16041ao;
import java.io.IOException;
import org.fourthline.cling.support.messagebox.parser.MessageElement;

/* renamed from: com.airbnb.lottie.c.aj */
/* loaded from: classes2.dex */
class C2485aj {
    private C2485aj() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ShapeTrimPath m67637a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        ShapeTrimPath.Type type = null;
        C2561b bVar = null;
        C2561b bVar2 = null;
        C2561b bVar3 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 101) {
                if (hashCode != 109) {
                    if (hashCode != 111) {
                        if (hashCode != 115) {
                            if (hashCode == 3519 && nextName.equals("nm")) {
                                c = 3;
                            }
                        } else if (nextName.equals(C16041ao.f49863ap)) {
                            c = 0;
                        }
                    } else if (nextName.equals("o")) {
                        c = 2;
                    }
                } else if (nextName.equals(MessageElement.XPATH_PREFIX)) {
                    c = 4;
                }
            } else if (nextName.equals(C8899c.C8901b.f28960e)) {
                c = 1;
            }
            if (c == 0) {
                bVar = C2490d.m67629a(jsonReader, fVar, false);
            } else if (c == 1) {
                bVar2 = C2490d.m67629a(jsonReader, fVar, false);
            } else if (c == 2) {
                bVar3 = C2490d.m67629a(jsonReader, fVar, false);
            } else if (c == 3) {
                str = jsonReader.nextString();
            } else if (c != 4) {
                jsonReader.skipValue();
            } else {
                type = ShapeTrimPath.Type.forId(jsonReader.nextInt());
            }
        }
        return new ShapeTrimPath(str, type, bVar, bVar2, bVar3);
    }
}
