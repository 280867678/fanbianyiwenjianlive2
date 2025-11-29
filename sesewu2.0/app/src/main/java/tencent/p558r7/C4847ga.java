package tencent.p558r7;

import android.os.SystemClock;
import java.util.Objects;
import tencent.p279i7.C2384c;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ga */
/* loaded from: classes.dex */
public final class C4847ga {

    /* renamed from: a */
    public final String f18872a;

    /* renamed from: b */
    public long f18873b = SystemClock.elapsedRealtime();

    public C4847ga(C4859ha haVar) {
        this.f18872a = haVar.m4213Q().m3993q();
        Objects.requireNonNull((C2384c) haVar.mo4172f());
    }

    public C4847ga(C4859ha haVar, String str, C4835fa faVar) {
        this.f18872a = str;
        Objects.requireNonNull((C2384c) haVar.mo4172f());
    }
}
