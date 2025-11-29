package com.hex.wanshiwu.base;

import android.os.Environment;
import java.io.File;

/* renamed from: com.hex.wanshiwu.base.C */
/* loaded from: classes2.dex */
public final class C4191C {

    /* renamed from: com.hex.wanshiwu.base.C$http */
    /* loaded from: classes2.dex */
    public static final class C4192http {
    }

    /* renamed from: com.hex.wanshiwu.base.C$uploadImage */
    /* loaded from: classes2.dex */
    public static final class uploadImage {

        /* renamed from: b */
        public static final String f28551b;

        /* renamed from: a */
        public static final String f28550a = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "SnailBD_1.0" + File.separator;

        /* renamed from: c */
        public static final String f28552c = f28550a + "headPic.png";

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(f28550a);
            sb.append("temp.jpg");
            f28551b = sb.toString();
        }
    }
}
