package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.C0422a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p028g.p037k.C1063h;

/* renamed from: androidx.fragment.app.g */
/* loaded from: classes.dex */
public abstract class AbstractC0542g<E> extends AbstractC0539d {

    /* renamed from: a */
    private final Activity f3082a;

    /* renamed from: b */
    private final Context f3083b;

    /* renamed from: c */
    private final Handler f3084c;

    /* renamed from: d */
    private final int f3085d;

    /* renamed from: e */
    final AbstractC0546j f3086e;

    AbstractC0542g(Activity activity, Context context, Handler handler, int i) {
        this.f3086e = new C0557k();
        this.f3082a = activity;
        this.f3083b = (Context) C1063h.m5966d(context, "context == null");
        this.f3084c = (Handler) C1063h.m5966d(handler, "handler == null");
        this.f3085d = i;
    }

    public AbstractC0542g(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Override // androidx.fragment.app.AbstractC0539d
    /* renamed from: b */
    public View mo3142b(int i) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0539d
    /* renamed from: c */
    public boolean mo3143c() {
        return true;
    }

    /* renamed from: e */
    public Activity mo3291e() {
        return this.f3082a;
    }

    /* renamed from: f */
    public Context mo3292f() {
        return this.f3083b;
    }

    /* renamed from: g */
    public Handler mo3293g() {
        return this.f3084c;
    }

    /* renamed from: h */
    public void mo3179h(Fragment fragment) {
    }

    /* renamed from: i */
    public void mo3180i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: j */
    public abstract E mo3181j();

    /* renamed from: k */
    public LayoutInflater mo3182k() {
        return LayoutInflater.from(this.f3083b);
    }

    /* renamed from: l */
    public void mo3183l(Fragment fragment, String[] strArr, int i) {
    }

    /* renamed from: m */
    public boolean mo3184m(Fragment fragment) {
        return true;
    }

    /* renamed from: n */
    public boolean mo3185n(String str) {
        return false;
    }

    /* renamed from: o */
    public void mo3186o(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            this.f3083b.startActivity(intent);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: p */
    public void mo3187p(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i == -1) {
            C0422a.m2384q(this.f3082a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: q */
    public void mo3188q() {
    }
}
