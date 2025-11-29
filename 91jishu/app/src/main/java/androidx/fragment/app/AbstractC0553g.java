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
import androidx.core.app.C0433a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p006b.p028g.p037k.C1081h;

/* renamed from: androidx.fragment.app.g */
/* loaded from: classes.dex */
public abstract class AbstractC0553g<E> extends AbstractC0550d {

    /* renamed from: a */
    private final Activity f3083a;

    /* renamed from: b */
    private final Context f3084b;

    /* renamed from: c */
    private final Handler f3085c;

    /* renamed from: d */
    private final int f3086d;

    /* renamed from: e */
    final AbstractC0557j f3087e;

    AbstractC0553g(Activity activity, Context context, Handler handler, int i) {
        this.f3087e = new C0568k();
        this.f3083a = activity;
        this.f3084b = (Context) C1081h.m21850d(context, "context == null");
        this.f3085c = (Handler) C1081h.m21850d(handler, "handler == null");
        this.f3086d = i;
    }

    public AbstractC0553g(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Override // androidx.fragment.app.AbstractC0550d
    /* renamed from: b */
    public View mo24263b(int i) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0550d
    /* renamed from: c */
    public boolean mo24262c() {
        return true;
    }

    /* renamed from: e */
    public Activity m24261e() {
        return this.f3083a;
    }

    /* renamed from: f */
    public Context m24260f() {
        return this.f3084b;
    }

    /* renamed from: g */
    public Handler m24259g() {
        return this.f3085c;
    }

    /* renamed from: h */
    public void mo24258h(Fragment fragment) {
    }

    /* renamed from: i */
    public void mo24257i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: j */
    public abstract E mo24256j();

    /* renamed from: k */
    public LayoutInflater mo24255k() {
        return LayoutInflater.from(this.f3084b);
    }

    /* renamed from: l */
    public void mo24254l(Fragment fragment, String[] strArr, int i) {
    }

    /* renamed from: m */
    public boolean mo24253m(Fragment fragment) {
        return true;
    }

    /* renamed from: n */
    public boolean mo24252n(String str) {
        return false;
    }

    /* renamed from: o */
    public void mo24251o(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            this.f3084b.startActivity(intent);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: p */
    public void mo24250p(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i == -1) {
            C0433a.m24726q(this.f3083a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: q */
    public void mo24249q() {
    }
}
