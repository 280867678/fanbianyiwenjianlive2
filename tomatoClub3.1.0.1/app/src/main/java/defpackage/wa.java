package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: Util.java */
/* renamed from: wa  reason: default package */
/* loaded from: classes.dex */
public class wa {
    public static int a(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static boolean a(List list) {
        return list == null || list.size() == 0;
    }
}
