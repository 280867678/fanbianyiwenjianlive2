package com.tencent.qmsp.sdk.b;

import com.slzhibo.library.ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.f.k;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f6417a = {49, 99, -3, 81, 63, 117, 116, -14, MaterialProgressDrawable.CIRCLE_DIAMETER};

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f6418b = {4, 85, Byte.MIN_VALUE};

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f6419c = {4, 85, Byte.MIN_VALUE, 15, 13, 25, 84, -78, 21, 91, -112, 115, 123, JceStruct.STRUCT_END, 118, -7, PublicSuffixDatabase.EXCEPTION_MARKER, 121, -67, 71};

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f6420d = {-58, -26, -51, -19};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f6421e = {-58, -26, -51, -19, 30, -3, -21, -29, 87, 39, MaterialProgressDrawable.CIRCLE_DIAMETER, 12, -119, -40, -84, 65};

    /* renamed from: f  reason: collision with root package name */
    public static final b f6422f = b.AES;

    /* renamed from: g  reason: collision with root package name */
    public static ThreadLocal<Integer> f6423g = new ThreadLocal<>();

    /* renamed from: com.tencent.qmsp.sdk.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0045a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6424a = new int[b.values().length];

        static {
            try {
                f6424a[b.AES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6424a[b.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public enum b {
        UNKNOWN(0, ""),
        AES(1, ""),
        NONE(2, "");
        

        /* renamed from: a  reason: collision with root package name */
        public short f6429a;

        /* renamed from: b  reason: collision with root package name */
        public String f6430b;

        b(short s, String str) {
            this.f6429a = s;
            this.f6430b = str;
        }

        public static b a(int i2) {
            return i2 != 1 ? i2 != 2 ? UNKNOWN : NONE : AES;
        }

        public int a() {
            return this.f6429a;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f6430b;
        }
    }

    /* loaded from: classes2.dex */
    public enum c {
        SUCCESS(0, ""),
        OVERLOAD(1, ""),
        FATAL(2, ""),
        CMD_UNKNOWN(3, ""),
        HOST_UNKNOWN(10, ""),
        CONN_ERR(11, ""),
        SEND_ERR(12, ""),
        RECV_ERR(13, ""),
        WRONG_FORMAT(14, ""),
        SYS_ERR(15, ""),
        DECIPHER_ERR(16, ""),
        DECODE_JSON(20, "");
        

        /* renamed from: a  reason: collision with root package name */
        public int f6438a;

        /* renamed from: b  reason: collision with root package name */
        public String f6439b;

        c(int i2, String str) {
            this.f6438a = i2;
            this.f6439b = str;
        }

        public int a() {
            return this.f6438a;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f6439b;
        }
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public JSONObject f6440a;

        /* renamed from: b  reason: collision with root package name */
        public int f6441b;

        public d(JSONObject jSONObject, int i2) {
            this.f6440a = jSONObject;
            this.f6441b = i2;
        }
    }

    public static d a(int i2, String str, int i3, JSONObject jSONObject) {
        DataOutputStream dataOutputStream;
        AtomicInteger atomConnTimeOut;
        AtomicInteger atomReadTimeOut;
        f6423g.set(Integer.valueOf(c.SUCCESS.a()));
        InetSocketAddress inetSocketAddress = new InetSocketAddress(k.a(f6417a), 33445);
        int i4 = 0;
        while (true) {
            DataInputStream dataInputStream = null;
            if (i4 >= 1) {
                return new d(null, f6423g.get().intValue());
            }
            Socket socket = new Socket();
            try {
                try {
                    atomConnTimeOut = e.u.d.a.a.a.getAtomConnTimeOut();
                    socket.connect(inetSocketAddress, atomConnTimeOut.get());
                    try {
                        dataOutputStream = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
                        try {
                            try {
                                a(i2, str, i3, jSONObject, dataOutputStream);
                                atomReadTimeOut = e.u.d.a.a.a.getAtomReadTimeOut();
                                socket.setSoTimeout(atomReadTimeOut.get());
                                dataInputStream = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
                                try {
                                    return new d(a(dataInputStream), f6423g.get().intValue());
                                } catch (Throwable unused) {
                                    dataInputStream = dataInputStream;
                                    try {
                                        f6423g.set(Integer.valueOf(c.SYS_ERR.a()));
                                        a((Closeable) dataInputStream);
                                        a(dataOutputStream);
                                        try {
                                            socket.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                        i4++;
                                    } finally {
                                        a((Closeable) dataInputStream);
                                        a(dataOutputStream);
                                        try {
                                            socket.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                }
                            } catch (IOException unused2) {
                                d dVar = new d(null, c.SEND_ERR.a());
                                a((Closeable) null);
                                a(dataOutputStream);
                                try {
                                    socket.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                                return dVar;
                            }
                        } catch (Throwable unused3) {
                        }
                    } catch (IOException unused4) {
                        dataOutputStream = null;
                    }
                } catch (Throwable unused5) {
                    dataOutputStream = null;
                }
            } catch (IOException unused6) {
                d dVar2 = new d(null, c.CONN_ERR.a());
                a((Closeable) null);
                a((Closeable) null);
                try {
                    socket.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
                return dVar2;
            }
            i4++;
        }
    }

    public static JSONObject a(b bVar, byte[] bArr) {
        int i2 = C0045a.f6424a[bVar.ordinal()];
        if (i2 == 1) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(f6421e, k.a(f6418b));
            Cipher instance = Cipher.getInstance(k.a(f6419c));
            instance.init(2, secretKeySpec, new IvParameterSpec(f6421e));
            return new JSONObject(new String(instance.doFinal(bArr), Charset.forName("UTF-8")));
        } else if (i2 != 2) {
            return null;
        } else {
            return new JSONObject(new String(bArr, Charset.forName("UTF-8")));
        }
    }

    public static JSONObject a(DataInputStream dataInputStream) {
        ThreadLocal<Integer> threadLocal;
        c cVar;
        byte[] bArr = new byte[28];
        try {
            dataInputStream.readFully(bArr);
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 18, 10);
            f6423g.set(Integer.valueOf(wrap.getShort()));
            b a2 = b.a(wrap.getShort());
            int i2 = wrap.getShort();
            int i3 = wrap.getInt();
            dataInputStream.readFully(new byte[i2]);
            byte[] bArr2 = new byte[i3];
            dataInputStream.readFully(bArr2);
            if (i3 == 0) {
                return null;
            }
            try {
                return a(a2, bArr2);
            } catch (Exception unused) {
                threadLocal = f6423g;
                cVar = c.DECIPHER_ERR;
                threadLocal.set(Integer.valueOf(cVar.a()));
                return null;
            }
        } catch (IOException unused2) {
            threadLocal = f6423g;
            cVar = c.RECV_ERR;
        }
    }

    public static void a(int i2, String str, int i3, JSONObject jSONObject, DataOutputStream dataOutputStream) {
        byte[] bArr;
        dataOutputStream.write(f6420d);
        dataOutputStream.writeInt(i2);
        dataOutputStream.writeInt(i3);
        dataOutputStream.writeInt(0);
        dataOutputStream.writeShort(0);
        dataOutputStream.writeShort(0);
        b bVar = f6422f;
        try {
            bArr = a(bVar, jSONObject);
        } catch (Exception unused) {
            bArr = jSONObject.toString().getBytes("UTF-8");
            bVar = b.NONE;
        }
        dataOutputStream.writeShort(bVar.a());
        byte[] bytes = str.getBytes("UTF-8");
        dataOutputStream.writeShort(bytes.length + 3);
        dataOutputStream.writeInt(bArr.length);
        dataOutputStream.write(1);
        dataOutputStream.writeShort(bytes.length);
        dataOutputStream.write(bytes);
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static byte[] a(b bVar, JSONObject jSONObject) {
        byte[] bytes = jSONObject.toString().getBytes("UTF-8");
        int i2 = C0045a.f6424a[bVar.ordinal()];
        if (i2 == 1) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(f6421e, k.a(f6418b));
            Cipher instance = Cipher.getInstance(k.a(f6419c));
            instance.init(1, secretKeySpec, new IvParameterSpec(f6421e));
            return instance.doFinal(bytes);
        } else if (i2 == 2) {
            return bytes;
        } else {
            throw new IOException("unsupported");
        }
    }
}
