package com.tencent.liteav.basic.p361c;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import com.tencent.liteav.basic.datareport.C12415a;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.C12461a;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.socialize.p421e.p425d.C16323b;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.tencent.liteav.basic.c.e */
/* loaded from: classes5.dex */
public class C12410e {

    /* renamed from: l */
    private static C12410e f42368l;

    /* renamed from: a */
    private Context f42369a;

    /* renamed from: b */
    private String f42370b;

    /* renamed from: c */
    private String f42371c;

    /* renamed from: h */
    private String f42376h;

    /* renamed from: i */
    private String f42377i;

    /* renamed from: j */
    private String f42378j;

    /* renamed from: d */
    private String f42372d = "TXUgcSDK.licence";

    /* renamed from: e */
    private String f42373e = "tmp.licence";

    /* renamed from: f */
    private String f42374f = "YTFaceSDK.licence";

    /* renamed from: g */
    private String f42375g = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAq4teqkW/TUruU89ElNVd\nKrpSL+HCITruyb6BS9mW6M4mqmxDhazDmQgMKNfsA0d2kxFucCsXTyesFNajaisk\nrAzVJpNGO75bQFap4jYzJYskIuas6fgIS7zSmGXgRcp6i0ZBH3pkVCXcgfLfsVCO\n+sN01jFhFgOC0LY2f1pJ+3jqktAlMIxy8Q9t7XwwL5/n8/Sledp7TwuRdnl2OPl3\nycCTRkXtOIoRNB9vgd9XooTKiEdCXC7W9ryvtwCiAB82vEfHWXXgzhsPC13URuFy\n1JqbWJtTCCcfsCVxuBplhVJAQ7JsF5SMntdJDkp7rJLhprgsaim2CRjcVseNmw97\nbwIDAQAB";

    /* renamed from: k */
    private boolean f42379k = false;

    /* renamed from: m */
    private boolean f42380m = false;

    /* renamed from: n */
    private int f42381n = -1;

    /* renamed from: a */
    public static C12410e m30122a() {
        if (f42368l == null) {
            f42368l = new C12410e();
        }
        return f42368l;
    }

    private C12410e() {
    }

    /* renamed from: a */
    public void m30119a(Context context, String str, String str2) {
        this.f42369a = context.getApplicationContext();
        this.f42370b = str;
        this.f42371c = str2;
        if (this.f42369a != null && m30099d()) {
            this.f42376h = this.f42369a.getExternalFilesDir(null).getAbsolutePath();
            if (!m30105b(this.f42376h + File.separator + this.f42372d)) {
                TXCLog.m29917d("LicenceCheck", "setLicense, sdcard file not exist, to download");
                m30109b();
            }
        }
    }

    /* renamed from: b */
    public void m30109b() {
        if (TextUtils.isEmpty(this.f42370b)) {
            TXCLog.m29916e("LicenceCheck", "downloadLicense, mUrl is empty, ignore!");
        } else if (this.f42379k) {
            TXCLog.m29915i("LicenceCheck", "downloadLicense, in downloading, ignore");
        } else {
            AbstractC12407b bVar = new AbstractC12407b() { // from class: com.tencent.liteav.basic.c.e.1
                @Override // com.tencent.liteav.basic.p361c.AbstractC12407b
                /* renamed from: a */
                public void mo30090a(File file) {
                    TXCLog.m29915i("LicenceCheck", "downloadLicense, onSaveSuccess");
                    String h = C12410e.this.m30093h();
                    if (TextUtils.isEmpty(h)) {
                        TXCLog.m29916e("LicenceCheck", "downloadLicense, readDownloadTempLicence is empty!");
                        C12410e.this.f42379k = false;
                    } else if (C12410e.this.m30104b(h, (C12412f) null) == 0) {
                        C12410e.this.m30095f();
                    }
                }

                @Override // com.tencent.liteav.basic.p361c.AbstractC12407b
                /* renamed from: a */
                public void mo30089a(File file, Exception exc) {
                    TXCLog.m29915i("LicenceCheck", "downloadLicense, onSaveFailed");
                }

                @Override // com.tencent.liteav.basic.p361c.AbstractC12407b
                /* renamed from: a */
                public void mo30091a(int i) {
                    TXCLog.m29915i("LicenceCheck", "downloadLicense, onProgressUpdate");
                }

                @Override // com.tencent.liteav.basic.p361c.AbstractC12407b
                /* renamed from: a */
                public void mo30092a() {
                    TXCLog.m29915i("LicenceCheck", "downloadLicense, onProcessEnd");
                    C12410e.this.f42379k = false;
                }
            };
            Context context = this.f42369a;
            if (context == null) {
                TXCLog.m29916e("LicenceCheck", "context is NULL !!! Please set context in method:setLicense(Context context, String url, String key)");
                return;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                TXCLog.m29916e("LicenceCheck", "Please check permission WRITE_EXTERNAL_STORAGE permission has been set !!!");
                return;
            }
            this.f42376h = externalFilesDir.getAbsolutePath();
            new Thread(new C12408c(this.f42369a, this.f42370b, this.f42376h, this.f42373e, bVar, false)).start();
            this.f42379k = true;
        }
    }

    /* renamed from: a */
    public int m30114a(C12412f fVar, Context context) {
        int b = m30106b(fVar, context);
        if (b != 0) {
            m30109b();
        }
        return b;
    }

    /* renamed from: b */
    private int m30106b(C12412f fVar, Context context) {
        if (this.f42380m) {
            return 0;
        }
        if (this.f42369a == null) {
            this.f42369a = context;
        }
        if (m30107b(fVar) == 0) {
            this.f42380m = true;
            return 0;
        }
        int a = m30115a(fVar);
        if (a != 0) {
            return a;
        }
        this.f42380m = true;
        return 0;
    }

    /* renamed from: a */
    private int m30115a(C12412f fVar) {
        File externalFilesDir;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            TXCLog.m29916e("LicenceCheck", "checkSdcardLicence, sdcard not mounted yet!");
            return -10;
        }
        if (this.f42369a.getExternalFilesDir(null) == null) {
            TXCLog.m29916e("LicenceCheck", "checkSdcardLicence, mContext.getExternalFilesDir is null!");
            return -10;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + this.f42372d;
        if (!m30105b(str)) {
            return -7;
        }
        String b = C12461a.m29897b(str);
        if (!TextUtils.isEmpty(b)) {
            return m30112a(b, fVar);
        }
        TXCLog.m29916e("LicenceCheck", "checkSdcardLicence, licenceSdcardStr is empty");
        return -8;
    }

    /* renamed from: b */
    private int m30107b(C12412f fVar) {
        if (!m30097e()) {
            return -6;
        }
        String b = C12461a.m29898b(this.f42369a, this.f42372d);
        if (!TextUtils.isEmpty(b)) {
            return m30112a(b, fVar);
        }
        TXCLog.m29916e("LicenceCheck", "checkAssetLicence, licenceSdcardStr is empty");
        return -8;
    }

    /* renamed from: a */
    public int m30112a(String str, C12412f fVar) {
        try {
            new JSONObject(str);
            return m30104b(str, fVar);
        } catch (JSONException unused) {
            return m30100c(str, fVar);
        }
    }

    /* renamed from: d */
    private boolean m30099d() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            TXCLog.m29916e("LicenceCheck", "checkSdcardLicence, sdcard not mounted yet!");
            return false;
        } else if (this.f42369a.getExternalFilesDir(null) != null) {
            return true;
        } else {
            TXCLog.m29916e("LicenceCheck", "checkSdcardLicence, mContext.getExternalFilesDir is null!");
            return false;
        }
    }

    /* renamed from: e */
    private boolean m30097e() {
        return C12461a.m29902a(this.f42369a, this.f42372d);
    }

    /* renamed from: b */
    private boolean m30105b(String str) {
        return C12461a.m29900a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m30095f() {
        File file = new File(this.f42369a.getExternalFilesDir(null).getAbsolutePath() + File.separator + this.f42372d);
        if (file.exists()) {
            boolean delete = file.delete();
            TXCLog.m29915i("LicenceCheck", "delete dst file:" + delete);
        }
        File file2 = new File(this.f42376h + File.separator + this.f42373e);
        if (file2.exists()) {
            boolean renameTo = file2.renameTo(file);
            TXCLog.m29915i("LicenceCheck", "rename file:" + renameTo);
        }
        this.f42380m = true;
    }

    /* renamed from: c */
    private static long m30101c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    /* renamed from: a */
    public PublicKey m30113a(String str) throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    /* renamed from: g */
    private String m30094g() {
        if (TextUtils.isEmpty(this.f42371c)) {
            TXCLog.m29916e("LicenceCheck", "decodeLicence, mKey is empty!!!");
            return "";
        }
        byte[] bytes = this.f42371c.getBytes();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, JceEncryptionConstants.f8529a);
        byte[] bArr = new byte[16];
        for (int i = 0; i < bytes.length && i < bArr.length; i++) {
            bArr[i] = bytes[i];
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        byte[] decode = Base64.decode(this.f42377i, 0);
        try {
            Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8530b);
            cipher.init(2, secretKeySpec, ivParameterSpec);
            String str = new String(cipher.doFinal(decode), "UTF-8");
            TXCLog.m29915i("LicenceCheck", "decodeLicence : " + str);
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public int m30104b(String str, C12412f fVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(LogConstants.APP_ID);
            this.f42377i = jSONObject.getString("encryptedLicense");
            this.f42378j = jSONObject.getString("signature");
            TXCLog.m29915i("LicenceCheck", "appid:" + optInt);
            TXCLog.m29915i("LicenceCheck", "encryptedLicense:" + this.f42377i);
            TXCLog.m29915i("LicenceCheck", "signature:" + this.f42378j);
            return m30102c(fVar);
        } catch (JSONException e) {
            this.f42377i = null;
            this.f42378j = null;
            e.printStackTrace();
            m30121a(-1);
            return -1;
        }
    }

    /* renamed from: c */
    private int m30102c(C12412f fVar) {
        boolean z;
        boolean z2;
        try {
            z = m30110a(Base64.decode(this.f42377i, 0), Base64.decode(this.f42378j, 0), m30113a(this.f42375g));
        } catch (Exception e) {
            e.printStackTrace();
            TXCLog.m29916e("LicenceCheck", "verifyLicence, exception is : " + e);
            z = false;
        }
        if (!z) {
            m30121a(-2);
            TXCLog.m29916e("LicenceCheck", "verifyLicence, signature not pass!");
            return -2;
        }
        String g = m30094g();
        if (TextUtils.isEmpty(g)) {
            m30121a(-3);
            TXCLog.m29916e("LicenceCheck", "verifyLicence, decodeValue is empty!");
            return -3;
        }
        if (fVar != null) {
            fVar.f42383a = g;
        }
        try {
            JSONObject jSONObject = new JSONObject(g);
            String string = jSONObject.getString("pituLicense");
            JSONArray optJSONArray = jSONObject.optJSONArray("appData");
            if (optJSONArray == null) {
                TXCLog.m29916e("LicenceCheck", "verifyLicence, appDataArray is null!");
                m30121a(-1);
                return -1;
            }
            int i = 0;
            boolean z3 = false;
            while (true) {
                z2 = true;
                if (i >= optJSONArray.length()) {
                    z2 = false;
                    break;
                }
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                String optString = jSONObject2.optString("packageName");
                TXCLog.m29915i("LicenceCheck", "verifyLicence, packageName:" + optString);
                if (optString.equals(this.f42369a.getPackageName())) {
                    if (!m30098d(jSONObject2.optString("endDate"))) {
                        m30111a(jSONObject2, string);
                        z3 = true;
                        break;
                    }
                    z3 = true;
                } else {
                    TXCLog.m29916e("LicenceCheck", "verifyLicence, packageName not match!");
                    z3 = false;
                }
                i++;
            }
            if (!z3) {
                m30121a(-4);
                return -4;
            } else if (!z2) {
                m30121a(-5);
                return -5;
            } else {
                if (!TextUtils.isEmpty(string)) {
                    byte[] decode = Base64.decode(string, 0);
                    String absolutePath = this.f42369a.getExternalFilesDir(null).getAbsolutePath();
                    File file = new File(absolutePath + File.separator + this.f42374f);
                    C12461a.m29899a(file.getAbsolutePath(), decode);
                    TXCCommonUtil.setPituLicencePath(file.getAbsolutePath());
                }
                TXCDRApi.txReportDAU(this.f42369a, C12415a.f42420aI);
                return 0;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            TXCLog.m29916e("LicenceCheck", "verifyLicence, json format error ! exception = " + e2);
            m30121a(-1);
            return -1;
        }
    }

    /* renamed from: a */
    private void m30111a(JSONObject jSONObject, String str) {
        int optInt = jSONObject.optInt("feature");
        if (optInt <= 1) {
            if (!TextUtils.isEmpty(str)) {
                this.f42381n = 5;
            } else {
                this.f42381n = 3;
            }
            TXCLog.m29915i("LicenceCheck", "parseVersionType, licence is old, mLicenceVersionType = " + this.f42381n);
            return;
        }
        this.f42381n = optInt & 15;
        TXCLog.m29915i("LicenceCheck", "parseVersionType, mLicenceVersionType = " + this.f42381n);
    }

    /* renamed from: c */
    public int m30103c() {
        return this.f42381n;
    }

    /* renamed from: a */
    private void m30121a(int i) {
        TXCDRApi.txReportDAU(this.f42369a, C12415a.f42421aJ, i, "");
    }

    /* renamed from: d */
    private boolean m30098d(String str) {
        long c = m30101c(str);
        if (c < 0) {
            TXCLog.m29916e("LicenceCheck", "checkEndDate, end date millis < 0!");
            return true;
        } else if (c >= System.currentTimeMillis()) {
            return false;
        } else {
            TXCLog.m29916e("LicenceCheck", "checkEndDate, end date expire!");
            return true;
        }
    }

    /* renamed from: c */
    private int m30100c(String str, C12412f fVar) {
        String e = m30096e(str);
        if (TextUtils.isEmpty(e)) {
            TXCLog.m29916e("LicenceCheck", "verifyOldLicence, decryptStr is empty");
            return -3;
        }
        if (fVar != null) {
            fVar.f42383a = e;
        }
        try {
            JSONObject jSONObject = new JSONObject(e);
            if (!jSONObject.getString(C16323b.f50955o).equals(m30120a(this.f42369a))) {
                TXCLog.m29916e("LicenceCheck", "packagename not match!");
                m30121a(-4);
                return -4;
            } else if (m30098d(jSONObject.getString("enddate"))) {
                return -5;
            } else {
                this.f42381n = 5;
                TXCDRApi.txReportDAU(this.f42369a, C12415a.f42420aI);
                return 0;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            TXCLog.m29916e("LicenceCheck", "verifyOldLicence, json format error !");
            m30121a(-1);
            return -1;
        }
    }

    /* renamed from: a */
    private static String m30120a(Context context) {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    /* renamed from: e */
    private String m30096e(String str) {
        try {
            return new String(C12413g.m30087b(Base64.decode(str, 0), Base64.decode("MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAKfMXaF6wx9lev2U\nIzkk6ydI2sdaSQAD2ZvDBLq+5Fm6nGwSSWawl03D4vHcWIUa3wnz6f19/y8wzrj4\nnTfcEnT94SPdB6GhGsqPwbwRp9MHAqd/2gWZxSb005il2yiOZafk6X4NGKCn2tGd\nyNaCF+m9rLykuLdZHB0Z53ivgseNAgMBAAECgYAvXI2pAH+Goxwd6uwuOu9svTGT\nRzaHnI6VWmxBUZQeh3+TOW4iYAG03291GN6bY0RFCOWouSGH7lzK9NFbbPCAQ/hx\ncO48PqioHoq7K8sqzd3XaYBv39HrRnM8JvZsqv0PLJwX/LGm2y/MRaKAC6bcHtse\npgh+NNmUxXNRcTMRAQJBANezmenBcR8HTcY5YaEk3SQRzOo+QhIXuuD4T/FESpVJ\nmVQGxJjLsEBua1j38WG2QuepE5JiVbkQ0jQSvhUiZK0CQQDHJa+vWu6l72lQAvIx\nwmRISorvLb/tnu5bH0Ele42oX+w4p/tm03awdVjhVANnpDjYS2H6EzrF/pfis7k9\nV2phAkB4E4gz47bYYhV+qsTZkw70HGCpab0YG1OyFylRkwW983nCl/3rXUChrZZe\nsbATCAZYtfuqOsmju2R5DpH4a+wFAkBmHlcWbmSNxlSUaM5U4b+WqlLQDv+qE6Na\nKo63b8HWI0n4S3tI4QqttZ7b/L66OKXFk/Ir0AyFVuX/o/VLFTZBAkAdSTEkGwE5\nGQmhxu95sKxmdlUY6Q0Gwwpi06C1BPBrj2VkGXpBP0twhPVAq/3xVjjb+2KXVTUW\nIpRLc06M4vhv", 0)));
        } catch (Exception e) {
            e.printStackTrace();
            TXCLog.m29916e("LicenceCheck", "decryptLicenceStr, exception is : " + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public String m30093h() {
        return C12461a.m29897b(new File(this.f42376h + File.separator + this.f42373e).getAbsolutePath());
    }

    /* renamed from: a */
    public static boolean m30110a(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        Signature signature = Signature.getInstance("SHA256WithRSA");
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }
}
