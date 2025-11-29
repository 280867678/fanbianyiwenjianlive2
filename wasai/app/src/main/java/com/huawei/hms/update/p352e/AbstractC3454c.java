package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.huawei.hms.support.p344d.HMSLog;

/* compiled from: AbstractDialog.java */
/* renamed from: com.huawei.hms.update.e.c */
/* loaded from: classes.dex */
public abstract class AbstractC3454c {

    /* renamed from: a */
    private AlertDialog f16364a;

    /* renamed from: b */
    private AbsUpdateWizard f16365b;

    /* renamed from: a */
    protected abstract AlertDialog mo7854a();

    /* renamed from: a */
    private static int m7879a(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }

    /* renamed from: a */
    public void m7878a(AbsUpdateWizard bVar) {
        this.f16365b = bVar;
        if (m7873f() == null || m7873f().isFinishing()) {
            HMSLog.m7975d("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        this.f16364a = mo7854a();
        this.f16364a.setCanceledOnTouchOutside(false);
        this.f16364a.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.huawei.hms.update.e.c.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                AbstractC3454c.this.m7875d();
            }
        });
        this.f16364a.show();
    }

    /* renamed from: b */
    public void m7877b() {
        AlertDialog alertDialog = this.f16364a;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    /* renamed from: c */
    public void m7876c() {
        AlertDialog alertDialog = this.f16364a;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* renamed from: d */
    protected void m7875d() {
        AbsUpdateWizard bVar = this.f16365b;
        if (bVar != null) {
            bVar.mo7828a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m7874e() {
        AbsUpdateWizard bVar = this.f16365b;
        if (bVar != null) {
            bVar.mo7823b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: f */
    public Activity m7873f() {
        AbsUpdateWizard bVar = this.f16365b;
        if (bVar != null) {
            return bVar.m7881d();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public int m7872g() {
        return (m7879a(m7873f()) == 0 || Build.VERSION.SDK_INT < 16) ? 3 : 0;
    }
}
