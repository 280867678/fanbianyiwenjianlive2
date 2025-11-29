package com.tencent.qmsp.sdk.p041b;

import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.header.internal.MaterialProgressDrawable;
import com.tencent.beacon.pack.JceStruct;
import com.tencent.qmsp.sdk.p045f.C3573k;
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
import p067e.p452u.p467d.p468a.p469a.AbstractC6080a;

/* renamed from: com.tencent.qmsp.sdk.b.a */
/* loaded from: classes2.dex */
public class C3489a {

    /* renamed from: a */
    public static final byte[] f10393a = {49, 99, -3, 81, 63, 117, 116, -14, MaterialProgressDrawable.CIRCLE_DIAMETER};

    /* renamed from: b */
    public static final byte[] f10394b = {4, 85, Byte.MIN_VALUE};

    /* renamed from: c */
    public static final byte[] f10395c = {4, 85, Byte.MIN_VALUE, 15, 13, 25, 84, -78, 21, 91, -112, 115, 123, JceStruct.STRUCT_END, 118, -7, PublicSuffixDatabase.EXCEPTION_MARKER, 121, -67, 71};

    /* renamed from: d */
    public static final byte[] f10396d = {-58, -26, -51, -19};

    /* renamed from: e */
    public static final byte[] f10397e = {-58, -26, -51, -19, 30, -3, -21, -29, 87, 39, MaterialProgressDrawable.CIRCLE_DIAMETER, 12, -119, -40, -84, 65};

    /* renamed from: f */
    public static final EnumC3491b f10398f = EnumC3491b.AES;

    /* renamed from: g */
    public static ThreadLocal<Integer> f10399g = new ThreadLocal<>();

    /* renamed from: com.tencent.qmsp.sdk.b.a$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C3490a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10400a = new int[EnumC3491b.values().length];

        static {
            try {
                f10400a[EnumC3491b.AES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10400a[EnumC3491b.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.b.a$b */
    /* loaded from: classes2.dex */
    public enum EnumC3491b {
        UNKNOWN(0, ""),
        AES(1, ""),
        NONE(2, "");
        

        /* renamed from: a */
        public short f10405a;

        /* renamed from: b */
        public String f10406b;

        EnumC3491b(short s, String str) {
            this.f10405a = s;
            this.f10406b = str;
        }

        /* renamed from: a */
        public static EnumC3491b m12354a(int i) {
            return i != 1 ? i != 2 ? UNKNOWN : NONE : AES;
        }

        /* renamed from: a */
        public int m12355a() {
            return this.f10405a;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f10406b;
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.b.a$c */
    /* loaded from: classes2.dex */
    public enum EnumC3492c {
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
        

        /* renamed from: a */
        public int f10420a;

        /* renamed from: b */
        public String f10421b;

        EnumC3492c(int i, String str) {
            this.f10420a = i;
            this.f10421b = str;
        }

        /* renamed from: a */
        public int m12353a() {
            return this.f10420a;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.f10421b;
        }
    }

    /* renamed from: com.tencent.qmsp.sdk.b.a$d */
    /* loaded from: classes2.dex */
    public static class C3493d {

        /* renamed from: a */
        public JSONObject f10422a;

        /* renamed from: b */
        public int f10423b;

        public C3493d(JSONObject jSONObject, int i) {
            this.f10422a = jSONObject;
            this.f10423b = i;
        }
    }

    /* renamed from: a */
    public static C3493d m12361a(int i, String str, int i2, JSONObject jSONObject) {
        DataOutputStream dataOutputStream;
        AtomicInteger atomConnTimeOut;
        AtomicInteger atomReadTimeOut;
        f10399g.set(Integer.valueOf(EnumC3492c.SUCCESS.m12353a()));
        InetSocketAddress inetSocketAddress = new InetSocketAddress(C3573k.m12111a(f10393a), 33445);
        int i3 = 0;
        while (true) {
            DataInputStream dataInputStream = null;
            if (i3 >= 1) {
                return new C3493d(null, f10399g.get().intValue());
            }
            Socket socket = new Socket();
            try {
                try {
                    atomConnTimeOut = AbstractC6080a.getAtomConnTimeOut();
                    socket.connect(inetSocketAddress, atomConnTimeOut.get());
                    try {
                        dataOutputStream = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
                        try {
                            try {
                                m12360a(i, str, i2, jSONObject, dataOutputStream);
                                atomReadTimeOut = AbstractC6080a.getAtomReadTimeOut();
                                socket.setSoTimeout(atomReadTimeOut.get());
                                dataInputStream = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
                                try {
                                    return new C3493d(m12356a(dataInputStream), f10399g.get().intValue());
                                } catch (Throwable unused) {
                                    dataInputStream = dataInputStream;
                                    try {
                                        f10399g.set(Integer.valueOf(EnumC3492c.SYS_ERR.m12353a()));
                                        m12357a((Closeable) dataInputStream);
                                        m12357a(dataOutputStream);
                                        try {
                                            socket.close();
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                        i3++;
                                    } finally {
                                        m12357a((Closeable) dataInputStream);
                                        m12357a(dataOutputStream);
                                        try {
                                            socket.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                        }
                                    }
                                }
                            } catch (IOException unused2) {
                                C3493d dVar = new C3493d(null, EnumC3492c.SEND_ERR.m12353a());
                                m12357a((Closeable) null);
                                m12357a(dataOutputStream);
                                try {
                                    socket.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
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
                C3493d dVar2 = new C3493d(null, EnumC3492c.CONN_ERR.m12353a());
                m12357a((Closeable) null);
                m12357a((Closeable) null);
                try {
                    socket.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                return dVar2;
            }
            i3++;
        }
    }

    /* renamed from: a */
    public static JSONObject m12358a(EnumC3491b bVar, byte[] bArr) {
        int i = C3490a.f10400a[bVar.ordinal()];
        if (i == 1) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(f10397e, C3573k.m12111a(f10394b));
            Cipher instance = Cipher.getInstance(C3573k.m12111a(f10395c));
            instance.init(2, secretKeySpec, new IvParameterSpec(f10397e));
            return new JSONObject(new String(instance.doFinal(bArr), Charset.forName("UTF-8")));
        } else if (i != 2) {
            return null;
        } else {
            return new JSONObject(new String(bArr, Charset.forName("UTF-8")));
        }
    }

    /* renamed from: a */
    public static JSONObject m12356a(DataInputStream dataInputStream) {
        ThreadLocal<Integer> threadLocal;
        EnumC3492c cVar;
        byte[] bArr = new byte[28];
        try {
            dataInputStream.readFully(bArr);
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 18, 10);
            f10399g.set(Integer.valueOf(wrap.getShort()));
            EnumC3491b a = EnumC3491b.m12354a(wrap.getShort());
            int i = wrap.getShort();
            int i2 = wrap.getInt();
            dataInputStream.readFully(new byte[i]);
            byte[] bArr2 = new byte[i2];
            dataInputStream.readFully(bArr2);
            if (i2 == 0) {
                return null;
            }
            try {
                return m12358a(a, bArr2);
            } catch (Exception unused) {
                threadLocal = f10399g;
                cVar = EnumC3492c.DECIPHER_ERR;
                threadLocal.set(Integer.valueOf(cVar.m12353a()));
                return null;
            }
        } catch (IOException unused2) {
            threadLocal = f10399g;
            cVar = EnumC3492c.RECV_ERR;
        }
    }

    /* renamed from: a */
    public static void m12360a(int i, String str, int i2, JSONObject jSONObject, DataOutputStream dataOutputStream) {
        byte[] bArr;
        dataOutputStream.write(f10396d);
        dataOutputStream.writeInt(i);
        dataOutputStream.writeInt(i2);
        dataOutputStream.writeInt(0);
        dataOutputStream.writeShort(0);
        dataOutputStream.writeShort(0);
        EnumC3491b bVar = f10398f;
        try {
            bArr = m12359a(bVar, jSONObject);
        } catch (Exception unused) {
            bArr = jSONObject.toString().getBytes("UTF-8");
            bVar = EnumC3491b.NONE;
        }
        dataOutputStream.writeShort(bVar.m12355a());
        byte[] bytes = str.getBytes("UTF-8");
        dataOutputStream.writeShort(bytes.length + 3);
        dataOutputStream.writeInt(bArr.length);
        dataOutputStream.write(1);
        dataOutputStream.writeShort(bytes.length);
        dataOutputStream.write(bytes);
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
    }

    /* renamed from: a */
    public static void m12357a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static byte[] m12359a(EnumC3491b bVar, JSONObject jSONObject) {
        byte[] bytes = jSONObject.toString().getBytes("UTF-8");
        int i = C3490a.f10400a[bVar.ordinal()];
        if (i == 1) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(f10397e, C3573k.m12111a(f10394b));
            Cipher instance = Cipher.getInstance(C3573k.m12111a(f10395c));
            instance.init(1, secretKeySpec, new IvParameterSpec(f10397e));
            return instance.doFinal(bytes);
        } else if (i == 2) {
            return bytes;
        } else {
            throw new IOException("unsupported");
        }
    }
}
