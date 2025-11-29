package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.p029h.Preconditions;
import androidx.versionedparcelable.VersionedParcelable;

/* loaded from: classes.dex */
public final class RemoteActionCompat implements VersionedParcelable {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a */
    public IconCompat f3068a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    public CharSequence f3069b;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c */
    public CharSequence f3070c;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d */
    public PendingIntent f3071d;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e */
    public boolean f3072e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f */
    public boolean f3073f;

    public RemoteActionCompat(@NonNull IconCompat iconCompat, @NonNull CharSequence charSequence, @NonNull CharSequence charSequence2, @NonNull PendingIntent pendingIntent) {
        this.f3068a = (IconCompat) Preconditions.m35564a(iconCompat);
        this.f3069b = (CharSequence) Preconditions.m35564a(charSequence);
        this.f3070c = (CharSequence) Preconditions.m35564a(charSequence2);
        this.f3071d = (PendingIntent) Preconditions.m35564a(pendingIntent);
        this.f3072e = true;
        this.f3073f = true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat remoteActionCompat) {
        Preconditions.m35564a(remoteActionCompat);
        this.f3068a = remoteActionCompat.f3068a;
        this.f3069b = remoteActionCompat.f3069b;
        this.f3070c = remoteActionCompat.f3070c;
        this.f3071d = remoteActionCompat.f3071d;
        this.f3072e = remoteActionCompat.f3072e;
        this.f3073f = remoteActionCompat.f3073f;
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: a */
    public static RemoteActionCompat m36230a(@NonNull RemoteAction remoteAction) {
        Preconditions.m35564a(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.m35711a(remoteAction.getIcon()), remoteAction.getTitle(), remoteAction.getContentDescription(), remoteAction.getActionIntent());
        remoteActionCompat.m36229a(remoteAction.isEnabled());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.m36227b(remoteAction.shouldShowIcon());
        }
        return remoteActionCompat;
    }

    /* renamed from: a */
    public void m36229a(boolean z) {
        this.f3072e = z;
    }

    /* renamed from: a */
    public boolean m36231a() {
        return this.f3072e;
    }

    /* renamed from: b */
    public void m36227b(boolean z) {
        this.f3073f = z;
    }

    /* renamed from: b */
    public boolean m36228b() {
        return this.f3073f;
    }

    @NonNull
    /* renamed from: c */
    public IconCompat m36226c() {
        return this.f3068a;
    }

    @NonNull
    /* renamed from: d */
    public CharSequence m36225d() {
        return this.f3069b;
    }

    @NonNull
    /* renamed from: e */
    public CharSequence m36224e() {
        return this.f3070c;
    }

    @NonNull
    /* renamed from: f */
    public PendingIntent m36223f() {
        return this.f3071d;
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: g */
    public RemoteAction m36222g() {
        RemoteAction remoteAction = new RemoteAction(this.f3068a.m35694f(), this.f3069b, this.f3070c, this.f3071d);
        remoteAction.setEnabled(m36231a());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteAction.setShouldShowIcon(m36228b());
        }
        return remoteAction;
    }
}
