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
import androidx.core.p032h.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.fragment.app.f */
/* loaded from: classes.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {
    @Nullable

    /* renamed from: a */
    private final Activity f6463a;

    /* renamed from: b */
    final FragmentManagerImpl f6464b;
    @NonNull

    /* renamed from: c */
    private final Context f6465c;
    @NonNull

    /* renamed from: d */
    private final Handler f6466d;

    /* renamed from: e */
    private final int f6467e;

    @Override // androidx.fragment.app.FragmentContainer
    @Nullable
    /* renamed from: a */
    public View mo37718a(int i) {
        return null;
    }

    /* renamed from: a */
    public void mo37713a(@NonNull Fragment fragment, @NonNull String[] strArr, int i) {
    }

    /* renamed from: a */
    public void mo37711a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Override // androidx.fragment.app.FragmentContainer
    /* renamed from: a */
    public boolean mo37719a() {
        return true;
    }

    /* renamed from: a */
    public boolean mo37717a(@NonNull Fragment fragment) {
        return true;
    }

    /* renamed from: a */
    public boolean mo37712a(@NonNull String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo37709b(@NonNull Fragment fragment) {
    }

    /* renamed from: d */
    public void mo37708d() {
    }

    /* renamed from: e */
    public boolean mo37707e() {
        return true;
    }

    @Nullable
    /* renamed from: g */
    public abstract E mo37705g();

    public FragmentHostCallback(@NonNull Context context, @NonNull Handler handler, int i) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentHostCallback(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    FragmentHostCallback(@Nullable Activity activity, @NonNull Context context, @NonNull Handler handler, int i) {
        this.f6464b = new FragmentManagerImpl();
        this.f6463a = activity;
        this.f6465c = (Context) Preconditions.m39338a(context, "context == null");
        this.f6466d = (Handler) Preconditions.m39338a(handler, "handler == null");
        this.f6467e = i;
    }

    @NonNull
    /* renamed from: b */
    public LayoutInflater mo37710b() {
        return LayoutInflater.from(this.f6465c);
    }

    /* renamed from: a */
    public void mo37716a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        mo37715a(fragment, intent, i, (Bundle) null);
    }

    /* renamed from: a */
    public void mo37715a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (i == -1) {
            this.f6465c.startActivity(intent);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: a */
    public void mo37714a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.m39993a(this.f6463a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: f */
    public int mo37706f() {
        return this.f6467e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: h */
    public Activity m37704h() {
        return this.f6463a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: i */
    public Context m37703i() {
        return this.f6465c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: j */
    public Handler m37702j() {
        return this.f6466d;
    }
}
