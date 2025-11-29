package com.shoujiduoduo.dj;

import com.duoduo.dj.DrivingActivity;
import com.duoduo.dj.LockScreenActivity;
import com.duoduo.dj.RootActivity;
import com.duoduo.service.DDService;
import com.duoduo.ui.video.h;
import com.duoduo.ui.video.j;
import com.duoduo.ui.video.n;
import com.duoduo.ui.video.s;
import com.duoduo.ui.video.u;
import com.duoduo.ui.video.v;
import com.duoduo.ui.video.w;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.f.b0.f;
import d.e.b.f.i;
import d.e.b.f.l;
import d.e.b.f.m;
import d.e.b.f.r;
import d.e.b.f.t;
import d.e.b.f.x;
import d.e.b.f.y;
import d.e.d.b0;
import d.e.d.c0;
import d.e.d.e1.a;
import d.e.d.e1.g;
import d.e.d.g1.q;
import d.e.d.k;
import d.e.d.m0;
import d.e.d.p;
import d.e.d.p0;
import d.e.d.q0;
import d.e.d.z;
import i.b.a.o;
import i.b.a.p.b;
import i.b.a.p.d;
import i.b.a.p.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MyEventBusIndex.java */
/* loaded from: classes.dex */
public class c implements d {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Class<?>, i.b.a.p.c> f5563a = new HashMap();

    static {
        o oVar = o.MAIN;
        String intern = m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾬ賊褋鉊ﾚ賽褂鉟ﾑ賙褏鉚").intern();
        a(new b(n.class, true, new e[]{new e(intern, f.class, oVar)}));
        a(new b(h.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賭褟鉝ﾜ賛褙鉍").intern(), d.e.b.f.c0.b.class, o.MAIN)}));
        a(new b(d.e.d.z0.b.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾹ賟褜鉑ﾍ賗褞鉛ﾻ賟褞鉟ﾼ賖褋鉐ﾘ賛褎").intern(), i.class, o.MAIN)}));
        o oVar2 = o.MAIN;
        String intern2 = m4682("賑褄鉻ﾉ賛褄鉊ﾬ賑褄鉙ﾲ賛褄鉋").intern();
        a(new b(a.class, true, new e[]{new e(intern2, t.class, oVar2)}));
        a(new b(d.e.d.g1.t.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        o oVar3 = o.MAIN;
        String intern3 = m4682("賑褄鉻ﾉ賛褄鉊ﾹ賛褏鉚ﾾ賚褦鉑ﾞ賚褏鉚").intern();
        a(new b(w.class, true, new e[]{new e(intern3, d.e.b.f.a.class, oVar3)}));
        a(new b(d.e.d.i1.a.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賟褓鉬ﾚ賍褟鉒ﾋ").intern(), d.e.b.f.n.class, o.MAIN)}));
        a(new b(j.class, true, new e[]{new e(intern, r.class, o.MAIN)}));
        a(new b(u.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾰ賐褆鉗ﾑ賛褩鉟ﾜ賖褏").intern(), d.e.b.f.c0.e.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾳ賑褉鉟ﾓ賽褋鉝ﾗ賛").intern(), d.e.b.f.c0.d.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾼ賟褉鉖ﾚ").intern(), d.e.b.f.c0.c.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賸褋鉗ﾓ賛褎").intern(), d.e.b.f.c0.a.class, o.MAIN)}));
        o oVar4 = o.MAIN;
        String intern4 = m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾯ賌褅鉙ﾍ賛褙鉍ﾼ賖褋鉐ﾘ賛褎").intern();
        a(new b(z.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(intern4, d.e.b.f.b0.e.class, oVar4), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賮褘鉑ﾘ賌褏鉍ﾌ賽褂鉟ﾑ賙褏鉚").intern(), d.e.b.f.b0.a.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾺ賌褘鉑ﾍ").intern(), d.e.b.f.b0.b.class, o.MAIN)}));
        a(new b(d.e.d.e1.i.class, true, new e[]{new e(intern2, t.class, o.MAIN)}));
        o oVar5 = o.MAIN;
        String intern5 = m4682("賑褄鉻ﾉ賛褄鉊ﾪ賍褏鉌ﾬ賊褋鉊ﾚ賽褂鉟ﾑ賙褏鉚").intern();
        a(new b(g.class, true, new e[]{new e(intern2, t.class, o.MAIN), new e(intern5, x.class, oVar5)}));
        a(new b(d.e.b.g.g.class, true, new e[]{new e(intern5, x.class, o.MAIN)}));
        a(new b(d.e.d.g1.j.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾶ賊褏鉓ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.b0.d.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾾ賚褦鉑ﾞ賚褏鉚").intern(), d.e.b.f.a.class, o.MAIN)}));
        a(new b(c0.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(q0.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.h1.u.class, true, new e[]{new e(intern4, d.e.b.f.b0.e.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賮褘鉑ﾘ賌褏鉍ﾌ賽褂鉟ﾑ賙褏鉚").intern(), d.e.b.f.b0.a.class, o.MAIN), new e(intern, f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾺ賌褘鉑ﾍ").intern(), d.e.b.f.b0.b.class, o.MAIN)}));
        a(new b(s.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賭褟鉝ﾜ賛褙鉍").intern(), d.e.b.f.c0.b.class, o.MAIN)}));
        a(new b(RootActivity.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賒褋鉇ﾺ賌褘鉑ﾍ").intern(), d.e.b.f.b0.b.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾯ賛褘鉓ﾖ賍褙鉗ﾐ賐褙鉿ﾜ賏褟鉗ﾍ賛褎").intern(), d.e.b.f.o.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾬ賛褘鉈ﾖ賝褏鉽ﾐ賐褄鉛ﾜ賊褏鉚").intern(), d.e.b.f.s.class, o.MAIN)}));
        a(new b(com.duoduo.media.a.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾹ賗褆鉛ﾳ賛褄鉙ﾋ賖").intern(), d.e.b.f.a0.e.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾯ賌褅鉙ﾍ賛褙鉍ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.a0.c.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾬ賊褋鉊ﾚ賽褂鉟ﾑ賙褏鉚").intern(), d.e.b.f.a0.d.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾻ賟褞鉟ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.a0.a.class, o.MAIN)}));
        a(new b(d.e.d.n.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾹ賟褜鉑ﾍ賗褞鉛ﾻ賟褞鉟ﾼ賖褋鉐ﾘ賛褎").intern(), i.class, o.MAIN), new e(intern, f.class, o.MAIN)}));
        a(new b(v.class, true, new e[]{new e(intern3, d.e.b.f.a.class, o.MAIN), new e(intern5, x.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾩ賗褎鉛ﾐ賮褅鉍ﾼ賖褋鉐ﾘ賛褎").intern(), y.class, o.MAIN)}));
        a(new b(LockScreenActivity.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(p.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾷ賗褙鉊ﾐ賌褓鉲ﾖ賍褞鉽ﾗ賟褄鉙ﾚ賚").intern(), d.e.b.f.j.class, o.MAIN), new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.z0.e.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾫ賖褏鉓ﾚ賽褂鉟ﾑ賙褏").intern(), d.e.b.f.u.class, o.MAIN)}));
        a(new b(DrivingActivity.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.e1.j.class, true, new e[]{new e(intern2, t.class, o.MAIN), new e(intern, f.class, o.MAIN)}));
        a(new b(b0.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.b.g.b.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾪ賍褏鉌ﾬ賊褋鉊ﾚ賽褂鉟ﾑ賙褏鉚").intern(), x.class, o.MAIN, 0, true)}));
        a(new b(k.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾪ賍褈鉲ﾖ賐褁").intern(), d.e.b.f.v.class, o.MAIN, 0, true), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賑褚鉇ﾪ賍褈鉮ﾍ賑褍鉌ﾚ賍褙").intern(), d.e.b.f.f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賑褚鉇ﾪ賍褈").intern(), d.e.b.f.e.class, o.MAIN, 0, true), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾳ賗褙鉊ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.g.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾯ賌褅鉙ﾍ賛褙鉍ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.a0.c.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾬ賊褋鉊ﾚ賽褂鉟ﾑ賙褏鉚").intern(), d.e.b.f.a0.d.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾻ賟褞鉟ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.a0.a.class, o.MAIN), new e(intern5, x.class, o.MAIN)}));
        a(new b(com.duoduo.ui.video.i.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾰ賐褆鉗ﾑ賛褩鉟ﾜ賖褏").intern(), d.e.b.f.c0.e.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾳ賑褉鉟ﾓ賽褋鉝ﾗ賛").intern(), d.e.b.f.c0.d.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾻ賑褝鉐ﾓ賑褋鉚ﾼ賟褉鉖ﾚ").intern(), d.e.b.f.c0.c.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賸褋鉗ﾓ賛褎").intern(), d.e.b.f.c0.a.class, o.MAIN)}));
        a(new b(q.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.z0.d.class, true, new e[]{new e(intern5, x.class, o.MAIN)}));
        a(new b(d.e.d.v.class, true, new e[]{new e(intern5, x.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾫ賖褏鉓ﾚ賽褂鉟ﾑ賙褏").intern(), d.e.b.f.u.class, o.MAIN)}));
        a(new b(m0.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(intern3, d.e.b.f.a.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賑褚鉇ﾪ賍褈鉮ﾍ賑褍鉌ﾚ賍褙").intern(), d.e.b.f.f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賑褚鉇ﾪ賍褈").intern(), d.e.b.f.e.class, o.MAIN, 0, true), new e(intern5, x.class, o.MAIN)}));
        a(new b(com.duoduo.ui.video.o.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.e1.b.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾽ賟褉鉕ﾯ賌褏鉍ﾌ賛褎").intern(), m.class, o.MAIN)}));
        a(new b(d.e.d.h1.o.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾭ賛褌鉌ﾚ賍褂鉲ﾆ賌褃鉝").intern(), d.e.b.f.q.class, o.MAIN)}));
        a(new b(DDService.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(intern4, d.e.b.f.b0.e.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾼ賟褉鉖ﾚ賮褘鉑ﾘ賌褏鉍ﾌ賽褂鉟ﾑ賙褏鉚").intern(), d.e.b.f.b0.a.class, o.MAIN)}));
        a(new b(d.e.d.q.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾩ賗褜鉑ﾭ賛褝鉟ﾍ賚褫鉚ﾳ賑褋鉚ﾚ賚").intern(), d.e.b.f.z.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾾ賚褦鉑ﾞ賚褏鉚").intern(), d.e.b.f.a.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾽ賟褄鉐ﾚ賌褹鉖ﾐ賉褏鉚").intern(), d.e.b.f.c.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾫ賖褏鉓ﾚ賽褂鉟ﾑ賙褏").intern(), d.e.b.f.u.class, o.MAIN)}));
        a(new b(p0.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾪ賍褏鉌ﾻ賛褞鉟ﾖ賒褩鉖ﾞ賐褍鉛ﾛ").intern(), d.e.b.f.w.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾪ賍褏鉌ﾶ賐褌鉑ﾼ賖褋鉐ﾘ賛褎").intern(), x.class, o.MAIN)}));
        a(new b(d.e.b.g.a.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾱ賛褞鉉ﾐ賌褁鉭ﾋ賟褞鉛ﾼ賖褋鉐ﾘ賛褎").intern(), l.class, o.MAIN)}));
        a(new b(d.e.d.b.class, true, new e[]{new e(intern, f.class, o.MAIN)}));
        a(new b(d.e.d.u.class, true, new e[]{new e(intern, f.class, o.MAIN), new e(m4682("賑褄鉻ﾉ賛褄鉊ﾳ賑褉鉟ﾓ賭褅鉐ﾘ賺褃鉌ﾼ賖褋鉐ﾘ賛褎").intern(), d.e.b.f.k.class, o.MAIN)}));
        a(new b(d.e.d.h.class, true, new e[]{new e(intern5, x.class, o.MAIN)}));
        a(new b(d.e.c.b.class, true, new e[]{new e(m4682("賑褄鉻ﾉ賛褄鉊ﾱ賛褞鉉ﾐ賌褁鉭ﾋ賟褞鉛ﾼ賖褋鉐ﾘ賛褎").intern(), l.class, o.MAIN)}));
    }

    private static void a(i.b.a.p.c cVar) {
        f5563a.put(cVar.d(), cVar);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍَََُُِّٖٕٜٟٖٖٕٕٕٜٝٙٔٚٞ٘ٓٗٛٗٙٓ  reason: not valid java name and contains not printable characters */
    private static String m4682(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36030));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35178));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37438));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍَُُُّْْْْْْْٕٜٟٟ٘٘ٓٔٚٝٗٞٛٗٛٞٝٝ٘٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m4683(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1578009681);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // i.b.a.p.d
    public i.b.a.p.c a(Class<?> cls) {
        i.b.a.p.c cVar = f5563a.get(cls);
        if (cVar != null) {
            return cVar;
        }
        return null;
    }
}
