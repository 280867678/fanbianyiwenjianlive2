package com.ss.android.downloadlib.b$h;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DownloadEventInfo.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private long f5599a;

    /* renamed from: b  reason: collision with root package name */
    private long f5600b;

    /* renamed from: c  reason: collision with root package name */
    private String f5601c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5602d;

    /* compiled from: DownloadEventInfo.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f5603a;

        /* renamed from: b  reason: collision with root package name */
        public long f5604b;

        /* renamed from: c  reason: collision with root package name */
        public String f5605c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f5606d;

        /* renamed from: ًٌٌٌٍٍٍٍََُِِّْْٜٜٖٕٟٟٖ٘ٛٓٝٚٝٛٚٙٝ٘ٗٗٗٔٚٙ  reason: not valid java name and contains not printable characters */
        private static int m4726(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-196855383);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍَََُِِّٟٜٖٕٟٖٕٟٗٓ٘٘ٓٚٔٓٛٛٚٛٝٓٚٚٝٗٓٝٗٓ  reason: not valid java name and contains not printable characters */
        private static String m4727(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52475));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38668));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49319));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public a a(long j2) {
            this.f5603a = j2;
            return this;
        }

        public a b(long j2) {
            this.f5604b = j2;
            return this;
        }

        public a a(String str) {
            this.f5605c = str;
            return this;
        }

        public a a(boolean z) {
            this.f5606d = z;
            return this;
        }

        public b a() {
            return new b(this);
        }
    }

    public b(a aVar) {
        this.f5599a = aVar.f5603a;
        this.f5600b = aVar.f5604b;
        this.f5601c = aVar.f5605c;
        this.f5602d = aVar.f5606d;
    }

    /* renamed from: ًًٍَُِِِِْْٕٖٜٟٜٟٜٟٗ٘ٝٞٞٙ٘ٙٝ٘٘ٗٗ٘ٔ٘ٛٝٝٗٛ  reason: not valid java name and contains not printable characters */
    private static int m4724(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-897467997);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍٍَُُِِِْٜٖٜٟٝٗٞٞٛٝ٘ٙٗٝ٘ٚٗٞ٘ٛٔٚٚٝ  reason: not valid java name and contains not printable characters */
    private static String m4725(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2310));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45411));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43053));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public long a() {
        return this.f5599a;
    }

    public long b() {
        return this.f5600b;
    }

    public String c() {
        return this.f5601c;
    }

    public boolean d() {
        return this.f5602d;
    }
}
