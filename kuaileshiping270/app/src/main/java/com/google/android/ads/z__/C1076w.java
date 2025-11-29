package com.google.android.ads.z__;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.ArrayList;

/* renamed from: com.google.android.ads.z__.w */
/* loaded from: classes8.dex */
public class C1076w {
    /* renamed from: a */
    public static ArrayList m980a(Context context) {
        ArrayList arrayList = new ArrayList(2);
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            try {
                defaultDisplay.getRealMetrics(displayMetrics);
            } catch (NoSuchMethodError e) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            arrayList.add(0, Long.valueOf(displayMetrics.widthPixels));
            arrayList.add(1, Long.valueOf(displayMetrics.heightPixels));
            return arrayList;
        } catch (UnsupportedOperationException e2) {
            return null;
        }
    }
}
