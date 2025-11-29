package com.umeng.socialize.p414a.p416b;

import com.amazonaws.regions.ServiceAbbreviations;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16508g;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* renamed from: com.umeng.socialize.a.b.d */
/* loaded from: classes5.dex */
public class C16293d {

    /* renamed from: a */
    public static final int f50774a = 0;

    /* renamed from: b */
    public static final int f50775b = 1;

    /* renamed from: c */
    public static final int f50776c = 2;

    /* renamed from: d */
    public static final int f50777d = 3;

    /* renamed from: e */
    public static final int f50778e = 4;

    /* renamed from: f */
    public static final int f50779f = 5;

    /* renamed from: g */
    public static final int f50780g = 6;

    /* renamed from: h */
    public static final int f50781h = 7;

    /* renamed from: i */
    public static final int f50782i = 8;

    /* renamed from: j */
    public static final int f50783j = 9;

    /* renamed from: k */
    public static final int f50784k = 10;

    /* renamed from: l */
    public static final int f50785l = 11;

    /* renamed from: m */
    public static final String[] f50786m = {"jpeg", "gif", "png", "bmp", "pcx", "iff", "ras", "pbm", "pgm", "ppm", "psd", ServiceAbbreviations.f7778w};

    /* renamed from: a */
    public static String m23292a(byte[] bArr) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        Exception e;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = byteArrayInputStream2;
        }
        try {
            int read = byteArrayInputStream.read();
            int read2 = byteArrayInputStream.read();
            if (read == 71 && read2 == 73) {
                String str = f50786m[1];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e3) {
                    C16504c.m22575c(C16508g.f51775h + e3.getMessage());
                }
                return str;
            } else if (read == 137 && read2 == 80) {
                String str2 = f50786m[2];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e4) {
                    C16504c.m22575c(C16508g.f51775h + e4.getMessage());
                }
                return str2;
            } else if (read == 255 && read2 == 216) {
                String str3 = f50786m[0];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e5) {
                    C16504c.m22575c(C16508g.f51775h + e5.getMessage());
                }
                return str3;
            } else if (read == 66 && read2 == 77) {
                String str4 = f50786m[3];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e6) {
                    C16504c.m22575c(C16508g.f51775h + e6.getMessage());
                }
                return str4;
            } else if (read == 10 && read2 < 6) {
                String str5 = f50786m[4];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e7) {
                    C16504c.m22575c(C16508g.f51775h + e7.getMessage());
                }
                return str5;
            } else if (read == 70 && read2 == 79) {
                String str6 = f50786m[5];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e8) {
                    C16504c.m22575c(C16508g.f51775h + e8.getMessage());
                }
                return str6;
            } else if (read == 89 && read2 == 166) {
                String str7 = f50786m[6];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e9) {
                    C16504c.m22575c(C16508g.f51775h + e9.getMessage());
                }
                return str7;
            } else if (read == 80 && read2 >= 49 && read2 <= 54) {
                int i = read2 - 48;
                if (i < 1 || i > 6) {
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e10) {
                        C16504c.m22575c(C16508g.f51775h + e10.getMessage());
                    }
                    return "";
                }
                String str8 = f50786m[new int[]{7, 8, 9}[(i - 1) % 3]];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e11) {
                    C16504c.m22575c(C16508g.f51775h + e11.getMessage());
                }
                return str8;
            } else if (read == 56 && read2 == 66) {
                String str9 = f50786m[10];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e12) {
                    C16504c.m22575c(C16508g.f51775h + e12.getMessage());
                }
                return str9;
            } else if (read == 70 && read2 == 87) {
                String str10 = f50786m[11];
                try {
                    byteArrayInputStream.close();
                } catch (IOException e13) {
                    C16504c.m22575c(C16508g.f51775h + e13.getMessage());
                }
                return str10;
            } else {
                try {
                    byteArrayInputStream.close();
                } catch (IOException e14) {
                    C16504c.m22575c(C16508g.f51775h + e14.getMessage());
                }
                return "";
            }
        } catch (Exception e15) {
            e = e15;
            byteArrayInputStream2 = byteArrayInputStream;
            C16504c.m22575c(C16508g.f51775h + e.getMessage());
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (IOException e16) {
                    C16504c.m22575c(C16508g.f51775h + e16.getMessage());
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayInputStream != null) {
                try {
                    byteArrayInputStream.close();
                } catch (IOException e17) {
                    C16504c.m22575c(C16508g.f51775h + e17.getMessage());
                }
            }
            throw th;
        }
    }
}
