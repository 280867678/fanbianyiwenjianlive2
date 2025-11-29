package com.niming.framework.p291a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import com.blankj.utilcode.util.C1973bg;

/* renamed from: com.niming.framework.a.c */
/* loaded from: classes2.dex */
public final class ClipboardUtils {
    private ClipboardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m12185a(CharSequence charSequence) {
        ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", charSequence));
    }

    /* renamed from: a */
    public static CharSequence m12188a() {
        ClipData primaryClip = ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).coerceToText(C1973bg.m29992a());
    }

    /* renamed from: a */
    public static void m12186a(Uri uri) {
        ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).setPrimaryClip(ClipData.newUri(C1973bg.m29992a().getContentResolver(), "uri", uri));
    }

    /* renamed from: b */
    public static Uri m12184b() {
        ClipData primaryClip = ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).getUri();
    }

    /* renamed from: a */
    public static void m12187a(Intent intent) {
        ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).setPrimaryClip(ClipData.newIntent("intent", intent));
    }

    /* renamed from: c */
    public static Intent m12183c() {
        ClipData primaryClip = ((ClipboardManager) C1973bg.m29992a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).getIntent();
    }
}
