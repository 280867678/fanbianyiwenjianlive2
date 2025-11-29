package com.limit.cache.p338f;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import com.basics.frame.bean.BaseEntity;
import com.basics.frame.widget.DialogC3345i;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.p336d.C5383m;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1476u;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;

/* renamed from: com.limit.cache.f.c */
/* loaded from: classes.dex */
public abstract class AbstractC5471c<T> implements AbstractC6914j<BaseEntity<T>> {

    /* renamed from: a */
    private final Context f23099a;

    /* renamed from: b */
    private final boolean f23100b;

    /* renamed from: c */
    private Dialog f23101c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5471c(Activity activity, boolean z) {
        this.f23099a = activity;
        this.f23100b = z;
    }

    /* renamed from: d */
    private void m7115d() {
        Dialog dialog = this.f23101c;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f23101c.dismiss();
    }

    /* renamed from: e */
    private void m7114e(String str) {
        C5383m.m7427p(str);
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: a */
    public void mo216a(Throwable th) {
        C1459g.m20687a(th.toString());
        mo5405f(C1476u.m20627b(th));
        mo6181g(th, "");
        m7115d();
    }

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: b */
    public void mo215b(AbstractC6928b abstractC6928b) {
        if (this.f23100b) {
            Dialog m14542a = DialogC3345i.m14542a(this.f23099a);
            this.f23101c = m14542a;
            m14542a.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public void mo5405f(String str) {
        if (TextUtils.isEmpty(str)) {
            C1459g.m20685c("BaseObserver", "BaseObserver.onHandleError.msg=null");
        } else if (C1482y.m20592f(str)) {
        } else {
            C1483z.m20581e(ApplicationC5344b.f22811h, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void mo6181g(Throwable th, String str) {
    }

    /* renamed from: h */
    protected abstract void mo5349h(T t);

    @Override // p392d.p393a.AbstractC6914j
    /* renamed from: i */
    public void mo214c(BaseEntity<T> baseEntity) {
        if (baseEntity.getCode() == 0) {
            mo5349h(baseEntity.getData());
            return;
        }
        if (baseEntity.getCode() == 3) {
            m7114e(baseEntity.getMsg());
        } else if (baseEntity.getCode() != 4 && baseEntity.getCode() != 5) {
            mo5405f(baseEntity.getMsg());
            mo6181g(null, baseEntity.getMsg());
            return;
        }
        mo5405f(baseEntity.getMsg());
    }

    @Override // p392d.p393a.AbstractC6914j
    public void onComplete() {
        m7115d();
    }
}
