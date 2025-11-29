package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p322io.GifReader;
import com.github.penfeizhou.animation.p323io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.h */
/* loaded from: classes.dex */
public class C4316h {

    /* renamed from: com.github.penfeizhou.animation.gif.decode.h$a */
    /* loaded from: classes.dex */
    public static class C4317a extends IOException {
        public C4317a() {
            super("Gif Format error");
        }
    }

    /* renamed from: a */
    private static void m13192a(GifReader gifReader) {
        byte peek;
        if (gifReader.peek() == 71 && gifReader.peek() == 73 && gifReader.peek() == 70 && gifReader.peek() == 56 && (((peek = gifReader.peek()) == 55 || peek == 57) && gifReader.peek() == 97)) {
            return;
        }
        throw new C4317a();
    }

    /* renamed from: b */
    public static boolean m13191b(Reader reader) {
        try {
            m13192a(reader instanceof GifReader ? (GifReader) reader : new GifReader(reader));
            return true;
        } catch (IOException e) {
            if (e instanceof C4317a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static List<AbstractC4308b> m13190c(GifReader gifReader) {
        m13192a(gifReader);
        ArrayList arrayList = new ArrayList();
        C4320k c4320k = new C4320k();
        c4320k.mo13182a(gifReader);
        arrayList.add(c4320k);
        if (c4320k.m13184b()) {
            C4309c c4309c = new C4309c(c4320k.m13183c());
            c4309c.mo13182a(gifReader);
            arrayList.add(c4309c);
        }
        while (true) {
            byte peek = gifReader.peek();
            if (peek != 59) {
                AbstractC4308b abstractC4308b = null;
                if (peek == 33) {
                    abstractC4308b = AbstractC4312f.m13203b(gifReader);
                } else if (peek == 44) {
                    abstractC4308b = new C4319j();
                }
                if (abstractC4308b == null) {
                    throw new C4317a();
                }
                abstractC4308b.mo13182a(gifReader);
                arrayList.add(abstractC4308b);
            } else {
                return arrayList;
            }
        }
    }
}
