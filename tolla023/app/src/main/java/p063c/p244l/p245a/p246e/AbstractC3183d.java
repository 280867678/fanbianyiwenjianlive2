package p063c.p244l.p245a.p246e;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.base.ApplicationC3387b;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3416l;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1491u;
import p063c.p089d.p090a.p093l.C1492v;
import p063c.p244l.p245a.C3179d;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;

/* renamed from: c.l.a.e.d */
/* loaded from: classes.dex */
public abstract class AbstractC3183d<T> implements AbstractC7256j<BaseEntity<T>> {

    /* renamed from: a */
    private final Context f13227a;

    /* renamed from: b */
    private final boolean f13228b;

    /* renamed from: c */
    private Dialog f13229c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3183d(Activity activity, boolean z) {
        this.f13227a = activity;
        this.f13228b = z;
    }

    /* renamed from: d */
    private void m15943d() {
        Dialog dialog = this.f13229c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f13229c.dismiss();
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: a */
    public void mo248a(Throwable th) {
        th.printStackTrace();
        mo5613e(C1492v.m21640b(th));
        m15942f(th, "");
        m15943d();
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: b */
    public void mo247b(AbstractC7270b abstractC7270b) {
        if (this.f13228b) {
            Dialog m15466a = DialogC3416l.m15466a(this.f13227a);
            this.f13229c = m15466a;
            m15466a.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo5613e(String str) {
        if (TextUtils.isEmpty(str)) {
            ApplicationC3387b applicationC3387b = ApplicationC3387b.f13696a;
            C1467b0.m21713e(applicationC3387b, applicationC3387b.getString(C3179d.f13220e));
        } else if (C1465a0.m21724g(str)) {
        } else {
            C1467b0.m21713e(ApplicationC3387b.f13696a, str);
        }
    }

    /* renamed from: f */
    protected void m15942f(Throwable th, String str) {
    }

    /* renamed from: g */
    protected abstract void mo5611g(T t);

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: h */
    public void mo246c(BaseEntity<T> baseEntity) {
        if (baseEntity.getCode() == 200) {
            mo5611g(baseEntity.getData());
        } else if (baseEntity.getCode() == 888) {
            C1491u.m21642b();
        } else {
            mo5613e(baseEntity.getMsg());
            m15942f(null, baseEntity.getMsg());
        }
    }

    @Override // p397d.p398a.AbstractC7256j
    public void onComplete() {
        m15943d();
    }
}
