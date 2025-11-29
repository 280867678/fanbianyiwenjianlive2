package com.google.firebase.o;

import com.google.auto.value.AutoValue;
import javax.annotation.Nonnull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@AutoValue
/* loaded from: classes.dex */
public abstract class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a(String str, String str2) {
        return new a(str, str2);
    }

    @Nonnull
    public abstract String a();

    @Nonnull
    public abstract String b();
}
