package e.f.a.d;

import android.content.Context;
import android.os.Environment;
import android.telephony.TelephonyManager;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.UUID;

/* compiled from: SystemUtil.java */
/* loaded from: classes.dex */
public class j0 {
    public static String a(Context context) {
        String e2 = e(context);
        StringBuilder sb = new StringBuilder();
        if (e2 != null && !"".equals(e2)) {
            return e2;
        }
        try {
            sb.append(c(context));
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            sb.append(d(context).replace(":", ""));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        if (sb.length() <= 0) {
            sb.append(UUID.randomUUID().toString().replace("-", ""));
            sb.append(System.currentTimeMillis());
        }
        String a2 = a(sb.toString(), false);
        if (sb.length() > 0) {
            a(a2, context);
        }
        return a2;
    }

    public static File b(Context context) throws IOException {
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(Environment.getExternalStorageDirectory(), "cache/device");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, ".info");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        }
        File file3 = new File(context.getFilesDir(), "cache/device");
        if (!file3.exists()) {
            file3.mkdirs();
        }
        File file4 = new File(file3, ".info");
        if (file4.exists()) {
            return file4;
        }
        file4.createNewFile();
        return file4;
    }

    public static String c(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
    }

    public static String d(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                return "";
            }
            byte[] hardwareAddress = byName.getHardwareAddress();
            int length = hardwareAddress.length;
            for (int i2 = 0; i2 < length; i2++) {
                sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i2])));
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (SocketException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String e(Context context) {
        try {
            File b2 = b(context);
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(b2), StandardCharsets.UTF_8));
            while (true) {
                int read = bufferedReader.read();
                if (read > -1) {
                    sb.append((char) read);
                } else {
                    bufferedReader.close();
                    return sb.toString();
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static void a(String str, Context context) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b(context)), StandardCharsets.UTF_8);
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static String a(String str, boolean z) {
        try {
            return a(MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes()), z);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static String a(byte[] bArr, boolean z) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = bArr[i2];
            if (i3 < 0) {
                i3 += 256;
            }
            if (i3 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i3));
        }
        if (z) {
            return sb.toString().toUpperCase();
        }
        return sb.toString().toLowerCase();
    }
}
