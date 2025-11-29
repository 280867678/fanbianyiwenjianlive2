package com.crashlytics.android.answers;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import com.crashlytics.android.answers.C4160l;
import com.crashlytics.android.answers.SessionEvent;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17552a;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17624l;
import io.fabric.sdk.android.services.common.IdManager;
import io.fabric.sdk.android.services.network.C17689b;
import io.fabric.sdk.android.services.p463c.C17600b;
import io.fabric.sdk.android.services.settings.C17698b;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.answers.al */
/* loaded from: classes2.dex */
public class C4136al implements C4160l.AbstractC4162a {

    /* renamed from: a */
    static final String f12064a = "Answers Events Handler";

    /* renamed from: b */
    static final String f12065b = "onCrash called from main thread!!!";

    /* renamed from: c */
    final C4148f f12066c;

    /* renamed from: d */
    final C17552a f12067d;

    /* renamed from: e */
    final C4160l f12068e;

    /* renamed from: f */
    final C4157i f12069f;

    /* renamed from: g */
    private final long f12070g;

    /* renamed from: a */
    public void m56836a(String str) {
    }

    /* renamed from: a */
    public static C4136al m56838a(AbstractC17568i iVar, Context context, IdManager idManager, String str, String str2, long j) {
        C4140ap apVar = new C4140ap(context, idManager, str, str2);
        C4155g gVar = new C4155g(context, new C17600b(iVar));
        C17689b bVar = new C17689b(C17558d.m18063i());
        C17552a aVar = new C17552a(context);
        ScheduledExecutorService b = C17624l.m17803b(f12064a);
        return new C4136al(new C4148f(iVar, context, gVar, apVar, bVar, b, new C4170t(context)), aVar, new C4160l(b), C4157i.m56771a(context), j);
    }

    C4136al(C4148f fVar, C17552a aVar, C4160l lVar, C4157i iVar, long j) {
        this.f12066c = fVar;
        this.f12067d = aVar;
        this.f12068e = lVar;
        this.f12069f = iVar;
        this.f12070g = j;
    }

    /* renamed from: b */
    public void m56834b() {
        this.f12066c.m56783b();
        this.f12067d.m18096a(new C4156h(this, this.f12068e));
        this.f12068e.m56763a(this);
        if (m56832d()) {
            m56842a(this.f12070g);
            this.f12069f.m56772a();
        }
    }

    /* renamed from: c */
    public void m56833c() {
        this.f12067d.m18097a();
        this.f12066c.m56789a();
    }

    /* renamed from: a */
    public void m56839a(C4165o oVar) {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4144b.f12116a, "Logged custom event: " + oVar);
        this.f12066c.m56788a(SessionEvent.m56877a(oVar));
    }

    /* renamed from: a */
    public void m56840a(AbstractC4126ab abVar) {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4144b.f12116a, "Logged predefined event: " + abVar);
        this.f12066c.m56788a(SessionEvent.m56878a(abVar));
    }

    /* renamed from: a */
    public void m56835a(String str, String str2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C17558d.m18063i().mo18001a(C4144b.f12116a, "Logged crash");
            this.f12066c.m56778c(SessionEvent.m56875a(str, str2));
            return;
        }
        throw new IllegalStateException(f12065b);
    }

    /* renamed from: a */
    public void m56842a(long j) {
        C17558d.m18063i().mo18001a(C4144b.f12116a, "Logged install");
        this.f12066c.m56782b(SessionEvent.m56880a(j));
    }

    /* renamed from: a */
    public void m56841a(Activity activity, SessionEvent.Type type) {
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4144b.f12116a, "Logged lifecycle event: " + type.name());
        this.f12066c.m56788a(SessionEvent.m56879a(type, activity));
    }

    @Override // com.crashlytics.android.answers.C4160l.AbstractC4162a
    /* renamed from: a */
    public void mo56758a() {
        C17558d.m18063i().mo18001a(C4144b.f12116a, "Flush events when app is backgrounded");
        this.f12066c.m56779c();
    }

    /* renamed from: a */
    public void m56837a(C17698b bVar, String str) {
        this.f12068e.m56761a(bVar.f56181j);
        this.f12066c.m56785a(bVar, str);
    }

    /* renamed from: d */
    boolean m56832d() {
        return !this.f12069f.m56770b();
    }
}
