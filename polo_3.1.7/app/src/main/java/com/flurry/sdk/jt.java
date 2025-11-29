package com.flurry.sdk;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public final class jt {
    public static boolean a(js jsVar) {
        return new File(jsVar.f2296a, jsVar.f2297b).delete();
    }

    public static boolean b(js jsVar, js jsVar2) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        Throwable th;
        FileChannel fileChannel3 = null;
        try {
            File file = new File(jsVar.f2296a, jsVar.f2297b);
            fileChannel = new FileInputStream(new File(jsVar2.f2296a, jsVar2.f2297b)).getChannel();
            try {
                fileChannel2 = new FileOutputStream(file, true).getChannel();
                try {
                    fileChannel2.transferFrom(fileChannel, fileChannel2.size(), fileChannel.size());
                    dz.a(fileChannel);
                    dz.a(fileChannel2);
                    return true;
                } catch (Exception unused) {
                    fileChannel3 = fileChannel2;
                    dz.a(fileChannel);
                    dz.a(fileChannel3);
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel3 = fileChannel;
                    dz.a(fileChannel3);
                    dz.a(fileChannel2);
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

    public static boolean a(js jsVar, js jsVar2) {
        FileChannel fileChannel;
        Throwable th;
        Exception e2;
        FileChannel fileChannel2 = null;
        try {
            File file = new File(jsVar.f2296a, jsVar.f2297b);
            File file2 = new File(jsVar2.f2296a, jsVar2.f2297b);
            file2.getParentFile().mkdirs();
            file2.delete();
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    dz.a(channel);
                    dz.a(channel2);
                    return true;
                } catch (Exception e3) {
                    e2 = e3;
                    fileChannel = channel2;
                    fileChannel2 = channel;
                    try {
                        cy.a(6, "FileProcessor", "Copy file failed. " + e2.getMessage());
                        dz.a(fileChannel2);
                        dz.a(fileChannel);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        dz.a(fileChannel2);
                        dz.a(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = channel2;
                    fileChannel2 = channel;
                    dz.a(fileChannel2);
                    dz.a(fileChannel);
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Exception e5) {
            e2 = e5;
            fileChannel = null;
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
        }
    }

    public static boolean a(File file, File file2) {
        FileChannel fileChannel;
        Throwable th;
        Exception e2;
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
                    dz.a(channel);
                    dz.a(fileChannel);
                    return true;
                } catch (Exception e3) {
                    e2 = e3;
                    fileChannel2 = channel;
                    try {
                        cy.a(6, "FileProcessor", "Copy file failed. " + e2.getMessage());
                        dz.a(fileChannel2);
                        dz.a(fileChannel);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        dz.a(fileChannel2);
                        dz.a(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel2 = channel;
                    dz.a(fileChannel2);
                    dz.a(fileChannel);
                    throw th;
                }
            } catch (Exception e4) {
                e2 = e4;
                fileChannel2 = channel;
                fileChannel = null;
            } catch (Throwable th4) {
                th = th4;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Exception e5) {
            e2 = e5;
            fileChannel = null;
        } catch (Throwable th5) {
            th = th5;
            fileChannel = null;
        }
    }
}
