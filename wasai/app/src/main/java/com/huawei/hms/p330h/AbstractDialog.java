package com.huawei.hms.p330h;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.h.a */
/* loaded from: classes.dex */
public abstract class AbstractDialog {

    /* renamed from: a */
    private Activity f16004a;

    /* renamed from: b */
    private AlertDialog f16005b;

    /* renamed from: c */
    private AbstractC3412a f16006c;

    /* compiled from: AbstractDialog.java */
    /* renamed from: com.huawei.hms.h.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3412a {
        /* renamed from: a */
        void mo8324a(AbstractDialog aVar);

        /* renamed from: b */
        void mo8323b(AbstractDialog aVar);
    }

    /* renamed from: a */
    protected abstract String mo8332a(Context context);

    /* renamed from: b */
    protected abstract String mo8330b(Context context);

    /* renamed from: c */
    protected abstract String mo8322c(Context context);

    /* renamed from: d */
    protected abstract String mo8321d(Context context);

    /* renamed from: e */
    private static int m8326e(Context context) {
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier("androidhwext:style/Theme.Emui", null, null);
    }

    /* renamed from: a */
    protected AlertDialog m8334a(Activity activity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(m8327e(), m8325f());
        String c = mo8322c(activity);
        if (c != null) {
            builder.setTitle(c);
        }
        String a = mo8332a((Context) activity);
        if (a != null) {
            builder.setMessage(a);
        }
        String b = mo8330b(activity);
        if (b != null) {
            builder.setPositiveButton(b, new DialogInterface.OnClickListener() { // from class: com.huawei.hms.h.a.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractDialog.this.m8328d();
                }
            });
        }
        String d = mo8321d(activity);
        if (d != null) {
            builder.setNegativeButton(d, new DialogInterface.OnClickListener() { // from class: com.huawei.hms.h.a.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractDialog.this.m8335a();
                }
            });
        }
        return builder.create();
    }

    /* renamed from: a */
    public void m8333a(Activity activity, AbstractC3412a aVar) {
        this.f16004a = activity;
        this.f16006c = aVar;
        Activity activity2 = this.f16004a;
        if (activity2 == null || activity2.isFinishing()) {
            HMSLog.m7975d("AbstractDialog", "In show, The activity is null or finishing.");
            return;
        }
        this.f16005b = m8334a(this.f16004a);
        this.f16005b.setCanceledOnTouchOutside(false);
        this.f16005b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.huawei.hms.h.a.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                AbstractDialog.this.m8329c();
            }
        });
        this.f16005b.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.huawei.hms.h.a.4
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (4 != i || keyEvent.getAction() != 1) {
                    return false;
                }
                AbstractDialog.this.m8335a();
                return true;
            }
        });
        this.f16005b.show();
    }

    /* renamed from: a */
    public void m8335a() {
        AlertDialog alertDialog = this.f16005b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    /* renamed from: b */
    public void m8331b() {
        AlertDialog alertDialog = this.f16005b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* renamed from: c */
    protected void m8329c() {
        AbstractC3412a aVar = this.f16006c;
        if (aVar != null) {
            aVar.mo8323b(this);
        }
    }

    /* renamed from: d */
    protected void m8328d() {
        AbstractC3412a aVar = this.f16006c;
        if (aVar != null) {
            aVar.mo8324a(this);
        }
    }

    /* renamed from: e */
    protected Activity m8327e() {
        return this.f16004a;
    }

    /* renamed from: f */
    protected int m8325f() {
        return (m8326e(this.f16004a) == 0 || Build.VERSION.SDK_INT < 16) ? 3 : 0;
    }
}
