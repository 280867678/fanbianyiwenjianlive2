package com.one.cucumber.utils;

import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.utils.am */
/* loaded from: classes4.dex */
public class C10632am {

    /* renamed from: a */
    private static int f36124a = 100;

    /* renamed from: b */
    private static ArrayList<String> f36125b = new ArrayList<>();

    /* renamed from: c */
    private static ArrayList<Integer> f36126c = new ArrayList<>();

    /* renamed from: d */
    private static ArrayList<Integer> f36127d = new ArrayList<>();

    /* renamed from: e */
    private static int f36128e;

    /* renamed from: a */
    public static String m36596a(ArrayList<String> arrayList, ArrayList<Integer> arrayList2) {
        C10624ag.m36660a("TCPLAYER", "sum=====START");
        f36125b.clear();
        f36126c.clear();
        f36125b.addAll(arrayList);
        f36126c.addAll(arrayList2);
        if (arrayList2.size() == 0 || arrayList.size() != arrayList2.size()) {
            C10624ag.m36660a("TCPLAYER", "sum=====END限制不符合，arrayWeight.size()=" + arrayList2.size() + "，arrayVideo.size()" + arrayList.size());
            return !TextUtils.isEmpty(arrayList.get(0)) ? arrayList.get(0) : "";
        } else if (arrayList.size() == 1) {
            return arrayList.get(0);
        } else {
            f36128e = 0;
            f36127d.clear();
            for (int i = 0; i < f36126c.size(); i++) {
                f36128e += f36126c.get(i).intValue();
                f36127d.add(Integer.valueOf(f36128e * f36124a));
                C10624ag.m36660a("TCPLAYER", "mArrayWeightVaule[i]=====" + f36127d.get(i));
            }
            f36128e *= f36124a;
            int b = C10680c.m36317b(f36128e);
            C10624ag.m36660a("TCPLAYER", "随机数randA=====" + b);
            int i2 = 0;
            while (true) {
                if (i2 >= f36127d.size()) {
                    i2 = -1;
                    break;
                } else if (f36127d.get(i2).intValue() >= b) {
                    C10624ag.m36660a("TCPLAYER", "符合条件===========mArrayWeightVaule.get(x)=" + f36127d.get(i2) + "，randA=" + b);
                    break;
                } else {
                    C10624ag.m36660a("TCPLAYER", "不符合条件===========mArrayWeightVaule.get(x)=" + f36127d.get(i2) + "，randA=" + b);
                    i2++;
                }
            }
            if (i2 > -1 && i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
            C10624ag.m36660a("TCPLAYER", "sum=====END,weight=====" + i2);
            return f36125b.get(0);
        }
    }
}
