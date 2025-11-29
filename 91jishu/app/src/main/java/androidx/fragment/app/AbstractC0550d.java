package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* renamed from: androidx.fragment.app.d */
/* loaded from: classes.dex */
public abstract class AbstractC0550d {
    @Deprecated
    /* renamed from: a */
    public Fragment m24292a(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    /* renamed from: b */
    public abstract View mo24263b(int i);

    /* renamed from: c */
    public abstract boolean mo24262c();
}
