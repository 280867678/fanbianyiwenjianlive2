package com.umeng.commonsdk.internal.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

/* renamed from: com.umeng.commonsdk.internal.utils.e */
/* loaded from: classes5.dex */
public class C15995e {

    /* renamed from: com.umeng.commonsdk.internal.utils.e$a */
    /* loaded from: classes5.dex */
    public enum EnumC15996a {
        check_su_binary(new String[]{"/system/xbin/which", "su"});
        

        /* renamed from: b */
        String[] f49641b;

        EnumC15996a(String[] strArr) {
            this.f49641b = strArr;
        }
    }

    /* renamed from: a */
    public ArrayList m24578a(EnumC15996a aVar) {
        ArrayList arrayList = new ArrayList();
        try {
            Process exec = Runtime.getRuntime().exec(aVar.f49641b);
            new BufferedWriter(new OutputStreamWriter(exec.getOutputStream()));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(exec.getInputStream()));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    arrayList.add(readLine);
                } catch (Exception unused) {
                }
            }
            return arrayList;
        } catch (Exception unused2) {
            return null;
        }
    }
}
