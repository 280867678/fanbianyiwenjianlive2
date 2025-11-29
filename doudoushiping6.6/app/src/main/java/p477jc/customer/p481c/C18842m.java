package p477jc.customer.p481c;

import com.toad.jccustomer.presenter.RecordListPresenterImpl$1;
import p477jc.customer.p480b.AbstractC18818a;
import p477jc.customer.p480b.AbstractC18828k;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p480b.C18829l;
import p477jc.customer.p482d.AbstractC18851i;

/* renamed from: jc.customer.c.m */
/* loaded from: classes.dex */
public class C18842m implements AbstractC18841l {

    /* renamed from: a */
    public AbstractC18851i f59549a;

    /* renamed from: d */
    public int f59552d = 1;

    /* renamed from: e */
    public int f59553e = 20;

    /* renamed from: f */
    public boolean f59554f = false;

    /* renamed from: b */
    public AbstractC18828k f59550b = new C18829l();

    /* renamed from: c */
    public AbstractC18818a f59551c = new C18819b();

    public C18842m(AbstractC18851i iVar) {
        this.f59549a = iVar;
    }

    /* renamed from: a */
    public void m14665a() {
        this.f59549a.mo14664a();
        this.f59549a.mo14663a(1);
        this.f59552d = 1;
        ((C18829l) this.f59550b).m14668a(1, this.f59553e, 1, new RecordListPresenterImpl$1(this));
    }
}
