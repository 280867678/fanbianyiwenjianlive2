package com;

import android.app.Activity;
import android.app.ProgressDialog;
import arm.z5;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۢۖۢۖۖۖۢۢۢۖۖۖۢۖۖۢۖۖۢۢۢۢۖۢۖۖۖۢۖۖ */
/* renamed from: com.tt */
/* loaded from: classes6.dex */
public class C15950tt {

    /* renamed from: b */
    public static final AtomicReference<z5> f49473b = new AtomicReference<>();

    /* renamed from: a */
    public AtomicReference<ProgressDialog> f49474a = new AtomicReference<>();

    /* renamed from: b */
    public static C15950tt m24771b() {
        if (f49473b.get() == null) {
            synchronized (C15950tt.class) {
                if (f49473b.get() == null) {
                    f49473b.set(new C15950tt());
                    return f49473b.get();
                }
            }
        }
        return f49473b.get();
    }

    /* renamed from: a */
    public void m24773a() {
        if (this.f49474a.get() != null) {
            this.f49474a.get().dismiss();
        }
    }

    /* renamed from: a */
    public void m24772a(Activity activity, String str) {
        if (this.f49474a.get() != null) {
            this.f49474a.get().dismiss();
        }
        this.f49474a.set(new ProgressDialog(activity));
        this.f49474a.get().setMessage(str);
        this.f49474a.get().setProgressStyle(0);
        this.f49474a.get().setCancelable(false);
        this.f49474a.get().setCanceledOnTouchOutside(false);
        this.f49474a.get().show();
    }
}
