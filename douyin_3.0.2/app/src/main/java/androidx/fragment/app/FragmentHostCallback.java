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
import androidx.core.p029h.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: androidx.fragment.app.f */
/* loaded from: classes.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {
    @Nullable

    /* renamed from: a */
    private final Activity f5016a;

    /* renamed from: b */
    final FragmentManagerImpl f5017b;
    @NonNull

    /* renamed from: c */
    private final Context f5018c;
    @NonNull

    /* renamed from: d */
    private final Handler f5019d;

    /* renamed from: e */
    private final int f5020e;

    @Override // androidx.fragment.app.FragmentContainer
    @Nullable
    /* renamed from: a */
    public View mo34040a(int i) {
        return null;
    }

    /* renamed from: a */
    public void mo34035a(@NonNull Fragment fragment, @NonNull String[] strArr, int i) {
    }

    /* renamed from: a */
    public void mo34033a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @Override // androidx.fragment.app.FragmentContainer
    /* renamed from: a */
    public boolean mo34041a() {
        return true;
    }

    /* renamed from: a */
    public boolean mo34039a(@NonNull Fragment fragment) {
        return true;
    }

    /* renamed from: a */
    public boolean mo34034a(@NonNull String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo34031b(@NonNull Fragment fragment) {
    }

    /* renamed from: d */
    public void mo34030d() {
    }

    /* renamed from: e */
    public boolean mo34029e() {
        return true;
    }

    @Nullable
    /* renamed from: g */
    public abstract E mo34027g();

    public FragmentHostCallback(@NonNull Context context, @NonNull Handler handler, int i) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentHostCallback(@NonNull FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    FragmentHostCallback(@Nullable Activity activity, @NonNull Context context, @NonNull Handler handler, int i) {
        this.f5017b = new FragmentManagerImpl();
        this.f5016a = activity;
        this.f5018c = (Context) Preconditions.m35563a(context, "context == null");
        this.f5019d = (Handler) Preconditions.m35563a(handler, "handler == null");
        this.f5020e = i;
    }

    @NonNull
    /* renamed from: b */
    public LayoutInflater mo34032b() {
        return LayoutInflater.from(this.f5018c);
    }

    /* renamed from: a */
    public void mo34038a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        mo34037a(fragment, intent, i, (Bundle) null);
    }

    /* renamed from: a */
    public void mo34037a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i, @Nullable Bundle bundle) {
        if (i == -1) {
            this.f5018c.startActivity(intent);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: a */
    public void mo34036a(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, @Nullable Intent intent, int i2, int i3, int i4, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.m36192a(this.f5016a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: f */
    public int mo34028f() {
        return this.f5020e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: h */
    public Activity m34026h() {
        return this.f5016a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: i */
    public Context m34025i() {
        return this.f5018c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @NonNull
    /* renamed from: j */
    public Handler m34024j() {
        return this.f5019d;
    }
}
