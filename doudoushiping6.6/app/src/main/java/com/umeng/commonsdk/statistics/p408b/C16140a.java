package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.proguard.C16063h;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import com.umeng.commonsdk.statistics.p407a.C16132g;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import java.io.File;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.b.a */
/* loaded from: classes3.dex */
public class C16140a {

    /* renamed from: e */
    private String f50207e;

    /* renamed from: j */
    private int f50212j;

    /* renamed from: k */
    private int f50213k;

    /* renamed from: l */
    private byte[] f50214l;

    /* renamed from: m */
    private byte[] f50215m;

    /* renamed from: a */
    private final byte[] f50203a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    private final int f50204b = 1;

    /* renamed from: c */
    private final int f50205c = 0;

    /* renamed from: d */
    private String f50206d = "1.0";

    /* renamed from: f */
    private byte[] f50208f = null;

    /* renamed from: g */
    private byte[] f50209g = null;

    /* renamed from: h */
    private byte[] f50210h = null;

    /* renamed from: i */
    private int f50211i = 0;

    /* renamed from: n */
    private boolean f50216n = false;

    private C16140a(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.f50207e = null;
        this.f50212j = 0;
        this.f50213k = 0;
        this.f50214l = null;
        this.f50215m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f50207e = str;
        this.f50213k = bArr.length;
        this.f50214l = C16132g.m23927a(bArr);
        this.f50212j = (int) (System.currentTimeMillis() / 1000);
        this.f50215m = bArr2;
    }

    /* renamed from: a */
    public static String m23870a(Context context) {
        SharedPreferences a = C16165a.m23797a(context);
        if (a == null) {
            return null;
        }
        return a.getString("signature", null);
    }

    /* renamed from: a */
    public void m23868a(String str) {
        this.f50208f = C16112a.m24045a(str);
    }

    /* renamed from: a */
    public String m23872a() {
        return C16112a.m24043a(this.f50208f);
    }

    /* renamed from: a */
    public void m23871a(int i) {
        this.f50211i = i;
    }

    /* renamed from: a */
    public void m23867a(boolean z) {
        this.f50216n = z;
    }

    /* renamed from: a */
    public static C16140a m23869a(Context context, String str, byte[] bArr) {
        try {
            String s = C16113b.m23993s(context);
            String f = C16113b.m24007f(context);
            SharedPreferences a = C16165a.m23797a(context);
            String string = a.getString("signature", null);
            int i = a.getInt("serial", 1);
            C16140a aVar = new C16140a(bArr, str, (f + s).getBytes());
            aVar.m23868a(string);
            aVar.m23871a(i);
            aVar.m23865b();
            a.edit().putInt("serial", i + 1).putString("signature", aVar.m23872a()).commit();
            aVar.m23864b(context);
            return aVar;
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public static C16140a m23863b(Context context, String str, byte[] bArr) {
        try {
            String s = C16113b.m23993s(context);
            String f = C16113b.m24007f(context);
            SharedPreferences a = C16165a.m23797a(context);
            String string = a.getString("signature", null);
            int i = a.getInt("serial", 1);
            C16140a aVar = new C16140a(bArr, str, (f + s).getBytes());
            aVar.m23867a(true);
            aVar.m23868a(string);
            aVar.m23871a(i);
            aVar.m23865b();
            a.edit().putInt("serial", i + 1).putString("signature", aVar.m23872a()).commit();
            aVar.m23864b(context);
            return aVar;
        } catch (Exception e) {
            C16030ag.m24421a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public void m23865b() {
        if (this.f50208f == null) {
            this.f50208f = m23861d();
        }
        if (this.f50216n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f50208f, 1, bArr, 0, 16);
                this.f50214l = C16112a.m24042a(this.f50214l, bArr);
            } catch (Exception unused) {
            }
        }
        this.f50209g = m23866a(this.f50208f, this.f50212j);
        this.f50210h = m23860e();
    }

    /* renamed from: a */
    private byte[] m23866a(byte[] bArr, int i) {
        byte[] b = C16112a.m24040b(this.f50215m);
        byte[] b2 = C16112a.m24040b(this.f50214l);
        int length = b.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr2[i3] = b2[i2];
            bArr2[i3 + 1] = b[i2];
        }
        for (int i4 = 0; i4 < 2; i4++) {
            bArr2[i4] = bArr[i4];
            bArr2[(bArr2.length - i4) - 1] = bArr[(bArr.length - i4) - 1];
        }
        byte[] bArr3 = {(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) (i >>> 24)};
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            bArr2[i5] = (byte) (bArr2[i5] ^ bArr3[i5 % 4]);
        }
        return bArr2;
    }

    /* renamed from: d */
    private byte[] m23861d() {
        return m23866a(this.f50203a, (int) (System.currentTimeMillis() / 1000));
    }

    /* renamed from: e */
    private byte[] m23860e() {
        return C16112a.m24040b((C16112a.m24043a(this.f50208f) + this.f50211i + this.f50212j + this.f50213k + C16112a.m24043a(this.f50209g)).getBytes());
    }

    /* renamed from: c */
    public byte[] m23862c() {
        C16063h hVar = new C16063h();
        hVar.m24272a(this.f50206d);
        hVar.m24266b(this.f50207e);
        hVar.m24262c(C16112a.m24043a(this.f50208f));
        hVar.m24275a(this.f50211i);
        hVar.m24267b(this.f50212j);
        hVar.m24263c(this.f50213k);
        hVar.m24269a(this.f50214l);
        hVar.m24259d(this.f50216n ? 1 : 0);
        hVar.m24258d(C16112a.m24043a(this.f50209g));
        hVar.m24254e(C16112a.m24043a(this.f50210h));
        try {
            return new C16057ba().m24342a(hVar);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public void m23864b(Context context) {
        String str = this.f50207e;
        String a = C15970a.m24685a(context, "umid", (String) null);
        String a2 = C16112a.m24043a(this.f50208f);
        byte[] bArr = new byte[16];
        System.arraycopy(this.f50208f, 2, bArr, 0, 16);
        String a3 = C16112a.m24043a(C16112a.m24040b(bArr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            if (a != null) {
                jSONObject.put("umid", a);
            }
            jSONObject.put("signature", a2);
            jSONObject.put("checksum", a3);
            File file = new File(context.getFilesDir(), ".umeng");
            if (!file.exists()) {
                file.mkdir();
            }
            C16114c.m23984a(new File(file, "exchangeIdentity.json"), jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", str);
            jSONObject2.put("channel", C15963a.m24739c(context));
            if (a != null) {
                jSONObject2.put("umid", C16114c.m23976b(a));
            }
            C16114c.m23984a(new File(context.getFilesDir(), "exid.dat"), jSONObject2.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public String toString() {
        return String.format("version : %s\n", this.f50206d) + String.format("address : %s\n", this.f50207e) + String.format("signature : %s\n", C16112a.m24043a(this.f50208f)) + String.format("serial : %s\n", Integer.valueOf(this.f50211i)) + String.format("timestamp : %d\n", Integer.valueOf(this.f50212j)) + String.format("length : %d\n", Integer.valueOf(this.f50213k)) + String.format("guid : %s\n", C16112a.m24043a(this.f50209g)) + String.format("checksum : %s ", C16112a.m24043a(this.f50210h)) + String.format("codex : %d", Integer.valueOf(this.f50216n ? 1 : 0));
    }
}
