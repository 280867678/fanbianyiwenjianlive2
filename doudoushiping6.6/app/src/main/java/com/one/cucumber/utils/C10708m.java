package com.one.cucumber.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Environment;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.one.cucumber.net.net2.BaseModel2;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import org.xutils.common.util.IOUtil;

/* renamed from: com.one.cucumber.utils.m */
/* loaded from: classes4.dex */
public class C10708m {

    /* renamed from: a */
    private static final String f36354a = "<script[^>]*?>[\\s\\S]*?<\\/script>";

    /* renamed from: b */
    private static final String f36355b = "<style[^>]*?>[\\s\\S]*?<\\/style>";

    /* renamed from: c */
    private static final String f36356c = "<[^>]+>";

    /* renamed from: d */
    private static final String f36357d = "\\s*|\t|\r|\n";

    /* renamed from: e */
    private static final String f36358e = "\\&[a-zA-Z]{1,10};";

    /* renamed from: a */
    public static String m36155a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Pattern.compile(f36358e, 2).matcher(Pattern.compile(f36357d, 2).matcher(Pattern.compile(f36356c, 2).matcher(Pattern.compile(f36355b, 2).matcher(Pattern.compile(f36354a, 2).matcher(str).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll("").trim();
    }

    /* renamed from: b */
    public static CharSequence m36146b(String str) {
        return TextUtils.isEmpty(str) ? "" : Html.fromHtml(str);
    }

    /* renamed from: a */
    public static CharSequence m36164a(Context context, @AbstractC0220ap int i, Object... objArr) {
        return m36146b(context.getString(i, objArr));
    }

    /* renamed from: a */
    public static boolean m36162a(@AbstractC0208af Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            ClipData newPlainText = ClipData.newPlainText("", str);
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager == null) {
                return false;
            }
            clipboardManager.setPrimaryClip(newPlainText);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m36165a(@AbstractC0208af Context context) {
        ClipData primaryClip;
        CharSequence text;
        try {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            return (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || (text = primaryClip.getItemAt(0).getText()) == null) ? "" : text.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static void m36150b(@AbstractC0208af Context context) {
        m36162a(context, "");
    }

    /* renamed from: a */
    public static List<String> m36154a(String str, float f, Paint paint) {
        ArrayList arrayList = new ArrayList();
        if (paint.measureText(str) <= f) {
            arrayList.add(str);
        } else {
            int i = 0;
            int length = str.length();
            while (true) {
                int breakText = paint.breakText(str, i, length, true, f, null);
                if (breakText == 0) {
                    break;
                }
                int i2 = breakText + i;
                arrayList.add(str.substring(i, i2));
                i = i2;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static float m36166a(float f, float f2, Paint paint) {
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return (((f2 + f) - fontMetrics.top) - fontMetrics.bottom) / 2.0f;
    }

    /* renamed from: a */
    public static void m36152a(@AbstractC0209ag Bitmap... bitmapArr) {
        if (bitmapArr != null) {
            for (Bitmap bitmap : bitmapArr) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m36151a(@AbstractC0209ag Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable closeable : closeableArr) {
                try {
                    closeable.close();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m36160a(Bitmap bitmap, File file) {
        return m36161a(bitmap, Bitmap.CompressFormat.JPEG, 80, file);
    }

    /* renamed from: a */
    public static boolean m36161a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, File file) {
        Exception e;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                if (m36147b(file)) {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    try {
                        bitmap.compress(compressFormat, i, fileOutputStream2);
                        fileOutputStream2.flush();
                        m36151a(fileOutputStream2);
                        return true;
                    } catch (Exception e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        m36151a(fileOutputStream);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        m36151a(fileOutputStream);
                        throw th;
                    }
                } else {
                    throw new FileNotFoundException("create new dest file（" + file + "）failed");
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static boolean m36157a(File file) {
        try {
            if (!file.exists()) {
                return true;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m36157a(file2);
                }
            }
            return file.delete();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m36147b(File file) {
        if (file.exists() && (file.isDirectory() || !m36157a(file))) {
            return false;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile.exists() || parentFile.mkdirs()) {
                return file.createNewFile();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m36156a(File file, File file2) {
        FileChannel fileChannel;
        Exception e;
        FileChannel fileChannel2;
        FileChannel fileChannel3 = null;
        boolean z = false;
        try {
            if (m36147b(file2)) {
                fileChannel2 = new FileInputStream(file).getChannel();
                try {
                    fileChannel = new FileOutputStream(file2).getChannel();
                } catch (Exception e2) {
                    e = e2;
                    fileChannel3 = fileChannel2;
                    fileChannel = null;
                } catch (Throwable th) {
                    th = th;
                    fileChannel3 = fileChannel2;
                    fileChannel = null;
                }
                try {
                    fileChannel2.transferTo(0L, fileChannel2.size(), fileChannel);
                    z = true;
                } catch (Exception e3) {
                    e = e3;
                    fileChannel3 = fileChannel2;
                    try {
                        e.printStackTrace();
                        IOUtil.closeQuietly(fileChannel3);
                        IOUtil.closeQuietly(fileChannel);
                        return z;
                    } catch (Throwable th2) {
                        th = th2;
                        IOUtil.closeQuietly(fileChannel3);
                        IOUtil.closeQuietly(fileChannel);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel3 = fileChannel2;
                    IOUtil.closeQuietly(fileChannel3);
                    IOUtil.closeQuietly(fileChannel);
                    throw th;
                }
            } else {
                fileChannel2 = null;
                fileChannel = null;
            }
            IOUtil.closeQuietly(fileChannel2);
        } catch (Exception e4) {
            e = e4;
            fileChannel = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
        IOUtil.closeQuietly(fileChannel);
        return z;
    }

    /* renamed from: c */
    public static File m36143c(String str) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory, "/DCIM/Camera/" + str);
    }

    /* renamed from: a */
    public static void m36163a(@AbstractC0208af Context context, File file) {
        try {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m36158a(@AbstractC0209ag BaseModel2<?> baseModel2) {
        return (baseModel2 == null || baseModel2.dataList == null || baseModel2.dataList.isEmpty()) ? false : true;
    }

    /* renamed from: b */
    public static int m36148b(@AbstractC0209ag BaseModel2<?> baseModel2) {
        if (baseModel2 == null || baseModel2.dataList == null) {
            return 0;
        }
        return baseModel2.dataList.size();
    }

    /* renamed from: a */
    public static boolean m36153a(@AbstractC0209ag Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }

    /* renamed from: c */
    public static int m36145c(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static void m36159a(final View view) {
        if (view != null) {
            view.requestFocus();
            view.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$m$opWX_w241CTmMM6yCKQKInjuyOI
                @Override // java.lang.Runnable
                public final void run() {
                    C10708m.m36144c(view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static /* synthetic */ void m36144c(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m36149b(View view) {
        if (view != null) {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.toggleSoftInput(1, 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
