package d.e.c;

import com.duoduo.data.model.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DlTask.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private d f8194a;

    /* renamed from: b  reason: collision with root package name */
    private e f8195b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a() {
        this.f8194a = d.PAUSE;
    }

    private void e() {
        e eVar = this.f8195b;
        if (eVar == null) {
            return;
        }
        if (this.f8194a == d.WAITING) {
            eVar.b();
        } else {
            eVar.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t a() {
        e eVar = this.f8195b;
        if (eVar != null) {
            return eVar.e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e b() {
        return this.f8195b;
    }

    public boolean c() {
        return this.f8195b != null;
    }

    public void d() {
        e();
        this.f8194a = d.PAUSE;
        this.f8195b = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(e eVar, d dVar) {
        this.f8194a = d.PAUSE;
        this.f8194a = dVar;
        this.f8195b = eVar;
    }
}
