package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C6232ao;
import com.xiaomi.push.C6572ig;
import com.xiaomi.push.C6578im;
import com.xiaomi.push.EnumC6463ev;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.m */
/* loaded from: classes2.dex */
public class C6276m {

    /* renamed from: a */
    private static Map<String, C6232ao.C6233a> f23920a = new HashMap();

    /* renamed from: b */
    private static Map<String, Long> f23921b = new HashMap();

    /* renamed from: c */
    private static C6277a f23922c;

    /* renamed from: com.xiaomi.mipush.sdk.m$a */
    /* loaded from: classes2.dex */
    public static class C6277a {
        /* renamed from: a */
        public void m2792a(String str, C6278n nVar) {
        }

        /* renamed from: b */
        public void m2791b(String str, C6278n nVar) {
        }
    }

    /* renamed from: a */
    public static void m2794a(Context context, C6572ig igVar) {
        C6232ao.C6233a aVar;
        String b = igVar.m1176b();
        if (igVar.m1183a() == 0 && (aVar = f23920a.get(b)) != null) {
            aVar.m2940a(igVar.f25509e, igVar.f25510f);
            C6232ao.m2965a(context).m2963a(b, aVar);
        }
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(igVar.f25509e)) {
            arrayList = new ArrayList();
            arrayList.add(igVar.f25509e);
        }
        C6278n a = C6284r.m2727a(EnumC6463ev.COMMAND_REGISTER.f24478a, arrayList, igVar.f25499a, igVar.f25508d, null);
        C6277a aVar2 = f23922c;
        if (aVar2 != null) {
            aVar2.m2792a(b, a);
        }
    }

    /* renamed from: a */
    public static void m2793a(Context context, C6578im imVar) {
        C6278n a = C6284r.m2727a(EnumC6463ev.COMMAND_UNREGISTER.f24478a, null, imVar.f25632a, imVar.f25640d, null);
        String a2 = imVar.m1066a();
        C6277a aVar = f23922c;
        if (aVar != null) {
            aVar.m2791b(a2, a);
        }
    }
}
