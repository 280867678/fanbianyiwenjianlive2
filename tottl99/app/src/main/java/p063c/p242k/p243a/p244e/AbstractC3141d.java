package p063c.p242k.p243a.p244e;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.base.ApplicationC3307b;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3327i;
import p063c.p089d.p090a.p093l.C1457t;
import p063c.p089d.p090a.p093l.C1458u;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p063c.p242k.p243a.C3137d;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;

/* renamed from: c.k.a.e.d */
/* loaded from: classes.dex */
public abstract class AbstractC3141d<T> implements AbstractC6887j<BaseEntity<T>> {

    /* renamed from: a */
    private final Context f13172a;

    /* renamed from: b */
    private final boolean f13173b;

    /* renamed from: c */
    private Dialog f13174c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3141d(Activity activity, boolean z) {
        this.f13172a = activity;
        this.f13173b = z;
    }

    /* renamed from: d */
    private void m14826d() {
        Dialog dialog = this.f13174c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f13174c.dismiss();
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: a */
    public void mo10572a(Throwable th) {
        th.printStackTrace();
        mo10575e(C1458u.m7418b(th));
        mo10576f(th, "");
        m14826d();
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: b */
    public void mo10573b(AbstractC6901b abstractC6901b) {
        if (this.f13173b) {
            Dialog m15268a = DialogC3327i.m15268a(this.f13172a);
            this.f13174c = m15268a;
            m15268a.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void mo10575e(String str) {
        if (TextUtils.isEmpty(str)) {
            ApplicationC3307b applicationC3307b = ApplicationC3307b.f13548a;
            C1465z.m7463e(applicationC3307b, applicationC3307b.getString(C3137d.f13166a));
        } else if (C1464y.m7453f(str)) {
        } else {
            C1465z.m7463e(ApplicationC3307b.f13548a, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo10576f(Throwable th, String str) {
    }

    /* renamed from: g */
    protected abstract void mo10577g(T t);

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: h */
    public void mo10574c(BaseEntity<T> baseEntity) {
        if (baseEntity.getCode() == 200) {
            mo10577g(baseEntity.getData());
        } else if (baseEntity.getCode() == 888) {
            C1457t.m7416a();
        } else {
            mo10575e(baseEntity.getMsg());
            mo10576f(null, baseEntity.getMsg());
        }
    }

    @Override // p393d.p394a.AbstractC6887j
    public void onComplete() {
        m14826d();
    }
}
