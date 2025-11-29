package okhttp3;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface Call extends Cloneable {

    /* loaded from: classes3.dex */
    public interface Factory {
        /* renamed from: a */
        Call mo3211a(Request request);
    }

    /* renamed from: C */
    boolean mo3178C();

    /* renamed from: a */
    void mo3176a(Callback callback);

    void cancel();

    Response execute() throws IOException;

    /* renamed from: y */
    Request mo3171y();
}
