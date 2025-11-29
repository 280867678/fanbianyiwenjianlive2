package a.p;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    public final String f1193b;

    /* renamed from: c  reason: collision with root package name */
    public j f1194c;

    /* renamed from: d  reason: collision with root package name */
    public int f1195d;

    /* renamed from: e  reason: collision with root package name */
    public String f1196e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList<h> f1197f;

    /* renamed from: g  reason: collision with root package name */
    public a.e.i<c> f1198g;
    public HashMap<String, d> h;

    /* loaded from: classes.dex */
    public static class a implements Comparable<a> {

        /* renamed from: b  reason: collision with root package name */
        public final i f1199b;

        /* renamed from: c  reason: collision with root package name */
        public final Bundle f1200c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f1201d;

        public a(i iVar, Bundle bundle, boolean z) {
            this.f1199b = iVar;
            this.f1200c = bundle;
            this.f1201d = z;
        }

        /* renamed from: a */
        public int compareTo(a aVar) {
            boolean z = this.f1201d;
            if (z && !aVar.f1201d) {
                return 1;
            }
            if (z || !aVar.f1201d) {
                return this.f1200c.size() - aVar.f1200c.size();
            }
            return -1;
        }
    }

    static {
        new HashMap();
    }

    public i(p<? extends i> pVar) {
        this.f1193b = q.b(pVar.getClass());
    }

    public static String b(Context context, int i) {
        try {
            return context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            return Integer.toString(i);
        }
    }

    public Bundle a(Bundle bundle) {
        HashMap<String, d> hashMap;
        if (bundle == null && ((hashMap = this.h) == null || hashMap.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        HashMap<String, d> hashMap2 = this.h;
        if (hashMap2 != null) {
            for (Map.Entry<String, d> entry : hashMap2.entrySet()) {
                d value = entry.getValue();
                String key = entry.getKey();
                if (value.f1173c) {
                    value.f1171a.d(bundle2, key, value.f1174d);
                }
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            HashMap<String, d> hashMap3 = this.h;
            if (hashMap3 != null) {
                for (Map.Entry<String, d> entry2 : hashMap3.entrySet()) {
                    d value2 = entry2.getValue();
                    String key2 = entry2.getKey();
                    boolean z = false;
                    if (value2.f1172b || !bundle.containsKey(key2) || bundle.get(key2) != null) {
                        try {
                            value2.f1171a.a(bundle, key2);
                            z = true;
                            continue;
                        } catch (ClassCastException unused) {
                            continue;
                        }
                    }
                    if (!z) {
                        StringBuilder i = b.a.a.a.a.i("Wrong argument type for '");
                        i.append(entry2.getKey());
                        i.append("' in argument bundle. ");
                        i.append(entry2.getValue().f1171a.b());
                        i.append(" expected.");
                        throw new IllegalArgumentException(i.toString());
                    }
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x000b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a.p.i.a c(android.net.Uri r13) {
        /*
            r12 = this;
            java.util.ArrayList<a.p.h> r0 = r12.f1197f
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.Iterator r0 = r0.iterator()
            r2 = r1
        L_0x000b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x007f
            java.lang.Object r3 = r0.next()
            a.p.h r3 = (a.p.h) r3
            java.util.HashMap<java.lang.String, a.p.d> r4 = r12.h
            if (r4 != 0) goto L_0x0020
            java.util.Map r4 = java.util.Collections.emptyMap()
            goto L_0x0024
        L_0x0020:
            java.util.Map r4 = java.util.Collections.unmodifiableMap(r4)
        L_0x0024:
            java.util.regex.Pattern r5 = r3.f1191b
            java.lang.String r6 = r13.toString()
            java.util.regex.Matcher r5 = r5.matcher(r6)
            boolean r6 = r5.matches()
            if (r6 != 0) goto L_0x0036
        L_0x0034:
            r6 = r1
            goto L_0x006c
        L_0x0036:
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.util.ArrayList<java.lang.String> r7 = r3.f1190a
            int r7 = r7.size()
            r8 = 0
        L_0x0042:
            if (r8 >= r7) goto L_0x006c
            java.util.ArrayList<java.lang.String> r9 = r3.f1190a
            java.lang.Object r9 = r9.get(r8)
            java.lang.String r9 = (java.lang.String) r9
            int r8 = r8 + 1
            java.lang.String r10 = r5.group(r8)
            java.lang.String r10 = android.net.Uri.decode(r10)
            java.lang.Object r11 = r4.get(r9)
            a.p.d r11 = (a.p.d) r11
            if (r11 == 0) goto L_0x0068
            a.p.o r11 = r11.f1171a
            java.lang.Object r10 = r11.c(r10)     // Catch: IllegalArgumentException -> 0x0034
            r11.d(r6, r9, r10)     // Catch: IllegalArgumentException -> 0x0034
            goto L_0x0042
        L_0x0068:
            r6.putString(r9, r10)
            goto L_0x0042
        L_0x006c:
            if (r6 == 0) goto L_0x000b
            a.p.i$a r4 = new a.p.i$a
            boolean r3 = r3.f1192c
            r4.<init>(r12, r6, r3)
            if (r2 == 0) goto L_0x007d
            int r3 = r4.compareTo(r2)
            if (r3 <= 0) goto L_0x000b
        L_0x007d:
            r2 = r4
            goto L_0x000b
        L_0x007f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: a.p.i.c(android.net.Uri):a.p.i$a");
    }

    public void d(Context context, AttributeSet attributeSet) {
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, a.p.s.a.f1231b);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        this.f1195d = resourceId;
        this.f1196e = null;
        this.f1196e = b(context, resourceId);
        obtainAttributes.getText(0);
        obtainAttributes.recycle();
    }

    public boolean e() {
        return true;
    }
}
