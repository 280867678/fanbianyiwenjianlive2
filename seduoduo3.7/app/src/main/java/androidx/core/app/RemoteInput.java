package androidx.core.app;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

/* loaded from: classes.dex */
public final class RemoteInput {

    /* renamed from: a */
    public final String f3184a;

    /* renamed from: b */
    public final CharSequence f3185b;

    /* renamed from: c */
    public final CharSequence[] f3186c;

    /* renamed from: d */
    public final boolean f3187d;

    /* renamed from: e */
    public final int f3188e;

    /* renamed from: f */
    public final Bundle f3189f;

    /* renamed from: g */
    public final Set<String> f3190g;

    /* loaded from: classes.dex */
    public static final class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EditChoicesBeforeSending {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Source {
    }

    /* renamed from: a */
    public boolean m40174a() {
        return this.f3187d;
    }

    /* renamed from: b */
    public Set<String> m40171b() {
        return this.f3190g;
    }

    /* renamed from: c */
    public CharSequence[] m40170c() {
        return this.f3186c;
    }

    /* renamed from: d */
    public int m40169d() {
        return this.f3188e;
    }

    /* renamed from: e */
    public Bundle m40168e() {
        return this.f3189f;
    }

    /* renamed from: f */
    public CharSequence m40167f() {
        return this.f3185b;
    }

    /* renamed from: g */
    public String m40166g() {
        return this.f3184a;
    }

    /* renamed from: a */
    public static android.app.RemoteInput[] m40172a(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i = 0; i < remoteInputArr.length; i++) {
            remoteInputArr2[i] = m40173a(remoteInputArr[i]);
        }
        return remoteInputArr2;
    }

    /* renamed from: a */
    public static android.app.RemoteInput m40173a(RemoteInput remoteInput) {
        RemoteInput.Builder addExtras = new RemoteInput.Builder(remoteInput.m40166g()).setLabel(remoteInput.m40167f()).setChoices(remoteInput.m40170c()).setAllowFreeFormInput(remoteInput.m40174a()).addExtras(remoteInput.m40168e());
        if (Build.VERSION.SDK_INT >= 29) {
            addExtras.setEditChoicesBeforeSending(remoteInput.m40169d());
        }
        return addExtras.build();
    }
}
