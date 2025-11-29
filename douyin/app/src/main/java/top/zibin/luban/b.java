package top.zibin.luban;

import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Checker.java */
/* loaded from: classes2.dex */
enum b {
    SINGLE;
    
    private static final String p0 = "Luban";
    private static List<String> q0 = new ArrayList();
    private static final String r0 = ".jpg";
    private static final String s0 = ".jpeg";
    private static final String t0 = ".png";
    private static final String u0 = ".webp";
    private static final String v0 = ".gif";
    private final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    static {
        q0.add(r0);
        q0.add(s0);
        q0.add(t0);
        q0.add(u0);
        q0.add(v0);
    }

    b() {
    }

    private byte[] c(InputStream inputStream) {
        if (inputStream == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                try {
                    int read = inputStream.read(bArr, 0, bArr.length);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        try {
                            break;
                        } catch (IOException unused) {
                        }
                    }
                } catch (Exception unused2) {
                    byte[] bArr2 = new byte[0];
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused3) {
                    }
                    return bArr2;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                throw th;
            }
        }
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(InputStream inputStream) {
        return a(c(inputStream));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(InputStream inputStream) {
        return b(c(inputStream));
    }

    private int a(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null) {
            return 0;
        }
        int i3 = 0;
        while (i3 + 3 < bArr.length) {
            i3++;
            if ((bArr[i3] & 255) == 255) {
                int i4 = bArr[i3] & 255;
                if (i4 != 255) {
                    i3++;
                    if (!(i4 == 216 || i4 == 1)) {
                        if (i4 != 217 && i4 != 218) {
                            int a2 = a(bArr, i3, 2, false);
                            if (a2 >= 2 && (i2 = i3 + a2) <= bArr.length) {
                                if (i4 == 225 && a2 >= 8 && a(bArr, i3 + 2, 4, false) == 1165519206 && a(bArr, i3 + 6, 2, false) == 0) {
                                    i3 += 8;
                                    i = a2 - 8;
                                    break;
                                }
                                i3 = i2;
                            } else {
                                Log.e(p0, "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
            }
        }
        i = 0;
        if (i > 8) {
            int a3 = a(bArr, i3, 4, false);
            if (a3 == 1229531648 || a3 == 1296891946) {
                boolean z = a3 == 1229531648;
                int a4 = a(bArr, i3 + 4, 4, z) + 2;
                if (a4 >= 10 && a4 <= i) {
                    int i5 = i3 + a4;
                    int i6 = i - a4;
                    int a5 = a(bArr, i5 - 2, 2, z);
                    while (true) {
                        a5--;
                        if (a5 <= 0 || i6 < 12) {
                            break;
                        } else if (a(bArr, i5, 2, z) == 274) {
                            int a6 = a(bArr, i5 + 8, 2, z);
                            if (a6 == 1) {
                                return 0;
                            }
                            if (a6 == 3) {
                                return 180;
                            }
                            if (a6 == 6) {
                                return 90;
                            }
                            if (a6 == 8) {
                                return 270;
                            }
                            Log.e(p0, "Unsupported orientation");
                            return 0;
                        } else {
                            i5 += 12;
                            i6 -= 12;
                        }
                    }
                } else {
                    Log.e(p0, "Invalid offset");
                    return 0;
                }
            } else {
                Log.e(p0, "Invalid byte order");
                return 0;
            }
        }
        Log.e(p0, "Orientation not found");
        return 0;
    }

    private boolean b(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String a(e eVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(eVar.open(), null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return r0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i << 10));
    }

    private int a(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            i2--;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
        }
    }
}
