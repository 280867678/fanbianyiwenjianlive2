package defpackage;

import android.support.annotation.NonNull;
import android.support.annotation.RestrictTo;

/* compiled from: TaskExecutor.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: c  reason: default package */
/* loaded from: classes.dex */
public abstract class c {
    public abstract void a(@NonNull Runnable runnable);

    public abstract boolean a();

    public abstract void b(@NonNull Runnable runnable);
}
