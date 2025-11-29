package tencent.p615t2;

import java.io.File;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;

/* renamed from: tencent.t2.a */
/* loaded from: classes.dex */
public class FileDecoder implements ResourceDecoder<File, File> {
    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<File> mo3134a(File file, int i, int i2, Options oVar) {
        return new FileResource(file);
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public /* bridge */ /* synthetic */ boolean mo3133b(File file, Options oVar) {
        return true;
    }
}
