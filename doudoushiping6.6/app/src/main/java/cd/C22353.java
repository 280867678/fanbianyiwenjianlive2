package cd;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;

/* renamed from: cd.̖̖̗̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22353 {
    /* renamed from: ̗̙ */
    public static String m69639(Context context, String str) {
        InputStream inputStream = null;
        if (context == null) {
            return null;
        }
        try {
            try {
                inputStream = context.getAssets().open(str);
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                String str2 = new String(bArr);
                C22407.m69548(inputStream);
                return str2;
            } catch (IOException unused) {
                throw new NullPointerException();
            }
        } catch (Throwable th) {
            C22407.m69548(inputStream);
            throw th;
        }
    }

    /* renamed from: ̖ */
    public static void m69641(Context context, String str, String str2) {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        if (context != null) {
            InputStream inputStream2 = null;
            try {
                inputStream = context.getAssets().open(str);
                try {
                    fileOutputStream = new FileOutputStream(str2);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read != -1) {
                                fileOutputStream.write(bArr, 0, read);
                            } else {
                                C22407.m69548(inputStream);
                                C22407.m69548(fileOutputStream);
                                return;
                            }
                        }
                    } catch (IOException unused) {
                        inputStream2 = inputStream;
                        try {
                            throw new NullPointerException();
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStream2;
                            C22407.m69548(inputStream);
                            C22407.m69548(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        C22407.m69548(inputStream);
                        C22407.m69548(fileOutputStream);
                        throw th;
                    }
                } catch (IOException unused2) {
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (IOException unused3) {
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                fileOutputStream = null;
            }
        }
    }

    /* renamed from: ̗ */
    public static void m69640(File file, String str) {
        Throwable th;
        Closeable[] closeableArr;
        Exception e;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(str);
            bufferedWriter.flush();
            closeableArr = new Closeable[]{bufferedWriter};
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            e.printStackTrace();
            closeableArr = new Closeable[]{bufferedWriter2};
            C22407.m69548(closeableArr);
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            C22407.m69548(bufferedWriter2);
            throw th;
        }
        C22407.m69548(closeableArr);
    }
}
