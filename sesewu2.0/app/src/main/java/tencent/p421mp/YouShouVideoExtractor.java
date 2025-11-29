package tencent.p421mp;

import android.net.Uri;
import android.util.Base64;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoPlayInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import tencent.p049at.C0969e;
import tencent.p049at.Charsets;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p703vs.C5964j;

/* renamed from: tencent.mp.c */
/* loaded from: classes.dex */
public final class YouShouVideoExtractor {
    /* renamed from: a */
    public static final String m6995a(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        C5964j.m2153e(youShouVideoPlayInfo, "playInfo");
        boolean z = true;
        if (new File(m6994b(youShouVideoPlayInfo)).exists() && new File(m6993c(youShouVideoPlayInfo)).exists()) {
            return m6993c(youShouVideoPlayInfo);
        }
        File file = new File(m6994b(youShouVideoPlayInfo));
        File file2 = new File(m6993c(youShouVideoPlayInfo));
        if (file.exists()) {
            file.delete();
        }
        if (file2.exists()) {
            file2.delete();
        }
        try {
            File file3 = new File(m6992d());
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
            C5964j.m2155c(path);
            C5964j.m2154d(path, "keyUri.path!!");
            String n = C0969e.m9838n(m3u8, "###", path, false, 4);
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            byte[] bytes = n.getBytes(Charsets.f5648a);
            C5964j.m2154d(bytes, "this as java.lang.String).getBytes(charset)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.flush();
            fileOutputStream2.close();
        } catch (Exception e) {
            e.printStackTrace();
            z = false;
        }
        return z ? m6993c(youShouVideoPlayInfo) : "";
    }

    /* renamed from: b */
    public static final String m6994b(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        return m6992d() + '/' + youShouVideoPlayInfo.getSid() + "_key";
    }

    /* renamed from: c */
    public static final String m6993c(YouShouVideoPlayInfo youShouVideoPlayInfo) {
        return m6992d() + '/' + youShouVideoPlayInfo.getSid() + ".m3u8";
    }

    /* renamed from: d */
    public static final String m6992d() {
        File externalCacheDir = AbstractApplicationC3661k.f15444c.getExternalCacheDir();
        C5964j.m2155c(externalCacheDir);
        return C5964j.m2149i(externalCacheDir.getAbsolutePath(), "/youshou");
    }
}
