package com.huawei.hms.update.p352e;

import android.app.AlertDialog;
import android.content.DialogInterface;
import com.huawei.hms.p331i.ResourceLoaderUtil;

/* renamed from: com.huawei.hms.update.e.k */
/* loaded from: classes.dex */
public class InstallConfirm extends AbstractC3454c {

    /* renamed from: a */
    private String f16373a = ResourceLoaderUtil.m8236d("hms_update_title");

    @Override // com.huawei.hms.update.p352e.AbstractC3454c
    /* renamed from: a */
    protected AlertDialog mo7854a() {
        int c = ResourceLoaderUtil.m8237c("hms_update_message_new");
        int c2 = ResourceLoaderUtil.m8237c("hms_install");
        AlertDialog.Builder builder = new AlertDialog.Builder(m7873f(), m7872g());
        builder.setMessage(m7873f().getString(c, new Object[]{this.f16373a}));
        builder.setPositiveButton(c2, new DialogInterface.OnClickListener() { // from class: com.huawei.hms.update.e.k.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                InstallConfirm.this.m7874e();
            }
        });
        builder.setNegativeButton(ResourceLoaderUtil.m8237c("hms_cancel"), new DialogInterface.OnClickListener() { // from class: com.huawei.hms.update.e.k.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                InstallConfirm.this.m7877b();
            }
        });
        return builder.create();
    }

    /* renamed from: a */
    public void m7856a(String str) {
        this.f16373a = str;
    }
}
