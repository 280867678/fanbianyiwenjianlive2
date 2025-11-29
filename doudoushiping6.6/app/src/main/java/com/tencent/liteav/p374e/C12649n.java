package com.tencent.liteav.p374e;

import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.videoediter.ffmpeg.jni.TXFFQuickJointerJNI;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.tencent.liteav.e.n */
/* loaded from: classes5.dex */
public class C12649n {

    /* renamed from: a */
    private static C12649n f43684a;

    /* renamed from: b */
    private final C12573i f43685b = C12573i.m29459a();

    /* renamed from: a */
    public static C12649n m29098a() {
        if (f43684a == null) {
            f43684a = new C12649n();
        }
        return f43684a;
    }

    private C12649n() {
    }

    /* renamed from: b */
    public void m29097b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (!this.f43685b.m29455b() && this.f43685b.m29452c()) {
            File file = new File(C12573i.m29459a().f43359i);
            File file2 = new File(file.getParentFile(), "moov_tmp.mp4");
            if (file2.exists()) {
                file2.delete();
            }
            try {
                file2.createNewFile();
                TXFFQuickJointerJNI tXFFQuickJointerJNI = new TXFFQuickJointerJNI();
                tXFFQuickJointerJNI.setDstPath(file2.getAbsolutePath());
                ArrayList arrayList = new ArrayList();
                arrayList.add(file.getAbsolutePath());
                tXFFQuickJointerJNI.setSrcPaths(arrayList);
                boolean z = tXFFQuickJointerJNI.start() == 0;
                tXFFQuickJointerJNI.stop();
                tXFFQuickJointerJNI.destroy();
                if (!z) {
                    TXCLog.m29916e("MoovHeaderProcessor", "moov: change to moov type video file error!!");
                } else if (!file.delete()) {
                    TXCLog.m29916e("MoovHeaderProcessor", "moov: delete original file error!");
                } else {
                    boolean renameTo = file2.renameTo(file);
                    TXCLog.m29915i("MoovHeaderProcessor", "moov: rename file success = " + renameTo);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    TXCLog.m29917d("MoovHeaderProcessor", "doProcessMoovHeader cost time:" + String.valueOf(currentTimeMillis2 - currentTimeMillis));
                }
            } catch (IOException e) {
                e.printStackTrace();
                TXCLog.m29916e("MoovHeaderProcessor", "moov: create moov tmp file error!");
            }
        }
    }
}
