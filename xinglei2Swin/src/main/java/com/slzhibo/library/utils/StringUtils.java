package com.slzhibo.library.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.widget.TextView;
import com.seven.movie.common.utils.IOUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;
import org.apache.commons.cli.HelpFormatter;

public class StringUtils {
    private static final String COMMA_STR = ",";
    private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static java.lang.String compress(java.lang.String r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.StringUtils.compress(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r3);
        if (r0 == 0) goto L_0x0007;
        return r3;
        r0 = 0;
        r1 = new java.io.ByteArrayOutputStream;
        r1.<init>();
        r2 = new java.util.zip.GZIPOutputStream;
        r2.<init>(r1);
        r0 = r3.getBytes();
        r2.write(r0);
        r2.close();
        r0 = "ISO-8859-1";
        r3 = r1.toString(r0);
        r2.close();
        r1.close();
        return r3;
        r3 = move-exception;
        goto L_0x0035;
        goto L_0x0042;
    L_0x002d:
        r3 = move-exception;
        r2 = r0;
        goto L_0x0035;
    L_0x0030:
        r2 = r0;
        goto L_0x0042;
    L_0x0032:
        r3 = move-exception;
        r1 = r0;
        r2 = r1;
        if (r2 == 0) goto L_0x003a;
        r2.close();
        if (r1 == 0) goto L_0x003f;
        r1.close();
        throw r3;
    L_0x0040:
        r1 = r0;
        r2 = r1;
        if (r2 == 0) goto L_0x0047;
        r2.close();
        if (r1 == 0) goto L_0x004c;
        r1.close();
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.compress(java.lang.String):java.lang.String");
    }

    public static java.lang.String uncompress(java.lang.String r1) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.slzhibo.library.utils.StringUtils.uncompress(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r6);
        if (r0 == 0) goto L_0x0007;
        return r6;
        r0 = 0;
        r1 = new java.io.ByteArrayOutputStream;
        r1.<init>();
        r2 = new java.io.ByteArrayInputStream;
        r3 = java.nio.charset.StandardCharsets.ISO_8859_1;
        r3 = r6.getBytes(r3);
        r2.<init>(r3);
        r3 = new java.util.zip.GZIPInputStream;
        r3.<init>(r2);
        r0 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        r0 = new byte[r0];
        r4 = r3.read(r0);
        if (r4 < 0) goto L_0x002c;
        r5 = 0;
        r1.write(r0, r5, r4);
        goto L_0x0021;
        r6 = r1.toString();
        r1.close();
        r3.close();
        r2.close();
        return r6;
        r6 = move-exception;
        r0 = r3;
        goto L_0x004b;
        r0 = r3;
        goto L_0x005d;
        r6 = move-exception;
        goto L_0x004b;
        goto L_0x005d;
    L_0x0043:
        r6 = move-exception;
        r2 = r0;
        goto L_0x004b;
    L_0x0046:
        r2 = r0;
        goto L_0x005d;
    L_0x0048:
        r6 = move-exception;
        r1 = r0;
        r2 = r1;
        if (r1 == 0) goto L_0x0050;
        r1.close();
        if (r0 == 0) goto L_0x0055;
        r0.close();
        if (r2 == 0) goto L_0x005a;
        r2.close();
        throw r6;
    L_0x005b:
        r1 = r0;
        r2 = r1;
        if (r1 == 0) goto L_0x0062;
        r1.close();
        if (r0 == 0) goto L_0x0067;
        r0.close();
        if (r2 == 0) goto L_0x006c;
        r2.close();
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.uncompress(java.lang.String):java.lang.String");
    }

    private StringUtils() {
    }

    public static String getRandomString(int i) {
        Random random = new Random(System.currentTimeMillis());
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuilder.append("abcdefghijklmnopkrstuvwxyzABCDEFGHIGKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuilder.toString();
    }

    public static String makeGUID() {
        return UUID.randomUUID().toString();
    }

    public static String getUUID() {
        return UUID.randomUUID().toString().replaceAll(HelpFormatter.DEFAULT_OPT_PREFIX, "");
    }

    public static String[] split(String str, String str2) {
        int i = 0;
        if (!(str == null || str2 == null)) {
            String str3 = "";
            if (!str.trim().equals(str3)) {
                if (!str2.trim().equals(str3)) {
                    ArrayList arrayList = new ArrayList();
                    int length = str2.length();
                    while (i < str.length()) {
                        int indexOf = str.indexOf(str2, i);
                        if (indexOf < 0) {
                            arrayList.add(str.substring(i));
                            break;
                        }
                        arrayList.add(str.substring(i, indexOf));
                        i = indexOf + length;
                    }
                    if (i == str.length()) {
                        arrayList.add(str3);
                    }
                    str = new String[arrayList.size()];
                    arrayList.toArray(str);
                    return str;
                }
            }
        }
        return new String[]{str};
    }

    public static String modifyUrl(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == IOUtils.DIR_SEPARATOR_WINDOWS) {
                charAt = IOUtils.DIR_SEPARATOR_UNIX;
            }
            if (!(charAt > 'Ā' || charAt == ' ' || charAt == '[' || charAt == ']' || charAt == '.' || charAt == '(')) {
                if (charAt != ')') {
                    stringBuilder.append(charAt);
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("");
            stringBuilder2.append(charAt);
            stringBuilder.append(UrlEncoderUtils.encode(stringBuilder2.toString(), "UTF-8"));
        }
        return stringBuilder.toString();
    }

    public static String errEncode(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!Pattern.compile("[\\u4e00-\\u9fa5\\u0800-\\u4e00]+").matcher(str).find()) {
            try {
                str = new String(str.getBytes(StandardCharsets.ISO_8859_1), "GBK");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return str;
    }

    public static boolean isErrCode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Pattern.compile("[\\u4e00-\\u9fa5]+").matcher(str).find() ^ 1;
    }

    public static String add0IfLgTen(int i) {
        String str = ".";
        if (i <= 0 || i >= 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append(str);
            return stringBuilder.toString();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("0");
        stringBuilder.append(i);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    @SuppressLint({"DefaultLocale"})
    public static String getSizeText(long j) {
        if (j <= 0) {
            return "0.0M";
        }
        if (j < 102400) {
            return "0.1M";
        }
        j = (((float) j) / 1149239296) / 1149239296;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.format("%.1f", new Object[]{Float.valueOf(j)}));
        stringBuilder.append("M");
        return stringBuilder.toString();
    }

    public static String getSizeText(Context context, long j) {
        return j < 0 ? "" : Formatter.formatFileSize(context, j);
    }

    public static String spiltImageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str = str.toLowerCase();
        int lastIndexOf = str.lastIndexOf("filename");
        if (lastIndexOf == -1) {
            lastIndexOf = str.lastIndexOf("/");
            if (lastIndexOf == -1) {
                return null;
            }
            lastIndexOf++;
        } else {
            lastIndexOf += 9;
        }
        int indexOf = str.indexOf(".jpg", lastIndexOf);
        if (indexOf == -1) {
            indexOf = str.indexOf(".png", lastIndexOf);
            if (indexOf == -1) {
                return null;
            }
        }
        return str.substring(lastIndexOf, indexOf + 4);
    }

    public static String hashImageName(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                str = str.toLowerCase();
                str2 = str2.toLowerCase();
                int indexOf = str.indexOf(".jpg");
                if (indexOf == -1) {
                    indexOf = str.indexOf(".png");
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str.substring(indexOf));
                return stringBuilder.toString();
            }
        }
        return null;
    }

    public static String getExceptionString(Exception exception) {
        Writer stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString().replace(IOUtils.LINE_SEPARATOR_UNIX, "<br />");
    }

    public static String imeiToBigInteger(String str) {
        BigInteger bigInteger = new BigInteger("0");
        try {
            BigInteger bigInteger2 = new BigInteger("16");
            str = MD5Utils.getMd5(str);
            int length = str.length();
            for (int i = 0; i < length; i++) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(str.charAt(i));
                bigInteger = bigInteger.add(new BigInteger(stringBuilder.toString(), 16).multiply(bigInteger2.pow((length - 1) - i)));
            }
            return bigInteger.toString();
        } catch (String str2) {
            str2.printStackTrace();
            return bigInteger.toString();
        }
    }

    public static BigInteger imeiTolong(String str) {
        BigInteger bigInteger = new BigInteger("0");
        try {
            BigInteger bigInteger2 = new BigInteger("16");
            str = MD5Utils.getMd5(str);
            int length = str.length();
            for (int i = 0; i < length; i++) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(str.charAt(i));
                bigInteger = bigInteger.add(new BigInteger(stringBuilder.toString(), 16).multiply(bigInteger2.pow((length - 1) - i)));
            }
            return bigInteger;
        } catch (String str2) {
            str2.printStackTrace();
            return bigInteger;
        }
    }

    public static int countWords(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return str.getBytes("GBK").length;
        } catch (String str2) {
            str2.printStackTrace();
            return 0;
        }
    }

    public static boolean versionOver(java.lang.String r6, java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r6);
        r1 = 0;
        if (r0 != 0) goto L_0x0053;
    L_0x0007:
        r0 = android.text.TextUtils.isEmpty(r7);
        if (r0 == 0) goto L_0x000e;
    L_0x000d:
        goto L_0x0053;
    L_0x000e:
        r0 = "v";
        r2 = r6.startsWith(r0);
        r3 = 1;
        if (r2 == 0) goto L_0x001b;
    L_0x0017:
        r6 = r6.substring(r3);
    L_0x001b:
        r0 = r7.startsWith(r0);
        if (r0 == 0) goto L_0x0025;
    L_0x0021:
        r7 = r7.substring(r3);
    L_0x0025:
        r0 = "\\.";
        r6 = r6.split(r0);
        r7 = r7.split(r0);
        r0 = r6.length;
        r2 = r7.length;
        if (r0 >= r2) goto L_0x0034;
    L_0x0033:
        goto L_0x0035;
    L_0x0034:
        r0 = r7.length;
    L_0x0035:
        r2 = 0;
    L_0x0036:
        if (r2 >= r0) goto L_0x004e;
    L_0x0038:
        r4 = r6[r2];	 Catch:{ NumberFormatException -> 0x004d }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ NumberFormatException -> 0x004d }
        r5 = r7[r2];	 Catch:{ NumberFormatException -> 0x004d }
        r5 = java.lang.Integer.parseInt(r5);	 Catch:{ NumberFormatException -> 0x004d }
        if (r4 >= r5) goto L_0x0047;
    L_0x0046:
        return r1;
    L_0x0047:
        if (r4 <= r5) goto L_0x004a;
    L_0x0049:
        return r3;
    L_0x004a:
        r2 = r2 + 1;
        goto L_0x0036;
    L_0x004d:
        return r1;
    L_0x004e:
        r6 = r6.length;
        r7 = r7.length;
        if (r6 < r7) goto L_0x0053;
    L_0x0052:
        r1 = 1;
    L_0x0053:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.versionOver(java.lang.String, java.lang.String):boolean");
    }

    public static String formatTime(DateFormat dateFormat, long j) {
        if (String.valueOf(j).length() < 13) {
            j *= 1000;
        }
        return dateFormat.format(new Date(j));
    }

    public static ArrayList<String> splitString(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str = split(str, str2);
        if (str != null) {
            if (str.length != null) {
                str2 = new ArrayList();
                Collections.addAll(str2, str);
                return str2;
            }
        }
        return null;
    }

    public static String mergeString(List<String> list, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            stringBuilder.append((String) list.get(i));
            if (i < size - 1) {
                stringBuilder.append(str);
            }
        }
        return stringBuilder.toString();
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder stringBuilder = new StringBuilder();
        for (byte b : bArr) {
            String toHexString = Integer.toHexString(b & 255);
            if (toHexString.length() == 1) {
                stringBuilder.append('0');
            }
            stringBuilder.append(toHexString);
        }
        return stringBuilder.toString();
    }

    public static boolean isEmpty(CharSequence charSequence) {
        if (charSequence != null) {
            if (charSequence.length() != null) {
                return null;
            }
        }
        return true;
    }

    public static String formatFilePath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        CharSequence charSequence = "";
        return str.replace("\\", charSequence).replace("/", charSequence).replace("*", charSequence).replace("?", charSequence).replace(":", charSequence).replace("\"", charSequence).replace("<", charSequence).replace(">", charSequence).replace("|", charSequence);
    }

    public static String hashKeyForDisk(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String md5 = MD5Utils.getMd5(str);
        if (md5 == null) {
            md5 = String.valueOf(str.hashCode());
        }
        return md5;
    }

    public static String getFoldStringByLength(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            if (i != 0) {
                if (i >= str.length()) {
                    return str;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str.substring(0, i));
                stringBuilder.append("…");
                return stringBuilder.toString();
            }
        }
        return "";
    }

    public static double getLength(String str) {
        double d = 0.0d;
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        int i = 0;
        while (i < str.length()) {
            int i2 = i + 1;
            d += str.substring(i, i2).matches("[一-龥]") ? 2.0d : 1.0d;
            i = i2;
        }
        return Math.ceil(d);
    }

    public static String substring(String str, int i, int i2) {
        int i3 = i;
        int i4 = 0;
        while (i3 < str.length()) {
            int i5 = i3 + 1;
            i4 = str.substring(i3, i5).matches("[一-龥]") ? i4 + 2 : i4 + 1;
            if (i4 == i2) {
                return str.substring(i, i5);
            }
            if (i4 > i2) {
                return str.substring(i, i3);
            }
            i3 = i5;
        }
        return str;
    }

    public static String substring(String str, int i, boolean z) {
        i = substring(str, (int) false, i);
        if (i.equals(str)) {
            return str;
        }
        str = new StringBuilder();
        str.append(i);
        str.append("...");
        return str.toString();
    }

    public static String formatStrLen(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() <= i) {
            return str;
        }
        str = str.substring(0, i);
        i = new StringBuilder();
        i.append(str);
        i.append("...");
        return i.toString();
    }

    public static void modifyTextViewDrawable(TextView textView, Drawable drawable, int i) {
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        if (i == 0) {
            textView.setCompoundDrawables(drawable, null, null, null);
        } else if (i == 1) {
            textView.setCompoundDrawables(null, drawable, null, null);
        } else if (i == 2) {
            textView.setCompoundDrawables(null, null, drawable, null);
        } else {
            textView.setCompoundDrawables(null, null, null, drawable);
        }
    }

    public static String formatPhoneRemoveSpaces(String str) {
        String str2 = "";
        return str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, str2).replaceAll(HelpFormatter.DEFAULT_OPT_PREFIX, str2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getFileMD5(java.io.File r12) {
        /*
        r0 = 16;
        r1 = 0;
        r0 = new char[r0];	 Catch:{ Exception -> 0x00b2 }
        r2 = 48;
        r3 = 0;
        r0[r3] = r2;	 Catch:{ Exception -> 0x00b2 }
        r2 = 49;
        r4 = 1;
        r0[r4] = r2;	 Catch:{ Exception -> 0x00b2 }
        r2 = 50;
        r4 = 2;
        r0[r4] = r2;	 Catch:{ Exception -> 0x00b2 }
        r2 = 3;
        r5 = 51;
        r0[r2] = r5;	 Catch:{ Exception -> 0x00b2 }
        r2 = 52;
        r5 = 4;
        r0[r5] = r2;	 Catch:{ Exception -> 0x00b2 }
        r2 = 5;
        r6 = 53;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 6;
        r6 = 54;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 7;
        r6 = 55;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 8;
        r6 = 56;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 9;
        r6 = 57;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 10;
        r6 = 97;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 11;
        r6 = 98;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 12;
        r6 = 99;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 13;
        r6 = 100;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 14;
        r6 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        r0[r2] = r6;	 Catch:{ Exception -> 0x00b2 }
        r2 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        r6 = 15;
        r0[r6] = r2;	 Catch:{ Exception -> 0x00b2 }
        r2 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x00b2 }
        r2.<init>(r12);	 Catch:{ Exception -> 0x00b2 }
        r6 = r2.getChannel();	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r7 = java.nio.channels.FileChannel.MapMode.READ_ONLY;	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r8 = 0;
        r10 = r12.length();	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r12 = r6.map(r7, r8, r10);	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r6 = "MD5";
        r6 = java.security.MessageDigest.getInstance(r6);	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r6.update(r12);	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r12 = r6.digest();	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r6 = r12.length;	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r7 = new java.lang.StringBuffer;	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r6 = r6 * 2;
        r7.<init>(r6);	 Catch:{ Exception -> 0x00ac, all -> 0x00a9 }
        r1 = r12.length;	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
    L_0x0088:
        if (r3 >= r1) goto L_0x009e;
    L_0x008a:
        r4 = r12[r3];	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
        r6 = r4 & 240;
        r6 = r6 >> r5;
        r6 = r0[r6];	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
        r4 = r4 & 15;
        r4 = r0[r4];	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
        r7.append(r6);	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
        r7.append(r4);	 Catch:{ Exception -> 0x00a7, all -> 0x00a9 }
        r3 = r3 + 1;
        goto L_0x0088;
    L_0x009e:
        r2.close();	 Catch:{ Exception -> 0x00a2 }
        goto L_0x00bc;
    L_0x00a2:
        r12 = move-exception;
        r12.printStackTrace();
        goto L_0x00bc;
    L_0x00a7:
        r12 = move-exception;
        goto L_0x00ae;
    L_0x00a9:
        r12 = move-exception;
        r1 = r2;
        goto L_0x00c6;
    L_0x00ac:
        r12 = move-exception;
        r7 = r1;
    L_0x00ae:
        r1 = r2;
        goto L_0x00b4;
    L_0x00b0:
        r12 = move-exception;
        goto L_0x00c6;
    L_0x00b2:
        r12 = move-exception;
        r7 = r1;
    L_0x00b4:
        r12.printStackTrace();	 Catch:{ all -> 0x00b0 }
        if (r1 == 0) goto L_0x00bc;
    L_0x00b9:
        r1.close();	 Catch:{ Exception -> 0x00a2 }
    L_0x00bc:
        if (r7 == 0) goto L_0x00c3;
    L_0x00be:
        r12 = r7.toString();
        goto L_0x00c5;
    L_0x00c3:
        r12 = "";
    L_0x00c5:
        return r12;
    L_0x00c6:
        if (r1 == 0) goto L_0x00d0;
    L_0x00c8:
        r1.close();	 Catch:{ Exception -> 0x00cc }
        goto L_0x00d0;
    L_0x00cc:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x00d0:
        goto L_0x00d2;
    L_0x00d1:
        throw r12;
    L_0x00d2:
        goto L_0x00d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.getFileMD5(java.io.File):java.lang.String");
    }

    public static byte[] toByteArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str = str.toLowerCase();
        byte[] bArr = new byte[(str.length() / 2)];
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((((byte) (Character.digit(str.charAt(i), 16) & 255)) << 4) | ((byte) (Character.digit(str.charAt(i + 1), 16) & 255)));
            i += 2;
        }
        return bArr;
    }

    public static String toHexString(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length >= 1) {
                StringBuilder stringBuilder = new StringBuilder();
                for (int i = 0; i < bArr.length; i++) {
                    if ((bArr[i] & 255) < 16) {
                        stringBuilder.append("0");
                    }
                    stringBuilder.append(Integer.toHexString(bArr[i] & 255));
                }
                return stringBuilder.toString().toLowerCase();
            }
        }
        return "";
    }

    public static String bytes2HexString(byte[] bArr) {
        String str = "";
        if (bArr == null) {
            return str;
        }
        int length = bArr.length;
        if (length <= 0) {
            return str;
        }
        char[] cArr = new char[(length << 1)];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    public static byte[] hexString2Bytes(String str) {
        if (isSpace(str)) {
            return null;
        }
        int length = str.length();
        if (length % 2 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(str);
            str = stringBuilder.toString();
            length++;
        }
        str = str.toUpperCase().toCharArray();
        byte[] bArr = new byte[(length >> 1)];
        for (int i = 0; i < length; i += 2) {
            bArr[i >> 1] = (byte) ((hex2Dec(str[i]) << 4) | hex2Dec(str[i + 1]));
        }
        return bArr;
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static int hex2Dec(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return (c - 'A') + 10;
        }
        throw new IllegalArgumentException();
    }

    public static android.text.SpannableString getHighLightText(android.content.Context r4, java.lang.String r5, java.lang.String r6, @androidx.annotation.ColorRes int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new android.text.SpannableString;
        r0.<init>(r5);
        r6 = java.util.regex.Pattern.compile(r6);	 Catch:{ Exception -> 0x002a }
        r5 = r6.matcher(r5);	 Catch:{ Exception -> 0x002a }
    L_0x000d:
        r6 = r5.find();	 Catch:{ Exception -> 0x002a }
        if (r6 == 0) goto L_0x002a;	 Catch:{ Exception -> 0x002a }
    L_0x0013:
        r6 = new android.text.style.ForegroundColorSpan;	 Catch:{ Exception -> 0x002a }
        r1 = androidx.core.content.ContextCompat.getColor(r4, r7);	 Catch:{ Exception -> 0x002a }
        r6.<init>(r1);	 Catch:{ Exception -> 0x002a }
        r1 = r5.start();	 Catch:{ Exception -> 0x002a }
        r2 = r5.end();	 Catch:{ Exception -> 0x002a }
        r3 = 33;	 Catch:{ Exception -> 0x002a }
        r0.setSpan(r6, r1, r2, r3);	 Catch:{ Exception -> 0x002a }
        goto L_0x000d;
    L_0x002a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.getHighLightText(android.content.Context, java.lang.String, java.lang.String, int):android.text.SpannableString");
    }

    public static android.text.SpannableString getHighLightTextOfStarLength(android.content.Context r1, java.lang.String r2, java.lang.String r3, @androidx.annotation.ColorRes int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new android.text.SpannableString;
        r0.<init>(r2);
        r2 = new android.text.style.ForegroundColorSpan;	 Catch:{ Exception -> 0x0018 }
        r1 = androidx.core.content.ContextCompat.getColor(r1, r4);	 Catch:{ Exception -> 0x0018 }
        r2.<init>(r1);	 Catch:{ Exception -> 0x0018 }
        r1 = 0;	 Catch:{ Exception -> 0x0018 }
        r3 = r3.length();	 Catch:{ Exception -> 0x0018 }
        r4 = 33;	 Catch:{ Exception -> 0x0018 }
        r0.setSpan(r2, r1, r3, r4);	 Catch:{ Exception -> 0x0018 }
    L_0x0018:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.StringUtils.getHighLightTextOfStarLength(android.content.Context, java.lang.String, java.lang.String, int):android.text.SpannableString");
    }

    public static String getCommaSpliceStrByList(List<String> list) {
        String str = "";
        if (list == null) {
            return str;
        }
        if (list.isEmpty()) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String append : list) {
            stringBuilder.append(append);
            stringBuilder.append(COMMA_STR);
        }
        return stringBuilder.length() == null ? str : stringBuilder.substring(null, stringBuilder.length() - 1);
    }

    public static List<String> getListByCommaSplit(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<String> arrayList = new ArrayList();
        Object obj = COMMA_STR;
        if (str.contains(obj)) {
            for (Object add : TextUtils.split(str, obj)) {
                arrayList.add(add);
            }
        } else {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static List<Integer> getListByCommaSplitToInteger(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<Integer> arrayList = new ArrayList();
        Object obj = COMMA_STR;
        if (str.contains(obj)) {
            for (String num : TextUtils.split(str, obj)) {
                arrayList.add(new Integer(num));
            }
        } else {
            arrayList.add(new Integer(str));
        }
        return arrayList;
    }
}
