package b.c.a.g;

import android.os.Environment;
import com.junge.algorithmAide.bean.HookData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static String f2648a = Environment.getExternalStorageDirectory().toString() + "/algorithmAide/config";

    public static boolean a(String str, String str2, boolean z) {
        String str3;
        String str4 = f2648a + "/" + str + ".ini";
        if (!new File(f2648a).exists()) {
            new File(f2648a).mkdirs();
        }
        if (!new File(str4).exists()) {
            try {
                new File(str4).createNewFile();
            } catch (Exception unused) {
            }
        }
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(str4));
            str3 = properties.getProperty(str2, "");
        } catch (Exception e2) {
            e2.printStackTrace();
            str3 = "";
        }
        if (str3.equals("")) {
            return z;
        }
        try {
            return Boolean.parseBoolean(str3);
        } catch (Exception unused2) {
            return z;
        }
    }

    public static ArrayList<HookData> b(String str) {
        File file = new File(f2648a + "/" + str + ".bin");
        ArrayList<HookData> arrayList = new ArrayList<>();
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file));
            while (true) {
                HookData hookData = (HookData) objectInputStream.readObject();
                if (hookData == null) {
                    break;
                }
                arrayList.add(hookData);
            }
            objectInputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    public static void c(String str, List<HookData> list) {
        String str2 = f2648a + "/" + str + ".bin";
        if (!new File(f2648a).exists()) {
            new File(f2648a).mkdir();
        }
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(str2)));
            for (int i = 0; i < list.size(); i++) {
                objectOutputStream.writeObject(list.get(i));
            }
            objectOutputStream.writeObject(null);
            objectOutputStream.close();
        } catch (Exception unused) {
        }
    }

    public static boolean d(String str, String str2, boolean z) {
        String bool = Boolean.toString(z);
        String str3 = f2648a + "/" + str + ".ini";
        if (!new File(f2648a).exists()) {
            new File(f2648a).mkdirs();
        }
        if (!new File(str3).exists()) {
            try {
                new File(str3).createNewFile();
            } catch (Exception unused) {
            }
        }
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream(str3));
            properties.setProperty(str2, bool);
            properties.store(new FileOutputStream(str3, false), "");
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
