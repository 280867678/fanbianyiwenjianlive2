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

/* loaded from: classes.dex */
enum Checker {
    SINGLE;
    

    /* renamed from: a */
    private static final String f67655a = "Luban";

    /* renamed from: b */
    private static List<String> f67656b = new ArrayList();

    /* renamed from: c */
    private static final String f67657c = ".jpg";

    /* renamed from: d */
    private static final String f67658d = ".jpeg";

    /* renamed from: e */
    private static final String f67659e = ".png";

    /* renamed from: f */
    private static final String f67660f = ".webp";

    /* renamed from: g */
    private static final String f67661g = ".gif";
    private final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    Checker() {
    }

    static {
        f67656b.add(".jpg");
        f67656b.add(f67658d);
        f67656b.add(f67659e);
        f67656b.add(f67660f);
        f67656b.add(f67661g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isJPG(InputStream inputStream) {
        return m230a(m231a(inputStream));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getOrientation(InputStream inputStream) {
        return m228b(m231a(inputStream));
    }

    /* renamed from: a */
    private boolean m230a(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }

    /* renamed from: b */
    private int m228b(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null) {
            return 0;
        }
        int i3 = 0;
        while (i3 + 3 < bArr.length) {
            int i4 = i3 + 1;
            if ((bArr[i3] & 255) == 255) {
                int i5 = bArr[i4] & 255;
                if (i5 != 255) {
                    i4++;
                    if (!(i5 == 216 || i5 == 1)) {
                        if (i5 != 217 && i5 != 218) {
                            int a = m229a(bArr, i4, 2, false);
                            if (a >= 2 && (i2 = i4 + a) <= bArr.length) {
                                if (i5 == 225 && a >= 8 && m229a(bArr, i4 + 2, 4, false) == 1165519206 && m229a(bArr, i4 + 6, 2, false) == 0) {
                                    i3 = i4 + 8;
                                    i = a - 8;
                                    break;
                                }
                                i3 = i2;
                            } else {
                                Log.e(f67655a, "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
                i3 = i4;
            }
            i3 = i4;
        }
        i = 0;
        if (i > 8) {
            int a2 = m229a(bArr, i3, 4, false);
            if (a2 == 1229531648 || a2 == 1296891946) {
                boolean z = a2 == 1229531648;
                int a3 = m229a(bArr, i3 + 4, 4, z) + 2;
                if (a3 >= 10 && a3 <= i) {
                    int i6 = i3 + a3;
                    int i7 = i - a3;
                    int a4 = m229a(bArr, i6 - 2, 2, z);
                    while (true) {
                        a4--;
                        if (a4 <= 0 || i7 < 12) {
                            break;
                        } else if (m229a(bArr, i6, 2, z) == 274) {
                            int a5 = m229a(bArr, i6 + 8, 2, z);
                            if (a5 == 1) {
                                return 0;
                            }
                            if (a5 == 3) {
                                return 180;
                            }
                            if (a5 == 6) {
                                return 90;
                            }
                            if (a5 == 8) {
                                return 270;
                            }
                            Log.e(f67655a, "Unsupported orientation");
                            return 0;
                        } else {
                            i6 += 12;
                            i7 -= 12;
                        }
                    }
                } else {
                    Log.e(f67655a, "Invalid offset");
                    return 0;
                }
            } else {
                Log.e(f67655a, "Invalid byte order");
                return 0;
            }
        }
        Log.e(f67655a, "Orientation not found");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String extSuffix(AbstractC22211d dVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(dVar.mo186a(), null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean needCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i << 10));
    }

    /* renamed from: a */
    private int m229a(byte[] bArr, int i, int i2, boolean z) {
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

    /* renamed from: a */
    private byte[] m231a(InputStream inputStream) {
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
}
