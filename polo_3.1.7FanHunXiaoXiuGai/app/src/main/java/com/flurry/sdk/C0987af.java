package com.flurry.sdk;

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

/* renamed from: com.flurry.sdk.af */
/* loaded from: classes.dex */
public final class C0987af {

    /* renamed from: a */
    public String f2199a = "";

    /* renamed from: b */
    public final Set<String> f2200b;

    public C0987af() {
        HashSet hashSet = new HashSet();
        hashSet.add("");
        hashSet.add(null);
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        this.f2200b = Collections.unmodifiableSet(hashSet);
    }

    /* renamed from: a */
    public static void m19885a(String str) {
        Throwable th;
        if (!TextUtils.isEmpty(str)) {
            File fileStreamPath = C1038b.m19815a().getFileStreamPath(".flurryb.");
            if (C1198dy.m19519a(fileStreamPath)) {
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
                        C1150cy.m19608a(6, "DeviceIdProvider", "Error when saving deviceId", th);
                    } finally {
                        C1200dz.m19510a(dataOutputStream);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final String m19884b() {
        String[] list;
        DataInputStream dataInputStream;
        Throwable th;
        File filesDir = C1038b.m19815a().getFilesDir();
        String str = null;
        if (!(filesDir == null || (list = filesDir.list(new FilenameFilter() { // from class: com.flurry.sdk.af.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(".flurryagent.");
            }
        })) == null || list.length == 0)) {
            File fileStreamPath = C1038b.m19815a().getFileStreamPath(list[0]);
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
                            C1150cy.m19608a(6, "DeviceIdProvider", "Error when loading deviceId", th);
                            return str;
                        } finally {
                            C1200dz.m19510a(dataInputStream);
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

    /* renamed from: a */
    public static String m19886a() {
        DataInputStream dataInputStream;
        Throwable th;
        File fileStreamPath = C1038b.m19815a().getFileStreamPath(".flurryb.");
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
                    C1150cy.m19608a(6, "DeviceIdProvider", "Error when loading deviceId", th);
                    return str;
                } finally {
                    C1200dz.m19510a(dataInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
        }
        return str;
    }
}
