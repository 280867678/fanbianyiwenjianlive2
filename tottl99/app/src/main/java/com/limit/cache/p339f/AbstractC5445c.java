package com.limit.cache.p339f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3327i;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.p337d.C5358m;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1458u;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.p398o.AbstractC6901b;

/* renamed from: com.limit.cache.f.c */
/* loaded from: classes.dex */
public abstract class AbstractC5445c<T> implements AbstractC6887j<BaseEntity<T>> {

    /* renamed from: a */
    private final Context f20947a;

    /* renamed from: b */
    private final boolean f20948b;

    /* renamed from: c */
    private Dialog f20949c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5445c(Activity activity, boolean z) {
        this.f20947a = activity;
        this.f20948b = z;
    }

    /* renamed from: d */
    private void m24264d() {
        Dialog dialog = this.f20949c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f20949c.dismiss();
    }

    /* renamed from: e */
    private void m24265e(String str) {
        C5358m.m23907p(str);
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: a */
    public void mo10572a(Throwable th) {
        C1441g.m7353a(th.toString());
        mo19353f(C1458u.m7418b(th));
        mo21076g(th, "");
        m24264d();
    }

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: b */
    public void mo10573b(AbstractC6901b abstractC6901b) {
        if (this.f20948b) {
            Dialog m15268a = DialogC3327i.m15268a(this.f20947a);
            this.f20949c = m15268a;
            m15268a.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo19353f(String str) {
        if (TextUtils.isEmpty(str)) {
            C1441g.m7355c("BaseObserver", "BaseObserver.onHandleError.msg=null");
        } else if (C1464y.m7453f(str)) {
        } else {
            C1465z.m7463e(ApplicationC5319b.f20658h, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo21076g(Throwable th, String str) {
    }

    /* renamed from: h */
    protected abstract void mo19264h(T t);

    @Override // p393d.p394a.AbstractC6887j
    /* renamed from: i */
    public void mo10574c(BaseEntity<T> baseEntity) {
        if (baseEntity.getCode() == 0) {
            mo19264h(baseEntity.getData());
            return;
        }
        if (baseEntity.getCode() == 3) {
            m24265e(baseEntity.getMsg());
        } else if (baseEntity.getCode() != 4 && baseEntity.getCode() != 5) {
            mo19353f(baseEntity.getMsg());
            mo21076g(null, baseEntity.getMsg());
            return;
        }
        mo19353f(baseEntity.getMsg());
    }

    @Override // p393d.p394a.AbstractC6887j
    public void onComplete() {
        m24264d();
    }
}
