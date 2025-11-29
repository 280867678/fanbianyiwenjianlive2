package com.niming.framework.p267a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import com.blankj.utilcode.util.Utils;
import com.google.android.exoplayer2.util.MimeTypes;

/* renamed from: com.niming.framework.a.c */
/* loaded from: classes2.dex */
public final class ClipboardUtils {
    private ClipboardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m9795a(CharSequence charSequence) {
        ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(MimeTypes.f18429c, charSequence));
    }

    /* renamed from: a */
    public static CharSequence m9798a() {
        ClipData primaryClip = ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).coerceToText(Utils.m27424a());
    }

    /* renamed from: a */
    public static void m9796a(Uri uri) {
        ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).setPrimaryClip(ClipData.newUri(Utils.m27424a().getContentResolver(), "uri", uri));
    }

    /* renamed from: b */
    public static Uri m9794b() {
        ClipData primaryClip = ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).getUri();
    }

    /* renamed from: a */
    public static void m9797a(Intent intent) {
        ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).setPrimaryClip(ClipData.newIntent("intent", intent));
    }

    /* renamed from: c */
    public static Intent m9793c() {
        ClipData primaryClip = ((ClipboardManager) Utils.m27424a().getSystemService("clipboard")).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return null;
        }
        return primaryClip.getItemAt(0).getIntent();
    }
}
