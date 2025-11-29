package com.google.android.gms.common.internal;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes.dex */
public final class zzg {

    /* renamed from: a */
    public static final Uri f20028a;

    /* renamed from: b */
    public static final Uri f20029b;

    static {
        Uri parse = Uri.parse("https://plus.google.com/");
        f20028a = parse;
        f20029b = parse.buildUpon().appendPath("circles").appendPath("find").build();
    }

    /* renamed from: a */
    public static Intent m24786a(String str) {
        Uri fromParts = Uri.fromParts("package", str, null);
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(fromParts);
        return intent;
    }

    /* renamed from: a */
    public static Intent m24785a(String str, @Nullable String str2) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter(VUserManagerService.ATTR_ID, str);
        if (!TextUtils.isEmpty(str2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", str2);
        }
        intent.setData(appendQueryParameter.build());
        intent.setPackage("com.android.vending");
        intent.addFlags(SKWinNTUtils.MEM_RESET);
        return intent;
    }

    /* renamed from: a */
    public static Intent m24787a() {
        Intent intent = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
        intent.setPackage("com.google.android.wearable.app");
        return intent;
    }
}
