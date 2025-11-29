package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.annotation.NonNull;

/* compiled from: AndroidViewModel.java */
/* loaded from: classes.dex */
public class a extends s {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private Application f1375c;

    public a(@NonNull Application application) {
        this.f1375c = application;
    }

    @NonNull
    public <T extends Application> T c() {
        return (T) this.f1375c;
    }
}
