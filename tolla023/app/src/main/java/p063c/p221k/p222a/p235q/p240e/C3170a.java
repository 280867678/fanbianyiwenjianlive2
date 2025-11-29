package p063c.p221k.p222a.p235q.p240e;

import android.app.Activity;
import androidx.core.app.C0433a;
import androidx.core.content.C0466c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c.k.a.q.e.a */
/* loaded from: classes.dex */
public class C3170a {

    /* renamed from: c.k.a.q.e.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3171a {
        /* renamed from: a */
        void mo8892a();

        /* renamed from: b */
        void mo8891b();

        /* renamed from: c */
        void mo8890c();
    }

    /* renamed from: a */
    public static boolean m15982a(Activity activity, String... strArr) {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (String str : strArr) {
            if (C0466c.m25672b(activity, str) != 0) {
                arrayList.add(str);
                z = false;
            }
        }
        if (!z) {
            m15979d(activity, 12, (String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        return z;
    }

    /* renamed from: b */
    public static void m15981b(Activity activity, String[] strArr, int[] iArr, AbstractC3171a abstractC3171a) {
        int length = iArr.length;
        ArrayList arrayList = new ArrayList();
        if (length > 0) {
            for (int i = 0; i < length; i++) {
                if (iArr[i] != 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
        }
        if (arrayList.size() == 0) {
            abstractC3171a.mo8892a();
        } else {
            m15980c(activity, abstractC3171a, strArr, arrayList, 0);
        }
    }

    /* renamed from: c */
    private static void m15980c(Activity activity, AbstractC3171a abstractC3171a, String[] strArr, List<Integer> list, int i) {
        if (C0433a.m25763o(activity, strArr[list.get(i).intValue()])) {
            abstractC3171a.mo8890c();
        } else if (i < list.size() - 1) {
            m15980c(activity, abstractC3171a, strArr, list, i + 1);
        } else {
            abstractC3171a.mo8891b();
        }
    }

    /* renamed from: d */
    private static void m15979d(Activity activity, int i, String... strArr) {
        C0433a.m25764n(activity, strArr, i);
    }
}
