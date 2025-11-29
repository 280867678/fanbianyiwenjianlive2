package android.arch.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
public class AndroidViewModel extends AbstractC0051p {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private Application f41a;

    public AndroidViewModel(@AbstractC0208af Application application) {
        this.f41a = application;
    }

    @AbstractC0208af
    /* renamed from: a */
    public <T extends Application> T m72566a() {
        return (T) this.f41a;
    }
}
