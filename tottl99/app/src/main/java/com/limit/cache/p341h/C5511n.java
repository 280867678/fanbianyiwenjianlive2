package com.limit.cache.p341h;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import p063c.p089d.p090a.p093l.C1441g;

/* renamed from: com.limit.cache.h.n */
/* loaded from: classes.dex */
public class C5511n {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ void m24469a(View view, String str, Activity activity) {
        m24471c(view.getDrawingCache(), str, activity);
        view.destroyDrawingCache();
    }

    /* renamed from: b */
    public static void m24470b(final View view, final Activity activity, final String str) {
        if (view == null) {
            return;
        }
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        view.postDelayed(new Runnable() { // from class: com.limit.cache.h.c
            @Override // java.lang.Runnable
            public final void run() {
                C5511n.m24469a(view, str, activity);
            }
        }, 100L);
    }

    /* renamed from: c */
    private static void m24471c(Bitmap bitmap, String str, Activity activity) {
        if (bitmap == null) {
            C1441g.m7356d("savePicture", "savePicture: ------------------图片为空------");
            return;
        }
        File file = new File(Environment.getExternalStorageDirectory(), "limit");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, str);
        try {
            if (!file2.exists()) {
                file2.createNewFile();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            MediaStore.Images.Media.insertImage(activity.getContentResolver(), file2.getAbsolutePath(), str, (String) null);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + file2.getPath())));
        Toast.makeText(activity, "保存成功!", 0).show();
    }
}
