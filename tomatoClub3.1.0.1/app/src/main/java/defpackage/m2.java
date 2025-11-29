package defpackage;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* compiled from: PointFParser.java */
/* renamed from: m2  reason: default package */
/* loaded from: classes.dex */
public class m2 implements x2<PointF> {
    public static final m2 a = new m2();

    private m2() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.x2
    public PointF a(JsonReader jsonReader, float f) throws IOException {
        JsonToken peek = jsonReader.peek();
        if (peek == JsonToken.BEGIN_ARRAY) {
            return d2.d(jsonReader, f);
        }
        if (peek == JsonToken.BEGIN_OBJECT) {
            return d2.d(jsonReader, f);
        }
        if (peek == JsonToken.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.nextDouble()) * f, ((float) jsonReader.nextDouble()) * f);
            while (jsonReader.hasNext()) {
                jsonReader.skipValue();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + peek);
    }
}
