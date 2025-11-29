package tencent.p444nh;

import android.os.Build;
import android.provider.Settings;
import android.util.Base64;
import android.util.Pair;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import tencent.p039aj.MiGuApi;
import tencent.p049at.Charsets;
import tencent.p127dc.C1514a0;
import tencent.p127dc.C1528f0;
import tencent.p127dc.C1561w;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p478ok.ReGouApi;
import tencent.p542qm.EnumC4689a;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p694vj.PaPa51Api;
import tencent.p703vs.C5964j;
import tencent.p723wh.LutubeHandler;

/* renamed from: tencent.nh.c */
/* loaded from: classes.dex */
public class LSJUtil {
    /* renamed from: A */
    public static boolean m6765A(EnumC4689a aVar) {
        return aVar == EnumC4689a.LuTubeAv || aVar == EnumC4689a.LuTubeGuoNei;
    }

    /* renamed from: B */
    public static boolean m6764B(int i) {
        return i == EnumC4689a.ManManLu.type || i == EnumC4689a.ManManLu_Novel.type;
    }

    /* renamed from: C */
    public static boolean m6763C() {
        LutubeHandler bVar = LutubeHandler.f23749a;
        return LutubeHandler.f23750b.type == EnumC4689a.NaNaAv.type || LutubeHandler.f23750b.type == EnumC4689a.NaNaGuoNei.type;
    }

    /* renamed from: D */
    public static final String m6762D(String str) {
        C5964j.m2153e(str, UMCommonContent.f4353ap);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(Charsets.f5648a);
            C5964j.m2154d(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            C5964j.m2154d(digest, "messageDigest");
            int i = 0;
            while (i < digest.length) {
                byte b = digest[i];
                i++;
                String hexString = Integer.toHexString(b & 255);
                while (hexString.length() < 2) {
                    hexString = C5964j.m2149i("0", hexString);
                }
                sb.append(hexString);
            }
            String sb2 = sb.toString();
            C5964j.m2154d(sb2, "{\n            // Create MD5 Hash\n            val digest = MessageDigest\n                .getInstance(MD5)\n            digest.update(s.toByteArray())\n            val messageDigest = digest.digest()\n\n            // Create Hex String\n            val hexString = StringBuilder()\n            for (aMessageDigest in messageDigest) {\n                var h = Integer.toHexString(0xFF and aMessageDigest.toInt())\n                while (h.length < 2) h = \"0$h\"\n                hexString.append(h)\n            }\n            hexString.toString()\n        }");
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: E */
    public static /* synthetic */ Single m6761E(PaPa51Api iVar, String str, int i, int i2, String str2, String str3, String str4, String str5, String str6, String str7, int i3, Object obj) {
        String str8;
        String str9;
        String str10 = null;
        if ((i3 & 1) != 0) {
            String str11 = C1514a0.f7514d;
            C5964j.m2154d(str11, "CHANNEL_APK");
            str8 = str11;
        } else {
            str8 = null;
        }
        int i4 = (i3 & 2) != 0 ? 10 : i;
        if ((i3 & 8) != 0) {
            String str12 = C1514a0.f7515e;
            C5964j.m2154d(str12, "PLATFORM");
            str9 = str12;
        } else {
            str9 = null;
        }
        if ((i3 & 256) != 0) {
            str10 = C1514a0.f7516f;
            C5964j.m2154d(str10, "VERSION");
        }
        return iVar.m2189j(str8, i4, i2, str9, str3, str4, str5, str6, str10);
    }

    /* renamed from: F */
    public static /* synthetic */ Single m6760F(ReGouApi nVar, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 2;
        }
        if ((i4 & 8) != 0) {
            i3 = 20;
        }
        return nVar.m5315a(i, str, i2, i3);
    }

    /* renamed from: a */
    public static String m6759a(String str) {
        try {
            String str2 = new String(Base64.decode(str.replace("36aa8bb5b88a03d405bc1fd425d48a9f", ""), 2));
            Matcher matcher = Pattern.compile("(\"http://.)(.*?)(.png+|.gif+|.jpep|.jpg+|.m3u8(\\?(\\w{2}=\\d{1,7}){1}(\\&sign=[\\w]{32})?(\\&\\w{5}=\\d{1,18})*)?)(\")").matcher(str2);
            while (matcher.find()) {
                if (matcher.group(3).equals(".m3u8")) {
                    str2 = str2.replace(matcher.group(), m6741s(matcher.group()));
                } else {
                    str2 = str2.replace(matcher.group(), m6742r(matcher.group()));
                }
            }
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m6758b(IvParameterSpec ivParameterSpec, SecretKeySpec secretKeySpec, String str) {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new String(cipher.doFinal(Base64.decode(str, 2)));
    }

    /* renamed from: c */
    public static byte[] m6757c(String str) {
        return Base64.decode(str, 0);
    }

    /* renamed from: d */
    public static byte[] m6756d(String str) {
        return Base64.decode(str, 0);
    }

    /* renamed from: e */
    public static String m6755e(String str, String str2, String str3) {
        try {
            Charset forName = Charset.forName("UTF-8");
            C5964j.m2154d(forName, "Charset.forName(charsetName)");
            byte[] bytes = str.getBytes(forName);
            C5964j.m2154d(bytes, "(this as java.lang.String).getBytes(charset)");
            Charset forName2 = Charset.forName("UTF-8");
            C5964j.m2154d(forName2, "Charset.forName(charsetName)");
            byte[] bytes2 = str2.getBytes(forName2);
            C5964j.m2154d(bytes2, "(this as java.lang.String).getBytes(charset)");
            return new String(m6750j(bytes, bytes2, str3), Charsets.f5648a);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: f */
    public static String m6754f(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: g */
    public static /* synthetic */ Single m6753g(ReGouApi nVar, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i2 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = 20;
        }
        return nVar.m5307i(i, i2, i3, i4);
    }

    /* renamed from: h */
    public static /* synthetic */ Single m6752h(ReGouApi nVar, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        int i7 = (i6 & 2) != 0 ? 1 : i2;
        int i8 = (i6 & 4) != 0 ? 1 : i3;
        if ((i6 & 16) != 0) {
            i5 = 20;
        }
        return nVar.m5309g(i, i7, i8, i4, i5);
    }

    /* renamed from: i */
    public static /* synthetic */ Single m6751i(MiGuApi iVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11 = null;
        String str12 = (i & 1) != 0 ? "video.gethvideoDetail" : null;
        if ((i & 2) != 0) {
            String str13 = C1561w.f7765b;
            C5964j.m2154d(str13, "VERSION");
            str8 = str13;
        } else {
            str8 = null;
        }
        if ((i & 4) != 0) {
            String q = m6743q(C1561w.f7766c);
            C5964j.m2154d(q, "generateSign(AppConst.MiGuConfig.IEM)");
            str9 = q;
        } else {
            str9 = null;
        }
        String str14 = (i & 8) != 0 ? "android" : null;
        if ((i & 32) != 0) {
            String str15 = C1561w.f7767d;
            C5964j.m2154d(str15, "UID");
            str10 = str15;
        } else {
            str10 = null;
        }
        if ((i & 64) != 0) {
            str11 = C1561w.f7768e;
            C5964j.m2154d(str11, "TOKEN");
        }
        return iVar.m9874b(str12, str8, str9, str14, str5, str10, str11);
    }

    /* renamed from: j */
    public static final byte[] m6750j(byte[] bArr, byte[] bArr2, String str) {
        C5964j.m2153e(bArr, "aes256Key");
        C5964j.m2153e(bArr2, "aes256iv");
        C5964j.m2153e(str, "text");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr2));
        byte[] doFinal = cipher.doFinal(Base64.decode(str, 2));
        C5964j.m2154d(doFinal, "cipher.doFinal(Base64.decode(text, Base64.NO_WRAP))");
        return doFinal;
    }

    /* renamed from: k */
    public static final String m6749k(String str) {
        C5964j.m2153e(str, UMCommonContent.f4353ap);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = str.getBytes(Charsets.f5648a);
            C5964j.m2154d(bytes, "(this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            byte[] digest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            C5964j.m2154d(digest, "messageDigest");
            int i = 0;
            while (i < digest.length) {
                byte b = digest[i];
                i++;
                String hexString = Integer.toHexString(b & 255);
                while (hexString.length() < 2) {
                    hexString = C5964j.m2149i("0", hexString);
                }
                sb.append(hexString);
            }
            String sb2 = sb.toString();
            C5964j.m2154d(sb2, "{\n            // Create MD5 Hash\n            val digest = MessageDigest\n                .getInstance(MD5)\n            digest.update(s.toByteArray())\n            val messageDigest = digest.digest()\n\n            // Create Hex String\n            val hexString = StringBuilder()\n            for (aMessageDigest in messageDigest) {\n                var h = Integer.toHexString(0xFF and aMessageDigest.toInt())\n                while (h.length < 2) h = \"0$h\"\n                hexString.append(h)\n            }\n            hexString.toString()\n        }");
            return sb2;
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* renamed from: l */
    public static String m6748l(String str) {
        if (str == null) {
            return null;
        }
        try {
            String D = m6762D(str);
            if (D.length() < 24) {
                return null;
            }
            String substring = D.substring(8, 24);
            C5964j.m2154d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: m */
    public static String m6747m() {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(UUID.randomUUID().toString().getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "00000000-0000-0000-0000-000000000000";
        }
    }

    /* renamed from: n */
    public static String m6746n() {
        StringBuilder T = outline.m3646T("35");
        outline.m3618k0(Build.BOARD, 10, T);
        outline.m3618k0(Build.BRAND, 10, T);
        outline.m3618k0(Build.CPU_ABI, 10, T);
        outline.m3618k0(Build.DEVICE, 10, T);
        outline.m3618k0(Build.DISPLAY, 10, T);
        outline.m3618k0(Build.HOST, 10, T);
        outline.m3618k0(Build.ID, 10, T);
        outline.m3618k0(Build.MANUFACTURER, 10, T);
        outline.m3618k0(Build.MODEL, 10, T);
        outline.m3618k0(Build.PRODUCT, 10, T);
        outline.m3618k0(Build.TAGS, 10, T);
        outline.m3618k0(Build.TYPE, 10, T);
        T.append(Build.USER.length() % 10);
        String sb = T.toString();
        try {
            String str = Build.SERIAL.toString();
            if (str == null) {
                str = UUID.randomUUID().toString();
            }
            String string = Settings.System.getString(AbstractApplicationC3661k.f15444c.getContentResolver(), "android_id");
            if (string != null && !"223".equals(string)) {
                str = str + string;
            }
            return new UUID(sb.hashCode(), str.hashCode()).toString();
        } catch (Exception unused) {
            String uuid = UUID.randomUUID().toString();
            if (uuid == null) {
                uuid = UUID.randomUUID().toString();
            }
            return new UUID(sb.hashCode(), uuid.hashCode()).toString();
        }
    }

    /* renamed from: o */
    public static String m6745o(String str, String str2) {
        String str3;
        try {
            String substring = m6754f(str).substring(8, 24);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("path", str2);
            jSONObject.put("payload", substring);
            byte[] c = m6757c("OlFXpWEoON2n+EuUuvDOod5lauDh98GLYmCsvBgMwts=");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(c);
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(new BigInteger(1, messageDigest.digest()).toString(16).getBytes(), "AES");
                IvParameterSpec ivParameterSpec = new IvParameterSpec(substring.getBytes("UTF-8"));
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(1, secretKeySpec, ivParameterSpec);
                str3 = Base64.encodeToString(cipher.doFinal(jSONObject.toString().getBytes("UTF-8")), 2);
            } catch (Exception e) {
                e.printStackTrace();
                str3 = null;
            }
            str3.length();
            return str3;
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: p */
    public static Pair<String, String> m6744p() {
        String str;
        String valueOf = String.valueOf(System.currentTimeMillis());
        String substring = valueOf.substring(3, 8);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(substring.getBytes());
            str = new BigInteger(1, messageDigest.digest()).toString(16);
            if (str.length() < 32) {
                str = 0 + str;
            }
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        return new Pair<>(valueOf, str);
    }

    /* renamed from: q */
    public static String m6743q(String str) {
        String str2;
        StringBuilder V = outline.m3644V(str, "|");
        V.append(System.currentTimeMillis() / 1000);
        String sb = V.toString();
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(C1561w.f7770g.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(C1561w.f7769f.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            str2 = new String(Base64.encode(cipher.doFinal(sb.getBytes()), 2));
        } catch (Exception e) {
            e.printStackTrace();
            str2 = null;
        }
        String str3 = "";
        if (str2 != null && !str2.equals(str3)) {
            try {
                str3 = URLEncoder.encode(new String(str2.getBytes(), "UTF-8"), "UTF-8");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return str3.replaceAll("\\+", "!");
    }

    /* renamed from: r */
    public static String m6742r(String str) {
        if (str == null || C1528f0.f7569a == null || str.length() <= 0) {
            return str;
        }
        if ((!str.startsWith("\"http") && !str.startsWith("http")) || C1528f0.f7569a.length() <= 0 || !str.contains("_extend")) {
            return str;
        }
        int indexOf = str.indexOf("/uploads/");
        if (indexOf != -1) {
            try {
            } catch (Exception unused) {
                return str;
            }
        }
        return "\"" + C1528f0.f7569a + str.substring(indexOf, str.length());
    }

    /* renamed from: s */
    public static String m6741s(String str) {
        StringBuilder sb;
        if (str == null || C1528f0.f7570b == null || str.length() <= 0) {
            return str;
        }
        if (!str.startsWith("\"http") || C1528f0.f7570b.length() <= 0) {
            sb = outline.m3646T("\"");
            sb.append(C1528f0.f7570b);
        } else {
            sb = outline.m3646T("\"");
            sb.append(C1528f0.f7570b);
            str = str.substring(str.indexOf("/uploads/"), str.length());
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: t */
    public static String m6740t(String str) {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec("012345543211234569872334".getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(2, generateSecret, new IvParameterSpec("21553620".getBytes()));
        byte[] doFinal = cipher.doFinal(Base64.decode(str.replaceAll("[\\s*\t\n\r]", ""), 0));
        return doFinal == null ? "" : new String(doFinal, "utf-8");
    }

    /* renamed from: u */
    public static String m6739u(String str) {
        SecretKey generateSecret = SecretKeyFactory.getInstance("desede").generateSecret(new DESedeKeySpec("012345543211234569872334".getBytes()));
        Cipher cipher = Cipher.getInstance("desede/CBC/PKCS5Padding");
        cipher.init(1, generateSecret, new IvParameterSpec("21553620".getBytes()));
        return Base64.encodeToString(cipher.doFinal(str.getBytes("utf-8")), 0).replaceAll("[\\s*\t\n\r]", "");
    }

    /* renamed from: v */
    public static boolean m6738v() {
        LutubeHandler bVar = LutubeHandler.f23749a;
        int i = LutubeHandler.f23750b.type;
        return i == EnumC4689a.LuTubeAv.type || i == EnumC4689a.NaNaAv.type || i == EnumC4689a.FuLaoYouMa_AV.type;
    }

    /* renamed from: w */
    public static boolean m6737w() {
        LutubeHandler bVar = LutubeHandler.f23749a;
        return m6736x(LutubeHandler.f23750b);
    }

    /* renamed from: x */
    public static boolean m6736x(EnumC4689a aVar) {
        return aVar == EnumC4689a.FuLaoWuMa_GuoNei || aVar == EnumC4689a.FuLaoYouMa_AV;
    }

    /* renamed from: y */
    public static boolean m6735y() {
        LutubeHandler bVar = LutubeHandler.f23749a;
        return m6765A(LutubeHandler.f23750b);
    }

    /* renamed from: z */
    public static boolean m6734z(int i) {
        return i == EnumC4689a.LuTubeAv.type || i == EnumC4689a.LuTubeGuoNei.type;
    }
}
