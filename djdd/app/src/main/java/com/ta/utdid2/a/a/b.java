package com.ta.utdid2.a.a;

import android.annotation.SuppressLint;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ boolean f6056a = !b.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public int f6057a;

        /* renamed from: a  reason: collision with other field name */
        public byte[] f19a;

        a() {
        }

        /* renamed from: ًٌٌٌٌٌٍَُُِّّّْْٟٖٕٕٟٜٟٚ٘٘ٚٙٗ٘ٝ٘ٔٔٓٓٓٝٗٔ  reason: not valid java name and contains not printable characters */
        private static int m5161(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1177616005);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍََُِّْْْٖٖٖٕٕٛ٘ٙٔٛٓٓٚٚٛٔٞٔٝٙٗ٘٘ٝٗٛ  reason: not valid java name and contains not printable characters */
        private static String m5162(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 23179));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36188));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 21933));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.a.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0150b extends a {

        /* renamed from: a  reason: collision with root package name */
        private static final int[] f6058a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: b  reason: collision with root package name */
        private static final int[] f6059b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f6060c;
        private int state;
        private int value;

        public C0150b(int i2, byte[] bArr) {
            ((a) this).f19a = bArr;
            this.f6060c = (i2 & 8) == 0 ? f6058a : f6059b;
            this.state = 0;
            this.value = 0;
        }

        /* renamed from: ًًًٌٌٍَََُُُُِّْْٖٜٜٟٜٖٙٞٙٝٓٓٙٝ٘ٓٞٝٛ٘ٝٗٓ  reason: not valid java name and contains not printable characters */
        private static String m5163(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25658));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25408));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8824));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍٍٍٍََُُُِِِّْْٟٖٖٟٔٓٙٓٙٔٓٞٓٔٔ٘ٙٓٚٚٞٚ  reason: not valid java name and contains not printable characters */
        private static int m5164(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1830986681);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public boolean a(byte[] bArr, int i2, int i3, boolean z) {
            int i4 = this.state;
            if (i4 == 6) {
                return false;
            }
            int i5 = i3 + i2;
            int i6 = this.value;
            byte[] bArr2 = ((a) this).f19a;
            int[] iArr = this.f6060c;
            int i7 = i6;
            int i8 = 0;
            int i9 = i4;
            int i10 = i2;
            while (i10 < i5) {
                if (i9 == 0) {
                    while (true) {
                        int i11 = i10 + 4;
                        if (i11 > i5 || (i7 = (iArr[bArr[i10] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT] << 18) | (iArr[bArr[i10 + 1] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT] << 12) | (iArr[bArr[i10 + 2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT] << 6) | iArr[bArr[i10 + 3] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT]) < 0) {
                            break;
                        }
                        bArr2[i8 + 2] = (byte) i7;
                        bArr2[i8 + 1] = (byte) (i7 >> 8);
                        bArr2[i8] = (byte) (i7 >> 16);
                        i8 += 3;
                        i10 = i11;
                    }
                    if (i10 >= i5) {
                        break;
                    }
                }
                i10++;
                i7 = iArr[bArr[i10] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT];
                if (i9 != 0) {
                    if (i9 == 1) {
                        if (i7 < 0) {
                            if (i7 != -1) {
                                this.state = 6;
                                return false;
                            }
                        }
                        i7 |= i7 << 6;
                    } else if (i9 == 2) {
                        if (i7 < 0) {
                            if (i7 == -2) {
                                i8++;
                                bArr2[i8] = (byte) (i7 >> 4);
                                i9 = 4;
                            } else if (i7 != -1) {
                                this.state = 6;
                                return false;
                            }
                        }
                        i7 |= i7 << 6;
                    } else if (i9 != 3) {
                        if (i9 != 4) {
                            if (i9 == 5 && i7 != -1) {
                                this.state = 6;
                                return false;
                            }
                        } else if (i7 == -2) {
                            i9++;
                        } else if (i7 != -1) {
                            this.state = 6;
                            return false;
                        }
                    } else if (i7 >= 0) {
                        int i12 = i7 | (i7 << 6);
                        bArr2[i8 + 2] = (byte) i12;
                        bArr2[i8 + 1] = (byte) (i12 >> 8);
                        bArr2[i8] = (byte) (i12 >> 16);
                        i8 += 3;
                        i7 = i12;
                        i9 = 0;
                    } else if (i7 == -2) {
                        bArr2[i8 + 1] = (byte) (i7 >> 2);
                        bArr2[i8] = (byte) (i7 >> 10);
                        i8 += 2;
                        i9 = 5;
                    } else if (i7 != -1) {
                        this.state = 6;
                        return false;
                    }
                    i9++;
                } else {
                    if (i7 < 0) {
                        if (i7 != -1) {
                            this.state = 6;
                            return false;
                        }
                    }
                    i9++;
                }
            }
            if (!z) {
                this.state = i9;
                this.value = i7;
                ((a) this).f6057a = i8;
                return true;
            }
            if (i9 != 0) {
                if (i9 == 1) {
                    this.state = 6;
                    return false;
                } else if (i9 == 2) {
                    i8++;
                    bArr2[i8] = (byte) (i7 >> 4);
                } else if (i9 == 3) {
                    int i13 = i8 + 1;
                    bArr2[i8] = (byte) (i7 >> 10);
                    i8 = i13 + 1;
                    bArr2[i13] = (byte) (i7 >> 2);
                } else if (i9 == 4) {
                    this.state = 6;
                    return false;
                }
            }
            this.state = i9;
            ((a) this).f6057a = i8;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ boolean f6061a = !b.class.desiredAssertionStatus();

        /* renamed from: b  reason: collision with root package name */
        private static final byte[] f6062b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: c  reason: collision with root package name */
        private static final byte[] f6063c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: b  reason: collision with other field name */
        int f20b;

        /* renamed from: b  reason: collision with other field name */
        public final boolean f21b;

        /* renamed from: c  reason: collision with other field name */
        public final boolean f22c;
        private int count;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f6064d;

        /* renamed from: d  reason: collision with other field name */
        private final byte[] f23d;

        /* renamed from: e  reason: collision with root package name */
        private final byte[] f6065e;

        public c(int i2, byte[] bArr) {
            ((a) this).f19a = bArr;
            boolean z = true;
            this.f21b = (i2 & 1) == 0;
            this.f22c = (i2 & 2) == 0;
            this.f6064d = (i2 & 4) == 0 ? false : z;
            this.f6065e = (i2 & 8) == 0 ? f6062b : f6063c;
            this.f23d = new byte[2];
            this.f20b = 0;
            this.count = this.f22c ? 19 : -1;
        }

        /* renamed from: ًًٌٌٍٍَََُُِِّْٕٖٟٕٖٟٜٜٞٓٞٓٓٓٗٚٙٛٚٚٚٚ٘ٗٙ  reason: not valid java name and contains not printable characters */
        private static int m5165(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1698014874);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٌٍَُُِِِّْٕٖٟٜٟٕٖٞٔٗٝٛٚٙ٘ٚٔٚٓٛٙٛ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m5166(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14202));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44484));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11480));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:101:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e1 -> B:22:0x008d). Please submit an issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.b.c.a(byte[], int, int, boolean):boolean");
        }
    }

    private b() {
    }

    public static byte[] decode(String str, int i2) {
        return decode(str.getBytes(), i2);
    }

    public static byte[] encode(byte[] bArr, int i2) {
        return encode(bArr, 0, bArr.length, i2);
    }

    public static String encodeToString(byte[] bArr, int i2) {
        try {
            return new String(encode(bArr, i2), m5160("ೆ≌瘹ﾾೀ≜癝ﾶ").intern());
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: ٌٍٍٍَُُُِِِّْْٖٕٖٖٕٟٜٟٜٝٚٓ٘ٚٞٓٞٓٚٚٛٔٚٗٚٚ  reason: not valid java name and contains not printable characters */
    private static int m5159(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1641970710);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍََُُِِّّّّْْْٕٜٟٖٜٕٕٜٚٔٙٞٙ٘ٙٗٗ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m5160(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3219));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8735));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30228));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static byte[] decode(byte[] bArr, int i2) {
        return decode(bArr, 0, bArr.length, i2);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i2, int i3, int i4) {
        c cVar = new c(i4, null);
        int i5 = (i3 / 3) * 4;
        int i6 = 2;
        if (!cVar.f21b) {
            int i7 = i3 % 3;
            if (i7 != 0) {
                if (i7 == 1) {
                    i5 += 2;
                } else if (i7 == 2) {
                    i5 += 3;
                }
            }
        } else if (i3 % 3 > 0) {
            i5 += 4;
        }
        if (cVar.f22c && i3 > 0) {
            int i8 = ((i3 - 1) / 57) + 1;
            if (!cVar.f6064d) {
                i6 = 1;
            }
            i5 += i8 * i6;
        }
        ((a) cVar).f19a = new byte[i5];
        cVar.a(bArr, i2, i3, true);
        if (f6056a || ((a) cVar).f6057a == i5) {
            return ((a) cVar).f19a;
        }
        throw new AssertionError();
    }

    public static byte[] decode(byte[] bArr, int i2, int i3, int i4) {
        C0150b bVar = new C0150b(i4, new byte[(i3 * 3) / 4]);
        if (bVar.a(bArr, i2, i3, true)) {
            int i5 = ((a) bVar).f6057a;
            byte[] bArr2 = ((a) bVar).f19a;
            if (i5 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i5];
            System.arraycopy(bArr2, 0, bArr3, 0, i5);
            return bArr3;
        }
        throw new IllegalArgumentException(m5160("ೱ≾癰\uffdfೱ≾癧ﾚಾ∩瘠").intern());
    }
}
