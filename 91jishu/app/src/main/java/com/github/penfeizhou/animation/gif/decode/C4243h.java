package com.github.penfeizhou.animation.gif.decode;

import com.github.penfeizhou.animation.gif.p317io.GifReader;
import com.github.penfeizhou.animation.p318io.Reader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.github.penfeizhou.animation.gif.decode.h */
/* loaded from: classes.dex */
public class C4243h {

    /* renamed from: com.github.penfeizhou.animation.gif.decode.h$a */
    /* loaded from: classes.dex */
    public static class C4244a extends IOException {
        public C4244a() {
            super("Gif Format error");
        }
    }

    /* renamed from: a */
    private static void m12282a(GifReader gifReader) {
        byte peek;
        if (gifReader.peek() == 71 && gifReader.peek() == 73 && gifReader.peek() == 70 && gifReader.peek() == 56 && (((peek = gifReader.peek()) == 55 || peek == 57) && gifReader.peek() == 97)) {
            return;
        }
        throw new C4244a();
    }

    /* renamed from: b */
    public static boolean m12281b(Reader reader) {
        try {
            m12282a(reader instanceof GifReader ? (GifReader) reader : new GifReader(reader));
            return true;
        } catch (IOException e) {
            if (e instanceof C4244a) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static List<AbstractC4235b> m12280c(GifReader gifReader) {
        m12282a(gifReader);
        ArrayList arrayList = new ArrayList();
        C4247k c4247k = new C4247k();
        c4247k.mo12272a(gifReader);
        arrayList.add(c4247k);
        if (c4247k.m12274b()) {
            C4236c c4236c = new C4236c(c4247k.m12273c());
            c4236c.mo12272a(gifReader);
            arrayList.add(c4236c);
        }
        while (true) {
            byte peek = gifReader.peek();
            if (peek != 59) {
                AbstractC4235b abstractC4235b = null;
                if (peek == 33) {
                    abstractC4235b = AbstractC4239f.m12293b(gifReader);
                } else if (peek == 44) {
                    abstractC4235b = new C4246j();
                }
                if (abstractC4235b == null) {
                    throw new C4244a();
                }
                abstractC4235b.mo12272a(gifReader);
                arrayList.add(abstractC4235b);
            } else {
                return arrayList;
            }
        }
    }
}
