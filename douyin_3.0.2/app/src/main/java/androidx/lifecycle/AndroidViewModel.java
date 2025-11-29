package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;

/* renamed from: androidx.lifecycle.a */
/* loaded from: classes.dex */
public class AndroidViewModel extends ViewModel {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private Application f5517a;

    public AndroidViewModel(@NonNull Application application) {
        this.f5517a = application;
    }

    @NonNull
    /* renamed from: b */
    public <T extends Application> T m33497b() {
        return (T) this.f5517a;
    }
}
