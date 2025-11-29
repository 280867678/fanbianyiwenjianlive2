package e.n.a;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: EncryptManager.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    public static volatile a f11461b;

    /* renamed from: a  reason: collision with root package name */
    public boolean f11462a;

    public a() {
        try {
            Cipher.getInstance("AES/CFB/NoPadding");
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
        } catch (NoSuchPaddingException e3) {
            e3.printStackTrace();
        }
    }

    public static a b() {
        if (f11461b == null) {
            synchronized (a.class) {
                if (f11461b == null) {
                    f11461b = new a();
                }
            }
        }
        return f11461b;
    }

    public boolean a() {
        return this.f11462a;
    }

    public static boolean a(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options.outMimeType == null;
    }

    public static byte[] a(String str, byte[] bArr) {
        try {
            byte[] a2 = e.n.a.j.a.a(new String(bArr));
            if (a2 != null && a2.length > 0) {
                byte[] copyOfRange = Arrays.copyOfRange(a2, 0, 16);
                byte[] copyOfRange2 = Arrays.copyOfRange(a2, 16, a2.length);
                byte[][] a3 = e.n.a.j.a.a(32, 16, null, str.getBytes("UTF-8"), 0);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
                SecretKeySpec secretKeySpec = new SecretKeySpec(a3[0], LitePalSupport.AES);
                Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
                instance.init(2, secretKeySpec, ivParameterSpec);
                return instance.doFinal(copyOfRange2);
            }
            Log.e("TAG", "----encrypt_data--->");
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public String a(File file) throws IOException {
        String absolutePath = file.getParentFile().getAbsolutePath();
        String name = file.getName();
        String substring = name.substring(name.lastIndexOf(InstructionFileId.DOT) + 1);
        String str = absolutePath + "/" + (name.substring(0, name.lastIndexOf(46)) + "_temp." + substring);
        FileInputStream fileInputStream = new FileInputStream(file.getAbsoluteFile());
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byte[] a2 = a("e79465cfbbimgkcusimcuekd3b066a6e", byteArrayOutputStream.toByteArray());
        if (a2 == null) {
            return null;
        }
        fileOutputStream.write(a2);
        fileOutputStream.flush();
        fileOutputStream.close();
        file.delete();
        return str;
    }
}
