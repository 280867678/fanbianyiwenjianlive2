package com.google.android.gms.internal.measurement;

import com.alipay.sdk.util.C1493g;
import com.google.android.gms.internal.measurement.AbstractC3187ed;
import com.lzy.okgo.cache.CacheEntity;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.Typography;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fm */
/* loaded from: classes.dex */
public final class C3229fm {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m17893a(AbstractC3228fl flVar, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        m17892a(flVar, sb, 0);
        return sb.toString();
    }

    /* renamed from: a */
    private static void m17892a(AbstractC3228fl flVar, StringBuilder sb, int i) {
        Method[] declaredMethods;
        boolean z;
        boolean z2;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : flVar.getClass().getDeclaredMethods()) {
            hashMap2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                hashMap.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String replaceFirst = str.replaceFirst("get", "");
            if (replaceFirst.endsWith("List") && !replaceFirst.endsWith("OrBuilderList") && !replaceFirst.equals("List")) {
                String valueOf = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                Method method2 = (Method) hashMap.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    m17890a(sb, i, m17891a(concat), AbstractC3187ed.m17991a(method2, flVar, new Object[0]));
                }
            }
            if (replaceFirst.endsWith("Map") && !replaceFirst.equals("Map")) {
                String valueOf3 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf4 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 3));
                String concat2 = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                Method method3 = (Method) hashMap.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    m17890a(sb, i, m17891a(concat2), AbstractC3187ed.m17991a(method3, flVar, new Object[0]));
                }
            }
            String valueOf5 = String.valueOf(replaceFirst);
            if (((Method) hashMap2.get(valueOf5.length() != 0 ? "set".concat(valueOf5) : new String("set"))) != null) {
                if (replaceFirst.endsWith("Bytes")) {
                    String valueOf6 = String.valueOf(replaceFirst.substring(0, replaceFirst.length() - 5));
                    if (!hashMap.containsKey(valueOf6.length() != 0 ? "get".concat(valueOf6) : new String("get"))) {
                    }
                }
                String valueOf7 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf8 = String.valueOf(replaceFirst.substring(1));
                String concat3 = valueOf8.length() != 0 ? valueOf7.concat(valueOf8) : new String(valueOf7);
                String valueOf9 = String.valueOf(replaceFirst);
                Method method4 = (Method) hashMap.get(valueOf9.length() != 0 ? "get".concat(valueOf9) : new String("get"));
                String valueOf10 = String.valueOf(replaceFirst);
                Method method5 = (Method) hashMap.get(valueOf10.length() != 0 ? "has".concat(valueOf10) : new String("has"));
                if (method4 != null) {
                    Object a = AbstractC3187ed.m17991a(method4, flVar, new Object[0]);
                    if (method5 == null) {
                        if (a instanceof Boolean) {
                            z2 = !((Boolean) a).booleanValue();
                        } else if (a instanceof Integer) {
                            z2 = ((Integer) a).intValue() == 0;
                        } else if (a instanceof Float) {
                            z2 = ((Float) a).floatValue() == 0.0f;
                        } else if (a instanceof Double) {
                            z2 = ((Double) a).doubleValue() == 0.0d;
                        } else if (a instanceof String) {
                            z2 = a.equals("");
                        } else if (a instanceof zzdu) {
                            z2 = a.equals(zzdu.zza);
                        } else if (a instanceof AbstractC3228fl) {
                            z2 = a == ((AbstractC3228fl) a).mo17888as();
                        } else if (a instanceof Enum) {
                            z2 = ((Enum) a).ordinal() == 0;
                        } else {
                            z2 = false;
                        }
                        z = !z2;
                    } else {
                        z = ((Boolean) AbstractC3187ed.m17991a(method5, flVar, new Object[0])).booleanValue();
                    }
                    if (z) {
                        m17890a(sb, i, m17891a(concat3), a);
                    }
                }
            }
        }
        if (flVar instanceof AbstractC3187ed.AbstractC3191d) {
            Iterator<Map.Entry<AbstractC3187ed.C3190c, Object>> d = ((AbstractC3187ed.AbstractC3191d) flVar).zzc.m18007d();
            if (d.hasNext()) {
                d.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        AbstractC3187ed edVar = (AbstractC3187ed) flVar;
        if (edVar.zzb != null) {
            edVar.zzb.m17665a(sb, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final void m17890a(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                m17890a(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                m17890a(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                sb.append(C3259gp.m17696a(zzdu.zza((String) obj)));
                sb.append(Typography.quote);
            } else if (obj instanceof zzdu) {
                sb.append(": \"");
                sb.append(C3259gp.m17696a((zzdu) obj));
                sb.append(Typography.quote);
            } else if (obj instanceof AbstractC3187ed) {
                sb.append(" {");
                m17892a((AbstractC3187ed) obj, sb, i + 2);
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append(C1493g.f10008d);
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i4 = i + 2;
                m17890a(sb, i4, CacheEntity.KEY, entry2.getKey());
                m17890a(sb, i4, "value", entry2.getValue());
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append(C1493g.f10008d);
            } else {
                sb.append(": ");
                sb.append(obj.toString());
            }
        }
    }

    /* renamed from: a */
    private static final String m17891a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }
}
