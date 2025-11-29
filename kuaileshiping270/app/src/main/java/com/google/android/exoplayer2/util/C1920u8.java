package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.u8 */
/* loaded from: classes6.dex */
public final class C1920u8 {
    public String OooO00o = "";
    public final Set<String> OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.u8$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o implements FilenameFilter {
        public OooO00o(C1920u8 u8Var) {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".flurryagent.");
        }
    }

    public C1920u8() {
        HashSet hashSet = new HashSet();
        hashSet.add("");
        hashSet.add(null);
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        this.OooO0O0 = Collections.unmodifiableSet(hashSet);
    }

    public static String OooO00o() {
        DataInputStream dataInputStream;
        Throwable th;
        File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".flurryb.");
        String str = null;
        if (fileStreamPath == null || !fileStreamPath.exists()) {
            return null;
        }
        try {
            dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
            try {
                if (1 == dataInputStream.readInt()) {
                    str = dataInputStream.readUTF();
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    C1779qa.OooO0Oo(6, "DeviceIdProvider", "Error when loading deviceId", th);
                    return str;
                } finally {
                    C1780qb.OooO0o(dataInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
        }
        return str;
    }

    public static void OooO0O0(String str) {
        Throwable th;
        if (!TextUtils.isEmpty(str)) {
            File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(".flurryb.");
            if (C1744pb.OooO0O0(fileStreamPath)) {
                DataOutputStream dataOutputStream = null;
                try {
                    dataOutputStream = new DataOutputStream(new FileOutputStream(fileStreamPath));
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    dataOutputStream.writeInt(1);
                    dataOutputStream.writeUTF(str);
                } catch (Throwable th3) {
                    th = th3;
                    dataOutputStream = dataOutputStream;
                    try {
                        C1779qa.OooO0Oo(6, "DeviceIdProvider", "Error when saving deviceId", th);
                    } finally {
                        C1780qb.OooO0o(dataOutputStream);
                    }
                }
            }
        }
    }

    public final String OooO0OO() {
        String[] list;
        DataInputStream dataInputStream;
        Throwable th;
        File filesDir = C1742p9.OooO00o().getFilesDir();
        String str = null;
        if (!(filesDir == null || (list = filesDir.list(new OooO00o(this))) == null || list.length == 0)) {
            File fileStreamPath = C1742p9.OooO00o().getFileStreamPath(list[0]);
            if (fileStreamPath != null && fileStreamPath.exists()) {
                try {
                    dataInputStream = new DataInputStream(new FileInputStream(fileStreamPath));
                    try {
                        if (46586 == dataInputStream.readUnsignedShort() && 2 == dataInputStream.readUnsignedShort()) {
                            dataInputStream.readUTF();
                            str = dataInputStream.readUTF();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C1779qa.OooO0Oo(6, "DeviceIdProvider", "Error when loading deviceId", th);
                            return str;
                        } finally {
                            C1780qb.OooO0o(dataInputStream);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    dataInputStream = null;
                }
                return str;
            }
        }
        return null;
    }
}
