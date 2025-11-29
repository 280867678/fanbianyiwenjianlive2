package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.i.i;
import androidx.versionedparcelable.e;

/* loaded from: classes.dex */
public final class RemoteActionCompat implements e {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    public IconCompat f723a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    public CharSequence f724b;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f725c;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d  reason: collision with root package name */
    public PendingIntent f726d;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean f;

    public RemoteActionCompat(@NonNull IconCompat iconCompat, @NonNull CharSequence charSequence, @NonNull CharSequence charSequence2, @NonNull PendingIntent pendingIntent) {
        this.f723a = (IconCompat) i.a(iconCompat);
        this.f724b = (CharSequence) i.a(charSequence);
        this.f725c = (CharSequence) i.a(charSequence2);
        this.f726d = (PendingIntent) i.a(pendingIntent);
        this.e = true;
        this.f = true;
    }

    @NonNull
    @RequiresApi(26)
    public static RemoteActionCompat a(@NonNull RemoteAction remoteAction) {
        i.a(remoteAction);
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.a(remoteAction.getIcon()), remoteAction.getTitle(), remoteAction.getContentDescription(), remoteAction.getActionIntent());
        remoteActionCompat.a(remoteAction.isEnabled());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.b(remoteAction.shouldShowIcon());
        }
        return remoteActionCompat;
    }

    public void b(boolean z) {
        this.f = z;
    }

    @NonNull
    public PendingIntent h() {
        return this.f726d;
    }

    @NonNull
    public CharSequence i() {
        return this.f725c;
    }

    @NonNull
    public IconCompat j() {
        return this.f723a;
    }

    @NonNull
    public CharSequence k() {
        return this.f724b;
    }

    public boolean l() {
        return this.e;
    }

    public boolean m() {
        return this.f;
    }

    @NonNull
    @RequiresApi(26)
    public RemoteAction n() {
        RemoteAction remoteAction = new RemoteAction(this.f723a.n(), this.f724b, this.f725c, this.f726d);
        remoteAction.setEnabled(l());
        if (Build.VERSION.SDK_INT >= 28) {
            remoteAction.setShouldShowIcon(m());
        }
        return remoteAction;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public void a(boolean z) {
        this.e = z;
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat remoteActionCompat) {
        i.a(remoteActionCompat);
        this.f723a = remoteActionCompat.f723a;
        this.f724b = remoteActionCompat.f724b;
        this.f725c = remoteActionCompat.f725c;
        this.f726d = remoteActionCompat.f726d;
        this.e = remoteActionCompat.e;
        this.f = remoteActionCompat.f;
    }
}
