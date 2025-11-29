package com.leon.channel.reader;

import com.leon.channel.common.V1SchemeUtil;
import java.io.File;
import java.io.PrintStream;

/* loaded from: classes2.dex */
public class ChannelReader {
    /* renamed from: a */
    public static String m8629a(File file) {
        try {
            return V1SchemeUtil.m8652a(file);
        } catch (Exception unused) {
            PrintStream printStream = System.out;
            printStream.println("APK : " + file.getAbsolutePath() + " not have channel info from Zip Comment");
            return null;
        }
    }

    /* renamed from: b */
    public static String m8628b(File file) {
        PrintStream printStream = System.out;
        printStream.println("try to read channel info from apk : " + file.getAbsolutePath());
        return IdValueReader.m8624c(file, -2012129793);
    }
}
