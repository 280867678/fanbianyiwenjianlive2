package defpackage;

import android.graphics.PointF;
import android.util.JsonReader;
import java.io.IOException;

/* compiled from: PathParser.java */
/* renamed from: l2  reason: default package */
/* loaded from: classes.dex */
public class l2 implements x2<PointF> {
    public static final l2 a = new l2();

    private l2() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.x2
    public PointF a(JsonReader jsonReader, float f) throws IOException {
        return d2.d(jsonReader, f);
    }
}
