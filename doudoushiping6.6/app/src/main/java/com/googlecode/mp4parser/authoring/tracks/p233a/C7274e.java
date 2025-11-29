package com.googlecode.mp4parser.authoring.tracks.p233a;

import com.googlecode.mp4parser.p235b.p242g.p243a.C7396c;
import java.io.IOException;
import java.io.PrintStream;

/* renamed from: com.googlecode.mp4parser.authoring.tracks.a.e */
/* loaded from: classes4.dex */
public class C7274e {
    public C7274e(C7396c cVar) throws IOException {
        int i = 0;
        while (cVar.m45403a(8) == 255) {
            i += 255;
        }
        int a = i + cVar.m45403a(8);
        do {
        } while (cVar.m45403a(8) == 255);
        cVar.m45403a(8);
        PrintStream printStream = System.err;
        printStream.println("payloadType " + a);
    }
}
