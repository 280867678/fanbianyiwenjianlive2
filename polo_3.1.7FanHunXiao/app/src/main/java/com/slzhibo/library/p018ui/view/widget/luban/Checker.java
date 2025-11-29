package com.slzhibo.library.p018ui.view.widget.luban;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.flurry.android.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p391t.InputStreamProvider;

/* renamed from: com.slzhibo.library.ui.view.widget.luban.Checker */
/* loaded from: classes2.dex */
public enum Checker {
    SINGLE;
    
    public static final String GIF = ".gif";
    public static final String JPEG = ".jpeg";
    public static final String JPG = ".jpg";
    public static final String PNG = ".png";
    public static final String TAG = "Luban";
    public static final String WEBP = ".webp";
    public static List<String> format = new ArrayList();
    public final byte[] JPEG_SIGNATURE = {-1, -40, -1};

    static {
        format.add(".jpg");
        format.add(JPEG);
        format.add(".png");
        format.add(WEBP);
        format.add(GIF);
    }

    Checker() {
    }

    private int pack(byte[] bArr, int i, int i2, boolean z) {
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
            i4 = (bArr[i] & Constants.UNKNOWN) | (i4 << 8);
            i += i3;
        }
    }

    private byte[] toByteArray(InputStream inputStream) {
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

    public String extSuffix(InputStreamProvider cVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(cVar.open(), null, options);
            return options.outMimeType.replace("image/", InstructionFileId.DOT);
        } catch (Exception unused) {
            return ".jpg";
        }
    }

    public int getOrientation(InputStream inputStream) {
        return getOrientation(toByteArray(inputStream));
    }

    public boolean isJPG(InputStream inputStream) {
        return isJPG(toByteArray(inputStream));
    }

    public boolean needCompress(int i, String str) {
        if (i <= 0) {
            return true;
        }
        File file = new File(str);
        return file.exists() && file.length() > ((long) (i << 10));
    }

    private int getOrientation(byte[] bArr) {
        int i;
        int i2;
        if (bArr == null) {
            return 0;
        }
        int i3 = 0;
        while (i3 + 3 < bArr.length) {
            i3++;
            if ((bArr[i3] & Constants.UNKNOWN) == 255) {
                int i4 = bArr[i3] & Constants.UNKNOWN;
                if (i4 != 255) {
                    i3++;
                    if (!(i4 == 216 || i4 == 1)) {
                        if (i4 != 217 && i4 != 218) {
                            int pack = pack(bArr, i3, 2, false);
                            if (pack >= 2 && (i2 = i3 + pack) <= bArr.length) {
                                if (i4 == 225 && pack >= 8 && pack(bArr, i3 + 2, 4, false) == 1165519206 && pack(bArr, i3 + 6, 2, false) == 0) {
                                    i3 += 8;
                                    i = pack - 8;
                                    break;
                                }
                                i3 = i2;
                            } else {
                                Log.e("Luban", "Invalid length");
                                return 0;
                            }
                        }
                    }
                }
            }
        }
        i = 0;
        if (i > 8) {
            int pack2 = pack(bArr, i3, 4, false);
            if (pack2 == 1229531648 || pack2 == 1296891946) {
                boolean z = pack2 == 1229531648;
                int pack3 = pack(bArr, i3 + 4, 4, z) + 2;
                if (pack3 >= 10 && pack3 <= i) {
                    int i5 = i3 + pack3;
                    int i6 = i - pack3;
                    int pack4 = pack(bArr, i5 - 2, 2, z);
                    while (true) {
                        pack4--;
                        if (pack4 <= 0 || i6 < 12) {
                            break;
                        } else if (pack(bArr, i5, 2, z) == 274) {
                            int pack5 = pack(bArr, i5 + 8, 2, z);
                            if (pack5 == 1) {
                                return 0;
                            }
                            if (pack5 == 3) {
                                return 180;
                            }
                            if (pack5 == 6) {
                                return 90;
                            }
                            if (pack5 == 8) {
                                return 270;
                            }
                            Log.e("Luban", "Unsupported orientation");
                            return 0;
                        } else {
                            i5 += 12;
                            i6 -= 12;
                        }
                    }
                } else {
                    Log.e("Luban", "Invalid offset");
                    return 0;
                }
            } else {
                Log.e("Luban", "Invalid byte order");
                return 0;
            }
        }
        Log.e("Luban", "Orientation not found");
        return 0;
    }

    private boolean isJPG(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(this.JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }
}
