package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.i.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.d;
import com.bytedance.sdk.openadsdk.core.video.rewardvideo.h;
import com.bytedance.sdk.openadsdk.core.widget.webview.a.a;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.c;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Method;

/* compiled from: TTCrashHandler.java */
/* loaded from: classes.dex */
public class ad implements Thread.UncaughtExceptionHandler {

    /* renamed from: a  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f3477a = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: b  reason: collision with root package name */
    private String f3478b;

    private ad() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        b();
    }

    public static ad a() {
        return new ad();
    }

    private void b() {
        File externalFilesDir;
        Context a2 = n.a();
        if (a2 != null) {
            try {
                boolean equals = m2413("截ǈ≼ﾑ戳ǂ≭").intern().equals(Environment.getExternalStorageState());
                String intern = m2413("戓ǳ≊ﾞ戤Ǐ≬").intern();
                if (equals && (externalFilesDir = a2.getExternalFilesDir(intern)) != null) {
                    externalFilesDir.mkdirs();
                    this.f3478b = externalFilesDir.getPath();
                }
                if (TextUtils.isEmpty(this.f3478b)) {
                    File file = new File(a2.getFilesDir(), intern);
                    file.mkdirs();
                    this.f3478b = file.getPath();
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void c() {
        try {
            Method a2 = ae.a(m2413("戤ǈ≤\uffd1戥Ǟ≽ﾚ戣ǆ≧ﾜ戢Ɖ≺ﾛ戬Ɖ≦ﾏ戢ǉ≨ﾛ戴ǃ≢\uffd1戓ǳ≊ￍ戗Ǖ≦ﾇ戾").intern(), m2413("戦").intern(), Context.class);
            if (a2 != null) {
                a2.invoke(null, n.a());
            }
        } catch (Throwable unused) {
        }
        try {
            h.a(n.a()).b();
        } catch (Throwable unused2) {
        }
        try {
            d.a(n.a()).a();
        } catch (Throwable unused3) {
        }
        try {
            i.a();
        } catch (Throwable unused4) {
        }
        try {
            a.b();
        } catch (Throwable unused5) {
        }
        try {
            String a3 = c.a(n.a());
            if (!TextUtils.isEmpty(a3)) {
                File file = new File(a3);
                if (file.exists()) {
                    k.c(file);
                }
            }
        } catch (Throwable unused6) {
        }
        try {
            com.bytedance.sdk.openadsdk.downloadnew.a.d.d();
        } catch (Throwable unused7) {
        }
    }

    /* renamed from: ًٌٌٍٍٍَََِِِّّْٕٜٜٖٟٟٖٔٓٚٗ٘ٓٚٔ٘ٔٛٓٗٓٓٚٛٙ  reason: not valid java name and contains not printable characters */
    private static String m2413(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25159));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 423));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8713));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍَََُُِِِِٖٟٖٟٖٖٜٜٕٞ٘٘٘ٝٓٚٙٛٔٔٙٙٗٙ٘  reason: not valid java name and contains not printable characters */
    private static int m2414(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-574265039);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        boolean z = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2 != null) {
                z = stringWriter2.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (z) {
            a(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3477a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.Thread r19, java.lang.Throwable r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.ad.a(java.lang.Thread, java.lang.Throwable):void");
    }
}
