package tencent.p332jt;

import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.Okio;

/* compiled from: RequestBody.java */
/* renamed from: tencent.jt.g0 */
/* loaded from: classes.dex */
public class C2789g0 extends AbstractC2790h0 {

    /* renamed from: a */
    public final /* synthetic */ MediaType f12156a;

    /* renamed from: b */
    public final /* synthetic */ File f12157b;

    public C2789g0(MediaType yVar, File file) {
        this.f12156a = yVar;
        this.f12157b = file;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: a */
    public long mo7567a() {
        return this.f12157b.length();
    }

    @Override // tencent.p332jt.AbstractC2790h0
    @Nullable
    /* renamed from: b */
    public MediaType mo7566b() {
        return this.f12156a;
    }

    @Override // tencent.p332jt.AbstractC2790h0
    /* renamed from: e */
    public void mo7565e(BufferedSink gVar) {
        File file = this.f12157b;
        Logger logger = Okio.f22808a;
        if (file != null) {
            AbstractC5977y f = Okio.m2096f(new FileInputStream(file));
            try {
                gVar.mo2086k(f);
                ((Okio.C5972b) f).f22812b.close();
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } else {
            throw new IllegalArgumentException("file == null");
        }
    }
}
