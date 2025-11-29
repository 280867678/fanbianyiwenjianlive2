package cn.jiguang.p105bk;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p108bn.C1131b;
import cn.jiguang.p111bq.C1149c;
import cn.jiguang.p111bq.C1150d;
import cn.jiguang.p113d.C1170a;
import com.tencent.imsdk.TIMImageElem;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bk.b */
/* loaded from: classes.dex */
public class C1120b {

    /* renamed from: a */
    private static Integer f5889a;

    /* renamed from: a */
    public static int m19856a() {
        Integer num = f5889a;
        if (num != null) {
            return num.intValue();
        }
        f5889a = Integer.valueOf(Math.abs(new SecureRandom().nextInt()));
        return f5889a.intValue();
    }

    /* renamed from: a */
    public static String m19850a(Context context) {
        long f = C1170a.m19587f(context);
        return f > 0 ? C1150d.m19738a(f) : C1150d.m19738a(m19856a());
    }

    /* renamed from: a */
    public static String m19846a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.getShort()];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m19855a(int i, byte b, long j, String str) {
        C1131b bVar = new C1131b(20480);
        bVar.m19814b(i);
        bVar.m19822a((int) b);
        bVar.m19812b(j);
        bVar.m19818a(str);
        return bVar.m19815b();
    }

    /* renamed from: a */
    public static byte[] m19854a(long j, int i, long j2, short s, int i2) {
        C1131b bVar = new C1131b(20480);
        bVar.m19814b(0);
        bVar.m19822a(6);
        bVar.m19822a(2);
        bVar.m19812b(j);
        bVar.m19820a(i);
        bVar.m19812b(j2);
        bVar.m19820a(s);
        bVar.m19822a(i2);
        bVar.m19813b(bVar.m19823a(), 0);
        return bVar.m19815b();
    }

    /* renamed from: a */
    public static byte[] m19853a(long j, long j2, String str, String str2, String str3, long j3, byte b, int i, String str4, String str5, String str6, String str7, int i2) {
        C1131b bVar = new C1131b(20480);
        bVar.m19814b(0);
        bVar.m19822a(24);
        bVar.m19822a(1);
        bVar.m19812b(j);
        bVar.m19820a(0L);
        bVar.m19812b(j2);
        bVar.m19822a(97);
        bVar.m19822a(0);
        bVar.m19814b(0);
        bVar.m19818a(str);
        bVar.m19818a(str3);
        bVar.m19818a(str2);
        bVar.m19822a(0);
        bVar.m19820a(j3);
        bVar.m19822a((int) b);
        bVar.m19822a(i);
        bVar.m19818a(str4);
        bVar.m19818a(str5);
        bVar.m19818a(str6);
        bVar.m19818a(str7);
        bVar.m19822a(i2);
        bVar.m19813b(bVar.m19823a(), 0);
        return bVar.m19815b();
    }

    /* renamed from: a */
    public static byte[] m19852a(long j, String str, String str2, String str3, String str4, long j2, String str5) {
        int a = m19856a();
        C1131b bVar = new C1131b(20480);
        bVar.m19814b(0);
        bVar.m19822a(24);
        bVar.m19822a(0);
        bVar.m19812b(j);
        bVar.m19820a(a);
        bVar.m19812b(0L);
        bVar.m19818a(str);
        bVar.m19818a(str2);
        bVar.m19818a(str3);
        bVar.m19822a(0);
        bVar.m19818a(str4);
        bVar.m19820a(j2);
        bVar.m19818a(str5);
        bVar.m19813b(bVar.m19823a(), 0);
        return bVar.m19815b();
    }

    /* renamed from: a */
    public static byte[] m19851a(long j, String str, long[] jArr) {
        C1131b bVar = new C1131b(20480);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            JSONArray jSONArray = new JSONArray();
            if (jArr != null) {
                jSONArray.put(j);
                for (long j2 : jArr) {
                    jSONArray.put(j2);
                }
            }
            jSONObject.put("uids", jSONArray);
            C1037c.m20344c("CorePackage", "attach uids:" + jSONArray.toString());
            bVar.m19818a(jSONObject.toString());
            return bVar.m19815b();
        } catch (Throwable th) {
            C1037c.m20337g("CorePackage", "packageAttachInfo:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m19849a(Context context, int i, int i2, long j, byte[] bArr, long j2) {
        C1131b bVar = new C1131b(20480);
        bVar.m19814b(0);
        bVar.m19822a(i2);
        bVar.m19822a(i);
        bVar.m19812b(j);
        bVar.m19820a(JConstants.tcpSessionId);
        C1037c.m20344c("CorePackage", "packageSendData uid:" + j2);
        if (j2 == 0) {
            j2 = C1170a.m19587f(context);
            C1037c.m20344c("CorePackage", "use mine uid:" + j2);
        }
        bVar.m19812b(j2);
        bVar.m19817a(bArr);
        bVar.m19813b(bVar.m19823a(), 0);
        return m19848a(context, bVar.m19815b());
    }

    /* renamed from: a */
    public static byte[] m19848a(Context context, byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        int length = bArr.length - 24;
        byte[] bArr2 = new byte[24];
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, 24);
        System.arraycopy(bArr, 24, bArr3, 0, length);
        String a = m19850a(context);
        try {
            byte b = JConstants.tcpAlgorithm;
            C1037c.m20344c("CorePackage", "encryptBuf algorithm=" + ((int) b) + ", key=" + a);
            byte[] a2 = b == 2 ? new C1149c().m19750a(bArr3, a) : C1150d.m19729a(bArr3, a, a.substring(0, 16), true);
            int length2 = a2.length + 24;
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr2, 0, bArr4, 0, 24);
            System.arraycopy(a2, 0, bArr4, 24, a2.length);
            bArr4[0] = (byte) ((length2 >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr4[1] = (byte) (length2 & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
            bArr4[0] = (byte) (bArr4[0] | 128);
            bArr4[4] = b;
            return bArr4;
        } catch (Exception e) {
            C1037c.m20337g("CorePackage", "e:" + e);
            C1037c.m20336h("CorePackage", "encrpt data failed");
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m19847a(String str, long[] jArr) {
        C1131b bVar = new C1131b(20480);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", str);
            JSONArray jSONArray = new JSONArray();
            if (jArr != null) {
                for (long j : jArr) {
                    jSONArray.put(j);
                }
            }
            jSONObject.put("uids", jSONArray);
            bVar.m19818a(jSONObject.toString());
            return bVar.m19815b();
        } catch (Throwable th) {
            C1037c.m20337g("CorePackage", "packageDetachInfo:" + th);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m19845a(short s, short s2, String str) {
        C1131b bVar = new C1131b(20480);
        bVar.m19822a((int) s);
        bVar.m19822a((int) s2);
        bVar.m19818a(str);
        return bVar.m19815b();
    }
}
