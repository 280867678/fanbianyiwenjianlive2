package master.flame.danmaku.danmaku.loader.p520a;

import android.net.Uri;
import java.io.InputStream;
import master.flame.danmaku.danmaku.loader.AbstractC19866a;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import master.flame.danmaku.danmaku.p515a.p516a.C19843b;

/* renamed from: master.flame.danmaku.danmaku.loader.a.a */
/* loaded from: classes.dex */
public class C19867a implements AbstractC19866a {

    /* renamed from: a */
    private static volatile C19867a f60702a;

    /* renamed from: b */
    private C19843b f60703b;

    private C19867a() {
    }

    /* renamed from: b */
    public static AbstractC19866a m9096b() {
        if (f60702a == null) {
            synchronized (C19867a.class) {
                if (f60702a == null) {
                    f60702a = new C19867a();
                }
            }
        }
        return f60702a;
    }

    /* renamed from: c */
    public C19843b mo9094a() {
        return this.f60703b;
    }

    @Override // master.flame.danmaku.danmaku.loader.AbstractC19866a
    /* renamed from: a */
    public void mo9092a(String str) throws IllegalDataException {
        try {
            this.f60703b = new C19843b(Uri.parse(str));
        } catch (Exception e) {
            throw new IllegalDataException(e);
        }
    }

    @Override // master.flame.danmaku.danmaku.loader.AbstractC19866a
    /* renamed from: a */
    public void mo9093a(InputStream inputStream) throws IllegalDataException {
        try {
            this.f60703b = new C19843b(inputStream);
        } catch (Exception e) {
            throw new IllegalDataException(e);
        }
    }
}
