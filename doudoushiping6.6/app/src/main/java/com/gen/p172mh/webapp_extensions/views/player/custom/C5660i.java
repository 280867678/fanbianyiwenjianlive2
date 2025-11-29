package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.common.use.util.PathUtils;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.MD5Utils;
import com.one.cucumber.utils.C10723w;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.List;
import java.util.concurrent.ExecutionException;
import p026c.p027a.C1002b;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.i */
/* loaded from: classes4.dex */
public class C5660i {

    /* renamed from: a */
    public static String f16420a = ".pre";

    /* renamed from: b */
    public static String f16421b = PathUtils.getExternalStoragePath() + File.separator + "previewImg";

    /* renamed from: c */
    public static String f16422c = "hlw_";

    /* renamed from: d */
    public static String f16423d = f16422c + "l_";

    /* renamed from: e */
    private static int f16424e = 0;

    /* renamed from: a */
    public static void m51703a(String str, List list, ImageView imageView) {
        try {
            String str2 = URLDecoder.decode(str + list.get(1), "utf-8").split("#")[0];
            File file = new File(f16421b);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str3 = f16421b + File.separator + f16422c + MD5Utils.to32Str(list.get(1).toString()) + C10723w.f36402a;
            Logger.m51441i(str3);
            new C56611(str3, imageView, URLDecoder.decode(str + list.get(1), "utf-8").split("#")[1].split("=")[1].split(C16737c.f52602r), str2).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.i$1 */
    /* loaded from: classes4.dex */
    static class C56611 extends Thread {

        /* renamed from: a */
        File f16425a;

        /* renamed from: b */
        Bitmap f16426b = null;

        /* renamed from: c */
        final /* synthetic */ String f16427c;

        /* renamed from: d */
        final /* synthetic */ ImageView f16428d;

        /* renamed from: e */
        final /* synthetic */ String[] f16429e;

        /* renamed from: f */
        final /* synthetic */ String f16430f;

        C56611(String str, ImageView imageView, String[] strArr, String str2) {
            this.f16427c = str;
            this.f16428d = imageView;
            this.f16429e = strArr;
            this.f16430f = str2;
            this.f16425a = new File(this.f16427c);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                if (this.f16425a.exists()) {
                    Logger.m51441i(this.f16425a.getPath());
                    this.f16426b = Glide.with(this.f16428d.getContext()).asBitmap().load(this.f16425a).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true)).into(Integer.valueOf(this.f16429e[2]).intValue() * 5, Integer.valueOf(this.f16429e[3]).intValue() * 5).get();
                } else {
                    Logger.m51441i(this.f16430f);
                    this.f16426b = Glide.with(this.f16428d.getContext()).asBitmap().load(this.f16430f).into(Integer.valueOf(this.f16429e[2]).intValue() * 5, Integer.valueOf(this.f16429e[3]).intValue() * 5).get();
                    C5660i.m51704a(this.f16426b, this.f16427c);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e2) {
                e2.printStackTrace();
            }
            this.f16428d.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.custom.i.1.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C5660i.m51702a(C56611.this.f16429e, C56611.this.f16426b, C56611.this.f16428d);
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m51702a(String[] strArr, Bitmap bitmap, final ImageView imageView) {
        final Bitmap createBitmap = Bitmap.createBitmap(bitmap, Integer.valueOf(strArr[0]).intValue(), Integer.valueOf(strArr[1]).intValue(), Integer.valueOf(strArr[2]).intValue(), Integer.valueOf(strArr[3]).intValue());
        imageView.post(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.custom.i.2
            @Override // java.lang.Runnable
            public void run() {
                imageView.setImageBitmap(createBitmap);
            }
        });
    }

    /* renamed from: a */
    public static void m51704a(Bitmap bitmap, String str) {
        C1002b.AbstractC1005b a = C1002b.m70391a("previewUtil");
        a.mo70352c("save path==" + str, new Object[0]);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        try {
            File file = new File(str);
            file.createNewFile();
            bitmap.compress(compressFormat, 100, new FileOutputStream(file, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
