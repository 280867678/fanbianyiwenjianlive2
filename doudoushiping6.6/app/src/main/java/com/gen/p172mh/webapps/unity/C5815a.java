package com.gen.p172mh.webapps.unity;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.amazonaws.services.p092s3.internal.Constants;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import org.seamless.xhtml.XHTML;

/* renamed from: com.gen.mh.webapps.unity.a */
/* loaded from: classes4.dex */
public class C5815a extends Plugin {

    /* renamed from: f */
    public static Stack f16848f = new Stack();

    /* renamed from: g */
    public static int f16849g = 1638;

    /* renamed from: a */
    public Map<String, Class<Unity>> f16850a = new HashMap();

    /* renamed from: b */
    Map<String, Map<String, Method>> f16851b = new HashMap();

    /* renamed from: c */
    Map<String, Map<String, Field>> f16852c = new HashMap();

    /* renamed from: d */
    public Map<String, Object> f16853d = new HashMap();

    /* renamed from: e */
    public Map<String, Object> f16854e = new HashMap();

    public C5815a() {
        super("unity");
        f16848f.push(this.f16854e);
    }

    /* renamed from: a */
    public <T extends Unity> void m51454a(Class<T> cls, String str) {
        if (!str.startsWith("@")) {
            str = "@" + str;
        }
        this.f16850a.put(str, cls);
    }

    /* renamed from: a */
    public void m51456a(Unity unity, String str) {
        m51455a(unity, str, null);
    }

    /* renamed from: a */
    public void m51455a(Unity unity, String str, Object obj) {
        try {
            if (!str.startsWith("@")) {
                str = "@" + str;
            }
            unity.setWebViewFragment(getWebViewFragment());
            unity.setExecutor(getExecutor());
            unity.onInitialize(obj);
            unity.setId(str);
            this.f16853d.put(str, unity);
            unity.onReady();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("UnityPlugin", str);
        Map map = (Map) new Gson().fromJson(str, (Class<Object>) Map.class);
        if (map != null) {
            String str2 = (String) map.get("action");
            char c = 65535;
            switch (str2.hashCode()) {
                case -1183693704:
                    if (str2.equals("invoke")) {
                        c = 1;
                        break;
                    }
                    break;
                case 108960:
                    if (str2.equals("new")) {
                        c = 2;
                        break;
                    }
                    break;
                case 3143097:
                    if (str2.equals("find")) {
                        c = 0;
                        break;
                    }
                    break;
                case 539043005:
                    if (str2.equals("push.state")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1557372922:
                    if (str2.equals("destroy")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1649844916:
                    if (str2.equals("pop.state")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                m51452a((String) map.get(TransferTable.f7663g), bVar);
            } else if (c == 1) {
                m51451a(map, bVar);
            } else if (c == 2) {
                m51447b(map, bVar);
            } else if (c == 3) {
                m51446c(map, bVar);
            } else if (c == 4) {
                m51458a();
            } else if (c == 5) {
                m51450b();
            }
        }
    }

    /* renamed from: a */
    private void m51452a(String str, Plugin.AbstractC5681b bVar) {
        Method[] methods;
        if (this.f16850a.containsKey(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", XHTML.ATTR.CLASS);
            hashMap.put(TransferTable.f7663g, str);
            Class<Unity> cls = this.f16850a.get(str);
            ArrayList arrayList = new ArrayList();
            if (cls != null) {
                for (Method method : cls.getMethods()) {
                    if (Modifier.isStatic(method.getModifiers())) {
                        arrayList.add(method.getName());
                    }
                }
            }
            hashMap.put(C16398a.f51290X, true);
            hashMap.put("methods", arrayList);
            bVar.response(hashMap);
        }
        if (this.f16853d.containsKey(str)) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("type", "object");
            hashMap2.put(TransferTable.f7663g, str);
            Object obj = this.f16853d.get(str);
            if (obj == null) {
                hashMap2.put(C16398a.f51290X, false);
                bVar.response(hashMap2);
                return;
            } else if (obj instanceof Function) {
                hashMap2.put("type", "method");
                hashMap2.put(C16398a.f51290X, true);
                bVar.response(hashMap2);
                return;
            } else if (obj instanceof Unity) {
                hashMap2.put("methods", ((Unity) obj).getMethods());
                hashMap2.put(C16398a.f51290X, true);
                bVar.response(hashMap2);
                return;
            }
        }
        if (this.f16854e.containsKey(str)) {
            HashMap hashMap3 = new HashMap();
            hashMap3.put("type", "object");
            hashMap3.put(TransferTable.f7663g, str);
            Object obj2 = this.f16854e.get(str);
            if (obj2 == null) {
                hashMap3.put(C16398a.f51290X, false);
                bVar.response(hashMap3);
            } else if (obj2 instanceof Function) {
                hashMap3.put("type", "method");
                hashMap3.put(C16398a.f51290X, true);
                bVar.response(hashMap3);
            } else if (obj2 instanceof Unity) {
                hashMap3.put("methods", ((Unity) obj2).getMethods());
                hashMap3.put(C16398a.f51290X, true);
                bVar.response(hashMap3);
            }
        }
    }

    /* renamed from: a */
    private void m51451a(Map map, final Plugin.AbstractC5681b bVar) {
        Method[] methods;
        if (map.get(TransferTable.f7663g) != null && map.get(TransferTable.f7663g).toString().length() > 0) {
            String obj = map.get(TransferTable.f7663g).toString();
            if (this.f16854e.containsKey(obj)) {
                Unity unity = (Unity) this.f16854e.get(obj);
                if (unity != null) {
                    String str = (String) map.get("method");
                    if (map.get("method") == null && (unity instanceof Function)) {
                        str = "invoke";
                    }
                    unity.invokeAction(str, new Unity.MethodCallback() { // from class: com.gen.mh.webapps.unity.a.1
                        @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                        public void run(Object obj2) {
                            HashMap hashMap = new HashMap();
                            hashMap.put(C16398a.f51290X, true);
                            hashMap.put("result", C5815a.this.m51448b(obj2));
                            bVar.response(hashMap);
                        }
                    }, m51453a(map.get("params")));
                }
            } else if (this.f16850a.containsKey(obj)) {
                String str2 = (String) map.get("method");
                List list = (List) map.get("params");
                Class<Unity> cls = this.f16850a.get(obj);
                if (cls != null) {
                    for (Method method : cls.getMethods()) {
                        if (Modifier.isStatic(method.getModifiers()) && method.getName().equals(str2)) {
                            try {
                                method.invoke(null, m51453a(list), new Unity.MethodCallback() { // from class: com.gen.mh.webapps.unity.a.2
                                    @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                                    public void run(Object obj2) {
                                        HashMap hashMap = new HashMap();
                                        hashMap.put(C16398a.f51290X, true);
                                        hashMap.put("result", C5815a.this.m51448b(obj2));
                                        bVar.response(hashMap);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                HashMap hashMap = new HashMap();
                                hashMap.put(C16398a.f51290X, false);
                                hashMap.put("msg", "View not found!");
                                bVar.response(hashMap);
                            }
                        }
                    }
                    return;
                }
                m51457a(bVar);
            } else if (this.f16853d.containsKey(obj)) {
                Unity unity2 = (Unity) this.f16853d.get(obj);
                if (unity2 != null) {
                    String str3 = (String) map.get("method");
                    if (map.get("method") == null && (unity2 instanceof Function)) {
                        str3 = "invoke";
                    }
                    unity2.invokeAction(str3, new Unity.MethodCallback() { // from class: com.gen.mh.webapps.unity.a.3
                        @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                        public void run(Object obj2) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put(C16398a.f51290X, true);
                            hashMap2.put("result", C5815a.this.m51448b(obj2));
                            bVar.response(hashMap2);
                        }
                    }, m51453a(map.get("params")));
                }
            } else {
                m51449b(bVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map] */
    /* renamed from: a */
    public Object m51453a(Object obj) {
        Logger.m51440i("fromScript", obj != 0 ? obj.toString() : Constants.f8361n);
        if (obj == 0) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                list.set(i, m51453a(list.get(i)));
            }
        } else if (obj instanceof Map) {
            obj = (Map) obj;
            if (obj.get("__object") == null || !((Boolean) obj.get("__object")).booleanValue()) {
                for (Object obj2 : obj.keySet()) {
                    obj.put(obj2, m51453a(obj.get(obj2)));
                }
            } else {
                Object obj3 = this.f16854e.containsKey(obj.get("_key").toString()) ? this.f16854e.get(obj.get("_key").toString()) : null;
                if (obj3 == null) {
                    return null;
                }
                return obj3 instanceof Function ? (Function) obj3 : obj3;
            }
        }
        return obj;
    }

    /* renamed from: b */
    public Object m51448b(Object obj) {
        Logger.m51440i("toScript", obj != null ? obj.toString() : Constants.f8361n);
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                list.set(i, m51448b(list.get(i)));
            }
            return list;
        } else if (obj instanceof Unity) {
            Unity unity = (Unity) obj;
            if (!this.f16854e.containsKey(unity.getId())) {
                this.f16854e.put(unity.getId(), unity);
            }
            HashMap hashMap = new HashMap();
            hashMap.put("__object", true);
            hashMap.put("type", "object");
            hashMap.put(TransferTable.f7663g, unity.getId());
            hashMap.put("methods", unity.getMethods());
            return hashMap;
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            for (Object obj2 : map.keySet()) {
                map.put(obj2, m51448b(map.get(obj2)));
            }
            return map;
        } else if (Unity.Method.class.isAssignableFrom(obj.getClass())) {
            MethodFunction methodFunction = new MethodFunction((Unity.Method) obj);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("__object", true);
            hashMap2.put("type", "method");
            hashMap2.put(TransferTable.f7663g, methodFunction.getId());
            hashMap2.put("methods", methodFunction.getMethods());
            this.f16854e.put(methodFunction.getId() + "", methodFunction);
            return hashMap2;
        } else if (!(obj instanceof Class)) {
            return obj;
        } else {
            Class<Unity> cls = (Class) obj;
            if (!Unity.class.isAssignableFrom(cls)) {
                return obj;
            }
            String str = "@" + cls.getName();
            if (this.f16850a.containsKey(str)) {
                HashMap hashMap3 = new HashMap();
                hashMap3.put("__object", true);
                hashMap3.put("type", XHTML.ATTR.CLASS);
                hashMap3.put(TransferTable.f7663g, str);
                hashMap3.put("methods", this.f16850a.get(str).getMethods());
                return hashMap3;
            }
            this.f16850a.put("@" + cls.getName(), cls);
            HashMap hashMap4 = new HashMap();
            hashMap4.put("__object", true);
            hashMap4.put("type", XHTML.ATTR.CLASS);
            hashMap4.put(TransferTable.f7663g, "@" + cls.getName());
            hashMap4.put("methods", cls.getMethods());
            return hashMap4;
        }
    }

    /* renamed from: b */
    private void m51447b(Map map, Plugin.AbstractC5681b bVar) {
        List list = (List) map.get("params");
        if (map.get(TransferTable.f7663g) == null || map.get(TransferTable.f7663g).toString().length() <= 0) {
            m51449b(bVar);
            return;
        }
        String obj = map.get(TransferTable.f7663g).toString();
        if (this.f16850a.containsKey(obj)) {
            Class<Unity> cls = this.f16850a.get(obj);
            if (cls != null) {
                try {
                    Unity newInstance = cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                    newInstance.setWebViewFragment(getWebViewFragment());
                    newInstance.setExecutor(getExecutor());
                    newInstance.onInitialize(m51453a(list));
                    Map<String, Object> map2 = this.f16854e;
                    map2.put(newInstance.getId() + "", newInstance);
                    newInstance.onReady();
                    HashMap hashMap = new HashMap();
                    hashMap.put(C16398a.f51290X, true);
                    hashMap.put(TransferTable.f7663g, newInstance.getId() + "");
                    hashMap.put("methods", newInstance.getMethods());
                    bVar.response(hashMap);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                m51457a(bVar);
            }
        } else {
            m51449b(bVar);
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void onShow() {
        super.onShow();
        for (String str : this.f16853d.keySet()) {
            if (this.f16853d.get(str) instanceof Unity) {
                ((Unity) this.f16853d.get(str)).onShow();
            }
        }
        for (String str2 : this.f16854e.keySet()) {
            if (this.f16854e.get(str2) instanceof Unity) {
                ((Unity) this.f16854e.get(str2)).onShow();
            }
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void onHide() {
        super.onHide();
        for (String str : this.f16853d.keySet()) {
            if (this.f16853d.get(str) instanceof Unity) {
                ((Unity) this.f16853d.get(str)).onHide();
            }
        }
        for (String str2 : this.f16854e.keySet()) {
            if (this.f16854e.get(str2) instanceof Unity) {
                ((Unity) this.f16854e.get(str2)).onHide();
            }
        }
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void unload() {
        for (String str : this.f16853d.keySet()) {
            if (this.f16853d.get(str) instanceof Unity) {
                ((Unity) this.f16853d.get(str)).unload();
                ((Unity) this.f16853d.get(str)).onDestroy();
            }
        }
        this.f16853d.clear();
        for (String str2 : this.f16854e.keySet()) {
            if (this.f16854e.get(str2) instanceof Unity) {
                ((Unity) this.f16854e.get(str2)).unload();
                ((Unity) this.f16854e.get(str2)).onDestroy();
            }
        }
        this.f16854e.clear();
        super.unload();
    }

    /* renamed from: c */
    private void m51446c(Map map, Plugin.AbstractC5681b bVar) {
        if (this.f16854e.containsKey(map.get(TransferTable.f7663g))) {
            Unity unity = (Unity) this.f16854e.get(map.get(TransferTable.f7663g));
            if (unity != null) {
                unity.unload();
                unity.onDestroy();
                this.f16854e.remove(unity);
                HashMap hashMap = new HashMap();
                hashMap.put(C16398a.f51290X, true);
                hashMap.put(TransferTable.f7663g, map.get(TransferTable.f7663g));
                bVar.response(hashMap);
                return;
            }
            m51457a(bVar);
            return;
        }
        m51449b(bVar);
    }

    /* renamed from: a */
    private void m51458a() {
        Logger.m51441i("sss size:" + f16848f.size());
        this.f16854e = new HashMap();
        f16848f.push(this.f16854e);
    }

    /* renamed from: b */
    private void m51450b() {
        if (f16848f.size() > 0) {
            f16848f.pop();
        }
    }

    /* renamed from: a */
    private void m51457a(Plugin.AbstractC5681b bVar) {
        Logger.m51436w("Unity", "The find target is null");
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("msg", "The find target is null");
        bVar.response(hashMap);
    }

    /* renamed from: b */
    private void m51449b(Plugin.AbstractC5681b bVar) {
        Logger.m51436w("Unity", "No key find");
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("msg", "No key find");
        bVar.response(hashMap);
    }
}
