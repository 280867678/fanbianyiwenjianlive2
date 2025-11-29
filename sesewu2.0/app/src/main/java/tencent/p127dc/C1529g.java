package tencent.p127dc;

import java.util.ArrayList;
import java.util.List;
import tencent.p071bk.QiuKuiService;
import tencent.p203fo.XiaoZhuShiPinService;
import tencent.p347kd.AiQuService;
import tencent.p750xd.BaleService;

/* compiled from: AppConst.java */
/* renamed from: tencent.dc.g */
/* loaded from: classes.dex */
public class C1529g {

    /* renamed from: a */
    public static int f7577a;

    /* renamed from: b */
    public static List<String> f7578b;

    static {
        ArrayList arrayList = new ArrayList(4);
        f7578b = arrayList;
        arrayList.add(AiQuService.class.getName());
        f7578b.add(XiaoZhuShiPinService.class.getName());
        f7578b.add(BaleService.class.getName());
        f7578b.add(QiuKuiService.class.getName());
    }

    /* renamed from: a */
    public static String m9083a() {
        String str = f7578b.get(f7577a % 4);
        f7577a++;
        return str;
    }
}
