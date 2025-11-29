package com.tencent.liteav.basic.c;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.liteav.basic.datareport.TXCDRApi;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCCommonUtil;
import com.tencent.liteav.basic.util.a;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.LogConstants;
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

/* compiled from: LicenceCheck.java */
/* loaded from: classes3.dex */
public class e {
    private static e l;

    /* renamed from: a  reason: collision with root package name */
    private Context f793a;

    /* renamed from: b  reason: collision with root package name */
    private String f794b;
    private String c;
    private String h;
    private String i;
    private String j;
    private String d = "TXUgcSDK.licence";
    private String e = "tmp.licence";
    private String f = "YTFaceSDK.licence";
    private String g = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAq4teqkW/TUruU89ElNVd\nKrpSL+HCITruyb6BS9mW6M4mqmxDhazDmQgMKNfsA0d2kxFucCsXTyesFNajaisk\nrAzVJpNGO75bQFap4jYzJYskIuas6fgIS7zSmGXgRcp6i0ZBH3pkVCXcgfLfsVCO\n+sN01jFhFgOC0LY2f1pJ+3jqktAlMIxy8Q9t7XwwL5/n8/Sledp7TwuRdnl2OPl3\nycCTRkXtOIoRNB9vgd9XooTKiEdCXC7W9ryvtwCiAB82vEfHWXXgzhsPC13URuFy\n1JqbWJtTCCcfsCVxuBplhVJAQ7JsF5SMntdJDkp7rJLhprgsaim2CRjcVseNmw97\nbwIDAQAB";
    private boolean k = false;
    private boolean m = false;
    private int n = -1;

    public static e a() {
        if (l == null) {
            l = new e();
        }
        return l;
    }

    private e() {
    }

    public void a(Context context, String str, String str2) {
        this.f793a = context.getApplicationContext();
        this.f794b = str;
        this.c = str2;
        if (this.f793a != null && d()) {
            this.h = this.f793a.getExternalFilesDir(null).getAbsolutePath();
            if (!b(this.h + File.separator + this.d)) {
                TXCLog.d("LicenceCheck", "setLicense, sdcard file not exist, to download");
                b();
            }
        }
    }

    public void b() {
        if (TextUtils.isEmpty(this.f794b)) {
            TXCLog.e("LicenceCheck", "downloadLicense, mUrl is empty, ignore!");
        } else if (this.k) {
            TXCLog.i("LicenceCheck", "downloadLicense, in downloading, ignore");
        } else {
            b bVar = new b() { // from class: com.tencent.liteav.basic.c.e.1
                @Override // com.tencent.liteav.basic.c.b
                public void a(File file) {
                    TXCLog.i("LicenceCheck", "downloadLicense, onSaveSuccess");
                    String h = e.this.h();
                    if (TextUtils.isEmpty(h)) {
                        TXCLog.e("LicenceCheck", "downloadLicense, readDownloadTempLicence is empty!");
                        e.this.k = false;
                    } else if (e.this.b(h, (f) null) == 0) {
                        e.this.f();
                    }
                }

                @Override // com.tencent.liteav.basic.c.b
                public void a(File file, Exception exc) {
                    TXCLog.i("LicenceCheck", "downloadLicense, onSaveFailed");
                }

                @Override // com.tencent.liteav.basic.c.b
                public void a(int i) {
                    TXCLog.i("LicenceCheck", "downloadLicense, onProgressUpdate");
                }

                @Override // com.tencent.liteav.basic.c.b
                public void a() {
                    TXCLog.i("LicenceCheck", "downloadLicense, onProcessEnd");
                    e.this.k = false;
                }
            };
            Context context = this.f793a;
            if (context == null) {
                TXCLog.e("LicenceCheck", "context is NULL !!! Please set context in method:setLicense(Context context, String url, String key)");
                return;
            }
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                TXCLog.e("LicenceCheck", "Please check permission WRITE_EXTERNAL_STORAGE permission has been set !!!");
                return;
            }
            this.h = externalFilesDir.getAbsolutePath();
            new Thread(new c(this.f793a, this.f794b, this.h, this.e, bVar, false)).start();
            this.k = true;
        }
    }

    public int a(f fVar, Context context) {
        int b2 = b(fVar, context);
        if (b2 != 0) {
            b();
        }
        return b2;
    }

    private int b(f fVar, Context context) {
        if (this.m) {
            return 0;
        }
        if (this.f793a == null) {
            this.f793a = context;
        }
        if (b(fVar) == 0) {
            this.m = true;
            return 0;
        }
        int a2 = a(fVar);
        if (a2 != 0) {
            return a2;
        }
        this.m = true;
        return 0;
    }

    private int a(f fVar) {
        File externalFilesDir;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            TXCLog.e("LicenceCheck", "checkSdcardLicence, sdcard not mounted yet!");
            return -10;
        }
        if (this.f793a.getExternalFilesDir(null) == null) {
            TXCLog.e("LicenceCheck", "checkSdcardLicence, mContext.getExternalFilesDir is null!");
            return -10;
        }
        String str = externalFilesDir.getAbsolutePath() + File.separator + this.d;
        if (!b(str)) {
            return -7;
        }
        String b2 = a.b(str);
        if (!TextUtils.isEmpty(b2)) {
            return a(b2, fVar);
        }
        TXCLog.e("LicenceCheck", "checkSdcardLicence, licenceSdcardStr is empty");
        return -8;
    }

    private int b(f fVar) {
        if (!e()) {
            return -6;
        }
        String b2 = a.b(this.f793a, this.d);
        if (!TextUtils.isEmpty(b2)) {
            return a(b2, fVar);
        }
        TXCLog.e("LicenceCheck", "checkAssetLicence, licenceSdcardStr is empty");
        return -8;
    }

    public int a(String str, f fVar) {
        try {
            new JSONObject(str);
            return b(str, fVar);
        } catch (JSONException unused) {
            return c(str, fVar);
        }
    }

    private boolean d() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            TXCLog.e("LicenceCheck", "checkSdcardLicence, sdcard not mounted yet!");
            return false;
        } else if (this.f793a.getExternalFilesDir(null) != null) {
            return true;
        } else {
            TXCLog.e("LicenceCheck", "checkSdcardLicence, mContext.getExternalFilesDir is null!");
            return false;
        }
    }

    private boolean e() {
        return a.a(this.f793a, this.d);
    }

    private boolean b(String str) {
        return a.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        File file = new File(this.f793a.getExternalFilesDir(null).getAbsolutePath() + File.separator + this.d);
        if (file.exists()) {
            boolean delete = file.delete();
            TXCLog.i("LicenceCheck", "delete dst file:" + delete);
        }
        File file2 = new File(this.h + File.separator + this.e);
        if (file2.exists()) {
            boolean renameTo = file2.renameTo(file);
            TXCLog.i("LicenceCheck", "rename file:" + renameTo);
        }
        this.m = true;
    }

    private static long c(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public PublicKey a(String str) throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    private String g() {
        if (TextUtils.isEmpty(this.c)) {
            TXCLog.e("LicenceCheck", "decodeLicence, mKey is empty!!!");
            return "";
        }
        byte[] bytes = this.c.getBytes();
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        byte[] bArr = new byte[16];
        for (int i = 0; i < bytes.length && i < bArr.length; i++) {
            bArr[i] = bytes[i];
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
        byte[] decode = Base64.decode(this.i, 0);
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            String str = new String(cipher.doFinal(decode), "UTF-8");
            TXCLog.i("LicenceCheck", "decodeLicence : " + str);
            return str;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(String str, f fVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt(LogConstants.APP_ID);
            this.i = jSONObject.getString("encryptedLicense");
            this.j = jSONObject.getString("signature");
            TXCLog.i("LicenceCheck", "appid:" + optInt);
            TXCLog.i("LicenceCheck", "encryptedLicense:" + this.i);
            TXCLog.i("LicenceCheck", "signature:" + this.j);
            return c(fVar);
        } catch (JSONException e) {
            this.i = null;
            this.j = null;
            e.printStackTrace();
            a(-1);
            return -1;
        }
    }

    private int c(f fVar) {
        boolean z;
        boolean z2;
        try {
            z = a(Base64.decode(this.i, 0), Base64.decode(this.j, 0), a(this.g));
        } catch (Exception e) {
            e.printStackTrace();
            TXCLog.e("LicenceCheck", "verifyLicence, exception is : " + e);
            z = false;
        }
        if (!z) {
            a(-2);
            TXCLog.e("LicenceCheck", "verifyLicence, signature not pass!");
            return -2;
        }
        String g = g();
        if (TextUtils.isEmpty(g)) {
            a(-3);
            TXCLog.e("LicenceCheck", "verifyLicence, decodeValue is empty!");
            return -3;
        }
        if (fVar != null) {
            fVar.f796a = g;
        }
        try {
            JSONObject jSONObject = new JSONObject(g);
            String string = jSONObject.getString("pituLicense");
            JSONArray optJSONArray = jSONObject.optJSONArray("appData");
            if (optJSONArray == null) {
                TXCLog.e("LicenceCheck", "verifyLicence, appDataArray is null!");
                a(-1);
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
                String optString = jSONObject2.optString(ConstantUtils.APP_PACKAGE_NAME);
                TXCLog.i("LicenceCheck", "verifyLicence, packageName:" + optString);
                if (optString.equals(this.f793a.getPackageName())) {
                    if (!d(jSONObject2.optString("endDate"))) {
                        a(jSONObject2, string);
                        z3 = true;
                        break;
                    }
                    z3 = true;
                } else {
                    TXCLog.e("LicenceCheck", "verifyLicence, packageName not match!");
                    z3 = false;
                }
                i++;
            }
            if (!z3) {
                a(-4);
                return -4;
            } else if (!z2) {
                a(-5);
                return -5;
            } else {
                if (!TextUtils.isEmpty(string)) {
                    byte[] decode = Base64.decode(string, 0);
                    String absolutePath = this.f793a.getExternalFilesDir(null).getAbsolutePath();
                    File file = new File(absolutePath + File.separator + this.f);
                    a.a(file.getAbsolutePath(), decode);
                    TXCCommonUtil.setPituLicencePath(file.getAbsolutePath());
                }
                TXCDRApi.txReportDAU(this.f793a, com.tencent.liteav.basic.datareport.a.aI);
                return 0;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            TXCLog.e("LicenceCheck", "verifyLicence, json format error ! exception = " + e2);
            a(-1);
            return -1;
        }
    }

    private void a(JSONObject jSONObject, String str) {
        int optInt = jSONObject.optInt("feature");
        if (optInt <= 1) {
            if (!TextUtils.isEmpty(str)) {
                this.n = 5;
            } else {
                this.n = 3;
            }
            TXCLog.i("LicenceCheck", "parseVersionType, licence is old, mLicenceVersionType = " + this.n);
            return;
        }
        this.n = optInt & 15;
        TXCLog.i("LicenceCheck", "parseVersionType, mLicenceVersionType = " + this.n);
    }

    public int c() {
        return this.n;
    }

    private void a(int i) {
        TXCDRApi.txReportDAU(this.f793a, com.tencent.liteav.basic.datareport.a.aJ, i, "");
    }

    private boolean d(String str) {
        long c = c(str);
        if (c < 0) {
            TXCLog.e("LicenceCheck", "checkEndDate, end date millis < 0!");
            return true;
        } else if (c >= System.currentTimeMillis()) {
            return false;
        } else {
            TXCLog.e("LicenceCheck", "checkEndDate, end date expire!");
            return true;
        }
    }

    private int c(String str, f fVar) {
        String e = e(str);
        if (TextUtils.isEmpty(e)) {
            TXCLog.e("LicenceCheck", "verifyOldLicence, decryptStr is empty");
            return -3;
        }
        if (fVar != null) {
            fVar.f796a = e;
        }
        try {
            JSONObject jSONObject = new JSONObject(e);
            if (!jSONObject.getString("packagename").equals(a(this.f793a))) {
                TXCLog.e("LicenceCheck", "packagename not match!");
                a(-4);
                return -4;
            } else if (d(jSONObject.getString("enddate"))) {
                return -5;
            } else {
                this.n = 5;
                TXCDRApi.txReportDAU(this.f793a, com.tencent.liteav.basic.datareport.a.aI);
                return 0;
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
            TXCLog.e("LicenceCheck", "verifyOldLicence, json format error !");
            a(-1);
            return -1;
        }
    }

    private static String a(Context context) {
        int myPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    private String e(String str) {
        try {
            return new String(g.b(Base64.decode(str, 0), Base64.decode("MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAKfMXaF6wx9lev2U\nIzkk6ydI2sdaSQAD2ZvDBLq+5Fm6nGwSSWawl03D4vHcWIUa3wnz6f19/y8wzrj4\nnTfcEnT94SPdB6GhGsqPwbwRp9MHAqd/2gWZxSb005il2yiOZafk6X4NGKCn2tGd\nyNaCF+m9rLykuLdZHB0Z53ivgseNAgMBAAECgYAvXI2pAH+Goxwd6uwuOu9svTGT\nRzaHnI6VWmxBUZQeh3+TOW4iYAG03291GN6bY0RFCOWouSGH7lzK9NFbbPCAQ/hx\ncO48PqioHoq7K8sqzd3XaYBv39HrRnM8JvZsqv0PLJwX/LGm2y/MRaKAC6bcHtse\npgh+NNmUxXNRcTMRAQJBANezmenBcR8HTcY5YaEk3SQRzOo+QhIXuuD4T/FESpVJ\nmVQGxJjLsEBua1j38WG2QuepE5JiVbkQ0jQSvhUiZK0CQQDHJa+vWu6l72lQAvIx\nwmRISorvLb/tnu5bH0Ele42oX+w4p/tm03awdVjhVANnpDjYS2H6EzrF/pfis7k9\nV2phAkB4E4gz47bYYhV+qsTZkw70HGCpab0YG1OyFylRkwW983nCl/3rXUChrZZe\nsbATCAZYtfuqOsmju2R5DpH4a+wFAkBmHlcWbmSNxlSUaM5U4b+WqlLQDv+qE6Na\nKo63b8HWI0n4S3tI4QqttZ7b/L66OKXFk/Ir0AyFVuX/o/VLFTZBAkAdSTEkGwE5\nGQmhxu95sKxmdlUY6Q0Gwwpi06C1BPBrj2VkGXpBP0twhPVAq/3xVjjb+2KXVTUW\nIpRLc06M4vhv", 0)));
        } catch (Exception e) {
            e.printStackTrace();
            TXCLog.e("LicenceCheck", "decryptLicenceStr, exception is : " + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String h() {
        return a.b(new File(this.h + File.separator + this.e).getAbsolutePath());
    }

    public static boolean a(byte[] bArr, byte[] bArr2, PublicKey publicKey) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        Signature signature = Signature.getInstance("SHA256WithRSA");
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }
}
