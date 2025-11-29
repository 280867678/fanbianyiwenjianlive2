package tencent.p454nr;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import tencent.p079bs.FlowableError;
import tencent.p079bs.FlowableJust;
import tencent.p578rr.Flowable;
import tencent.p764xr.C6840a;

/* renamed from: tencent.nr.a */
/* loaded from: classes.dex */
public class Compressor implements Callable<Flowable<File>> {

    /* renamed from: a */
    public final /* synthetic */ File f15017a;

    /* renamed from: b */
    public final /* synthetic */ String f15018b;
    public final /* synthetic */ C3557b this$0;

    public Compressor(C3557b bVar, File file, String str) {
        this.this$0 = bVar;
        this.f15017a = file;
        this.f15018b = str;
    }

    @Override // java.util.concurrent.Callable
    public Flowable<File> call() {
        try {
            File a = this.this$0.m6703a(this.f15017a, this.f15018b);
            int i = Flowable.f20054a;
            return new FlowableJust(a);
        } catch (IOException e) {
            int i2 = Flowable.f20054a;
            return new FlowableError(new C6840a.CallableC6845e(e));
        }
    }
}
