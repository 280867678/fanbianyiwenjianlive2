package p067e.p068a.p089u.p090a.p093f;

import p067e.p068a.p070k.ProgressEvent;
import p067e.p068a.p070k.ProgressListener;

/* renamed from: e.a.u.a.f.f */
/* loaded from: classes.dex */
public class LegacyS3ProgressListener implements ProgressListener {

    /* renamed from: a */
    public final AbstractC3946i f12054a;

    public LegacyS3ProgressListener(AbstractC3946i iVar) {
        this.f12054a = iVar;
    }

    /* renamed from: a */
    public AbstractC3946i m10565a() {
        return this.f12054a;
    }

    /* renamed from: b */
    public final C3945h m10563b(ProgressEvent aVar) {
        return new C3945h(aVar.m10891b(), aVar.m10893a());
    }

    @Override // p067e.p068a.p070k.ProgressListener
    /* renamed from: a */
    public void mo10564a(ProgressEvent aVar) {
        AbstractC3946i iVar = this.f12054a;
        if (iVar != null) {
            iVar.m10560a(m10563b(aVar));
        }
    }
}
