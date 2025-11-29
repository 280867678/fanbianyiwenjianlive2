package p063c.p104h.p105a.p106a.p115h.p117c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p318io.C4251b;

/* renamed from: c.h.a.a.h.c.b */
/* loaded from: classes.dex */
public class C1600b extends C4251b {
    /* renamed from: g */
    public void m20355g(int i) {
        m20353i(i - 1);
    }

    /* renamed from: h */
    public void m20354h(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            m12262e(4);
            return;
        }
        m12265b((byte) (str.charAt(0) & 255));
        m12265b((byte) (str.charAt(1) & 255));
        m12265b((byte) (str.charAt(2) & 255));
        m12265b((byte) (str.charAt(3) & 255));
    }

    /* renamed from: i */
    public void m20353i(int i) {
        m12265b((byte) (i & 255));
        m12265b((byte) ((i >> 8) & 255));
        m12265b((byte) ((i >> 16) & 255));
    }

    /* renamed from: j */
    public void m20352j(int i) {
        m12265b((byte) (i & 255));
        m12265b((byte) ((i >> 8) & 255));
        m12265b((byte) ((i >> 16) & 255));
        m12265b((byte) ((i >> 24) & 255));
    }
}
