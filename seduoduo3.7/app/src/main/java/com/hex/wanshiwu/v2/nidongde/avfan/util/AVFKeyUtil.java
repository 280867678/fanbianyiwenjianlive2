package com.hex.wanshiwu.v2.nidongde.avfan.util;

import android.content.res.AssetManager;
import com.fanchen.imovie.AbstractMovieApplication;
import java.io.File;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSink;
import okio.Okio;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* compiled from: AVFKeyUtil.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.util.AVFKeyUtil */
/* loaded from: classes2.dex */
public final class AVFKeyUtil {
    @NotNull

    /* renamed from: a */
    public static final AVFKeyUtil f29456a = new AVFKeyUtil();

    /* renamed from: a */
    public final boolean m14101a(InputStream inputStream, String str) {
        try {
            try {
                Source a = Okio.m2505a(inputStream);
                File file = new File(str);
                if (file.exists()) {
                    file.delete();
                }
                File parentFile = file.getParentFile();
                Intrinsics.m3934a(parentFile);
                if (!parentFile.exists()) {
                    File parentFile2 = file.getParentFile();
                    Intrinsics.m3934a(parentFile2);
                    parentFile2.mkdirs();
                }
                BufferedSink a2 = Okio.m2499a(Okio.m2497b(file));
                a2.mo2484a(a);
                a2.flush();
                try {
                    inputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return true;
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            try {
                inputStream.close();
                return false;
            } catch (Exception e4) {
                e4.printStackTrace();
                return false;
            }
        }
    }

    /* renamed from: b */
    public final boolean m14100b() {
        String a = Intrinsics.m3930a(m14099c(), (Object) "/keys");
        AssetManager assets = AbstractMovieApplication.getContext().getAssets();
        String[] list = assets.list("avf/keys");
        Intrinsics.m3934a(list);
        Intrinsics.m3926b(list, "am.list(ASSERT_AVF_KEY_DIR)!!");
        for (String str : list) {
            AVFKeyUtil aVFKeyUtil = f29456a;
            InputStream open = assets.open(Intrinsics.m3930a("avf/keys/", (Object) str));
            Intrinsics.m3926b(open, "am.open(\"$ASSERT_AVF_KEY_DIR/$keyFileName\")");
            if (!aVFKeyUtil.m14101a(open, a + '/' + ((Object) str))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: c */
    public final String m14099c() {
        File externalCacheDir = AbstractMovieApplication.getContext().getExternalCacheDir();
        Intrinsics.m3934a(externalCacheDir);
        return Intrinsics.m3930a(externalCacheDir.getAbsolutePath(), (Object) "/avf");
    }

    /* renamed from: d */
    public final boolean m14098d() {
        if (!m14102a()) {
            return true;
        }
        return m14100b();
    }

    /* renamed from: a */
    public final boolean m14102a() {
        String a = Intrinsics.m3930a(m14099c(), (Object) "/keys");
        String[] list = AbstractMovieApplication.getContext().getAssets().list("avf/keys");
        Intrinsics.m3934a(list);
        Intrinsics.m3926b(list, "am.list(ASSERT_AVF_KEY_DIR)!!");
        for (String str : list) {
            if (!new File(a, str).exists()) {
                return true;
            }
        }
        return false;
    }
}
