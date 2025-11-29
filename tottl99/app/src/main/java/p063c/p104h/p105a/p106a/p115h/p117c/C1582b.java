package p063c.p104h.p105a.p106a.p115h.p117c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p319io.C4229b;

/* renamed from: c.h.a.a.h.c.b */
/* loaded from: classes.dex */
public class C1582b extends C4229b {
    /* renamed from: g */
    public void mo6956g(int i) {
        mo6958i(i - 1);
    }

    /* renamed from: h */
    public void mo6957h(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            mo15025e(4);
            return;
        }
        mo15023b((byte) (str.charAt(0) & 255));
        mo15023b((byte) (str.charAt(1) & 255));
        mo15023b((byte) (str.charAt(2) & 255));
        mo15023b((byte) (str.charAt(3) & 255));
    }

    /* renamed from: i */
    public void mo6958i(int i) {
        mo15023b((byte) (i & 255));
        mo15023b((byte) ((i >> 8) & 255));
        mo15023b((byte) ((i >> 16) & 255));
    }

    /* renamed from: j */
    public void mo6959j(int i) {
        mo15023b((byte) (i & 255));
        mo15023b((byte) ((i >> 8) & 255));
        mo15023b((byte) ((i >> 16) & 255));
        mo15023b((byte) ((i >> 24) & 255));
    }
}
