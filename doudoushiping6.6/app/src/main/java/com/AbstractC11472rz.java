package com;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import arm.v0;

/* compiled from: ۢۖۢۢۢۢۢۖۖۖۖۢۢۢۖۖۢۖۖۢۢۢۖۖۖۢۖۖۢۖ */
/* renamed from: com.rz */
/* loaded from: classes6.dex */
public abstract class AbstractC11472rz<E> extends v0 {

    /* renamed from: a */
    public final Activity f39227a;

    /* renamed from: b */
    public final Context f39228b;

    /* renamed from: c */
    public final Handler f39229c;

    /* renamed from: d */
    public final LayoutInflater$Factory2C15815tp f39230d = new LayoutInflater$Factory2C15815tp();

    public AbstractC11472rz(FragmentActivity fragmentActivity) {
        Handler handler = fragmentActivity.b;
        this.f39227a = fragmentActivity;
        this.f39228b = fragmentActivity;
        if (handler != null) {
            this.f39229c = handler;
            return;
        }
        throw new NullPointerException("handler == null");
    }
}
