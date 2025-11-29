package com.hex.wanshiwu.v2.nidongde.youshou.util;

import android.net.Uri;
import android.util.Base64;
import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.v2.nidongde.youshou.api.model.response.YouShouVideoPlayInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsJVM;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouVideoExtractor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouVideoExtractor */
/* loaded from: classes2.dex */
public final class YouShouVideoExtractor {
    @NotNull

    /* renamed from: a */
    public static final YouShouVideoExtractor f32107a = new YouShouVideoExtractor();

    /* renamed from: a */
    public final boolean m9440a(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        return new File(m9437d(youShouVideoPlayInfo)).exists() && new File(m9436e(youShouVideoPlayInfo)).exists();
    }

    /* renamed from: b */
    public final boolean m9439b(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        File file = new File(m9437d(youShouVideoPlayInfo));
        File file2 = new File(m9436e(youShouVideoPlayInfo));
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
        try {
            File file3 = new File(m9441a());
            if (!file3.exists()) {
                file3.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] decode = Base64.decode(youShouVideoPlayInfo.getKey(), 2);
            fileOutputStream.write(Arrays.copyOf(decode, decode.length / 2));
            fileOutputStream.flush();
            fileOutputStream.close();
            Uri fromFile = Uri.fromFile(file);
            String m3u8 = youShouVideoPlayInfo.getM3u8();
            String path = fromFile.getPath();
            Intrinsics.m3934a((Object) path);
            Intrinsics.m3926b(path, "keyUri.path!!");
            String a = StringsJVM.m3707a(m3u8, "###", path, false, 4, (Object) null);
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            Charset charset = Charsets.f40906a;
            if (a != null) {
                byte[] bytes = a.getBytes(charset);
                Intrinsics.m3926b(bytes, "(this as java.lang.String).getBytes(charset)");
                fileOutputStream2.write(bytes);
                fileOutputStream2.flush();
                fileOutputStream2.close();
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @NotNull
    /* renamed from: c */
    public final String m9438c(@NotNull YouShouVideoPlayInfo playInfo) {
        Intrinsics.m3923c(playInfo, "playInfo");
        if (m9440a(playInfo)) {
            return m9436e(playInfo);
        }
        return m9439b(playInfo) ? m9436e(playInfo) : "";
    }

    /* renamed from: d */
    public final String m9437d(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        return m9441a() + '/' + youShouVideoPlayInfo.getSid() + "_key";
    }

    /* renamed from: e */
    public final String m9436e(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        return m9441a() + '/' + youShouVideoPlayInfo.getSid() + ".m3u8";
    }

    /* renamed from: a */
    public final String m9441a() {
        File externalCacheDir = AbstractMovieApplication.getContext().getExternalCacheDir();
        Intrinsics.m3934a(externalCacheDir);
        return Intrinsics.m3930a(externalCacheDir.getAbsolutePath(), (Object) "/youshou");
    }
}
