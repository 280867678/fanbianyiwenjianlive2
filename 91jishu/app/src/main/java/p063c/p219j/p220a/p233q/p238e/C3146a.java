package p063c.p219j.p220a.p233q.p238e;

import android.app.Activity;
import androidx.core.app.C0433a;
import androidx.core.content.C0466c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: c.j.a.q.e.a */
/* loaded from: classes.dex */
public class C3146a {

    /* renamed from: c.j.a.q.e.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3147a {
        /* renamed from: a */
        void mo7982a();

        /* renamed from: b */
        void mo7981b();

        /* renamed from: c */
        void mo7980c();
    }

    /* renamed from: a */
    public static boolean m14981a(Activity activity, String... strArr) {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (String str : strArr) {
            if (C0466c.m24637b(activity, str) != 0) {
                arrayList.add(str);
                z = false;
            }
        }
        if (!z) {
            m14978d(activity, 12, (String[]) arrayList.toArray(new String[arrayList.size()]));
        }
        return z;
    }

    /* renamed from: b */
    public static void m14980b(Activity activity, String[] strArr, int[] iArr, AbstractC3147a abstractC3147a) {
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
            abstractC3147a.mo7982a();
        } else {
            m14979c(activity, abstractC3147a, strArr, arrayList, 0);
        }
    }

    /* renamed from: c */
    private static void m14979c(Activity activity, AbstractC3147a abstractC3147a, String[] strArr, List<Integer> list, int i) {
        if (C0433a.m24728o(activity, strArr[list.get(i).intValue()])) {
            abstractC3147a.mo7980c();
        } else if (i < list.size() - 1) {
            m14979c(activity, abstractC3147a, strArr, list, i + 1);
        } else {
            abstractC3147a.mo7981b();
        }
    }

    /* renamed from: d */
    private static void m14978d(Activity activity, int i, String... strArr) {
        C0433a.m24729n(activity, strArr, i);
    }
}
