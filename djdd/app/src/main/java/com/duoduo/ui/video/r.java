package com.duoduo.ui.video;

import com.duoduo.data.model.Video;
import com.duoduo.data.model.v;
import com.duoduo.ui.widgets.nbrecycleView.d;
import com.duoduo.util.v0.a;
import com.duoduo.util.w0.f;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.c;
import d.e.b.g.q;
import d.e.d.h1.m;
import java.util.List;
import org.json.JSONObject;

/* compiled from: UserVideoFragment.java */
/* loaded from: classes.dex */
public class r extends d {
    private static final String l1 = "UserVideoFragment";
    private v k1;

    public static r L0() {
        return c(0, 0);
    }

    public static r c(int i2, int i3) {
        r rVar = new r();
        rVar.c1 = i2;
        rVar.d1 = i3;
        return rVar;
    }

    /* renamed from: ًًٍٍٍٍَُُُُُِِِْْٕٕٟٜٜٜٓٚٗٙٛٙ٘ٚٙٗٗٛٝٔٞٞٛ  reason: not valid java name and contains not printable characters */
    private static int m3425(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1908465766;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍَََُُِّْْْْْٕٕٟٜٜٟٕٟٞٓٚٙٔٚٙٓٞٔٛٔٝ٘ٙٔ  reason: not valid java name and contains not printable characters */
    private static String m3426(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24596));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15687));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33215));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // d.e.d.h1.m
    protected f A0() {
        if (this.H0 == null) {
            return null;
        }
        return c.c(this.k1.f3717a, q.k().f8059c != null ? q.k().f8059c.f3717a : 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.m
    public void b(int i2, JSONObject jSONObject) {
        String intern = m3426("恁㴴臚ﾍ恂㴮臛ﾚ恻㴁臍ﾞ恳㴪臚ﾑ恠").intern();
        a.a(intern, m3426("恻㴩至ﾐ恵㴣臹ﾖ恺㴮臌ﾗ恱㴣膓\uffdf恲㴵臐ﾒ怴").intern() + i2);
        if (!m.b(jSONObject)) {
            List<Video> b2 = Video.b(jSONObject);
            if (b2 != null) {
                this.z0 = true;
                this.h1.b(b2);
                a.a(intern, m3426("恻㴩臭ﾚ恲㴵臚ﾌ恼㴁臖ﾑ恽㴴臗ﾚ恰㵫膟ﾙ恦㴨臒\uffdf").intern() + i2);
                return;
            }
            J0();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.a
    public f j(int i2) {
        return c.j(this.k1.f3717a, i2);
    }

    @Override // d.e.d.h1.m
    protected int z0() {
        return m3425(426403356);
    }

    @Override // d.e.d.h1.a
    protected void c(JSONObject jSONObject) {
        List<com.duoduo.data.model.r> b2 = com.duoduo.data.model.r.b(jSONObject);
        if (b2 != null) {
            this.z0 = true;
            this.h1.a(b2);
            a.a(m3426("恁㴎膟ﾬ恻㴩臘ﾯ恵㴵臌ﾚ恦").intern(), m3426("恚㴨膟ﾏ恵㴵臌ﾚ恦㵧臜ﾐ恺㴳臚ﾑ恠㵩").intern() + b2.size());
        }
    }
}
