package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* compiled from: ScaleXYParser.java */
/* renamed from: q2  reason: default package */
/* loaded from: classes.dex */
public class q2 implements x2<h3> {
    public static final q2 a = new q2();

    private q2() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.x2
    public h3 a(JsonReader jsonReader, float f) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_ARRAY;
        if (z) {
            jsonReader.beginArray();
        }
        float nextDouble = (float) jsonReader.nextDouble();
        float nextDouble2 = (float) jsonReader.nextDouble();
        while (jsonReader.hasNext()) {
            jsonReader.skipValue();
        }
        if (z) {
            jsonReader.endArray();
        }
        return new h3((nextDouble / 100.0f) * f, (nextDouble2 / 100.0f) * f);
    }
}
