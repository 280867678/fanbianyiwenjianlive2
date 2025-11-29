package d.l.c;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;

/* loaded from: classes.dex */
public class d {
    public static int a(byte[] bArr) {
        if (bArr.length == 4) {
            return (bArr[3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | 0 | ((bArr[0] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24) | ((bArr[1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16) | ((bArr[2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8);
        }
        throw new IllegalArgumentException("the length of bytes must be 4");
    }

    public static byte[] a(int i2) {
        return new byte[]{(byte) (i2 >> 24), (byte) (i2 >> 16), (byte) (i2 >> 8), (byte) i2};
    }
}
