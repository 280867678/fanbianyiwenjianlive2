package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.AbstractC4752n;
import java.io.Serializable;
import java.util.StringTokenizer;

/* loaded from: classes2.dex */
public class AcsHelper implements Serializable {
    private static final int MODE_APPROVE = 16;
    private static final int MODE_DELETE = 64;
    private static final int MODE_INVALID = 1048576;
    private static final int MODE_JOIN = 1;
    private static final int MODE_NONE = 0;
    private static final int MODE_OWNER = 128;
    private static final int MODE_PRES = 8;
    private static final int MODE_READ = 2;
    private static final int MODE_SHARE = 32;
    private static final int MODE_WRITE = 4;
    private static final String TAG = "AcsHelper";

    /* renamed from: a */
    private Integer f3955a;

    public AcsHelper(String str) {
        this.f3955a = decode(str);
    }

    public AcsHelper(AcsHelper acsHelper) {
        this.f3955a = acsHelper != null ? acsHelper.f3955a : null;
    }

    public AcsHelper(Integer num) {
        this.f3955a = num;
    }

    public String toString() {
        Integer num = this.f3955a;
        return num == null ? "" : encode(num);
    }

    public boolean update(String str) {
        Integer num = this.f3955a;
        this.f3955a = update(num, str);
        return !this.f3955a.equals(num);
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AcsHelper)) {
            return false;
        }
        AcsHelper acsHelper = (AcsHelper) obj;
        return (this.f3955a == null && acsHelper.f3955a == null) || ((num = this.f3955a) != null && num.equals(acsHelper.f3955a));
    }

    public boolean equals(String str) {
        Integer num;
        Integer decode = decode(str);
        return (this.f3955a == null && decode == null) || ((num = this.f3955a) != null && num.equals(decode));
    }

    public boolean isReader() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 2) == 0) ? false : true;
    }

    public boolean isWriter() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 4) == 0) ? false : true;
    }

    public boolean isMuted() {
        Integer num = this.f3955a;
        return num != null && (num.intValue() & 8) == 0;
    }

    @AbstractC4752n
    public void setMuted(boolean z) {
        if (this.f3955a == null) {
            this.f3955a = 0;
        }
        this.f3955a = Integer.valueOf(!z ? this.f3955a.intValue() | 8 : this.f3955a.intValue() & (-9));
    }

    public boolean isAdmin() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 16) == 0) ? false : true;
    }

    public boolean isDeleter() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 64) == 0) ? false : true;
    }

    public boolean isOwner() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 128) == 0) ? false : true;
    }

    public boolean isJoiner() {
        Integer num = this.f3955a;
        return (num == null || (num.intValue() & 1) == 0) ? false : true;
    }

    public boolean isDefined() {
        Integer num = this.f3955a;
        return (num == null || num.intValue() == 0 || this.f3955a.intValue() == 1048576) ? false : true;
    }

    public boolean isInvalid() {
        Integer num = this.f3955a;
        return num != null && num.intValue() == 1048576;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Integer decode(java.lang.String r6) {
        /*
            if (r6 == 0) goto L77
            int r0 = r6.length()
            if (r0 != 0) goto La
            goto L77
        La:
            char[] r6 = r6.toCharArray()
            int r0 = r6.length
            r1 = 0
            r2 = 0
            r3 = 0
        L12:
            if (r2 >= r0) goto L72
            char r4 = r6[r2]
            r5 = 65
            if (r4 == r5) goto L6d
            r5 = 68
            if (r4 == r5) goto L6a
            r5 = 74
            if (r4 == r5) goto L67
            r5 = 87
            if (r4 == r5) goto L64
            r5 = 97
            if (r4 == r5) goto L6d
            r5 = 100
            if (r4 == r5) goto L6a
            r5 = 106(0x6a, float:1.49E-43)
            if (r4 == r5) goto L67
            r5 = 119(0x77, float:1.67E-43)
            if (r4 == r5) goto L64
            r5 = 82
            if (r4 == r5) goto L61
            r5 = 83
            if (r4 == r5) goto L5e
            r5 = 114(0x72, float:1.6E-43)
            if (r4 == r5) goto L61
            r5 = 115(0x73, float:1.61E-43)
            if (r4 == r5) goto L5e
            switch(r4) {
                case 78: goto L59;
                case 79: goto L56;
                case 80: goto L53;
                default: goto L49;
            }
        L49:
            switch(r4) {
                case 110: goto L59;
                case 111: goto L56;
                case 112: goto L53;
                default: goto L4c;
            }
        L4c:
            r6 = 1048576(0x100000, float:1.469368E-39)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            return r6
        L53:
            r3 = r3 | 8
            goto L6f
        L56:
            r3 = r3 | 128(0x80, float:1.794E-43)
            goto L6f
        L59:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            return r6
        L5e:
            r3 = r3 | 32
            goto L6f
        L61:
            r3 = r3 | 2
            goto L6f
        L64:
            r3 = r3 | 4
            goto L6f
        L67:
            r3 = r3 | 1
            goto L6f
        L6a:
            r3 = r3 | 64
            goto L6f
        L6d:
            r3 = r3 | 16
        L6f:
            int r2 = r2 + 1
            goto L12
        L72:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            return r6
        L77:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.model.AcsHelper.decode(java.lang.String):java.lang.Integer");
    }

    private static String encode(Integer num) {
        if (num == null || num.intValue() == 1048576) {
            return null;
        }
        if (num.intValue() == 0) {
            return "N";
        }
        StringBuilder sb = new StringBuilder(6);
        char[] cArr = {'J', 'R', 'W', 'P', 'A', 'S', 'D', 'O'};
        for (int i = 0; i < cArr.length; i++) {
            if ((num.intValue() & (1 << i)) != 0) {
                sb.append(cArr[i]);
            }
        }
        return sb.toString();
    }

    private static Integer update(Integer num, String str) {
        Integer num2;
        if (str == null || str.length() == 0) {
            return num;
        }
        char charAt = str.charAt(0);
        if (charAt == '+' || charAt == '-') {
            num2 = Integer.valueOf(num != null ? num.intValue() : 0);
            StringTokenizer stringTokenizer = new StringTokenizer(str, "-+", true);
            while (stringTokenizer.hasMoreTokens()) {
                char charAt2 = stringTokenizer.nextToken().charAt(0);
                if (!stringTokenizer.hasMoreTokens()) {
                    break;
                }
                int intValue = decode(stringTokenizer.nextToken()).intValue();
                if (intValue == 1048576) {
                    throw new IllegalArgumentException();
                } else if (intValue != 0) {
                    if (charAt2 == '+') {
                        num2 = Integer.valueOf(num2.intValue() | intValue);
                    } else if (charAt2 == '-') {
                        num2 = Integer.valueOf(num2.intValue() & (intValue ^ (-1)));
                    }
                }
            }
        } else {
            num2 = decode(str);
            if (num2.intValue() == 1048576) {
                throw new IllegalArgumentException();
            }
        }
        if (num2 == null) {
            return 0;
        }
        return num2;
    }

    public boolean merge(AcsHelper acsHelper) {
        Integer num;
        if (acsHelper == null || (num = acsHelper.f3955a) == null || num.intValue() == 1048576 || acsHelper.f3955a.equals(this.f3955a)) {
            return false;
        }
        this.f3955a = acsHelper.f3955a;
        return true;
    }

    public static AcsHelper and(AcsHelper acsHelper, AcsHelper acsHelper2) {
        if (acsHelper == null || acsHelper.isInvalid() || acsHelper2 == null || acsHelper2.isInvalid()) {
            return null;
        }
        return new AcsHelper(Integer.valueOf(acsHelper.f3955a.intValue() & acsHelper2.f3955a.intValue()));
    }
}
