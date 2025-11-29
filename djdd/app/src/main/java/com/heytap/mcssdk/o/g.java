package com.heytap.mcssdk.o;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.a;
import com.heytap.mcssdk.n.b;
import com.heytap.mcssdk.n.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5381a = "type";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5382b = "count";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5383c = "list";

    /* renamed from: d  reason: collision with root package name */
    private static final int f5384d = 1017;

    public static void a(Context context, e eVar) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(eVar);
        a(context, linkedList);
    }

    public static void a(Context context, List<e> list) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        e.a(m4404("㒗䡵짩ﾊ㒎䡶징ﾍ㒊䡕짎ﾞ㒊䡯짉ﾋ㒗䡥째ﾆ㒳䡥짉ￅ").intern() + a(context) + m4404("㓒䡪짓ﾌ㒊䠦짉ﾖ㒄䡣즀").intern() + linkedList.size());
        if (linkedList.size() > 0 && a(context)) {
            b(context, linkedList);
        }
    }

    private static boolean a(Context context) {
        String a2 = a.a(context);
        return i.c(context, a2) && i.a(context, a2) >= f5384d;
    }

    private static void b(Context context, List<e> list) {
        try {
            Intent intent = new Intent();
            intent.setAction(a.c(context));
            intent.setPackage(a.a(context));
            intent.putExtra(m4404("㒟䡶짊ﾯ㒟䡥집ﾞ㒙䡣").intern(), context.getPackageName());
            intent.putExtra(m4404("㒊䡿짊ﾚ").intern(), b.COMMAND_STATISTIC);
            intent.putExtra(m4404("㒝䡩짏ﾑ㒊").intern(), list.size());
            ArrayList<String> arrayList = new ArrayList<>();
            for (e eVar : list) {
                arrayList.add(eVar.h());
            }
            intent.putStringArrayListExtra(m4404("㒒䡯짉ﾋ").intern(), arrayList);
            context.startService(intent);
        } catch (Exception e2) {
            e.b(m4404("㒍䡲짛ﾋ㒗䡵짎ﾖ㒝䡋짟ﾌ㒍䡧짝ﾚ㓓䠫짿ﾇ㒝䡣짊ﾋ㒗䡩짔").intern() + e2.getMessage());
        }
    }

    /* renamed from: ًًًٌٍَُِّّّّّْٜٕٜٕٜٟٟٙٛٚٛٚٝٛٓ٘ٛٚٓٞٝٙٞٙٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4403(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1600764992;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍَُُُِّّّْْْْٕٟٜٜٕٟٜٟٖٕٟٟٝ٘ٝٓٝٙ٘ٔٛٛٔٚٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4404(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13566));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18438));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51642));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
