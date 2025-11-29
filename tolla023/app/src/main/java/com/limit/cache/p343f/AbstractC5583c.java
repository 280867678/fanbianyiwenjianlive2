package com.limit.cache.p343f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3416l;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p348ui.page.login.LoginObActivity;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1492v;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.p402o.AbstractC7270b;

/* renamed from: com.limit.cache.f.c */
/* loaded from: classes.dex */
public abstract class AbstractC5583c<T> implements AbstractC7256j<BaseEntity<T>> {

    /* renamed from: a */
    private final Context f23403a;

    /* renamed from: b */
    private final boolean f23404b;

    /* renamed from: c */
    private Dialog f23405c;

    public AbstractC5583c(Activity activity, boolean z) {
        this.f23403a = activity;
        this.f23404b = z;
    }

    /* renamed from: d */
    private void m7853d() {
        Dialog dialog = this.f23405c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f23405c.dismiss();
    }

    /* renamed from: e */
    private void m7852e(String str) {
        C5484n.m8219p(str);
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: a */
    public void mo248a(Throwable th) {
        C1474g.m21708a(th.toString());
        mo5536f(C1492v.m21640b(th));
        mo6488g(th, "");
        m7853d();
    }

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: b */
    public void mo247b(AbstractC7270b abstractC7270b) {
        if (this.f23404b) {
            Dialog m15466a = DialogC3416l.m15466a(this.f23403a);
            this.f23405c = m15466a;
            m15466a.show();
        }
    }

    /* renamed from: f */
    public void mo5536f(String str) {
        if (TextUtils.isEmpty(str)) {
            C1474g.m21706c("BaseObserver", "BaseObserver.onHandleError.msg=null");
        } else if (C1465a0.m21724g(str)) {
        } else {
            C1467b0.m21713e(ApplicationC5437b.f23061h, str);
        }
    }

    /* renamed from: g */
    public void mo6488g(Throwable th, String str) {
    }

    /* renamed from: h */
    public void mo7763h(int i, String str) {
        int i2;
        if (this.f23403a != null) {
            Bundle bundle = new Bundle();
            if (i == 4) {
                i2 = 0;
            } else if (i == 5) {
                i2 = 1;
            }
            bundle.putInt("type", i2);
            C5477j.m8321V(this.f23403a, LoginObActivity.class, bundle);
        }
        C1467b0.m21713e(ApplicationC5437b.f23061h, str);
    }

    /* renamed from: i */
    protected abstract void mo5480i(T t);

    @Override // p397d.p398a.AbstractC7256j
    /* renamed from: j */
    public void mo246c(BaseEntity<T> baseEntity) {
        if (baseEntity.getCode() == 0) {
            mo5480i(baseEntity.getData());
            return;
        }
        if (baseEntity.getCode() == 3) {
            m7852e(baseEntity.getMsg());
        } else if (baseEntity.getCode() != 4 && baseEntity.getCode() != 5) {
            mo5536f(baseEntity.getMsg());
            mo6488g(null, baseEntity.getMsg());
            return;
        } else {
            mo7763h(baseEntity.getCode(), baseEntity.getMsg());
        }
        mo5536f(baseEntity.getMsg());
    }

    @Override // p397d.p398a.AbstractC7256j
    public void onComplete() {
        m7853d();
    }
}
