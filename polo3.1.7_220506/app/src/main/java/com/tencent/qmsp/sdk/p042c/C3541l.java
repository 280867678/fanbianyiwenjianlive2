package com.tencent.qmsp.sdk.p042c;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.qmsp.sdk.p045f.C3565b;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.tencent.qmsp.sdk.c.l */
/* loaded from: classes2.dex */
public class C3541l {

    /* renamed from: a */
    public static final byte[] f10547a = {96, 110, -109, 82, 109, 2, 36, -77, 108, 59, -80, 10, 112, 122, MaterialProgressDrawable.CIRCLE_DIAMETER_LARGE, -67};

    /* renamed from: a */
    public String m12204a(byte[] bArr) {
        return C3573k.m12111a(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m12205a(String str, byte[] bArr, String str2, int i) {
        Throwable th;
        DataOutputStream dataOutputStream;
        IOException e;
        ?? r1 = 0;
        try {
            if (str2 == null) {
                try {
                    str2 = m12204a(f10547a);
                } catch (IOException e2) {
                    e = e2;
                    dataOutputStream = null;
                    e.printStackTrace();
                    if (dataOutputStream != null) {
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
            byte[] a = new C3565b().m12128a(bArr, str2.getBytes());
            if (a == null) {
                return false;
            }
            dataOutputStream = new DataOutputStream(new FileOutputStream(str));
            try {
                dataOutputStream.writeInt(305419896);
                dataOutputStream.writeInt(i);
                dataOutputStream.writeInt(1);
                dataOutputStream.write(a);
                try {
                    dataOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                return true;
            } catch (IOException e5) {
                e = e5;
                e.printStackTrace();
                if (dataOutputStream != null) {
                    try {
                        dataOutputStream.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = str2;
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] m12206a(String str, String str2, int i) {
        Throwable th;
        IOException e;
        DataInputStream dataInputStream;
        File file = new File(str);
        ?? exists = file.exists();
        DataInputStream dataInputStream2 = null;
        try {
            if (exists == 0) {
                return null;
            }
            try {
                dataInputStream = new DataInputStream(new FileInputStream(file));
                try {
                    int available = dataInputStream.available();
                    if (available > 12 && available <= 102400) {
                        if (dataInputStream.readInt() != 305419896) {
                            try {
                                dataInputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            return null;
                        }
                        int readInt = dataInputStream.readInt();
                        if (readInt > 0 && readInt <= i) {
                            if (dataInputStream.readInt() != 1) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                return null;
                            }
                            byte[] bArr = new byte[available - 12];
                            if (bArr.length != dataInputStream.read(bArr)) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                                return null;
                            }
                            if (str2 == null) {
                                str2 = m12204a(f10547a);
                            }
                            byte[] a = new C3565b().m12129a(bArr, 0, bArr.length, str2.getBytes());
                            if (a == null) {
                                try {
                                    dataInputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                                return null;
                            }
                            try {
                                dataInputStream.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                            return a;
                        }
                        try {
                            dataInputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                        return null;
                    }
                    try {
                        dataInputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                    return null;
                } catch (IOException e9) {
                    e = e9;
                    e.printStackTrace();
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (IOException e11) {
                e = e11;
                dataInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (dataInputStream2 != null) {
                    try {
                        dataInputStream2.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream2 = exists;
        }
    }
}
