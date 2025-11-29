package tencent.p626td;

import android.content.res.AssetManager;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p703vs.C5964j;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;

/* compiled from: lambda */
/* renamed from: tencent.td.b */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC5446b implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC5446b f20611a = new CallableC5446b();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z;
        boolean z2;
        boolean z3;
        int i = AVFLaunchFragment.f20626i0;
        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
        C5964j.m2155c(externalCacheDir);
        String i2 = C5964j.m2149i(C5964j.m2149i(externalCacheDir.getAbsolutePath(), "/avf"), "/keys");
        String[] list = AbstractApplicationC3661k.f15444c.getAssets().list("avf/keys");
        C5964j.m2155c(list);
        C5964j.m2154d(list, "am.list(ASSERT_AVF_KEY_DIR)!!");
        int length = list.length;
        boolean z4 = false;
        int i3 = 0;
        while (true) {
            z = true;
            if (i3 >= length) {
                z2 = false;
                break;
            }
            String str = list[i3];
            i3++;
            if (!new File(i2, str).exists()) {
                z2 = true;
                break;
            }
        }
        if (z2) {
            File externalCacheDir2 = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
            C5964j.m2155c(externalCacheDir2);
            String i4 = C5964j.m2149i(C5964j.m2149i(externalCacheDir2.getAbsolutePath(), "/avf"), "/keys");
            AssetManager assets = AbstractApplicationC3661k.f15444c.getAssets();
            String[] list2 = assets.list("avf/keys");
            C5964j.m2155c(list2);
            C5964j.m2154d(list2, "am.list(ASSERT_AVF_KEY_DIR)!!");
            int length2 = list2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    z4 = true;
                    break;
                }
                String str2 = list2[i5];
                i5++;
                InputStream open = assets.open(C5964j.m2149i("avf/keys/", str2));
                C5964j.m2154d(open, "am.open(\"$ASSERT_AVF_KEY_DIR/$keyFileName\")");
                String str3 = i4 + '/' + ((Object) str2);
                try {
                    try {
                        AbstractC5977y f = Okio.m2096f(open);
                        File file = new File(str3);
                        if (file.exists()) {
                            file.delete();
                        }
                        File parentFile = file.getParentFile();
                        C5964j.m2155c(parentFile);
                        if (!parentFile.exists()) {
                            File parentFile2 = file.getParentFile();
                            C5964j.m2155c(parentFile2);
                            parentFile2.mkdirs();
                        }
                        RealBufferedSink sVar = new RealBufferedSink(Okio.m2099c(file));
                        sVar.mo2086k(f);
                        sVar.flush();
                        try {
                            open.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        z3 = true;
                        continue;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        try {
                            open.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        z3 = false;
                        continue;
                    }
                    if (!z3) {
                        break;
                    }
                } catch (Throwable th) {
                    try {
                        open.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    throw th;
                }
            }
            z = z4;
        }
        return Boolean.valueOf(z);
    }
}
