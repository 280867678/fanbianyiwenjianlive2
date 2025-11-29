package android.support.p025v4.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* renamed from: android.support.v4.app.g */
/* loaded from: classes.dex */
public abstract class FragmentContainer {
    /* renamed from: a */
    public abstract View mo24765a(int i);

    /* renamed from: a */
    public abstract boolean mo24766a();

    /* renamed from: a */
    public Fragment mo24793a(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }
}
