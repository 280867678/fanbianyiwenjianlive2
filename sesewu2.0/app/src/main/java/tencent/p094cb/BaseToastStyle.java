package tencent.p094cb;

import android.content.Context;
import android.util.TypedValue;

/* renamed from: tencent.cb.a */
/* loaded from: classes.dex */
public abstract class BaseToastStyle {

    /* renamed from: a */
    public Context f6791a;

    public BaseToastStyle(Context context) {
        this.f6791a = context;
    }

    /* renamed from: a */
    public int m9380a(float f) {
        return (int) TypedValue.applyDimension(1, f, this.f6791a.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public abstract int mo9379b();

    /* renamed from: c */
    public abstract int mo9378c();
}
