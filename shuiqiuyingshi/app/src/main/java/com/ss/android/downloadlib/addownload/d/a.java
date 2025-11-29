package com.ss.android.downloadlib.addownload.d;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.i;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: ApkSizeInterceptor.java */
/* loaded from: classes6.dex */
public class a implements d {

    /* renamed from: a */
    private static com.ss.android.downloadlib.addownload.a.c f4270a;

    public static com.ss.android.downloadlib.addownload.a.c a() {
        return f4270a;
    }

    @Override // com.ss.android.downloadlib.addownload.d.d
    public boolean a(final com.ss.android.downloadad.api.a.b bVar, int i, final c cVar) {
        DownloadInfo a2;
        if (bVar != null && !bVar.ac() && a(bVar) && (a2 = com.ss.android.downloadlib.g.a((Context) null).a(bVar.a())) != null) {
            long a3 = i.a(a2.getId(), a2.getCurBytes(), a2.getTotalBytes());
            long totalBytes = a2.getTotalBytes();
            if (a3 <= 0 || totalBytes <= 0 || totalBytes > a(bVar.s())) {
                return false;
            }
            f4270a = new com.ss.android.downloadlib.addownload.a.c() { // from class: com.ss.android.downloadlib.addownload.d.a.1
                {
                    a.this = this;
                }

                @Override // com.ss.android.downloadlib.addownload.a.c
                public void a() {
                    com.ss.android.downloadlib.addownload.a.c unused = a.f4270a = null;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("pause_optimise_type", "apk_size");
                        jSONObject.putOpt("pause_optimise_action", "confirm");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    com.ss.android.downloadlib.d.a.a().a("pause_optimise", jSONObject, bVar);
                }

                @Override // com.ss.android.downloadlib.addownload.a.c
                public void b() {
                    com.ss.android.downloadlib.addownload.a.c unused = a.f4270a = null;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("pause_optimise_type", "apk_size");
                        jSONObject.putOpt("pause_optimise_action", "cancel");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    com.ss.android.downloadlib.d.a.a().a("pause_optimise", jSONObject, bVar);
                    cVar.a(bVar);
                }
            };
            TTDelegateActivity.a(bVar, String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", a(totalBytes - a3)), "继续", "暂停");
            bVar.n(true);
            return true;
        }
        return false;
    }

    private int a(int i) {
        return com.ss.android.socialbase.downloader.g.a.a(i).a("pause_optimise_apk_size", 100) * 1024 * 1024;
    }

    private boolean a(com.ss.android.downloadad.api.a.a aVar) {
        return com.ss.android.downloadlib.g.e.a(aVar).a("pause_optimise_apk_size_switch", 0) == 1 && aVar.q();
    }

    private static String a(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= IjkMediaMeta.AV_CH_STEREO_RIGHT) {
            return (j / IjkMediaMeta.AV_CH_STEREO_RIGHT) + "G";
        } else if (j >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return (j / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "M";
        } else {
            return decimalFormat.format(((float) j) / 1048576.0f) + "M";
        }
    }
}
