package tencent.p285id;

import com.qq.ssw.v2.main.MainActivityV2;
import java.io.File;
import java.io.FileFilter;
import java.util.concurrent.TimeUnit;

/* compiled from: lambda */
/* renamed from: tencent.id.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C2398h implements FileFilter {

    /* renamed from: a */
    public static final /* synthetic */ C2398h f10824a = new C2398h();

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        int i = MainActivityV2.f2680x;
        return System.currentTimeMillis() - file.lastModified() > TimeUnit.DAYS.toMillis(30L);
    }
}
