package tencent.p686vb;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import tencent.p468oa.C4098j;
import tencent.p468oa.FieldNamingPolicy;
import tencent.p468oa.LongSerializationPolicy;
import tencent.p530qa.Excluder;

/* renamed from: tencent.vb.b */
/* loaded from: classes.dex */
public class GsonUtil {

    /* renamed from: a */
    public static final C4098j f22559a = new C4098j();

    /* renamed from: b */
    public static final C4098j f22560b;

    static {
        Excluder oVar = Excluder.f18073c;
        LongSerializationPolicy xVar = LongSerializationPolicy.f16364a;
        FieldNamingPolicy cVar = FieldNamingPolicy.f16337a;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size() + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        f22560b = new C4098j(oVar, cVar, hashMap, true, false, false, true, false, false, false, xVar, null, 2, 2, arrayList, arrayList2, arrayList3);
    }

    /* renamed from: a */
    public static <T> T m2231a(String str, Class cls) {
        try {
            return (T) f22559a.m5369b(str, cls);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static <T> T m2230b(String str, Type type) {
        try {
            return (T) f22559a.m5368c(str, type);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m2229c(Object obj) {
        return f22559a.m5363h(obj);
    }
}
