package p063c.p106i.p107a.p108a.p117h.p119c;

import android.text.TextUtils;
import com.github.penfeizhou.animation.p323io.C4324b;

/* renamed from: c.i.a.a.h.c.b */
/* loaded from: classes.dex */
public class C1624b extends C4324b {
    /* renamed from: g */
    public void m21362g(int i) {
        m21360i(i - 1);
    }

    /* renamed from: h */
    public void m21361h(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            m13172e(4);
            return;
        }
        m13175b((byte) (str.charAt(0) & 255));
        m13175b((byte) (str.charAt(1) & 255));
        m13175b((byte) (str.charAt(2) & 255));
        m13175b((byte) (str.charAt(3) & 255));
    }

    /* renamed from: i */
    public void m21360i(int i) {
        m13175b((byte) (i & 255));
        m13175b((byte) ((i >> 8) & 255));
        m13175b((byte) ((i >> 16) & 255));
    }

    /* renamed from: j */
    public void m21359j(int i) {
        m13175b((byte) (i & 255));
        m13175b((byte) ((i >> 8) & 255));
        m13175b((byte) ((i >> 16) & 255));
        m13175b((byte) ((i >> 24) & 255));
    }
}
