package p477jc.dtoast.inner;

import android.support.annotation.AbstractC0248v;
import android.view.View;

/* renamed from: jc.dtoast.inner.IToast */
/* loaded from: classes3.dex */
public interface IToast {
    void cancel();

    View getView();

    IToast setAnimation(int i);

    IToast setDuration(int i);

    IToast setGravity(int i);

    IToast setGravity(int i, int i2, int i3);

    IToast setPriority(int i);

    IToast setText(@AbstractC0248v int i, String str);

    IToast setView(View view);

    void show();

    void showLong();
}
