package retrofit2;

import java.io.IOException;
import okhttp3.Request;

/* loaded from: classes3.dex */
public interface Call<T> extends Cloneable {
    /* renamed from: C */
    boolean mo235C();

    /* renamed from: a */
    void mo232a(Callback<T> callback);

    void cancel();

    Call<T> clone();

    Response<T> execute() throws IOException;

    /* renamed from: y */
    Request mo230y();
}
