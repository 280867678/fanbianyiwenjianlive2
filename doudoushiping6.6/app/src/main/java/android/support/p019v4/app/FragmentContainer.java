package android.support.p019v4.app;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0248v;
import android.view.View;

/* renamed from: android.support.v4.app.FragmentContainer */
/* loaded from: classes3.dex */
public abstract class FragmentContainer {
    @AbstractC0209ag
    public abstract View onFindViewById(@AbstractC0248v int i);

    public abstract boolean onHasView();

    public Fragment instantiate(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }
}
