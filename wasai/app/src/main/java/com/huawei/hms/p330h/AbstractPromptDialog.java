package com.huawei.hms.p330h;

import android.content.Context;
import com.huawei.hms.p331i.ResourceLoaderUtil;

/* renamed from: com.huawei.hms.h.b */
/* loaded from: classes.dex */
public abstract class AbstractPromptDialog extends AbstractDialog {
    @Override // com.huawei.hms.p330h.AbstractDialog
    /* renamed from: d */
    protected String mo8321d(Context context) {
        return null;
    }

    @Override // com.huawei.hms.p330h.AbstractDialog
    /* renamed from: c */
    protected String mo8322c(Context context) {
        if (ResourceLoaderUtil.m8242a() == null) {
            ResourceLoaderUtil.m8241a(context);
        }
        return ResourceLoaderUtil.m8236d("hms_bindfaildlg_title");
    }
}
