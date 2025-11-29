package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p318io.GifReader;
import com.github.penfeizhou.animation.p319io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.h */
/* loaded from: classes.dex */
public class C4221h {

    /* renamed from: com.github.penfeizhou.animation.gif.decode.h$a */
    /* loaded from: classes.dex */
    public static class C4222a extends IOException {
        public C4222a() {
            super("Gif Format error");
        }
    }

    /* renamed from: a */
    private static void m18177a(GifReader gifReader) {
        byte peek;
        if (gifReader.peek() == 71 && gifReader.peek() == 73 && gifReader.peek() == 70 && gifReader.peek() == 56 && (((peek = gifReader.peek()) == 55 || peek == 57) && gifReader.peek() == 97)) {
            return;
        }
        throw new C4222a();
    }

    /* renamed from: b */
    public static boolean m18178b(Reader reader) {
        try {
            m18177a(reader instanceof GifReader ? (GifReader) reader : new GifReader(reader));
            return true;
        } catch (IOException e) {
            if (e instanceof C4222a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static List<AbstractC4213b> m18179c(GifReader gifReader) {
        m18177a(gifReader);
        ArrayList arrayList = new ArrayList();
        C4225k c4225k = new C4225k();
        c4225k.mo14996a(gifReader);
        arrayList.add(c4225k);
        if (c4225k.mo15007b()) {
            C4214c c4214c = new C4214c(c4225k.mo15008c());
            c4214c.mo14996a(gifReader);
            arrayList.add(c4214c);
        }
        while (true) {
            byte peek = gifReader.peek();
            if (peek != 59) {
                AbstractC4213b abstractC4213b = null;
                if (peek == 33) {
                    abstractC4213b = AbstractC4217f.m18166b(gifReader);
                } else if (peek == 44) {
                    abstractC4213b = new C4224j();
                }
                if (abstractC4213b == null) {
                    throw new C4222a();
                }
                abstractC4213b.mo14996a(gifReader);
                arrayList.add(abstractC4213b);
            } else {
                return arrayList;
            }
        }
    }
}
