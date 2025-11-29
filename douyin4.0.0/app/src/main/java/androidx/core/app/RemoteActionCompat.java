package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.p032h.Preconditions;
import androidx.versionedparcelable.VersionedParcelable;

/* loaded from: classes.dex */
public final class RemoteActionCompat implements VersionedParcelable {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a */
    public IconCompat f4420a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b */
    public CharSequence f4421b;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c */
    public CharSequence f4422c;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d */
    public PendingIntent f4423d;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e */
    public boolean f4424e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f */
    public boolean f4425f;

    public RemoteActionCompat(@NonNull IconCompat iconCompat, @NonNull CharSequence charSequence, @NonNull CharSequence charSequence2, @NonNull PendingIntent pendingIntent) {
        this.f4420a = (IconCompat) Preconditions.m39339a(iconCompat);
        this.f4421b = (CharSequence) Preconditions.m39339a(charSequence);
        this.f4422c = (CharSequence) Preconditions.m39339a(charSequence2);
        this.f4423d = (PendingIntent) Preconditions.m39339a(pendingIntent);
        this.f4424e = true;
        this.f4425f = true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat remoteActionCompat) {
        Preconditions.m39339a(remoteActionCompat);
        this.f4420a = remoteActionCompat.f4420a;
        this.f4421b = remoteActionCompat.f4421b;
        this.f4422c = remoteActionCompat.f4422c;
        this.f4423d = remoteActionCompat.f4423d;
        this.f4424e = remoteActionCompat.f4424e;
        this.f4425f = remoteActionCompat.f4425f;
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: a */
    public static RemoteActionCompat m40033a(@NonNull RemoteAction remoteAction) {
        Preconditions.m39339a(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.m39515a(remoteAction.getIcon()), remoteAction.getTitle(), remoteAction.getContentDescription(), remoteAction.getActionIntent());
        remoteActionCompat.m40032a(remoteAction.isEnabled());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.m40030b(remoteAction.shouldShowIcon());
        }
        return remoteActionCompat;
    }

    /* renamed from: a */
    public void m40032a(boolean z) {
        this.f4424e = z;
    }

    /* renamed from: a */
    public boolean m40034a() {
        return this.f4424e;
    }

    /* renamed from: b */
    public void m40030b(boolean z) {
        this.f4425f = z;
    }

    /* renamed from: b */
    public boolean m40031b() {
        return this.f4425f;
    }

    @NonNull
    /* renamed from: c */
    public IconCompat m40029c() {
        return this.f4420a;
    }

    @NonNull
    /* renamed from: d */
    public CharSequence m40028d() {
        return this.f4421b;
    }

    @NonNull
    /* renamed from: e */
    public CharSequence m40027e() {
        return this.f4422c;
    }

    @NonNull
    /* renamed from: f */
    public PendingIntent m40026f() {
        return this.f4423d;
    }

    @NonNull
    @RequiresApi(26)
    /* renamed from: g */
    public RemoteAction m40025g() {
        RemoteAction remoteAction = new RemoteAction(this.f4420a.m39494f(), this.f4421b, this.f4422c, this.f4423d);
        remoteAction.setEnabled(m40034a());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteAction.setShouldShowIcon(m40031b());
        }
        return remoteAction;
    }
}
