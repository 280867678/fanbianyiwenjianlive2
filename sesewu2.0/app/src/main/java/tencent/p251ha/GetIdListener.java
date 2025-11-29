package tencent.p251ha;

import tencent.p313ja.PersistedInstallation;
import tencent.p313ja.PersistedInstallationEntry;
import tencent.p620t7.C5416i;

/* renamed from: tencent.ha.h */
/* loaded from: classes.dex */
public class GetIdListener implements StateListener {

    /* renamed from: a */
    public final C5416i<String> f10195a;

    public GetIdListener(C5416i<String> iVar) {
        this.f10195a = iVar;
    }

    @Override // tencent.p251ha.StateListener
    /* renamed from: a */
    public boolean mo8305a(Exception exc) {
        return false;
    }

    @Override // tencent.p251ha.StateListener
    /* renamed from: b */
    public boolean mo8304b(PersistedInstallationEntry dVar) {
        if (!(dVar.mo7730f() == PersistedInstallation.EnumC2638a.UNREGISTERED)) {
            if (!(dVar.mo7730f() == PersistedInstallation.EnumC2638a.REGISTERED) && !dVar.m7728h()) {
                return false;
            }
        }
        this.f10195a.m3367b(dVar.mo7733c());
        return true;
    }
}
