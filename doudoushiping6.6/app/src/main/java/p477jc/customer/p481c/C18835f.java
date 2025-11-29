package p477jc.customer.p481c;

import com.toad.jccustomer.presenter.FeedbackListPresenterImpl$1;
import p477jc.customer.p480b.AbstractC18818a;
import p477jc.customer.p480b.AbstractC18828k;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p480b.C18829l;
import p477jc.customer.p482d.AbstractC18851i;

/* renamed from: jc.customer.c.f */
/* loaded from: classes.dex */
public class C18835f implements AbstractC18834e {

    /* renamed from: a */
    public AbstractC18851i f59543a;

    /* renamed from: d */
    public int f59546d = 1;

    /* renamed from: e */
    public int f59547e = 20;

    /* renamed from: f */
    public boolean f59548f = false;

    /* renamed from: b */
    public AbstractC18828k f59544b = new C18829l();

    /* renamed from: c */
    public AbstractC18818a f59545c = new C18819b();

    public C18835f(AbstractC18851i iVar) {
        this.f59543a = iVar;
    }

    /* renamed from: a */
    public void m14666a() {
        this.f59543a.mo14664a();
        this.f59543a.mo14663a(1);
        this.f59546d = 1;
        ((C18829l) this.f59544b).m14668a(1, this.f59547e, 2, new FeedbackListPresenterImpl$1(this));
    }
}
