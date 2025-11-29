package com.google.firebase.iid;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.AbstractC3818c;
import com.google.android.gms.tasks.AbstractC3826k;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.au */
/* loaded from: classes.dex */
public final class C4111au implements AbstractC3818c<Bundle, String> {

    /* renamed from: a */
    private final /* synthetic */ C4110at f23187a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4111au(C4110at atVar) {
        this.f23187a = atVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3818c
    /* renamed from: a */
    public final /* synthetic */ String mo13921a(@NonNull AbstractC3826k<Bundle> kVar) throws Exception {
        String a;
        C4110at atVar = this.f23187a;
        a = C4110at.m13996a(kVar.mo15580a(IOException.class));
        return a;
    }
}
