package com.huawei.updatesdk.service.p378g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.service.otaupdate.C3593i;
import com.huawei.updatesdk.service.p377f.C3553b;

/* renamed from: com.huawei.updatesdk.service.g.a */
/* loaded from: classes.dex */
public class C3556a {

    /* renamed from: a */
    private AbstractC3563b f16608a;

    /* renamed from: b */
    private Context f16609b;

    /* renamed from: c */
    private String f16610c;

    /* renamed from: d */
    private CharSequence f16611d;

    /* renamed from: e */
    private AlertDialog f16612e;

    /* renamed from: f */
    private AlertDialog.Builder f16613f;

    /* renamed from: g */
    private DialogInterface.OnShowListener f16614g;

    /* renamed from: h */
    private DialogInterface.OnDismissListener f16615h;

    /* renamed from: com.huawei.updatesdk.service.g.a$a */
    /* loaded from: classes.dex */
    public enum EnumC3561a {
        CONFIRM,
        CANCEL
    }

    /* renamed from: com.huawei.updatesdk.service.g.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC3562b {
        /* renamed from: a */
        void mo7400a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C3556a(Context context, String str, CharSequence charSequence) {
        this.f16609b = context;
        this.f16610c = str;
        this.f16611d = charSequence;
        this.f16613f = new AlertDialog.Builder(context);
        this.f16613f.setTitle(this.f16610c);
        this.f16613f.setPositiveButton(C3593i.m7344b(context, "upsdk_third_app_dl_sure_cancel_download"), (DialogInterface.OnClickListener) null);
        this.f16613f.setNegativeButton(C3593i.m7344b(context, "upsdk_cancel"), (DialogInterface.OnClickListener) null);
        this.f16613f.setMessage(this.f16611d);
    }

    /* renamed from: a */
    public static C3556a m7457a(Context context, String str, CharSequence charSequence) {
        return (!(context instanceof Activity) || !((Activity) context).isFinishing()) ? new C3556a(context, str, charSequence) : new C3564c(context, str, charSequence);
    }

    /* renamed from: a */
    public void m7459a() {
        AlertDialog.Builder builder = this.f16613f;
        if (builder != null) {
            builder.setNegativeButton((CharSequence) null, (DialogInterface.OnClickListener) null);
        }
    }

    /* renamed from: a */
    public void m7458a(int i, int i2) {
        if (C3553b.m7475a().m7473b() >= 11) {
            Button button = null;
            AlertDialog alertDialog = this.f16612e;
            if (alertDialog != null) {
                button = alertDialog.getButton(-1);
            }
            if (button != null) {
                button.setBackgroundResource(i);
                button.setTextColor(this.f16609b.getResources().getColor(i2));
            }
        }
    }

    /* renamed from: a */
    public void m7456a(DialogInterface.OnDismissListener onDismissListener) {
        this.f16615h = onDismissListener;
    }

    /* renamed from: a */
    public void m7455a(DialogInterface.OnKeyListener onKeyListener) {
        AlertDialog alertDialog = this.f16612e;
        if (alertDialog != null) {
            alertDialog.setOnKeyListener(onKeyListener);
        }
    }

    /* renamed from: a */
    public void m7454a(DialogInterface.OnShowListener onShowListener) {
        this.f16614g = onShowListener;
    }

    /* renamed from: a */
    public void m7453a(View view) {
        ImageView imageView;
        if (this.f16613f != null) {
            int b = C3553b.m7475a().m7473b();
            if ((b < 11 || b >= 17) && (imageView = (ImageView) view.findViewById(C3593i.m7346a(view.getContext(), "divider"))) != null) {
                imageView.setVisibility(8);
            }
            this.f16613f.setMessage((CharSequence) null);
            this.f16613f.setView(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7452a(com.huawei.updatesdk.service.p378g.C3556a.EnumC3561a r2, java.lang.String r3) {
        /*
            r1 = this;
            android.app.AlertDialog r0 = r1.f16612e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            com.huawei.updatesdk.service.g.a$a r0 = com.huawei.updatesdk.service.p378g.C3556a.EnumC3561a.CONFIRM
            if (r2 != r0) goto L_0x0011
            android.app.AlertDialog r2 = r1.f16612e
            r0 = -1
        L_0x000c:
            android.widget.Button r2 = r2.getButton(r0)
            goto L_0x001a
        L_0x0011:
            com.huawei.updatesdk.service.g.a$a r0 = com.huawei.updatesdk.service.p378g.C3556a.EnumC3561a.CANCEL
            if (r2 != r0) goto L_0x0019
            android.app.AlertDialog r2 = r1.f16612e
            r0 = -2
            goto L_0x000c
        L_0x0019:
            r2 = 0
        L_0x001a:
            if (r2 != 0) goto L_0x001d
            return
        L_0x001d:
            r2.setText(r3)
            r3 = 1
            r2.setAllCaps(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.service.p378g.C3556a.m7452a(com.huawei.updatesdk.service.g.a$a, java.lang.String):void");
    }

    /* renamed from: a */
    public void mo7444a(AbstractC3562b bVar) {
        Context context = this.f16609b;
        if (context == null || ((Activity) context).isFinishing()) {
            if (bVar != null) {
                bVar.mo7400a();
            }
        } else if (!m7448b()) {
            try {
                this.f16612e = this.f16613f.create();
                this.f16612e.setCanceledOnTouchOutside(false);
                this.f16612e.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.huawei.updatesdk.service.g.a.1
                    @Override // android.content.DialogInterface.OnShowListener
                    public void onShow(DialogInterface dialogInterface) {
                        AlertDialog alertDialog = (AlertDialog) dialogInterface;
                        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.huawei.updatesdk.service.g.a.1.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (C3556a.this.f16608a != null) {
                                    C3556a.this.f16608a.mo7402a();
                                }
                            }
                        });
                        Button button = alertDialog.getButton(-2);
                        if (button != null) {
                            button.setOnClickListener(new View.OnClickListener() { // from class: com.huawei.updatesdk.service.g.a.1.2
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    if (C3556a.this.f16608a != null) {
                                        C3556a.this.f16608a.mo7401b();
                                    }
                                }
                            });
                        }
                        if (C3556a.this.f16614g != null) {
                            C3556a.this.f16614g.onShow(dialogInterface);
                        }
                    }
                });
                this.f16612e.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.huawei.updatesdk.service.g.a.2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        if (C3556a.this.f16615h != null) {
                            C3556a.this.f16615h.onDismiss(dialogInterface);
                        }
                    }
                });
                this.f16612e.show();
                this.f16612e.getButton(-1).requestFocus();
            } catch (Exception e) {
                if (bVar != null) {
                    bVar.mo7400a();
                }
                C3484a.m7780a("BaseAlertDialog", "show dlg error, e: ", e);
            }
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("show dlg error, mContext = ");
            sb.append(this.f16609b);
            sb.append(", mContext.isFinishing is ");
            Context context2 = this.f16609b;
            sb.append(context2 == null ? "mContext == null" : Boolean.valueOf(((Activity) context2).isFinishing()));
            C3484a.m7777d("BaseAlertDialog", sb.toString());
        }
    }

    /* renamed from: a */
    public void m7450a(AbstractC3563b bVar) {
        this.f16608a = bVar;
    }

    /* renamed from: a */
    public void m7449a(boolean z) {
        AlertDialog alertDialog = this.f16612e;
        if (alertDialog != null) {
            alertDialog.setCancelable(z);
        }
    }

    /* renamed from: b */
    public boolean m7448b() {
        AlertDialog alertDialog = this.f16612e;
        return alertDialog != null && alertDialog.isShowing();
    }

    /* renamed from: c */
    public void m7446c() {
        try {
            if (this.f16612e != null) {
                this.f16612e.dismiss();
                this.f16612e = null;
            }
        } catch (IllegalArgumentException unused) {
            C3484a.m7781a("BaseAlertDialog", "dialog dismiss IllegalArgumentException");
        }
    }
}
