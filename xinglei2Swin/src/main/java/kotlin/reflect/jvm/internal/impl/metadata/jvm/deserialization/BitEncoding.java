package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.CharCompanionObject;
import org.jetbrains.annotations.NotNull;

public class BitEncoding {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean FORCE_8TO7_ENCODING;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        int i2 = i;
        String str = (i2 == 1 || i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10 || i2 == 12 || i2 == 14) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i3 = (i2 == 1 || i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10 || i2 == 12 || i2 == 14) ? 2 : 3;
        Object[] objArr = new Object[i3];
        String str2 = "kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/BitEncoding";
        if (i2 == 1 || i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10 || i2 == 12 || i2 == 14) {
            objArr[0] = str2;
        } else {
            objArr[0] = "data";
        }
        String str3 = "dropMarker";
        String str4 = "decodeBytes";
        String str5 = "splitBytesToStringArray";
        String str6 = "encode8to7";
        String str7 = "encodeBytes";
        if (i2 == 1) {
            objArr[1] = str7;
        } else if (i2 == 3) {
            objArr[1] = str6;
        } else if (i2 == 6) {
            objArr[1] = str5;
        } else if (i2 == 8) {
            objArr[1] = str4;
        } else if (i2 == 10) {
            objArr[1] = str3;
        } else if (i2 == 12) {
            objArr[1] = "combineStringArrayIntoBytes";
        } else if (i2 != 14) {
            objArr[1] = str2;
        } else {
            objArr[1] = "decode7to8";
        }
        switch (i2) {
            case 1:
            case 3:
            case 6:
            case 8:
            case 10:
            case 12:
            case 14:
                break;
            case 2:
                objArr[2] = str6;
                break;
            case 4:
                objArr[2] = "addModuloByte";
                break;
            case 5:
                objArr[2] = str5;
                break;
            case 7:
                objArr[2] = str4;
                break;
            case 9:
                objArr[2] = str3;
                break;
            case 11:
                objArr[2] = "combineStringArrayIntoBytes";
                break;
            case 13:
                objArr[2] = "decode7to8";
                break;
            default:
                objArr[2] = str7;
                break;
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i2 == 1 || i2 == 3 || i2 == 6 || i2 == 8 || i2 == 10 || i2 == 12 || i2 == 14) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "kotlin.jvm.serialization.use8to7";	 Catch:{ SecurityException -> 0x0007 }
        r0 = java.lang.System.getProperty(r0);	 Catch:{ SecurityException -> 0x0007 }
        goto L_0x0008;
    L_0x0007:
        r0 = 0;
    L_0x0008:
        r1 = "true";
        r0 = r1.equals(r0);
        FORCE_8TO7_ENCODING = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.BitEncoding.<clinit>():void");
    }

    private BitEncoding() {
    }

    private static void addModuloByte(@NotNull byte[] bArr, int i) {
        if (bArr == null) {
            $$$reportNull$$$0(4);
        }
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = (byte) ((bArr[i2] + i) & 127);
        }
    }

    @NotNull
    public static byte[] decodeBytes(@NotNull String[] strArr) {
        if (strArr == null) {
            $$$reportNull$$$0(7);
        }
        if (strArr.length > 0 && !strArr[0].isEmpty()) {
            char charAt = strArr[0].charAt(0);
            if (charAt == '\u0000') {
                strArr = UtfEncodingKt.stringsToBytes(dropMarker(strArr));
                if (strArr == null) {
                    $$$reportNull$$$0(8);
                }
                return strArr;
            } else if (charAt == CharCompanionObject.MAX_VALUE) {
                strArr = dropMarker(strArr);
            }
        }
        strArr = combineStringArrayIntoBytes(strArr);
        addModuloByte(strArr, 127);
        return decode7to8(strArr);
    }

    @NotNull
    private static String[] dropMarker(@NotNull String[] strArr) {
        if (strArr == null) {
            $$$reportNull$$$0(9);
        }
        strArr = (String[]) strArr.clone();
        strArr[0] = strArr[0].substring(1);
        if (strArr == null) {
            $$$reportNull$$$0(10);
        }
        return strArr;
    }

    @NotNull
    private static byte[] combineStringArrayIntoBytes(@NotNull String[] strArr) {
        if (strArr == null) {
            $$$reportNull$$$0(11);
        }
        int i = 0;
        for (String length : strArr) {
            i += length.length();
        }
        byte[] bArr = new byte[i];
        int length2 = strArr.length;
        i = 0;
        int i2 = 0;
        while (i < length2) {
            String str = strArr[i];
            int length3 = str.length();
            int i3 = i2;
            i2 = 0;
            while (i2 < length3) {
                int i4 = i3 + 1;
                bArr[i3] = (byte) str.charAt(i2);
                i2++;
                i3 = i4;
            }
            i++;
            i2 = i3;
        }
        return bArr;
    }

    @NotNull
    private static byte[] decode7to8(@NotNull byte[] bArr) {
        if (bArr == null) {
            $$$reportNull$$$0(13);
        }
        int length = (bArr.length * 7) / 8;
        byte[] bArr2 = new byte[length];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i++;
            int i4 = i2 + 1;
            bArr2[i3] = (byte) (((bArr[i] & 255) >>> i2) + ((bArr[i] & ((1 << i4) - 1)) << (7 - i2)));
            if (i2 == 6) {
                i++;
                i2 = 0;
            } else {
                i2 = i4;
            }
        }
        return bArr2;
    }
}
