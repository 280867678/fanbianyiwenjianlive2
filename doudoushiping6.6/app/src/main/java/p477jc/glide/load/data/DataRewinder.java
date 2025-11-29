package p477jc.glide.load.data;

import android.support.annotation.AbstractC0208af;
import java.io.IOException;

/* renamed from: jc.glide.load.data.DataRewinder */
/* loaded from: classes.dex */
public interface DataRewinder<T> {

    /* renamed from: jc.glide.load.data.DataRewinder$Factory */
    /* loaded from: classes.dex */
    public interface Factory<T> {
        @AbstractC0208af
        DataRewinder<T> build(@AbstractC0208af T t);

        @AbstractC0208af
        Class<T> getDataClass();
    }

    void cleanup();

    @AbstractC0208af
    T rewindAndGet() throws IOException;
}
