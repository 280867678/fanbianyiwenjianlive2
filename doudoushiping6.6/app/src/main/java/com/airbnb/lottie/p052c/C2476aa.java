package com.airbnb.lottie.p052c;

import android.graphics.PointF;
import android.util.JsonReader;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.model.p055a.AbstractC2572m;
import com.airbnb.lottie.model.p055a.C2561b;
import com.umeng.commonsdk.proguard.C16041ao;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.airbnb.lottie.c.aa */
/* loaded from: classes2.dex */
public class C2476aa {
    private C2476aa() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PolystarShape m67646a(JsonReader jsonReader, C2535f fVar) throws IOException {
        String str = null;
        PolystarShape.Type type = null;
        C2561b bVar = null;
        AbstractC2572m<PointF, PointF> mVar = null;
        C2561b bVar2 = null;
        C2561b bVar3 = null;
        C2561b bVar4 = null;
        C2561b bVar5 = null;
        C2561b bVar6 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            char c = 65535;
            int hashCode = nextName.hashCode();
            if (hashCode != 112) {
                if (hashCode != 114) {
                    if (hashCode != 3519) {
                        if (hashCode != 3588) {
                            if (hashCode != 3686) {
                                if (hashCode != 3369) {
                                    if (hashCode != 3370) {
                                        if (hashCode != 3555) {
                                            if (hashCode == 3556 && nextName.equals("os")) {
                                                c = 6;
                                            }
                                        } else if (nextName.equals("or")) {
                                            c = 5;
                                        }
                                    } else if (nextName.equals(C16041ao.f49850ac)) {
                                        c = '\b';
                                    }
                                } else if (nextName.equals("ir")) {
                                    c = 7;
                                }
                            } else if (nextName.equals("sy")) {
                                c = 1;
                            }
                        } else if (nextName.equals("pt")) {
                            c = 2;
                        }
                    } else if (nextName.equals("nm")) {
                        c = 0;
                    }
                } else if (nextName.equals("r")) {
                    c = 4;
                }
            } else if (nextName.equals("p")) {
                c = 3;
            }
            switch (c) {
                case 0:
                    str = jsonReader.nextString();
                    break;
                case 1:
                    type = PolystarShape.Type.forValue(jsonReader.nextInt());
                    break;
                case 2:
                    bVar = C2490d.m67629a(jsonReader, fVar, false);
                    break;
                case 3:
                    mVar = C2475a.m67647b(jsonReader, fVar);
                    break;
                case 4:
                    bVar2 = C2490d.m67629a(jsonReader, fVar, false);
                    break;
                case 5:
                    bVar4 = C2490d.m67632a(jsonReader, fVar);
                    break;
                case 6:
                    bVar6 = C2490d.m67629a(jsonReader, fVar, false);
                    break;
                case 7:
                    bVar3 = C2490d.m67632a(jsonReader, fVar);
                    break;
                case '\b':
                    bVar5 = C2490d.m67629a(jsonReader, fVar, false);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new PolystarShape(str, type, bVar, mVar, bVar2, bVar3, bVar4, bVar5, bVar6);
    }
}
