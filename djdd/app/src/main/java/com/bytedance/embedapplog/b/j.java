package com.bytedance.embedapplog.b;

import android.content.Context;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.d.a;
import com.bytedance.embedapplog.e.b;
import com.bytedance.embedapplog.e.f;
import com.bytedance.embedapplog.e.g;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends c {

    /* renamed from: i  reason: collision with root package name */
    private static final long[] f1354i = {t.T_MS_MINUTE};

    /* renamed from: d  reason: collision with root package name */
    private final h f1355d;

    /* renamed from: e  reason: collision with root package name */
    private final b f1356e;

    /* renamed from: f  reason: collision with root package name */
    private final i f1357f;

    /* renamed from: g  reason: collision with root package name */
    private long f1358g;

    /* renamed from: h  reason: collision with root package name */
    private long f1359h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context, b bVar, h hVar, i iVar) {
        super(context);
        this.f1356e = bVar;
        this.f1355d = hVar;
        this.f1357f = iVar;
    }

    /* renamed from: ًًٌٌٍٍٍٍََََُِِِِّْْٜٟٟٖٖٜٟٔ٘٘ٞٓٛٓ٘ٙٗ٘ٚ٘  reason: not valid java name and contains not printable characters */
    private static String m613(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49986));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8250));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50661));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍٍٍٍََُُِِّْْْٖٟٟٜٟٖٜٓ٘ٞٚٗٓٗٞٗٓٗٞٚٙٙٛٓ  reason: not valid java name and contains not printable characters */
    private static int m614(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1180648641;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        long b2 = this.f1355d.b();
        long j2 = t.T_MS_MINUTE;
        if (b2 <= t.T_MS_MINUTE && b2 > 0) {
            j2 = b2;
        }
        f1354i[0] = j2;
        return this.f1358g + j2;
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        return f1354i;
    }

    @Override // com.bytedance.embedapplog.b.c
    public boolean d() {
        f a2;
        if (System.currentTimeMillis() > this.f1359h + this.f1355d.b()) {
            JSONObject b2 = this.f1357f.b();
            k e2 = e.e();
            if (!(e2 == null || b2 == null || (a2 = e2.a()) == null)) {
                this.f1356e.a(b2, a2, e2.b());
                this.f1359h = System.currentTimeMillis();
            }
        }
        ArrayList<g> a3 = this.f1356e.a();
        ArrayList<g> arrayList = new ArrayList<>(a3.size());
        ArrayList<g> arrayList2 = new ArrayList<>(a3.size());
        this.f1356e.a(this.f1325a, this.f1357f.a());
        this.f1356e.a(this.f1325a);
        String[] a4 = com.bytedance.embedapplog.d.b.a(this.f1325a, this.f1357f.a());
        Iterator<g> it = a3.iterator();
        while (it.hasNext()) {
            g next = it.next();
            int a5 = a.a(a4, next.f1461i, this.f1355d);
            if (a5 == 200) {
                arrayList.add(next);
            } else {
                next.f1463k = a5;
                arrayList2.add(next);
            }
        }
        if (arrayList.size() > 0 || arrayList2.size() > 0) {
            this.f1356e.a(arrayList, arrayList2);
        }
        com.bytedance.embedapplog.util.h.d(e() + arrayList.size() + m613("썢").intern() + a3.size(), null);
        if (arrayList.size() != a3.size()) {
            return false;
        }
        this.f1358g = System.currentTimeMillis();
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m613("쌱").intern();
    }
}
