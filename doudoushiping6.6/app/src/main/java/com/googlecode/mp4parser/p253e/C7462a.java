package com.googlecode.mp4parser.p253e;

import com.googlecode.mp4parser.authoring.tracks.C7313u;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;

/* renamed from: com.googlecode.mp4parser.e.a */
/* loaded from: classes4.dex */
public class C7462a {
    /* renamed from: a */
    public static C7313u m45140a(InputStream inputStream) throws IOException {
        LineNumberReader lineNumberReader = new LineNumberReader(new InputStreamReader(inputStream, "UTF-8"));
        C7313u uVar = new C7313u();
        while (lineNumberReader.readLine() != null) {
            String readLine = lineNumberReader.readLine();
            String str = "";
            while (true) {
                String readLine2 = lineNumberReader.readLine();
                if (readLine2 != null && !readLine2.trim().equals("")) {
                    str = str + readLine2 + "\n";
                }
            }
            uVar.m45733i().add(new C7313u.C7314a(m45139a(readLine.split("-->")[0]), m45139a(readLine.split("-->")[1]), str));
        }
        return uVar;
    }

    /* renamed from: a */
    private static long m45139a(String str) {
        return (Long.parseLong(str.split(C16737c.f52579I)[0].trim()) * 60 * 60 * 1000) + (Long.parseLong(str.split(C16737c.f52579I)[1].trim()) * 60 * 1000) + (Long.parseLong(str.split(C16737c.f52579I)[2].split(C16737c.f52602r)[0].trim()) * 1000) + Long.parseLong(str.split(C16737c.f52579I)[2].split(C16737c.f52602r)[1].trim());
    }
}
