package defpackage;

import android.util.JsonReader;
import java.io.IOException;

/* compiled from: IntegerParser.java */
/* renamed from: c2  reason: default package */
/* loaded from: classes.dex */
public class c2 implements x2<Integer> {
    public static final c2 a = new c2();

    private c2() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.x2
    public Integer a(JsonReader jsonReader, float f) throws IOException {
        return Integer.valueOf(Math.round(d2.b(jsonReader) * f));
    }
}
