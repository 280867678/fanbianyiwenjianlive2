package defpackage;

import android.os.Environment;
import android.os.StatFs;

/* compiled from: SDCardUtils.java */
/* renamed from: s4  reason: default package */
/* loaded from: classes.dex */
public class s4 {
    public static long a() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }
}
