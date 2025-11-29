package com.bytedance.sdk.openadsdk.core.g;

import a.b.a.g0;
import a.b.a.h0;
import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PermissionsManager.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2157a = "d";

    /* renamed from: e  reason: collision with root package name */
    private static d f2158e;

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, Integer> f2159f = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f2160b = new HashSet(1);

    /* renamed from: c  reason: collision with root package name */
    private final List<WeakReference<e>> f2161c = new ArrayList(1);

    /* renamed from: d  reason: collision with root package name */
    private final List<e> f2162d = new ArrayList(1);

    static {
        Map<String, Integer> map = f2159f;
        Context a2 = n.a();
        String intern = m1364("죳ꀕ\ude55ﾍ죢ꀐ\ude7fﾚ죴ꀕ\ude55ﾏ죢ꀓ\ude67ﾖ죴ꀒ\ude63ﾐ죩ꀾ\ude6eﾚ죴ꀂ\ude78ﾖ죷ꀕ\ude55ﾓ죨ꀂ\ude6bﾋ죮ꀎ\ude64").intern();
        map.put(m1364("죦ꀏ\ude6eﾍ죨ꀈ\ude6e\uffd1죷ꀄ\ude78ﾒ죮ꀒ\ude79ﾖ죨ꀏ\ude24ﾾ죄ꀢ\ude4fﾬ죔ꀾ\ude49ﾰ죆ꀳ\ude59ﾺ죘ꀭ\ude45ﾼ죆ꀵ\ude43ﾰ죉").intern(), Integer.valueOf(z.b(a2, intern)));
        f2159f.put(m1364("죦ꀏ\ude6eﾍ죨ꀈ\ude6e\uffd1죷ꀄ\ude78ﾒ죮ꀒ\ude79ﾖ죨ꀏ\ude24ﾾ죄ꀢ\ude4fﾬ죔ꀾ\ude4cﾶ죉ꀤ\ude55ﾳ죈ꀢ\ude4bﾫ죎ꀮ\ude44").intern(), Integer.valueOf(z.b(n.a(), intern)));
        f2159f.put(m1364("죦ꀏ\ude6eﾍ죨ꀈ\ude6e\uffd1죷ꀄ\ude78ﾒ죮ꀒ\ude79ﾖ죨ꀏ\ude24ﾭ죂ꀠ\ude4eﾠ죗ꀩ\ude45ﾱ죂ꀾ\ude59ﾫ죆ꀵ\ude4f").intern(), Integer.valueOf(z.b(n.a(), m1364("죳ꀕ\ude55ﾍ죢ꀐ\ude7fﾚ죴ꀕ\ude55ﾏ죢ꀓ\ude67ﾖ죴ꀒ\ude63ﾐ죩ꀾ\ude6eﾚ죴ꀂ\ude78ﾖ죷ꀕ\ude55ﾍ죢ꀀ\ude6eﾠ죷ꀉ\ude65ﾑ죢ꀾ\ude79ﾋ죦ꀕ\ude6f").intern())));
        Map<String, Integer> map2 = f2159f;
        Context a3 = n.a();
        String intern2 = m1364("죳ꀕ\ude55ﾍ죢ꀐ\ude7fﾚ죴ꀕ\ude55ﾏ죢ꀓ\ude67ﾖ죴ꀒ\ude63ﾐ죩ꀾ\ude6eﾚ죴ꀂ\ude78ﾖ죷ꀕ\ude55ﾚ죿ꀕ\ude6fﾍ죩ꀀ\ude66ﾠ죴ꀕ\ude65ﾍ죦ꀆ\ude6f").intern();
        map2.put(m1364("죦ꀏ\ude6eﾍ죨ꀈ\ude6e\uffd1죷ꀄ\ude78ﾒ죮ꀒ\ude79ﾖ죨ꀏ\ude24ﾨ죕ꀨ\ude5eﾺ죘ꀤ\ude52ﾫ죂ꀳ\ude44ﾾ죋ꀾ\ude59ﾫ죈ꀳ\ude4bﾸ죂").intern(), Integer.valueOf(z.b(a3, intern2)));
        if (Build.VERSION.SDK_INT >= 16) {
            f2159f.put(m1364("죦ꀏ\ude6eﾍ죨ꀈ\ude6e\uffd1죷ꀄ\ude78ﾒ죮ꀒ\ude79ﾖ죨ꀏ\ude24ﾭ죂ꀠ\ude4eﾠ죂ꀹ\ude5eﾺ죕ꀯ\ude4bﾳ죘ꀲ\ude5eﾰ죕ꀠ\ude4dﾺ").intern(), Integer.valueOf(z.b(n.a(), intern2)));
        }
    }

    private d() {
        b();
    }

    public static d a() {
        if (f2158e == null) {
            f2158e = new d();
        }
        return f2158e;
    }

    private synchronized void b() {
        for (Field field : Manifest.permission.class.getFields()) {
            String str = null;
            try {
                str = (String) field.get("");
            } catch (IllegalAccessException e2) {
                Log.e(f2157a, m1364("죄ꀎ\ude7fﾓ죣ꁁ\ude64ﾐ죳ꁁ\ude6bﾜ죤ꀄ\ude79ﾌ좧ꀇ\ude63ﾚ죫ꀅ").intern(), e2);
            }
            this.f2160b.add(str);
        }
    }

    @g0
    private List<String> c(@g0 Activity activity, @g0 String[] strArr, @h0 e eVar) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            if (!this.f2160b.contains(str)) {
                if (eVar != null) {
                    eVar.a(str, c.f2155c);
                }
            } else if (!a(activity, str)) {
                arrayList.add(str);
            } else if (eVar != null) {
                eVar.a(str, c.f2153a);
            }
        }
        return arrayList;
    }

    /* renamed from: ًًٌٌٌٍٍٍُُُُِّّّْٕٖٜٟٖٕٕٟٕٟٞٚٚٝٓٗٚ٘ٝٚٙٔٚ  reason: not valid java name and contains not printable characters */
    private static int m1363(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2002249485);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌَُُِِِّّّّّّْٜٟٖٟٖٜٟٟٟ٘ٗٓٗٓٛٙٛٗ٘ٚٝٓٚ  reason: not valid java name and contains not printable characters */
    private static String m1364(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51335));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41057));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 56842));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private synchronized void a(@g0 String[] strArr, @h0 e eVar) {
        if (eVar != null) {
            eVar.a(strArr);
            this.f2162d.add(eVar);
            this.f2161c.add(new WeakReference<>(eVar));
        }
    }

    private void b(@g0 Activity activity, @g0 String[] strArr, @h0 e eVar) {
        boolean z;
        for (String str : strArr) {
            if (eVar != null) {
                try {
                    if (!this.f2160b.contains(str)) {
                        z = eVar.a(str, c.f2155c);
                    } else if (b.a(activity, str) != 0) {
                        z = eVar.a(str, c.f2154b);
                    } else {
                        z = eVar.a(str, c.f2153a);
                    }
                    if (z) {
                        break;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        a(eVar);
    }

    private synchronized void a(@h0 e eVar) {
        Iterator<WeakReference<e>> it = this.f2161c.iterator();
        while (it.hasNext()) {
            WeakReference<e> next = it.next();
            if (next.get() == eVar || next.get() == null) {
                it.remove();
            }
        }
        Iterator<e> it2 = this.f2162d.iterator();
        while (it2.hasNext()) {
            if (it2.next() == eVar) {
                it2.remove();
            }
        }
    }

    public synchronized boolean a(@h0 Context context, @g0 String str) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (aa.e()) {
            if (a.a(context, str) && (b.a(context, str) == 0 || !this.f2160b.contains(str))) {
                z = true;
            }
            return z;
        }
        if (b.a(context, str) == 0 || !this.f2160b.contains(str)) {
            z = true;
        }
        return z;
    }

    public synchronized void a(@h0 Activity activity, @g0 String[] strArr, @h0 e eVar) {
        if (activity != null) {
            try {
                a(strArr, eVar);
                if (Build.VERSION.SDK_INT < 23) {
                    b(activity, strArr, eVar);
                } else {
                    List<String> c2 = c(activity, strArr, eVar);
                    if (c2.isEmpty()) {
                        a(eVar);
                    } else {
                        b.a(activity, (String[]) c2.toArray(new String[c2.size()]), 1);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public synchronized void a(@g0 Activity activity, @g0 String[] strArr, @g0 int[] iArr) {
        try {
            new ArrayList(3);
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str = strArr[i2];
                if ((iArr[i2] == -1 || (aa.e() && !a.a(activity, str))) && iArr[i2] != -1) {
                    iArr[i2] = -1;
                }
            }
            a(strArr, iArr, (String[]) null);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(@g0 String[] strArr, @g0 int[] iArr, String[] strArr2) {
        try {
            int length = strArr.length;
            if (iArr.length < length) {
                length = iArr.length;
            }
            Iterator<WeakReference<e>> it = this.f2161c.iterator();
            while (it.hasNext()) {
                e eVar = it.next().get();
                for (int i2 = 0; i2 < length; i2++) {
                    if (eVar != null && !eVar.a(strArr[i2], iArr[i2])) {
                    }
                    it.remove();
                    break;
                }
            }
            Iterator<e> it2 = this.f2162d.iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
