package com.seven.movie.commonres.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;

/* loaded from: classes10.dex */
public class CopyUtils {
    public static void copyText(Context context, String str) {
        ClipData newPlainText = ClipData.newPlainText("Label", str);
        Toast.makeText(context, "复制成功", 0).show();
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(newPlainText);
    }

    public static void copyText(Context context, String str, String str2) {
        ClipData newPlainText = ClipData.newPlainText("Label", str);
        Toast.makeText(context, str2, 0).show();
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(newPlainText);
    }

    public static String getClipboardContentTest(Context context) {
        ClipData primaryClip;
        ClipData.Item itemAt;
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || (itemAt = primaryClip.getItemAt(0)) == null) {
            return null;
        }
        return itemAt.getText().toString();
    }
}
