package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.proguard.TSerializer;
import com.umeng.commonsdk.proguard.UMEnvelope;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeflaterHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class Envelope {

    /* renamed from: e */
    public String f34794e;

    /* renamed from: j */
    public int f34799j;

    /* renamed from: k */
    public int f34800k;

    /* renamed from: l */
    public byte[] f34801l;

    /* renamed from: m */
    public byte[] f34802m;

    /* renamed from: a */
    public final byte[] f34790a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: b */
    public final int f34791b = 1;

    /* renamed from: c */
    public final int f34792c = 0;

    /* renamed from: d */
    public String f34793d = "1.0";

    /* renamed from: f */
    public byte[] f34795f = null;

    /* renamed from: g */
    public byte[] f34796g = null;

    /* renamed from: h */
    public byte[] f34797h = null;

    /* renamed from: i */
    public int f34798i = 0;

    /* renamed from: n */
    public boolean f34803n = false;

    public Envelope(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.f34794e = null;
        this.f34799j = 0;
        this.f34800k = 0;
        this.f34801l = null;
        this.f34802m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f34794e = str;
        this.f34800k = bArr.length;
        this.f34801l = DeflaterHelper.m6590a(bArr);
        this.f34799j = (int) (System.currentTimeMillis() / 1000);
        this.f34802m = bArr2;
    }

    /* renamed from: b */
    public static String m6581b(Context context) {
        SharedPreferences a = PreferenceWrapper.m6519a(context);
        if (a == null) {
            return null;
        }
        return a.getString("signature", null);
    }

    /* renamed from: a */
    public void m6585a(String str) {
        this.f34795f = DataHelper.m6689d(str);
    }

    /* renamed from: c */
    public String m6579c() {
        return DataHelper.m6690c(this.f34795f);
    }

    /* renamed from: d */
    public void m6578d() {
        if (this.f34795f == null) {
            this.f34795f = m6582b();
        }
        if (this.f34803n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f34795f, 1, bArr, 0, 16);
                this.f34801l = DataHelper.m6692b(this.f34801l, bArr);
            } catch (Exception unused) {
            }
        }
        this.f34796g = m6583a(this.f34795f, this.f34799j);
        this.f34797h = m6589a();
    }

    /* renamed from: e */
    public byte[] m6577e() {
        UMEnvelope eVar = new UMEnvelope();
        eVar.m6876a(this.f34793d);
        eVar.m6872b(this.f34794e);
        eVar.m6867c(DataHelper.m6690c(this.f34795f));
        eVar.m6877a(this.f34798i);
        eVar.m6873b(this.f34799j);
        eVar.m6868c(this.f34800k);
        eVar.m6870b(this.f34801l);
        eVar.m6864d(this.f34803n ? 1 : 0);
        eVar.m6863d(DataHelper.m6690c(this.f34796g));
        eVar.m6860e(DataHelper.m6690c(this.f34797h));
        try {
            return new TSerializer().m6814a(eVar);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return String.format("version : %s\n", this.f34793d) + String.format("address : %s\n", this.f34794e) + String.format("signature : %s\n", DataHelper.m6690c(this.f34795f)) + String.format("serial : %s\n", Integer.valueOf(this.f34798i)) + String.format("timestamp : %d\n", Integer.valueOf(this.f34799j)) + String.format("length : %d\n", Integer.valueOf(this.f34800k)) + String.format("guid : %s\n", DataHelper.m6690c(this.f34796g)) + String.format("checksum : %s ", DataHelper.m6690c(this.f34797h)) + String.format("codex : %d", Integer.valueOf(this.f34803n ? 1 : 0));
    }

    /* renamed from: a */
    public void m6588a(int i) {
        this.f34798i = i;
    }

    /* renamed from: b */
    public static Envelope m6580b(Context context, String str, byte[] bArr) {
        try {
            String t = DeviceConfig.m6651t(context);
            String i = DeviceConfig.m6662i(context);
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            String string = a.getString("signature", null);
            int i2 = a.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, (i + t).getBytes());
            envelope.m6585a(string);
            envelope.m6588a(i2);
            envelope.m6578d();
            a.edit().putInt("serial", i2 + 1).putString("signature", envelope.m6579c()).commit();
            envelope.m6587a(context);
            return envelope;
        } catch (Exception e) {
            UMCrashManager.m7016a(context, e);
            return null;
        }
    }

    /* renamed from: a */
    public void m6584a(boolean z) {
        this.f34803n = z;
    }

    /* renamed from: a */
    public static Envelope m6586a(Context context, String str, byte[] bArr) {
        try {
            String t = DeviceConfig.m6651t(context);
            String i = DeviceConfig.m6662i(context);
            SharedPreferences a = PreferenceWrapper.m6519a(context);
            String string = a.getString("signature", null);
            int i2 = a.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, (i + t).getBytes());
            envelope.m6584a(true);
            envelope.m6585a(string);
            envelope.m6588a(i2);
            envelope.m6578d();
            a.edit().putInt("serial", i2 + 1).putString("signature", envelope.m6579c()).commit();
            envelope.m6587a(context);
            return envelope;
        } catch (Exception e) {
            UMCrashManager.m7016a(context, e);
            return null;
        }
    }

    /* renamed from: b */
    public final byte[] m6582b() {
        return m6583a(this.f34790a, (int) (System.currentTimeMillis() / 1000));
    }

    /* renamed from: a */
    public final byte[] m6583a(byte[] bArr, int i) {
        byte[] b = DataHelper.m6693b(this.f34802m);
        byte[] b2 = DataHelper.m6693b(this.f34801l);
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

    /* renamed from: a */
    public final byte[] m6589a() {
        return DataHelper.m6693b((DataHelper.m6690c(this.f34795f) + this.f34798i + this.f34799j + this.f34800k + DataHelper.m6690c(this.f34796g)).getBytes());
    }

    /* renamed from: a */
    public void m6587a(Context context) {
        String str = this.f34794e;
        String a = UMEnvelopeBuild.m7100a(context, "umid", (String) null);
        String c = DataHelper.m6690c(this.f34795f);
        byte[] bArr = new byte[16];
        System.arraycopy(this.f34795f, 2, bArr, 0, 16);
        String c2 = DataHelper.m6690c(DataHelper.m6693b(bArr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            if (a != null) {
                jSONObject.put("umid", a);
            }
            jSONObject.put("signature", c);
            jSONObject.put("checksum", c2);
            File file = new File(context.getFilesDir(), ".umeng");
            if (!file.exists()) {
                file.mkdir();
            }
            HelperUtils.m6643a(new File(file, "exchangeIdentity.json"), jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", str);
            jSONObject2.put("channel", UMUtils.m6321e(context));
            if (a != null) {
                jSONObject2.put("umid", HelperUtils.m6634c(a));
            }
            HelperUtils.m6643a(new File(context.getFilesDir(), "exid.dat"), jSONObject2.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
