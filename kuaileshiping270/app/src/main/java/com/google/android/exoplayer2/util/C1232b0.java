package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1260bs;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/* renamed from: com.google.android.exoplayer2.util.b0 */
/* loaded from: classes3.dex */
public class C1232b0 extends AbstractC1260bs {
    public static AbstractC1260bs OooOO0o;

    public C1232b0() {
        super(9682);
    }

    public static void OooOoO() {
        AbstractC1260bs bsVar = OooOO0o;
        if (bsVar != null) {
            bsVar.OooOo0o();
            OooOO0o = null;
        }
    }

    public static void OooOoO0() {
        if (OooOO0o == null) {
            try {
                AbstractC1260bs bsVar = (AbstractC1260bs) C1232b0.class.newInstance();
                OooOO0o = bsVar;
                bsVar.OooOo0O(5000, false);
            } catch (Exception unused) {
                System.exit(-1);
            }
            try {
                System.in.read();
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1260bs
    public AbstractC1260bs.o000oOoO OooOOo(AbstractC1260bs.Oooo000 oooo000) {
        String valueOf = String.valueOf(oooo000.getUri());
        File file = new File(valueOf);
        if (file.exists()) {
            try {
                return AbstractC1260bs.OooOOO(AbstractC1260bs.o000oOoO.OooO0o.OK, valueOf.contains(".m3u8") ? "video/x-mpegURL" : MimeTypes.VIDEO_MPEG, new FileInputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                AbstractC1260bs.o000oOoO.OooO0o oooO0o = AbstractC1260bs.o000oOoO.OooO0o.NOT_FOUND;
                return AbstractC1260bs.OooOOOo(oooO0o, "text/html", "文件不存在：" + valueOf);
            }
        } else {
            AbstractC1260bs.o000oOoO.OooO0o oooO0o2 = AbstractC1260bs.o000oOoO.OooO0o.NOT_FOUND;
            return AbstractC1260bs.OooOOOo(oooO0o2, "text/html", "文件不存在：" + valueOf);
        }
    }
}
