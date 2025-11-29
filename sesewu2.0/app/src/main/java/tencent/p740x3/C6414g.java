package tencent.p740x3;

import android.text.TextUtils;
import android.util.Log;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import tencent.p676v1.C5708a;

/* renamed from: tencent.x3.g */
/* loaded from: classes.dex */
public final class C6414g {

    /* renamed from: a */
    public String f24237a = "";

    /* renamed from: b */
    public final Set<String> f24238b;

    /* renamed from: tencent.x3.g$a */
    /* loaded from: classes.dex */
    public class C6415a implements FilenameFilter {
        public C6415a(C6414g gVar) {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".flurryagent.");
        }
    }

    public C6414g() {
        HashSet hashSet = new HashSet();
        hashSet.add("");
        hashSet.add(null);
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        this.f24238b = Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: a */
    public static void m1601a(String str) {
        Throwable th;
        if (!TextUtils.isEmpty(str)) {
            File fileStreamPath = C6431h0.f24264a.getFileStreamPath(".flurryb.");
            if (C6462j2.m1585a(fileStreamPath)) {
                DataOutputStream dataOutputStream = null;
                try {
                    dataOutputStream = new DataOutputStream(new FileOutputStream(fileStreamPath));
                    try {
                        dataOutputStream.writeInt(1);
                        dataOutputStream.writeUTF(str);
                    } catch (Throwable th2) {
                        th = th2;
                        dataOutputStream = dataOutputStream;
                        try {
                            Log.getStackTraceString(th);
                        } finally {
                            C5708a.m2891i(dataOutputStream);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
    }

    /* renamed from: b */
    public final String m1600b() {
        String[] list;
        DataInputStream dataInputStream;
        Throwable th;
        File filesDir = C6431h0.f24264a.getFilesDir();
        String str = null;
        if (!(filesDir == null || (list = filesDir.list(new C6415a(this))) == null || list.length == 0)) {
            File fileStreamPath = C6431h0.f24264a.getFileStreamPath(list[0]);
            if (fileStreamPath != null && fileStreamPath.exists()) {
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream = null;
                }
                try {
                    if (46586 == dataInputStream.readUnsignedShort() && 2 == dataInputStream.readUnsignedShort()) {
                        dataInputStream.readUTF();
                        str = dataInputStream.readUTF();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        Log.getStackTraceString(th);
                        return str;
                    } finally {
                        C5708a.m2891i(dataInputStream);
                    }
                }
                return str;
            }
        }
        return null;
    }
}
