package com.huawei.hms.update.p352e;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import com.huawei.hms.p331i.ResourceLoaderUtil;

/* renamed from: com.huawei.hms.update.e.e */
/* loaded from: classes.dex */
public class CheckProgress extends AbstractC3454c {
    @Override // com.huawei.hms.update.p352e.AbstractC3454c
    /* renamed from: a */
    public AlertDialog mo7854a() {
        ProgressDialog progressDialog = new ProgressDialog(m7873f(), m7872g());
        progressDialog.setMessage(ResourceLoaderUtil.m8236d("hms_checking"));
        progressDialog.setCanceledOnTouchOutside(false);
        return progressDialog;
    }
}
