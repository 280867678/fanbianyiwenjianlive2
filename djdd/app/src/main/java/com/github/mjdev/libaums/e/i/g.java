package com.github.mjdev.libaums.e.i;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.github.mjdev.libaums.e.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Calendar;

/* compiled from: FatDirectoryEntry.java */
/* loaded from: classes.dex */
class g {

    /* renamed from: c  reason: collision with root package name */
    static final int f5248c = 32;

    /* renamed from: d  reason: collision with root package name */
    private static final int f5249d = 11;

    /* renamed from: e  reason: collision with root package name */
    private static final int f5250e = 28;

    /* renamed from: f  reason: collision with root package name */
    private static final int f5251f = 20;

    /* renamed from: g  reason: collision with root package name */
    private static final int f5252g = 26;

    /* renamed from: h  reason: collision with root package name */
    private static final int f5253h = 16;

    /* renamed from: i  reason: collision with root package name */
    private static final int f5254i = 14;

    /* renamed from: j  reason: collision with root package name */
    private static final int f5255j = 24;

    /* renamed from: k  reason: collision with root package name */
    private static final int f5256k = 22;
    private static final int l = 18;
    private static final int m = 1;
    private static final int n = 2;
    private static final int o = 4;
    private static final int p = 8;
    private static final int q = 16;
    private static final int r = 32;
    private static final int s = 12;
    static final int t = 229;

    /* renamed from: a  reason: collision with root package name */
    private ByteBuffer f5257a;

    /* renamed from: b  reason: collision with root package name */
    private k f5258b;

    private g() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g b(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[32];
        if (byteBuffer.get(byteBuffer.position()) == 0) {
            return null;
        }
        byteBuffer.get(bArr);
        return new g(ByteBuffer.wrap(bArr));
    }

    private boolean d(int i2) {
        return (i2 & u()) != 0;
    }

    private void e(int i2) {
        this.f5257a.put(11, (byte) (i2 | u()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g t() {
        g gVar = new g();
        gVar.f5257a = ByteBuffer.allocate(32);
        long currentTimeMillis = System.currentTimeMillis();
        gVar.a(currentTimeMillis);
        gVar.c(currentTimeMillis);
        gVar.d(currentTimeMillis);
        return gVar;
    }

    private int u() {
        return this.f5257a.get(11);
    }

    /* renamed from: ًٌٍٍٍٍَََِّّْْٕٟٖٖٜٟٜٕٜٞٔٞٓٞٞ٘ٛٝٝٛ٘ٛ٘ٔٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4277(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20675));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28493));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27258));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُِِّّّْْٟٕٖٟٟٜٟٟٖٕٓٞٙ٘٘ٛٛٓٓٛٚٙٝٞٙٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4278(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1304411036);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteBuffer byteBuffer) {
        byteBuffer.put(this.f5257a.array());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long c() {
        return a(a(18), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long f() {
        int a2 = a(20);
        return a(26) | (a2 << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String g() {
        byte b2;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 11 && (b2 = this.f5257a.get(i2)) != 0; i2++) {
            sb.append((char) b2);
        }
        return sb.toString();
    }

    boolean h() {
        return d(32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return c(0) == t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return (u() & 24) == 16;
    }

    boolean k() {
        return d(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l() {
        return k() && q() && m() && p();
    }

    boolean m() {
        return d(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return (this.f5257a.get(12) & 16) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return (this.f5257a.get(12) & 8) != 0;
    }

    boolean p() {
        return d(4);
    }

    boolean q() {
        return d(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        return !l() && (u() & 24) == 8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        e(16);
    }

    public String toString() {
        return m4277("傘漋樛ﾋ傇漤樈ﾚ傠漹樕ﾍ傺漈樔ﾋ傱漴橚ﾌ傫漢樈ﾋ傍漬樗ﾚ僾").intern() + this.f5258b.b() + m4277("傞").intern();
    }

    private g(ByteBuffer byteBuffer) {
        this.f5257a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        this.f5258b = k.b(byteBuffer);
        byteBuffer.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long a() {
        return a(a(16), a(14));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(long j2) {
        b(18, f(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long d() {
        return a(a(24), a(22));
    }

    private int c(int i2) {
        return this.f5257a.get(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
    }

    private static int f(long j2) {
        Calendar instance = Calendar.getInstance(d.a());
        instance.setTimeInMillis(j2);
        return ((instance.get(1) - 1980) << 9) + ((instance.get(2) + 1) << 5) + instance.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k e() {
        if (this.f5257a.get(0) == 0) {
            return null;
        }
        return this.f5258b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return b(28);
    }

    private static int g(long j2) {
        Calendar instance = Calendar.getInstance(d.a());
        instance.setTimeInMillis(j2);
        return (instance.get(11) << 11) + (instance.get(12) << 5) + (instance.get(13) / 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        b(16, f(j2));
        b(14, g(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(long j2) {
        a(28, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(long j2) {
        b(24, f(j2));
        b(22, g(j2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(long j2) {
        b(20, (int) ((j2 >> 16) & 65535));
        b(26, (int) (j2 & 65535));
    }

    private long b(int i2) {
        long j2 = (this.f5257a.get(i2 + 2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 16;
        return (this.f5257a.get(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ((this.f5257a.get(i2 + 1) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | j2 | ((this.f5257a.get(i2 + 3) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(k kVar) {
        this.f5258b = kVar;
        kVar.a(this.f5257a);
        this.f5257a.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a(String str) {
        g gVar = new g();
        ByteBuffer allocate = ByteBuffer.allocate(32);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        System.arraycopy(str.getBytes(Charset.forName(m4277("傂漞樹ﾶ傊").intern())), 0, allocate.array(), 0, str.length());
        gVar.f5257a = allocate;
        gVar.e(8);
        return gVar;
    }

    private void b(int i2, int i3) {
        this.f5257a.put(i2, (byte) (i3 & ISdkLite.REGION_UNSET));
        this.f5257a.put(i2 + 1, (byte) ((i3 >>> 8) & ISdkLite.REGION_UNSET));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a(String str, int i2, byte b2, int i3, boolean z) {
        int length;
        g gVar = new g();
        if (z && (length = str.length() - i2) < 13) {
            StringBuilder sb = new StringBuilder(13);
            sb.append((CharSequence) str, i2, str.length());
            sb.append((char) 0);
            for (int i4 = 0; i4 < 13 - length; i4++) {
                sb.append((char) 65535);
            }
            str = sb.toString();
            i2 = 0;
        }
        ByteBuffer allocate = ByteBuffer.allocate(32);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        if (z) {
            i3 += 64;
        }
        allocate.put(0, (byte) i3);
        allocate.putShort(1, (short) str.charAt(i2));
        allocate.putShort(3, (short) str.charAt(i2 + 1));
        allocate.putShort(5, (short) str.charAt(i2 + 2));
        allocate.putShort(7, (short) str.charAt(i2 + 3));
        allocate.putShort(9, (short) str.charAt(i2 + 4));
        allocate.put(11, (byte) 15);
        allocate.put(12, (byte) 0);
        allocate.put(13, b2);
        allocate.putShort(14, (short) str.charAt(i2 + 5));
        allocate.putShort(16, (short) str.charAt(i2 + 6));
        allocate.putShort(18, (short) str.charAt(i2 + 7));
        allocate.putShort(20, (short) str.charAt(i2 + 8));
        allocate.putShort(22, (short) str.charAt(i2 + 9));
        allocate.putShort(24, (short) str.charAt(i2 + 10));
        allocate.putShort(26, (short) 0);
        allocate.putShort(28, (short) str.charAt(i2 + 11));
        allocate.putShort(30, (short) str.charAt(i2 + 12));
        gVar.f5257a = allocate;
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(StringBuilder sb) {
        char[] cArr = {(char) this.f5257a.getShort(1), (char) this.f5257a.getShort(3), (char) this.f5257a.getShort(5), (char) this.f5257a.getShort(7), (char) this.f5257a.getShort(9), (char) this.f5257a.getShort(14), (char) this.f5257a.getShort(16), (char) this.f5257a.getShort(18), (char) this.f5257a.getShort(20), (char) this.f5257a.getShort(22), (char) this.f5257a.getShort(24), (char) this.f5257a.getShort(28), (char) this.f5257a.getShort(30)};
        int i2 = 0;
        while (i2 < 13 && cArr[i2] != 0) {
            i2++;
        }
        sb.append(cArr, 0, i2);
    }

    private int a(int i2) {
        return ((this.f5257a.get(i2 + 1) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) << 8) | (this.f5257a.get(i2) & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
    }

    private void a(int i2, long j2) {
        this.f5257a.put(i2, (byte) (j2 & 255));
        this.f5257a.put(i2 + 1, (byte) ((j2 >>> 8) & 255));
        this.f5257a.put(i2 + 2, (byte) ((j2 >>> 16) & 255));
        this.f5257a.put(i2 + 3, (byte) ((j2 >>> 24) & 255));
    }

    private static long a(int i2, int i3) {
        Calendar instance = Calendar.getInstance(d.a());
        instance.set(1, (i2 >> 9) + 1980);
        instance.set(2, ((i2 >> 5) & 15) - 1);
        instance.set(5, i2 & 31);
        instance.set(11, i3 >> 11);
        instance.set(12, (i3 >> 5) & 63);
        instance.set(13, (i3 & 31) * 2);
        return instance.getTimeInMillis();
    }
}
