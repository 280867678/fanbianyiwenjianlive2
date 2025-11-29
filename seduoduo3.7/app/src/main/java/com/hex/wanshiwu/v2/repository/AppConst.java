package com.hex.wanshiwu.v2.repository;

import android.os.Environment;
import com.hex.specific.config.SpecificConfig;
import com.hex.utils.util.ShareUtil;

/* renamed from: com.hex.wanshiwu.v2.repository.AppConst */
/* loaded from: classes2.dex */
public interface AppConst {

    /* renamed from: a */
    public static final String f32267a = ShareUtil.f28526c + "/data/%s/files/" + SpecificConfig.f28512e;

    /* renamed from: b */
    public static final String f32268b;

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append("/.qcl");
        f32268b = sb.toString();
    }
}
