package tencent.p240h;

import android.content.Context;
import android.content.Intent;
import tencent.p209g.ActivityResult;

/* compiled from: ActivityResultContracts.java */
/* renamed from: tencent.h.c */
/* loaded from: classes.dex */
public final class C2218c extends ActivityResultContract<Intent, ActivityResult> {
    @Override // tencent.p240h.ActivityResultContract
    /* renamed from: a */
    public Intent mo1023a(Context context, Intent intent) {
        return intent;
    }

    @Override // tencent.p240h.ActivityResultContract
    /* renamed from: c */
    public ActivityResult mo1022c(int i, Intent intent) {
        return new ActivityResult(i, intent);
    }
}
