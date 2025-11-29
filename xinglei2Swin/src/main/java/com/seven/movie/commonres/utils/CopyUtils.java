package com.seven.movie.commonres.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;

public class CopyUtils {
    public static void copyText(Context context, String str) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        str = ClipData.newPlainText("Label", str);
        Toast.makeText(context, "复制成功", 0).show();
        clipboardManager.setPrimaryClip(str);
    }

    public static void copyText(Context context, String str, String str2) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        str = ClipData.newPlainText("Label", str);
        Toast.makeText(context, str2, 0).show();
        clipboardManager.setPrimaryClip(str);
    }

    public static String getClipboardContentTest(Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        if (clipboardManager != null) {
            context = clipboardManager.getPrimaryClip();
            if (context != null) {
                context = context.getItemAt(0);
                if (context != null) {
                    return context.getText().toString();
                }
            }
        }
        return null;
    }
}
