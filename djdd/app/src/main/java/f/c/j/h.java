package f.c.j;

import com.alibaba.fastjson.JSON;
import f.b.c.e;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ReflectUtil.java */
/* loaded from: classes.dex */
public class h {
    public static f.c.d.h a(Object obj) {
        f.c.d.h hVar = new f.c.d.h();
        if (obj != null) {
            a(hVar, obj);
        }
        return hVar;
    }

    public static String b(Map<String, String> map) {
        StringBuilder sb = new StringBuilder(64);
        sb.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!(key == null || value == null)) {
                    try {
                        sb.append(JSON.toJSONString(key));
                        sb.append(":");
                        sb.append(JSON.toJSONString(value));
                        sb.append(",");
                    } catch (Throwable th) {
                        StringBuilder sb2 = new StringBuilder(64);
                        sb2.append("[convertMapToDataStr] convert key=");
                        sb2.append(key);
                        sb2.append(",value=");
                        sb2.append(value);
                        sb2.append(" to dataStr error.");
                        e.a("mtopsdk.ReflectUtil", sb2.toString(), th);
                    }
                }
            }
            int length = sb.length();
            if (length > 1) {
                sb.deleteCharAt(length - 1);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Deprecated
    public static boolean c(Object obj) {
        Object a2 = a("ORIGINALJSON", obj);
        Boolean bool = false;
        if (a2 != null) {
            bool = (Boolean) a2;
        }
        return bool.booleanValue();
    }

    @Deprecated
    public static boolean d(Object obj) {
        Object a2 = a("NEED_SESSION", obj);
        Boolean bool = false;
        if (a2 != null) {
            bool = (Boolean) a2;
        }
        return bool.booleanValue();
    }

    public static f.c.d.h a(f.c.d.e eVar) {
        f.c.d.h hVar = new f.c.d.h();
        if (eVar != null) {
            a(hVar, eVar);
        }
        return hVar;
    }

    private static void a(f.c.d.h hVar, Object obj) {
        try {
            HashMap hashMap = new HashMap();
            Class<?> cls = obj.getClass();
            HashSet hashSet = new HashSet();
            hashSet.addAll(Arrays.asList(cls.getFields()));
            hashSet.addAll(Arrays.asList(cls.getDeclaredFields()));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Field field = (Field) it.next();
                String name = field.getName();
                if (!name.contains("$") && !name.equals("serialVersionUID") && !name.equals("ORIGINALJSON")) {
                    boolean z = true;
                    field.setAccessible(true);
                    char c2 = 65535;
                    switch (name.hashCode()) {
                        case -513196083:
                            if (name.equals("NEED_SESSION")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 397645513:
                            if (name.equals("NEED_ECODE")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case 1069590712:
                            if (name.equals("VERSION")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 1779423664:
                            if (name.equals("API_NAME")) {
                                c2 = 0;
                                break;
                            }
                            break;
                    }
                    if (c2 == 0) {
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            hVar.a(obj2.toString());
                        }
                    } else if (c2 == 1) {
                        Object obj3 = field.get(obj);
                        if (obj3 != null) {
                            hVar.c(obj3.toString());
                        }
                    } else if (c2 == 2) {
                        Boolean valueOf = Boolean.valueOf(field.getBoolean(obj));
                        if (valueOf == null || !valueOf.booleanValue()) {
                            z = false;
                        }
                        hVar.a(z);
                    } else if (c2 != 3) {
                        Object obj4 = field.get(obj);
                        if (obj4 != null) {
                            if (obj4 instanceof String) {
                                hashMap.put(name, obj4.toString());
                            } else {
                                hashMap.put(name, JSON.toJSONString(obj4));
                            }
                        }
                    } else {
                        Boolean valueOf2 = Boolean.valueOf(field.getBoolean(obj));
                        if (valueOf2 == null || !valueOf2.booleanValue()) {
                            z = false;
                        }
                        hVar.b(z);
                    }
                }
            }
            hVar.f11531f = hashMap;
            hVar.b(b((Map<String, String>) hashMap));
        } catch (Exception e2) {
            e.a("mtopsdk.ReflectUtil", "parseParams failed.", e2);
        }
    }

    @Deprecated
    public static Map<String, String> b(f.c.d.e eVar) {
        if (eVar == null) {
            return new HashMap();
        }
        Class<?> cls = eVar.getClass();
        HashMap hashMap = new HashMap();
        a(eVar, cls.getDeclaredFields(), hashMap, false);
        a(eVar, cls.getFields(), hashMap, true);
        return hashMap;
    }

    @Deprecated
    public static void b(f.c.d.h hVar, Object obj) {
        if (obj != null) {
            Object a2 = a("API_NAME", obj);
            if (a2 != null) {
                hVar.a(a2.toString());
            }
            Object a3 = a("VERSION", obj);
            if (a3 != null) {
                hVar.c(a3.toString());
            }
            if (b(obj)) {
                hVar.a(true);
            }
            if (d(obj)) {
                hVar.b(true);
            }
        }
    }

    @Deprecated
    public static String a(Map<String, String> map) {
        return b(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005e A[Catch: all -> 0x0066, TRY_LEAVE, TryCatch #1 {all -> 0x0066, blocks: (B:9:0x0012, B:12:0x0021, B:14:0x0029, B:16:0x0031, B:18:0x0039, B:20:0x0041, B:23:0x004a, B:27:0x0055, B:31:0x005e), top: B:45:0x0012 }] */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(java.lang.Object r9, java.lang.reflect.Field[] r10, java.util.HashMap<java.lang.String, java.lang.String> r11, boolean r12) {
        /*
            java.lang.String r0 = "mtopsdk.ReflectUtil"
            if (r10 == 0) goto L_0x00ad
            int r1 = r10.length
            if (r1 != 0) goto L_0x0009
            goto L_0x00ad
        L_0x0009:
            int r1 = r10.length
            r2 = 0
            r3 = 0
            r5 = r3
            r4 = 0
        L_0x000e:
            if (r4 >= r1) goto L_0x00ad
            r6 = r10[r4]
            java.lang.String r5 = r6.getName()     // Catch: all -> 0x0066
            java.lang.String r7 = "$"
            boolean r7 = r5.contains(r7)     // Catch: all -> 0x0066
            r8 = 1
            if (r7 == 0) goto L_0x0021
        L_0x001f:
            r7 = 1
            goto L_0x005b
        L_0x0021:
            java.lang.String r7 = "API_NAME"
            boolean r7 = r7.equals(r5)     // Catch: all -> 0x0066
            if (r7 != 0) goto L_0x001f
            java.lang.String r7 = "VERSION"
            boolean r7 = r7.equals(r5)     // Catch: all -> 0x0066
            if (r7 != 0) goto L_0x001f
            java.lang.String r7 = "NEED_ECODE"
            boolean r7 = r7.equals(r5)     // Catch: all -> 0x0066
            if (r7 != 0) goto L_0x001f
            java.lang.String r7 = "NEED_SESSION"
            boolean r7 = r7.equals(r5)     // Catch: all -> 0x0066
            if (r7 != 0) goto L_0x001f
            java.lang.String r7 = "serialVersionUID"
            boolean r7 = r7.equalsIgnoreCase(r5)     // Catch: all -> 0x0066
            if (r7 == 0) goto L_0x004a
            goto L_0x001f
        L_0x004a:
            java.lang.String r7 = "ORIGINALJSON"
            boolean r7 = r7.equalsIgnoreCase(r5)     // Catch: all -> 0x0066
            if (r7 == 0) goto L_0x0053
            goto L_0x001f
        L_0x0053:
            if (r12 == 0) goto L_0x005a
            boolean r7 = r11.containsKey(r5)     // Catch: all -> 0x0066
            goto L_0x005b
        L_0x005a:
            r7 = 0
        L_0x005b:
            if (r7 == 0) goto L_0x005e
            goto L_0x00a9
        L_0x005e:
            r6.setAccessible(r8)     // Catch: all -> 0x0066
            java.lang.Object r6 = r6.get(r9)     // Catch: all -> 0x0066
            goto L_0x007d
        L_0x0066:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "[parseFieldsToMap]get biz param error through reflection.---"
            r7.<init>(r8)
            java.lang.String r6 = r6.toString()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            f.b.c.e.b(r0, r6)
            r6 = r3
        L_0x007d:
            if (r6 == 0) goto L_0x00a9
            boolean r7 = r6 instanceof java.lang.String     // Catch: all -> 0x0093
            if (r7 == 0) goto L_0x008b
            java.lang.String r6 = r6.toString()     // Catch: all -> 0x0093
            r11.put(r5, r6)     // Catch: all -> 0x0093
            goto L_0x00a9
        L_0x008b:
            java.lang.String r6 = com.alibaba.fastjson.JSON.toJSONString(r6)     // Catch: all -> 0x0093
            r11.put(r5, r6)     // Catch: all -> 0x0093
            goto L_0x00a9
        L_0x0093:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "[parseFieldsToMap]transform biz param to json string error.---"
            r7.<init>(r8)
            java.lang.String r6 = r6.toString()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            f.b.c.e.b(r0, r6)
        L_0x00a9:
            int r4 = r4 + 1
            goto L_0x000e
        L_0x00ad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.c.j.h.a(java.lang.Object, java.lang.reflect.Field[], java.util.HashMap, boolean):void");
    }

    @Deprecated
    public static boolean b(Object obj) {
        Object a2 = a("NEED_ECODE", obj);
        Boolean bool = false;
        if (a2 != null) {
            bool = (Boolean) a2;
        }
        return bool.booleanValue();
    }

    @Deprecated
    public static Object a(String str, Object obj) {
        Field[] declaredFields;
        if (!(obj == null || str == null)) {
            for (Field field : obj.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if (field.getName().equals(str)) {
                    try {
                        return field.get(obj);
                    } catch (IllegalAccessException e2) {
                        e.b("mtopsdk.ReflectUtil", e2.toString());
                    } catch (IllegalArgumentException e3) {
                        e.b("mtopsdk.ReflectUtil", e3.toString());
                    }
                }
            }
        }
        return null;
    }
}
