package com.hex.wanshiwu.download.version_update.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ApkUtils {
    @Nullable
    /* renamed from: a */
    public static Intent m14904a(Context context, String str) {
        return m14905a(context, new File(str));
    }

    /* renamed from: a */
    public static Intent m14905a(Context context, File file) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            if (Build.VERSION.SDK_INT > 23) {
                Uri a = FileProvider.m40138a(context, "com.aiyouni.sdd67.file.provider", file);
                intent.addFlags(1);
                intent.setDataAndType(a, "application/vnd.android.package-archive");
            } else {
                intent.setDataAndType(m14903a(file), "application/vnd.android.package-archive");
            }
            return intent;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Uri m14903a(File file) {
        try {
            new ProcessBuilder("chmod", "777", file.toString()).start();
        } catch (IOException unused) {
        }
        return Uri.fromFile(file);
    }
}
