package com.google.android.gms.internal;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.android.gms.internal.zzffu;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.text.Typography;

/* access modifiers changed from: package-private */
public final class zzfhh {
    static String zza(zzfhe zzfhe, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(str);
        zza(zzfhe, sb, 0);
        return sb.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:62:0x018d, code lost:
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L_0x018f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x019f, code lost:
        if (((java.lang.Integer) r9).intValue() == 0) goto L_0x018f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x01b0, code lost:
        if (((java.lang.Float) r9).floatValue() == 0.0f) goto L_0x018f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x01c2, code lost:
        if (((java.lang.Double) r9).doubleValue() == 0.0d) goto L_0x018f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01f9  */
    private static void zza(zzfhe zzfhe, StringBuilder sb, int i) {
        boolean z;
        boolean z2;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        Method[] declaredMethods = zzfhe.getClass().getDeclaredMethods();
        for (Method method : declaredMethods) {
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
            if (replaceFirst.endsWith("List") && !replaceFirst.endsWith("OrBuilderList")) {
                String valueOf = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf2 = String.valueOf(replaceFirst.substring(1, replaceFirst.length() - 4));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                String valueOf3 = String.valueOf(replaceFirst);
                Method method2 = (Method) hashMap.get(valueOf3.length() != 0 ? "get".concat(valueOf3) : new String("get"));
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    zzb(sb, i, zztv(concat), zzffu.zza(method2, zzfhe, new Object[0]));
                }
            }
            String valueOf4 = String.valueOf(replaceFirst);
            if (((Method) hashMap2.get(valueOf4.length() != 0 ? "set".concat(valueOf4) : new String("set"))) != null) {
                if (replaceFirst.endsWith("Bytes")) {
                    String valueOf5 = String.valueOf(replaceFirst.substring(0, replaceFirst.length() - 5));
                    if (hashMap.containsKey(valueOf5.length() != 0 ? "get".concat(valueOf5) : new String("get"))) {
                    }
                }
                String valueOf6 = String.valueOf(replaceFirst.substring(0, 1).toLowerCase());
                String valueOf7 = String.valueOf(replaceFirst.substring(1));
                String concat2 = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                String valueOf8 = String.valueOf(replaceFirst);
                Method method3 = (Method) hashMap.get(valueOf8.length() != 0 ? "get".concat(valueOf8) : new String("get"));
                String valueOf9 = String.valueOf(replaceFirst);
                Method method4 = (Method) hashMap.get(valueOf9.length() != 0 ? "has".concat(valueOf9) : new String("has"));
                if (method3 != null) {
                    Object zza = zzffu.zza(method3, zzfhe, new Object[0]);
                    if (method4 == null) {
                        if (!(zza instanceof Boolean)) {
                            if (!(zza instanceof Integer)) {
                                if (!(zza instanceof Float)) {
                                    if (!(zza instanceof Double)) {
                                        if (zza instanceof String) {
                                            z2 = zza.equals("");
                                        } else if (zza instanceof zzfes) {
                                            z2 = zza.equals(zzfes.zzpfg);
                                        } else {
                                            z2 = !(zza instanceof zzfhe) ? false : false;
                                        }
                                        z = z2;
                                    }
                                }
                            }
                        }
                        z2 = true;
                        if (z2) {
                        }
                    } else {
                        z = ((Boolean) zzffu.zza(method4, zzfhe, new Object[0])).booleanValue();
                    }
                    if (z) {
                        zzb(sb, i, zztv(concat2), zza);
                    }
                }
            }
        }
        if (zzfhe instanceof zzffu.zzd) {
            Iterator<Map.Entry<Object, Object>> it2 = ((zzffu.zzd) zzfhe).zzpgz.iterator();
            if (it2.hasNext()) {
                it2.next().getKey();
                throw new NoSuchMethodError();
            }
        }
        zzffu zzffu = (zzffu) zzfhe;
        if (zzffu.zzpgr != null) {
            zzffu.zzpgr.zzd(sb, i);
        }
    }

    static final void zzb(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                zzb(sb, i, str, obj2);
            }
            return;
        }
        sb.append('\n');
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(' ');
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzfih.zzbc(zzfes.zztr((String) obj)));
            sb.append(Typography.quote);
        } else if (obj instanceof zzfes) {
            sb.append(": \"");
            sb.append(zzfih.zzbc((zzfes) obj));
            sb.append(Typography.quote);
        } else if (obj instanceof zzffu) {
            sb.append(" {");
            zza((zzffu) obj, sb, i + 2);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append("}");
        } else {
            sb.append(": ");
            sb.append(obj.toString());
        }
    }

    private static final String zztv(String str) {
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
