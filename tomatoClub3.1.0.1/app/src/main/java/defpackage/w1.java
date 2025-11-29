package defpackage;

import android.util.JsonReader;
import java.io.IOException;

/* compiled from: FloatParser.java */
/* renamed from: w1  reason: default package */
/* loaded from: classes.dex */
public class w1 implements x2<Float> {
    public static final w1 a = new w1();

    private w1() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.x2
    public Float a(JsonReader jsonReader, float f) throws IOException {
        return Float.valueOf(d2.b(jsonReader) * f);
    }
}
