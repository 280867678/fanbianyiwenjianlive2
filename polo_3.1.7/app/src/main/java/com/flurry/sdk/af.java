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

/* loaded from: classes.dex */
public final class af {

    /* renamed from: a  reason: collision with root package name */
    public String f1440a = "";

    /* renamed from: b  reason: collision with root package name */
    public final Set<String> f1441b;

    public af() {
        HashSet hashSet = new HashSet();
        hashSet.add("");
        hashSet.add(null);
        hashSet.add("null");
        hashSet.add("9774d56d682e549c");
        hashSet.add("dead00beef");
        this.f1441b = Collections.unmodifiableSet(hashSet);
    }

    public static void a(String str) {
        Throwable th;
        if (!TextUtils.isEmpty(str)) {
            File fileStreamPath = b.a().getFileStreamPath(".flurryb.");
            if (dy.a(fileStreamPath)) {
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
                        cy.a(6, "DeviceIdProvider", "Error when saving deviceId", th);
                    } finally {
                        dz.a(dataOutputStream);
                    }
                }
            }
        }
    }

    public final String b() {
        String[] list;
        DataInputStream dataInputStream;
        Throwable th;
        File filesDir = b.a().getFilesDir();
        String str = null;
        if (!(filesDir == null || (list = filesDir.list(new FilenameFilter() { // from class: com.flurry.sdk.af.1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(".flurryagent.");
            }
        })) == null || list.length == 0)) {
            File fileStreamPath = b.a().getFileStreamPath(list[0]);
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
                            cy.a(6, "DeviceIdProvider", "Error when loading deviceId", th);
                            return str;
                        } finally {
                            dz.a(dataInputStream);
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

    public static String a() {
        DataInputStream dataInputStream;
        Throwable th;
        File fileStreamPath = b.a().getFileStreamPath(".flurryb.");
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
                    cy.a(6, "DeviceIdProvider", "Error when loading deviceId", th);
                    return str;
                } finally {
                    dz.a(dataInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            dataInputStream = null;
        }
        return str;
    }
}
