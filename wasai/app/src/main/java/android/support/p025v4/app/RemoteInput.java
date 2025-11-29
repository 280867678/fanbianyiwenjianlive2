package android.support.p025v4.app;

import android.app.RemoteInput;
import android.os.Bundle;
import java.util.Set;

/* renamed from: android.support.v4.app.ac */
/* loaded from: classes.dex */
public final class RemoteInput {

    /* renamed from: a */
    private final String f1589a;

    /* renamed from: b */
    private final CharSequence f1590b;

    /* renamed from: c */
    private final CharSequence[] f1591c;

    /* renamed from: d */
    private final boolean f1592d;

    /* renamed from: e */
    private final Bundle f1593e;

    /* renamed from: f */
    private final Set<String> f1594f;

    /* renamed from: a */
    public String m24846a() {
        return this.f1589a;
    }

    /* renamed from: b */
    public CharSequence m24843b() {
        return this.f1590b;
    }

    /* renamed from: c */
    public CharSequence[] m24842c() {
        return this.f1591c;
    }

    /* renamed from: d */
    public Set<String> m24841d() {
        return this.f1594f;
    }

    /* renamed from: e */
    public boolean m24840e() {
        return this.f1592d;
    }

    /* renamed from: f */
    public Bundle m24839f() {
        return this.f1593e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static android.app.RemoteInput[] m24844a(RemoteInput[] acVarArr) {
        if (acVarArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr = new android.app.RemoteInput[acVarArr.length];
        for (int i = 0; i < acVarArr.length; i++) {
            remoteInputArr[i] = m24845a(acVarArr[i]);
        }
        return remoteInputArr;
    }

    /* renamed from: a */
    static android.app.RemoteInput m24845a(RemoteInput acVar) {
        return new RemoteInput.Builder(acVar.m24846a()).setLabel(acVar.m24843b()).setChoices(acVar.m24842c()).setAllowFreeFormInput(acVar.m24840e()).addExtras(acVar.m24839f()).build();
    }
}
