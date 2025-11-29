package p477jc.customer.p481c;

import com.toad.jccustomer.presenter.FAQPresenterImpl$1;
import com.toad.jccustomer.view.FAQActivity;
import p477jc.customer.p480b.AbstractC18820c;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p482d.AbstractC18844b;

/* renamed from: jc.customer.c.b */
/* loaded from: classes.dex */
public class C18831b implements AbstractC18830a {

    /* renamed from: a */
    public AbstractC18844b f59538a;

    /* renamed from: c */
    public int f59540c = 1;

    /* renamed from: d */
    public int f59541d = 100;

    /* renamed from: e */
    public boolean f59542e = false;

    /* renamed from: b */
    public AbstractC18820c f59539b = new C18821d();

    public C18831b(AbstractC18844b bVar) {
        this.f59538a = bVar;
    }

    /* renamed from: a */
    public void m14667a() {
        final FAQActivity fAQActivity = (FAQActivity) this.f59538a;
        if (fAQActivity != null) {
            fAQActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQActivity.10
                @Override // java.lang.Runnable
                public void run() {
                    FAQAdapter fAQAdapter = fAQActivity.f48709a;
                    fAQAdapter.f48720b.clear();
                    fAQAdapter.notifyDataSetChanged();
                }
            });
            ((FAQActivity) this.f59538a).m25333b(1);
            this.f59540c = 1;
            ((C18821d) this.f59539b).m14674a(1, this.f59541d, new FAQPresenterImpl$1(this));
            return;
        }
        throw null;
    }
}
