package com.flurry.sdk;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* renamed from: com.flurry.sdk.jt */
/* loaded from: classes.dex */
public final class C1400jt {
    /* renamed from: a */
    public static boolean m19315a(C1399js jsVar) {
        return new File(jsVar.f3156a, jsVar.f3157b).delete();
    }

    /* renamed from: b */
    public static boolean m19312b(C1399js jsVar, C1399js jsVar2) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        Throwable th;
        FileChannel fileChannel3 = null;
        try {
            File file = new File(jsVar.f3156a, jsVar.f3157b);
            fileChannel = new FileInputStream(new File(jsVar2.f3156a, jsVar2.f3157b)).getChannel();
            try {
                fileChannel2 = new FileOutputStream(file, true).getChannel();
                try {
                    fileChannel2.transferFrom(fileChannel, fileChannel2.size(), fileChannel.size());
                    C1200dz.m19510a(fileChannel);
                    C1200dz.m19510a(fileChannel2);
                    return true;
                } catch (Exception unused) {
                    fileChannel3 = fileChannel2;
                    C1200dz.m19510a(fileChannel);
                    C1200dz.m19510a(fileChannel3);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel3 = fileChannel;
                    C1200dz.m19510a(fileChannel3);
                    C1200dz.m19510a(fileChannel2);
                    throw th;
                }
            } catch (Exception unused2) {
            } catch (Throwable th3) {
                th = th3;
                fileChannel3 = fileChannel;
                fileChannel2 = null;
            }
        } catch (Exception unused3) {
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel2 = null;
        }
    }

    /* renamed from: a */
    public static boolean m19314a(C1399js jsVar, C1399js jsVar2) {
        FileChannel fileChannel;
        Throwable th;
        Exception e;
        FileChannel fileChannel2 = null;
        try {
            File file = new File(jsVar.f3156a, jsVar.f3157b);
            File file2 = new File(jsVar2.f3156a, jsVar2.f3157b);
            file2.getParentFile().mkdirs();
            file2.delete();
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    C1200dz.m19510a(channel);
                    C1200dz.m19510a(channel2);
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileChannel = channel2;
                    fileChannel2 = channel;
                    try {
                        C1150cy.m19609a(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                        C1200dz.m19510a(fileChannel2);
                        C1200dz.m19510a(fileChannel);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        C1200dz.m19510a(fileChannel2);
                        C1200dz.m19510a(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = channel2;
                    fileChannel2 = channel;
                    C1200dz.m19510a(fileChannel2);
                    C1200dz.m19510a(fileChannel);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
        }
    }

    /* renamed from: a */
    public static boolean m19313a(File file, File file2) {
        FileChannel fileChannel;
        Throwable th;
        Exception e;
        FileChannel fileChannel2 = null;
        try {
            file2.getParentFile().mkdirs();
            file2.delete();
            file2.createNewFile();
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferFrom(channel, 0L, channel.size());
                    C1200dz.m19510a(channel);
                    C1200dz.m19510a(fileChannel);
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileChannel2 = channel;
                    try {
                        C1150cy.m19609a(6, "FileProcessor", "Copy file failed. " + e.getMessage());
                        C1200dz.m19510a(fileChannel2);
                        C1200dz.m19510a(fileChannel);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        C1200dz.m19510a(fileChannel2);
                        C1200dz.m19510a(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel2 = channel;
                    C1200dz.m19510a(fileChannel2);
                    C1200dz.m19510a(fileChannel);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Exception e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
        }
    }
}
