package f.c.j;

import com.alibaba.fastjson.JSON;
import f.b.c.e;
import f.c.d.h;
import f.c.d.i;

/* compiled from: MtopConvert.java */
/* loaded from: classes.dex */
public class b {
    public static <T> T a(byte[] bArr, Class<T> cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            e.b("mtopsdk.MtopConvert", "[jsonToOutputDO]outputClass is null or jsonData is blank");
            return null;
        }
        try {
            return (T) JSON.parseObject(new String(bArr, "UTF-8"), cls);
        } catch (Throwable th) {
            e.a("mtopsdk.MtopConvert", "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th);
            return null;
        }
    }

    @Deprecated
    public static f.c.d.b b(byte[] bArr, Class<?> cls) {
        if (cls == null || bArr == null || bArr.length == 0) {
            e.b("mtopsdk.MtopConvert", "[jsonToOutputDO]outClass is null or jsonData is blank");
            return null;
        }
        try {
            return (f.c.d.b) JSON.parseObject(new String(bArr, "UTF-8"), cls);
        } catch (Throwable th) {
            e.a("mtopsdk.MtopConvert", "[jsonToOutputDO]invoke JSON.parseObject error ---Class=" + cls.getName(), th);
            return null;
        }
    }

    public static <T> T a(i iVar, Class<T> cls) {
        if (cls != null && iVar != null) {
            return (T) a(iVar.b(), cls);
        }
        e.b("mtopsdk.MtopConvert", "outputClass is null or mtopResponse is null");
        return null;
    }

    @Deprecated
    public static f.c.d.b b(i iVar, Class<?> cls) {
        if (cls != null && iVar != null) {
            return b(iVar.b(), cls);
        }
        e.b("mtopsdk.MtopConvert", "outClass is null or response is null");
        return null;
    }

    public static h a(f.c.d.e eVar) {
        if (eVar == null) {
            return null;
        }
        return h.a(eVar);
    }

    public static h a(Object obj) {
        if (obj == null) {
            return null;
        }
        return h.a(obj);
    }
}
