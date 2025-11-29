package com.umeng.commonsdk.config;

import java.io.PrintStream;

/* renamed from: com.umeng.commonsdk.config.c */
/* loaded from: classes.dex */
public class DefaultConfigHandler implements IConfigHandler {
    @Override // com.umeng.commonsdk.config.IConfigHandler
    /* renamed from: a */
    public void mo10996a(String str, Object obj, String[] strArr) {
        PrintStream printStream = System.out;
        printStream.println("--->>> DefaultConfigHandler: handleConfigItem: item : " + str);
    }
}
