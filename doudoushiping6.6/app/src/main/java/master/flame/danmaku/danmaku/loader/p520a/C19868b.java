package master.flame.danmaku.danmaku.loader.p520a;

import java.io.InputStream;
import master.flame.danmaku.danmaku.loader.AbstractC19866a;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import master.flame.danmaku.danmaku.p515a.p516a.C19842a;

/* renamed from: master.flame.danmaku.danmaku.loader.a.b */
/* loaded from: classes.dex */
public class C19868b implements AbstractC19866a {

    /* renamed from: a */
    private static C19868b f60704a;

    /* renamed from: b */
    private C19842a f60705b;

    private C19868b() {
    }

    /* renamed from: b */
    public static C19868b m9091b() {
        if (f60704a == null) {
            f60704a = new C19868b();
        }
        return f60704a;
    }

    @Override // master.flame.danmaku.danmaku.loader.AbstractC19866a
    /* renamed from: a */
    public void mo9092a(String str) throws IllegalDataException {
        try {
            this.f60705b = new C19842a(str);
        } catch (Exception e) {
            throw new IllegalDataException(e);
        }
    }

    @Override // master.flame.danmaku.danmaku.loader.AbstractC19866a
    /* renamed from: a */
    public void mo9093a(InputStream inputStream) {
        this.f60705b = new C19842a(inputStream);
    }

    /* renamed from: c */
    public C19842a mo9094a() {
        return this.f60705b;
    }
}
