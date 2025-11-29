package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* renamed from: com.google.android.exoplayer2.util.lg */
/* loaded from: classes6.dex */
public final class C1605lg {
    public static boolean OooO00o(C1570kg kgVar) {
        return new File(kgVar.OooO00o, kgVar.OooO0O0).delete();
    }

    public static boolean OooO0O0(C1570kg kgVar, C1570kg kgVar2) {
        FileChannel fileChannel;
        Throwable th;
        Exception e;
        File file;
        FileChannel channel;
        FileChannel fileChannel2 = 0;
        try {
            File file2 = new File(kgVar.OooO00o, kgVar.OooO0O0);
            file = new File(kgVar2.OooO00o, kgVar2.OooO0O0);
            file.getParentFile().mkdirs();
            file.delete();
            channel = new FileInputStream(file2).getChannel();
        } catch (Exception e2) {
            e = e2;
            fileChannel = null;
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
        try {
            fileChannel2 = new FileOutputStream(file).getChannel();
            fileChannel2.transferFrom(channel, 0L, channel.size());
            C1780qb.OooO0o(channel);
            C1780qb.OooO0o(fileChannel2);
            return true;
        } catch (Exception e3) {
            e = e3;
            fileChannel = fileChannel2;
            fileChannel2 = channel;
            try {
                C1779qa.OooO0OO(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                C1780qb.OooO0o(fileChannel2);
                C1780qb.OooO0o(fileChannel);
                return false;
            } catch (Throwable th3) {
                th = th3;
                C1780qb.OooO0o(fileChannel2);
                C1780qb.OooO0o(fileChannel);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileChannel = fileChannel2;
            fileChannel2 = channel;
            C1780qb.OooO0o(fileChannel2);
            C1780qb.OooO0o(fileChannel);
            throw th;
        }
    }

    public static boolean OooO0OO(File file, File file2) {
        Throwable th;
        FileChannel fileChannel;
        Exception e;
        FileChannel channel;
        FileChannel fileChannel2 = 0;
        try {
            file2.getParentFile().mkdirs();
            file2.delete();
            file2.createNewFile();
            channel = new FileInputStream(file).getChannel();
        } catch (Exception e2) {
            e = e2;
            fileChannel = null;
        } catch (Throwable th2) {
            th = th2;
            fileChannel = null;
        }
        try {
            fileChannel2 = new FileOutputStream(file2).getChannel();
            fileChannel2.transferFrom(channel, 0L, channel.size());
            C1780qb.OooO0o(channel);
            C1780qb.OooO0o(fileChannel2);
            return true;
        } catch (Exception e3) {
            e = e3;
            fileChannel = fileChannel2;
            fileChannel2 = channel;
            try {
                C1779qa.OooO0OO(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                C1780qb.OooO0o(fileChannel2);
                C1780qb.OooO0o(fileChannel);
                return false;
            } catch (Throwable th3) {
                th = th3;
                C1780qb.OooO0o(fileChannel2);
                C1780qb.OooO0o(fileChannel);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            fileChannel = fileChannel2;
            fileChannel2 = channel;
            C1780qb.OooO0o(fileChannel2);
            C1780qb.OooO0o(fileChannel);
            throw th;
        }
    }

    public static boolean OooO0Oo(C1570kg kgVar, C1570kg kgVar2) {
        FileChannel fileChannel;
        Throwable th;
        FileChannel fileChannel2;
        FileChannel fileChannel3 = 0;
        try {
            File file = new File(kgVar.OooO00o, kgVar.OooO0O0);
            FileChannel channel = new FileInputStream(new File(kgVar2.OooO00o, kgVar2.OooO0O0)).getChannel();
            try {
                fileChannel3 = new FileOutputStream(file, true).getChannel();
                fileChannel3.transferFrom(channel, fileChannel3.size(), channel.size());
                C1780qb.OooO0o(channel);
                C1780qb.OooO0o(fileChannel3);
                return true;
            } catch (Exception unused) {
                fileChannel = fileChannel3;
                fileChannel3 = channel;
                C1780qb.OooO0o(fileChannel3);
                C1780qb.OooO0o(fileChannel);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileChannel2 = fileChannel3;
                fileChannel3 = channel;
                C1780qb.OooO0o(fileChannel3);
                C1780qb.OooO0o(fileChannel2);
                throw th;
            }
        } catch (Exception unused2) {
            fileChannel = null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel2 = null;
        }
    }
}
