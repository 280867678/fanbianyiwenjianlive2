package com.google.firebase.iid;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.c;
import com.google.android.gms.tasks.k;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class v0 implements c<Bundle, String> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ u0 f7152a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v0(u0 u0Var) {
        this.f7152a = u0Var;
    }

    @Override // com.google.android.gms.tasks.c
    public final /* synthetic */ String a(@NonNull k<Bundle> kVar) throws Exception {
        String a2;
        u0 u0Var = this.f7152a;
        a2 = u0.a(kVar.a(IOException.class));
        return a2;
    }
}
