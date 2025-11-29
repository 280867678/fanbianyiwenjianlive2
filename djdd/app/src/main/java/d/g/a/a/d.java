package d.g.a.a;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import java.io.UnsupportedEncodingException;

/* compiled from: Base64.java */
/* loaded from: classes.dex */
public class d {
    public static final int CRLF = 4;
    public static final int DEFAULT = 0;
    public static final int NO_CLOSE = 16;
    public static final int NO_PADDING = 1;
    public static final int NO_WRAP = 2;
    public static final int URL_SAFE = 8;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Base64.java */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f9411a;

        /* renamed from: b  reason: collision with root package name */
        public int f9412b;

        a() {
        }

        public abstract int a(int i2);

        public abstract boolean a(byte[] bArr, int i2, int i3, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Base64.java */
    /* loaded from: classes.dex */
    public static class b extends a {

        /* renamed from: f  reason: collision with root package name */
        private static final int[] f9413f = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: g  reason: collision with root package name */
        private static final int[] f9414g = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: h  reason: collision with root package name */
        private static final int f9415h = -1;

        /* renamed from: i  reason: collision with root package name */
        private static final int f9416i = -2;

        /* renamed from: c  reason: collision with root package name */
        private int f9417c;

        /* renamed from: d  reason: collision with root package name */
        private int f9418d;

        /* renamed from: e  reason: collision with root package name */
        private final int[] f9419e;

        public b(int i2, byte[] bArr) {
            this.f9411a = bArr;
            this.f9419e = (i2 & 8) == 0 ? f9413f : f9414g;
            this.f9417c = 0;
            this.f9418d = 0;
        }

        @Override // d.g.a.a.d.a
        public int a(int i2) {
            return ((i2 * 3) / 4) + 10;
        }

        @Override // d.g.a.a.d.a
        public boolean a(byte[] bArr, int i2, int i3, boolean z) {
            int i4 = this.f9417c;
            if (i4 == 6) {
                return false;
            }
            int i5 = i3 + i2;
            int i6 = this.f9418d;
            byte[] bArr2 = this.f9411a;
            int[] iArr = this.f9419e;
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
                                this.f9417c = 6;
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
                                this.f9417c = 6;
                                return false;
                            }
                        }
                        i7 |= i7 << 6;
                    } else if (i9 != 3) {
                        if (i9 != 4) {
                            if (i9 == 5 && i7 != -1) {
                                this.f9417c = 6;
                                return false;
                            }
                        } else if (i7 == -2) {
                            i9++;
                        } else if (i7 != -1) {
                            this.f9417c = 6;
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
                        this.f9417c = 6;
                        return false;
                    }
                    i9++;
                } else {
                    if (i7 < 0) {
                        if (i7 != -1) {
                            this.f9417c = 6;
                            return false;
                        }
                    }
                    i9++;
                }
            }
            if (!z) {
                this.f9417c = i9;
                this.f9418d = i7;
                this.f9412b = i8;
                return true;
            }
            if (i9 != 0) {
                if (i9 == 1) {
                    this.f9417c = 6;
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
                    this.f9417c = 6;
                    return false;
                }
            }
            this.f9417c = i9;
            this.f9412b = i8;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Base64.java */
    /* loaded from: classes.dex */
    public static class c extends a {
        public static final int LINE_GROUPS = 19;

        /* renamed from: j  reason: collision with root package name */
        private static final byte[] f9420j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: k  reason: collision with root package name */
        private static final byte[] f9421k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c  reason: collision with root package name */
        private final byte[] f9422c;

        /* renamed from: d  reason: collision with root package name */
        int f9423d;

        /* renamed from: e  reason: collision with root package name */
        private int f9424e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f9425f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f9426g;

        /* renamed from: h  reason: collision with root package name */
        public final boolean f9427h;

        /* renamed from: i  reason: collision with root package name */
        private final byte[] f9428i;

        public c(int i2, byte[] bArr) {
            this.f9411a = bArr;
            boolean z = true;
            this.f9425f = (i2 & 1) == 0;
            this.f9426g = (i2 & 2) == 0;
            this.f9427h = (i2 & 4) == 0 ? false : z;
            this.f9428i = (i2 & 8) == 0 ? f9420j : f9421k;
            this.f9422c = new byte[2];
            this.f9423d = 0;
            this.f9424e = this.f9426g ? 19 : -1;
        }

        @Override // d.g.a.a.d.a
        public int a(int i2) {
            return ((i2 * 8) / 5) + 10;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:91:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e1 -> B:22:0x008d). Please submit an issue!!! */
        @Override // d.g.a.a.d.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 492
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: d.g.a.a.d.c.a(byte[], int, int, boolean):boolean");
        }
    }

    private d() {
    }

    public static byte[] a(String str, int i2) {
        return a(str.getBytes(), i2);
    }

    public static byte[] b(byte[] bArr, int i2) {
        return b(bArr, 0, bArr.length, i2);
    }

    public static String c(byte[] bArr, int i2) {
        try {
            return new String(b(bArr, i2), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    public static byte[] a(byte[] bArr, int i2) {
        return a(bArr, 0, bArr.length, i2);
    }

    public static byte[] b(byte[] bArr, int i2, int i3, int i4) {
        c cVar = new c(i4, null);
        int i5 = (i3 / 3) * 4;
        int i6 = 2;
        if (!cVar.f9425f) {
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
        if (cVar.f9426g && i3 > 0) {
            int i8 = ((i3 - 1) / 57) + 1;
            if (!cVar.f9427h) {
                i6 = 1;
            }
            i5 += i8 * i6;
        }
        cVar.f9411a = new byte[i5];
        cVar.a(bArr, i2, i3, true);
        return cVar.f9411a;
    }

    public static byte[] a(byte[] bArr, int i2, int i3, int i4) {
        b bVar = new b(i4, new byte[(i3 * 3) / 4]);
        if (bVar.a(bArr, i2, i3, true)) {
            int i5 = bVar.f9412b;
            byte[] bArr2 = bVar.f9411a;
            if (i5 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i5];
            System.arraycopy(bArr2, 0, bArr3, 0, i5);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    public static String c(byte[] bArr, int i2, int i3, int i4) {
        try {
            return new String(b(bArr, i2, i3, i4), "US-ASCII");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
