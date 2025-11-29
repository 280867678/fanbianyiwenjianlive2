package com.bytedance.sdk.openadsdk.b;

import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskFile.java */
/* loaded from: classes.dex */
public abstract class b implements com.bytedance.sdk.openadsdk.b.a {

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f1691a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskFile.java */
    /* renamed from: com.bytedance.sdk.openadsdk.b.b$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًٌٌٌٍٍٍٍُِِِِِّّّّٕٜٖٕٖٜٜ٘ٚٚٝٔٓٗٓٚ٘ٞٙٓٛٚ  reason: not valid java name and contains not printable characters */
        private static String m1077(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42526));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1208));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59431));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٌٍََُُِِِِِّّْْٟٕٖٟٖٓٓٝٙٞٝ٘ٙٗٗٛ٘ٔٙ٘٘  reason: not valid java name and contains not printable characters */
        private static int m1078(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 112038165;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: LruDiskFile.java */
    /* loaded from: classes.dex */
    private class a implements Callable<Void> {

        /* renamed from: b  reason: collision with root package name */
        private final File f1693b;

        /* synthetic */ a(b bVar, File file, AnonymousClass1 r3) {
            this(file);
        }

        /* renamed from: ًٌٌٍََِِّّّْْٕٟٜٟٕٕٔٚٙ٘ٓٗ٘ٞٚٔٗٝٞٛٛٗٗٞٝٛٞ  reason: not valid java name and contains not printable characters */
        private static String m1079(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 65027));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 23435));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28220));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍٍََُُِِّّّّْٟٖٝ٘ٔٓٙٞٙٚٚٛٞٔٚٓٚٝٔٝٓ  reason: not valid java name and contains not printable characters */
        private static int m1080(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 959844058;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public Void call() throws Exception {
            b.this.b(this.f1693b);
            return null;
        }

        private a(File file) {
            this.f1693b = file;
        }
    }

    private File b(String str, File file) {
        List<File> a2 = k.a(file);
        if (a2 == null || a2.size() <= 0) {
            return null;
        }
        for (File file2 : a2) {
            if (file2 != null && str.equals(file2.getName())) {
                s.e(m1075("\ue378䖒簔ﾊ\ue340䖪簁ﾜ\ue35e䖣簷ﾑ\ue37a䖯簶ﾚ\ue343䖇簶ﾶ\ue341䖶簾").intern(), m1075("\ue348䖧簦ﾞ\ue35f䖲簽ﾍ\ue349䖁簷ﾋ\ue30c䗨籼\uffd1\ue302䗨籼\uffd1\ue302䗨簵ﾚ\ue358䗦簱ﾞ\ue34f䖮簷\uffdf\ue35a䖯簶ﾚ\ue343䗨籼\uffd1\ue302").intern());
                return file2;
            }
        }
        return null;
    }

    /* renamed from: ًًٌٌٍََََُِّّٕٖٖٖٖٜٟٕٜٜٗٗٙٛٙٛٔٛٗٝٙٗ٘٘ٙٙٓ  reason: not valid java name and contains not printable characters */
    private static String m1075(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58156));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17862));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31826));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََُِّّّّْْْْْٕٕٕٖٖٕٙٗٞٛٙ٘ٚ٘ٛٔٝٙٗٞٚٙٚٔ  reason: not valid java name and contains not printable characters */
    private static int m1076(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 247296127;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected abstract void a(List<File> list);

    protected abstract boolean a(long j2, int i2);

    protected abstract boolean a(File file, long j2, int i2);

    @Override // com.bytedance.sdk.openadsdk.b.a
    public void a(File file) throws IOException {
        this.f1691a.submit(new a(this, file, null));
    }

    public File a(String str, File file) throws IOException {
        return b(str, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(File file) throws IOException {
        try {
            k.b(file);
        } catch (Throwable th) {
            s.a(m1075("\ue360䖴簧ﾻ\ue345䖵簹ﾹ\ue345䖪簷").intern(), m1075("\ue35f䖣簦ﾳ\ue34d䖵簦ﾲ\ue343䖢簻ﾙ\ue345䖣簶ﾱ\ue343䖱簗ﾍ\ue35e䖩簠").intern(), th);
        }
        a(k.a(file.getParentFile()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b(List<File> list) {
        long j2 = 0;
        for (File file : list) {
            j2 += file.length();
        }
        return j2;
    }
}
