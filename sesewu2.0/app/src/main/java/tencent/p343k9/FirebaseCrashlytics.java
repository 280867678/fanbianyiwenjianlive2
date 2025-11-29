package tencent.p343k9;

import android.util.Log;
import tencent.p374l9.Logger;
import tencent.p620t7.AbstractC5403a;
import tencent.p620t7.AbstractC5415h;

/* renamed from: tencent.k9.g */
/* loaded from: classes.dex */
public class FirebaseCrashlytics implements AbstractC5403a<Void, Object> {
    @Override // tencent.p620t7.AbstractC5403a
    /* renamed from: a */
    public Object mo3388a(AbstractC5415h<Void> hVar) {
        if (hVar.mo3370k()) {
            return null;
        }
        Logger fVar = Logger.f13258a;
        Exception g = hVar.mo3374g();
        if (!fVar.m7188a(6)) {
            return null;
        }
        Log.e("FirebaseCrashlytics", "Error fetching settings.", g);
        return null;
    }
}
