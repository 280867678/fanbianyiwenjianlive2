package com.google.firebase.iid;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.AbstractC4181c;
import com.google.android.gms.tasks.AbstractC4189k;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.au */
/* loaded from: classes2.dex */
public final class C4474au implements AbstractC4181c<Bundle, String> {

    /* renamed from: a */
    private final /* synthetic */ C4473at f25213a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4474au(C4473at atVar) {
        this.f25213a = atVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4181c
    /* renamed from: a */
    public final /* synthetic */ String mo16506a(@NonNull AbstractC4189k<Bundle> kVar) throws Exception {
        String a;
        C4473at atVar = this.f25213a;
        a = C4473at.m16581a(kVar.mo18165a(IOException.class));
        return a;
    }
}
