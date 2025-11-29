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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {
    @Nullable

    /* renamed from: a */
    public final Activity f4300a;
    @NonNull

    /* renamed from: b */
    public final Context f4301b;
    @NonNull

    /* renamed from: c */
    public final Handler f4302c;

    /* renamed from: d */
    public final int f4303d;

    /* renamed from: e */
    public final FragmentManager f4304e;

    public FragmentHostCallback(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    @Override // androidx.fragment.app.FragmentContainer
    @Nullable
    /* renamed from: a */
    public View mo38634a(int i) {
        return null;
    }

    /* renamed from: a */
    public void m38632a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (i == -1) {
            ContextCompat.m40148a(this.f4301b, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: a */
    public void mo38630a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Override // androidx.fragment.app.FragmentContainer
    /* renamed from: a */
    public boolean mo38635a() {
        return true;
    }

    /* renamed from: a */
    public boolean mo38633a(@NonNull Fragment fragment) {
        return true;
    }

    @Nullable
    /* renamed from: b */
    public Activity m38629b() {
        return this.f4300a;
    }

    @NonNull
    /* renamed from: c */
    public Context m38628c() {
        return this.f4301b;
    }

    @NonNull
    /* renamed from: d */
    public Handler m38627d() {
        return this.f4302c;
    }

    @Nullable
    /* renamed from: e */
    public abstract E mo38626e();

    @NonNull
    /* renamed from: f */
    public LayoutInflater mo38625f() {
        return LayoutInflater.from(this.f4301b);
    }

    /* renamed from: g */
    public void mo38624g() {
    }

    public FragmentHostCallback(@Nullable Activity activity, @NonNull Context context, @NonNull Handler handler, int i) {
        this.f4304e = new FragmentManagerImpl();
        this.f4300a = activity;
        Preconditions.m39783a(context, "context == null");
        this.f4301b = context;
        Preconditions.m39783a(handler, "handler == null");
        this.f4302c = handler;
        this.f4303d = i;
    }

    @Deprecated
    /* renamed from: a */
    public void m38631a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.m40349a(this.f4300a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }
}
