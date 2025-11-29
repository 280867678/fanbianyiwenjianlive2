package com.github.mjdev.libaums.e.i;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import e.a.a.c.b;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: ShortName.java */
/* loaded from: classes.dex */
class k {

    /* renamed from: b  reason: collision with root package name */
    private static int f5278b = 11;

    /* renamed from: a  reason: collision with root package name */
    private ByteBuffer f5279a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(String str, String str2) {
        byte[] bArr = new byte[f5278b];
        Arrays.fill(bArr, (byte) 32);
        int min = Math.min(str.length(), 8);
        String intern = m4286("\udb51륔⎰ﾶ\udb59").intern();
        System.arraycopy(str.getBytes(Charset.forName(intern)), 0, bArr, 0, min);
        System.arraycopy(str2.getBytes(Charset.forName(intern)), 0, bArr, 8, str2.length());
        if (bArr[0] == 229) {
            bArr[0] = 5;
        }
        this.f5279a = ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static k b(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[f5278b];
        byteBuffer.get(bArr);
        return new k(ByteBuffer.wrap(bArr));
    }

    /* renamed from: ٌٍٍٍٍَََُِِِْٖٟٟٜٟٟٖٔٚٛٗٓٙٞٙٛٙ٘ٛٔٔ٘ٛٓٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4285(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1534277187;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍَُِّّْْْْٜٟٖٟٙٙٚ٘ٚٙٚٓٛ٘ٙٔٓٚٗٛٗٔٔ  reason: not valid java name and contains not printable characters */
    private static String m4286(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56080));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 47367));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9203));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f5279a.array(), 0, f5278b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        return Arrays.equals(this.f5279a.array(), ((k) obj).f5279a.array());
    }

    public String toString() {
        return b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte a() {
        int i2 = 0;
        for (int i3 = 0; i3 < f5278b; i3++) {
            i2 = this.f5279a.get(i3) + ((i2 & 1) == 1 ? b.FILTER_TYPE_DUPLICATE_MERGE : 0) + ((i2 & ISdkLite.REGION_UNSET) >> 1);
        }
        return (byte) (i2 & ISdkLite.REGION_UNSET);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String b() {
        char[] cArr = new char[8];
        char[] cArr2 = new char[3];
        for (int i2 = 0; i2 < 8; i2++) {
            cArr[i2] = (char) (this.f5279a.get(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
        }
        if (this.f5279a.get(0) == 5) {
            cArr[0] = 229;
        }
        for (int i3 = 0; i3 < 3; i3++) {
            cArr2[i3] = (char) (this.f5279a.get(i3 + 8) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
        }
        String trim = new String(cArr).trim();
        String trim2 = new String(cArr2).trim();
        if (trim2.isEmpty()) {
            return trim;
        }
        return trim + m4286("\udb3e").intern() + trim2;
    }

    private k(ByteBuffer byteBuffer) {
        this.f5279a = byteBuffer;
    }
}
