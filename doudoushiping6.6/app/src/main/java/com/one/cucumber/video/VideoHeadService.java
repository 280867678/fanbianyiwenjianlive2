package com.one.cucumber.video;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.net.TrafficStats;
import android.text.TextUtils;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.danikula.videocache.ProxyCacheException;
import com.danikula.videocache.p150c.C4426b;
import com.danikula.videocache.p150c.C4428d;
import com.danikula.videocache.p153e.C4443a;
import com.one.cucumber.constants.C8903d;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10723w;
import com.umeng.socialize.net.dplus.C16398a;
import com.zzbwuhan.beard.BCrypto;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.http.RequestParams;
import p026c.p027a.C1002b;

/* loaded from: classes4.dex */
public class VideoHeadService extends IntentService {

    /* renamed from: a */
    private static final String f36548a = "VideoHeadService";

    /* renamed from: b */
    private static final String f36549b = "com.one.cucumber.video.action.FOO";

    /* renamed from: c */
    private static final String f36550c = "com.one.cucumber.video.extra.PARAM1";

    /* renamed from: d */
    private String f36551d;

    public VideoHeadService() {
        super(f36548a);
    }

    /* renamed from: a */
    public static void m35938a(Context context, String str) {
        Intent intent = new Intent(context, VideoHeadService.class);
        intent.setAction(f36549b);
        intent.putExtra(f36550c, str);
        context.startService(intent);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent != null && f36549b.equals(intent.getAction())) {
            String stringExtra = intent.getStringExtra(f36550c);
            m35930a(stringExtra, C10700h.m36195a().m36194a(C10700h.m36195a().m36189a(stringExtra)));
        }
    }

    /* renamed from: a */
    private void m35930a(final String str, int i) {
        C10633an.m36595a().m36559k();
        this.f36551d = C4428d.m55823e(str);
        final String str2 = "/sdcard/Android/data/" + getPackageName() + "/files/headVideo/" + this.f36551d + "/";
        File file = new File(str2);
        if (file.exists()) {
            C10723w.m36039a(str2, true);
        }
        file.mkdirs();
        String str3 = str2 + m35931a(str);
        File file2 = new File(str3);
        C1002b.m70391a(f36548a).mo70346e("开始下载m3u8文件：%s", str);
        if (!str.startsWith("http")) {
            str = C8915i.m41417a(i) + str;
        }
        if (file2.exists()) {
            m35933a(file2, str2, str);
            return;
        }
        C1002b.m70391a(f36548a).mo70352c("开始下载, savePath = %s", str3);
        m35929a(str, str3, new Callback.SampleCallback<File>() { // from class: com.one.cucumber.video.VideoHeadService.1
            public void onSuccess(File file3) {
                VideoHeadService.this.m35933a(file3, str2, str);
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z) {
                C1002b.m70391a(VideoHeadService.f36548a).mo70346e("下载失败: %s", th.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m35933a(File file, String str, String str2) {
        C1002b.m70391a(f36548a).mo70352c("开始处理m3u8文件：%s", file.getAbsolutePath());
        try {
            Map<String, Object> a = C4443a.m55778a(file.getAbsolutePath());
            ArrayList<String> arrayList = (ArrayList) a.get("ts_list");
            String str3 = (String) a.get(TransferTable.f7663g);
            int intValue = ((Integer) a.get(C8903d.f28972f)).intValue();
            C1002b.m70391a(f36548a).mo70352c("解析结果：tsList.size() = %s", Integer.valueOf(arrayList.size()));
            C1002b.m70391a(f36548a).mo70352c("key = %s", str3);
            C1002b.m70391a(f36548a).mo70352c("index = %s", Integer.valueOf(intValue));
            if (TextUtils.isEmpty(str3) || intValue < 0 || arrayList.size() <= 0) {
                C1002b.m70391a(f36548a).mo70346e("该m3u8文件为非规定的m3u8文件", new Object[0]);
            } else if (arrayList.get(0).startsWith("http")) {
                m35928a(arrayList, str, str3, intValue);
            } else {
                StringBuilder sb = new StringBuilder();
                String[] split = str2.split("/");
                for (int i = 0; i < split.length - 1; i++) {
                    sb.append(split[i]);
                    sb.append("/");
                }
                ArrayList<String> arrayList2 = new ArrayList<>();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    arrayList2.add(((Object) sb) + arrayList.get(i2));
                }
                m35928a(arrayList2, str, str3, intValue);
            }
        } catch (Exception e) {
            C1002b.m70391a(f36548a).mo70346e("出现问题：%s", e.getMessage());
        }
    }

    /* renamed from: a */
    private String m35931a(String str) {
        String[] split = str.split("/");
        return split[split.length - 1];
    }

    /* renamed from: a */
    private void m35928a(final ArrayList<String> arrayList, String str, final String str2, final int i) {
        ArrayList arrayList2;
        long j;
        int i2;
        String str3 = str;
        long totalRxBytes = TrafficStats.getTotalRxBytes();
        final long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            final String str4 = arrayList.get(i4);
            C1002b.AbstractC1005b a = C1002b.m70391a(f36548a);
            Object[] objArr = new Object[1];
            objArr[i3] = str4;
            a.mo70352c("开始下载：%s", objArr);
            File file = new File(str3 + m35931a(str4));
            if (file.exists()) {
                i2 = i4;
                float a2 = m35934a(file, str4, totalRxBytes, currentTimeMillis, str2, i);
                float f = 0.0f;
                if (a2 > 0.0f) {
                    arrayList3.add(Float.valueOf(a2));
                }
                if (arrayList3.size() >= arrayList.size() && arrayList3.size() > 0) {
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        f += ((Float) it2.next()).floatValue();
                    }
                    float size = f / arrayList3.size();
                    C10633an.m36595a().m36594a(size);
                    C1002b.AbstractC1005b a3 = C1002b.m70391a(f36548a);
                    a3.mo70352c("当前网速（总值）：" + size + "kb/s", new Object[i3]);
                }
                arrayList2 = arrayList3;
                j = totalRxBytes;
            } else {
                i2 = i4;
                final long j2 = totalRxBytes;
                j = totalRxBytes;
                final ArrayList arrayList4 = arrayList3;
                arrayList2 = arrayList3;
                m35929a(str4, str3 + m35931a(str4), new Callback.SampleCallback<File>() { // from class: com.one.cucumber.video.VideoHeadService.2
                    public void onSuccess(File file2) {
                        arrayList4.add(Float.valueOf(VideoHeadService.this.m35934a(file2, str4, j2, currentTimeMillis, str2, i)));
                        if (arrayList4.size() >= arrayList.size() && arrayList4.size() > 0) {
                            float f2 = 0.0f;
                            Iterator it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                f2 += ((Float) it3.next()).floatValue();
                            }
                            float size2 = f2 / arrayList4.size();
                            C10633an.m36595a().m36594a(size2);
                            C1002b.AbstractC1005b a4 = C1002b.m70391a(VideoHeadService.f36548a);
                            a4.mo70352c("当前网速（总值）：" + size2 + "kb/s", new Object[0]);
                        }
                    }

                    @Override // org.xutils.common.Callback.SampleCallback, org.xutils.common.Callback.ProgressCallback
                    public void onLoading(long j3, long j4, boolean z) {
                        super.onLoading(j3, j4, z);
                        C1002b.AbstractC1005b a4 = C1002b.m70391a(VideoHeadService.f36548a);
                        a4.mo70352c("正在下载：" + j4 + "/" + j3, new Object[0]);
                    }

                    @Override // org.xutils.common.Callback.CommonCallback
                    public void onError(Throwable th, boolean z) {
                        C1002b.m70391a(VideoHeadService.f36548a).mo70346e("下载失败：%s", th.getMessage());
                    }
                });
            }
            i4 = i2 + 1;
            str3 = str;
            totalRxBytes = j;
            arrayList3 = arrayList2;
            i3 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public float m35934a(File file, String str, long j, long j2, String str2, int i) {
        float totalRxBytes = (((float) (TrafficStats.getTotalRxBytes() - j)) / 1024.0f) / (((float) (System.currentTimeMillis() - j2)) / 1000.0f);
        if (Float.isNaN(totalRxBytes) || Float.isInfinite(totalRxBytes)) {
            totalRxBytes = 0.0f;
        }
        C1002b.m70391a(f36548a).mo70352c("当前网速：" + totalRxBytes + "kb/s", new Object[0]);
        C1002b.m70391a(f36548a).mo70352c("下载完毕：" + file.getAbsolutePath() + C16398a.f51326u, new Object[0]);
        try {
            C1002b.m70391a(f36548a).mo70346e("keyPtr = %s", 0L);
            String str3 = file.getParent() + "/decode/";
            new File(str3).mkdirs();
            File file2 = new File(str3 + m35931a(str));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            m35935a(file, fileOutputStream, 0L);
            fileOutputStream.close();
            C1002b.m70391a(f36548a).mo70352c("解析完毕: %s", file2.getAbsolutePath());
            String str4 = file.getParent() + "/index.m3u8";
            String str5 = file.getParent() + "/decode/index.m3u8";
            C10723w.m36026c(str4, str5);
            C1002b.m70391a(f36548a).mo70352c("最终路径：%s", str5);
        } catch (ProxyCacheException | IOException e) {
            e.printStackTrace();
        }
        return totalRxBytes;
    }

    /* renamed from: a */
    private void m35935a(File file, OutputStream outputStream, long j) throws ProxyCacheException, IOException {
        byte[] bArr = new byte[8192];
        C4426b bVar = new C4426b(file);
        long j2 = 0;
        while (true) {
            int a = bVar.mo55784a(bArr, j2, bArr.length);
            if (a != -1) {
                m35932a(outputStream, bArr, a, j2, j);
                j2 += a;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    /* renamed from: a */
    private void m35932a(OutputStream outputStream, byte[] bArr, int i, long j, long j2) throws IOException {
        if (j2 == 0) {
            outputStream.write(bArr, 0, i);
        } else {
            outputStream.write(bArr, 0, BCrypto.decodeVideoBuf2(bArr, i, j2, (int) j));
        }
    }

    /* renamed from: a */
    private void m35929a(String str, String str2, Callback.ProgressCallback<File> progressCallback) {
        RequestParams requestParams = new RequestParams(str);
        requestParams.setSaveFilePath(str2);
        requestParams.setAutoRename(true);
        C21620x.http().get(requestParams, progressCallback);
    }
}
