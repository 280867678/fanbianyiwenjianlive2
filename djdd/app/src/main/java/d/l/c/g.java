package d.l.c;

import android.content.Context;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    static final char[] f10225a = "0123456789ABCDEF".toCharArray();

    public static String a(byte[] bArr, int i2, int i3) {
        StringBuilder sb = new StringBuilder(i3 * 2);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = bArr[i2 + i4] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
            sb.append(f10225a[i5 >> 4]);
            sb.append(f10225a[i5 & 15]);
        }
        return sb.toString();
    }

    public static boolean a(Context context) {
        return f.f43a;
    }
}
