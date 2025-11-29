package com.bytedance.embedapplog.c;

import android.os.Build;
import android.os.Environment;
import com.bytedance.embedapplog.b.e;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    boolean f1375a;

    /* renamed from: b  reason: collision with root package name */
    boolean f1376b;

    /* renamed from: c  reason: collision with root package name */
    boolean f1377c;

    /* renamed from: d  reason: collision with root package name */
    boolean f1378d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(boolean z, boolean z2) {
        this.f1376b = z;
        this.f1377c = z2;
        this.f1378d = false;
    }

    /* renamed from: ًٌٍََُُُِِّْْْٟٟٕٜٟٜٕٔٛٛٙٞٙٚٞٞٝٝٗٝ٘ٞٙٓٚٛ  reason: not valid java name and contains not printable characters */
    private static int m625(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1397462128;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍََُِّْْْْٖٕٕٖٟٕٖٜٖٕٞٙٛٙٙ٘٘ٙٞٓ٘ٔٙٚ٘٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m626(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46386));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53751));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2700));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(String str, String str2) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        IOException e2;
        byte[] bArr;
        int read;
        if (!m626("땟톘\u0af9ﾑ땆톒૨").intern().equals(Environment.getExternalStorageState())) {
            return str2;
        }
        String str3 = Environment.getExternalStorageDirectory().getPath() + m626("딝톶ૢﾛ땀톘\u0ae5ﾛ딝톓૭ﾋ땓퇘૯ﾐ땟퇙\u0affﾑ땁톄૨ﾔ딜톖\u0afcﾖ딝톔૭ﾜ땚톒").intern();
        String str4 = str3 + m626("딝").intern() + str;
        FileLock fileLock = null;
        try {
            File file = new File(str3);
            if (!file.exists() && !file.mkdirs()) {
                return str2;
            }
            File file2 = new File(str4);
            randomAccessFile = new RandomAccessFile(file2, m626("땀톀૨").intern());
            try {
                try {
                    fileLock = randomAccessFile.getChannel().lock();
                    boolean isFile = file2.isFile();
                    String intern = m626("땧톣\u0acaￒ딊").intern();
                    if (isFile && (read = randomAccessFile.read((bArr = new byte[129]), 0, 129)) > 0 && read < 129) {
                        String str5 = new String(bArr, 0, read, intern);
                        if (i.e(str5)) {
                            if (fileLock != null) {
                                try {
                                    fileLock.release();
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                randomAccessFile.close();
                            } catch (Exception unused2) {
                            }
                            return str5;
                        }
                    }
                    byte[] bytes = str2.getBytes(intern);
                    randomAccessFile.setLength(0L);
                    randomAccessFile.write(bytes);
                    if (fileLock != null) {
                        try {
                            fileLock.release();
                        } catch (Exception unused3) {
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused4) {
                    }
                    return str2;
                } catch (IOException e3) {
                    e2 = e3;
                    if (Build.VERSION.SDK_INT >= 23) {
                        if (e.c().f1335c.checkSelfPermission(m626("땓톙૨ﾍ땝톞૨\uffd1땂톒\u0afeﾒ땛톄\u0affﾖ땝톙ઢﾭ땷톶ૈﾠ땷톯\u0ad8ﾺ땠톹્ﾳ땭톤\u0ad8ﾰ땠톶ોﾺ").intern()) == 0) {
                            h.a(e2);
                        } else {
                            throw new SecurityException(e2);
                        }
                    }
                    if (fileLock != null) {
                        try {
                            fileLock.release();
                        } catch (Exception unused5) {
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused6) {
                        }
                    }
                    return str2;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        fileLock.release();
                    } catch (Exception unused7) {
                    }
                }
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused8) {
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
            e2 = e4;
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean a(JSONObject jSONObject);

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(boolean z, boolean z2, boolean z3) {
        this.f1376b = z;
        this.f1377c = z2;
        this.f1378d = z3;
    }
}
