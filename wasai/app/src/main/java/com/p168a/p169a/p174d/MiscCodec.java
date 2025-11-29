package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONStreamAware;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.Currency;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: com.a.a.d.an */
/* loaded from: classes.dex */
public class MiscCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: b */
    private static Method f7649b;

    /* renamed from: a */
    public static final MiscCodec f7648a = new MiscCodec();

    /* renamed from: c */
    private static boolean f7650c = false;

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 4;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        String str;
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == SimpleDateFormat.class) {
            str = ((SimpleDateFormat) obj).toPattern();
            if (baVar.m17017a(SerializerFeature.WriteClassName) && obj.getClass() != type) {
                baVar.write(123);
                baVar.m17000c(JSON.f7382c);
                agVar.m17075b(obj.getClass().getName());
                baVar.m17023a(',', "val", str);
                baVar.write(125);
                return;
            }
        } else if (cls == Class.class) {
            str = ((Class) obj).getName();
        } else if (cls == InetSocketAddress.class) {
            InetSocketAddress inetSocketAddress = (InetSocketAddress) obj;
            InetAddress address = inetSocketAddress.getAddress();
            baVar.write(123);
            if (address != null) {
                baVar.m17000c("address");
                agVar.m17073c(address);
                baVar.write(44);
            }
            baVar.m17000c("port");
            baVar.m17001c(inetSocketAddress.getPort());
            baVar.write(125);
            return;
        } else if (obj instanceof File) {
            str = ((File) obj).getPath();
        } else if (obj instanceof InetAddress) {
            str = ((InetAddress) obj).getHostAddress();
        } else if (obj instanceof TimeZone) {
            str = ((TimeZone) obj).getID();
        } else if (obj instanceof Currency) {
            str = ((Currency) obj).getCurrencyCode();
        } else if (obj instanceof JSONStreamAware) {
            ((JSONStreamAware) obj).mo16825a(baVar);
            return;
        } else if (obj instanceof Iterator) {
            m17054a(agVar, baVar, (Iterator) obj);
            return;
        } else if (obj instanceof Iterable) {
            m17054a(agVar, baVar, ((Iterable) obj).iterator());
            return;
        } else if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (key instanceof String) {
                String str2 = (String) key;
                if (value instanceof String) {
                    baVar.m17006b('{', str2, (String) value);
                } else {
                    baVar.write(123);
                    baVar.m17000c(str2);
                    agVar.m17073c(value);
                }
            } else {
                baVar.write(123);
                agVar.m17073c(key);
                baVar.write(58);
                agVar.m17073c(value);
            }
            baVar.write(125);
            return;
        } else if (obj.getClass().getName().equals("net.sf.json.JSONNull")) {
            baVar.m17007b();
            return;
        } else {
            throw new JSONException("not support class : " + cls);
        }
        baVar.m17012a(str);
    }

    /* renamed from: a */
    protected void m17054a(JSONSerializer agVar, SerializeWriter baVar, Iterator<?> it2) {
        baVar.write(91);
        int i = 0;
        while (it2.hasNext()) {
            if (i != 0) {
                baVar.write(44);
            }
            agVar.m17073c(it2.next());
            i++;
        }
        baVar.write(93);
    }

    /* JADX WARN: Type inference failed for: r8v23, types: [T, java.text.SimpleDateFormat] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T mo16974a(com.p168a.p169a.p172c.DefaultJSONParser r8, java.lang.reflect.Type r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.MiscCodec.mo16974a(com.a.a.c.a, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
