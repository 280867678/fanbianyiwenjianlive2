package okhttp3;

import java.io.IOException;
import okio.y;

/* compiled from: Call.java */
/* loaded from: classes2.dex */
public interface e extends Cloneable {

    /* compiled from: Call.java */
    /* loaded from: classes2.dex */
    public interface a {
        e a(b0 b0Var);
    }

    y a();

    void a(f fVar);

    d0 b() throws IOException;

    void cancel();

    e clone();

    boolean v();

    boolean w();

    b0 x();
}
