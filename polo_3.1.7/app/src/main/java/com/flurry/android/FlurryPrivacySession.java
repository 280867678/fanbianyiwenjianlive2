package com.flurry.android;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import com.flurry.sdk.eh;
import com.flurry.sdk.ei;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes.dex */
public interface FlurryPrivacySession {

    /* loaded from: classes.dex */
    public interface Callback {
        void failure();

        void success();
    }

    /* loaded from: classes.dex */
    public static class Request implements eh.a {

        /* renamed from: a  reason: collision with root package name */
        public final String f1280a;

        /* renamed from: b  reason: collision with root package name */
        public final String f1281b;

        /* renamed from: c  reason: collision with root package name */
        public final String f1282c;
        public final Callback callback;
        public final Context context;
        public final String verifier = ei.b.a();

        public Request(@NonNull Context context, @Nullable Callback callback) {
            String str;
            this.context = context;
            this.callback = callback;
            this.f1281b = context.getPackageName();
            String str2 = this.verifier;
            MessageDigest a2 = ei.a.a(AESCrypt.HASH_ALGORITHM);
            if (a2 != null) {
                a2.update(str2.getBytes(Charset.defaultCharset()));
                str = Base64.encodeToString(a2.digest(), 11);
            } else {
                str = "";
            }
            this.f1280a = str;
            Locale locale = Locale.getDefault();
            String language = locale.getLanguage();
            language = TextUtils.isEmpty(language) ? eh.a.f1972e : language;
            String country = locale.getCountry();
            country = TextUtils.isEmpty(country) ? eh.a.f1971d : country;
            this.f1282c = language + "-" + country;
        }
    }

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f1283a;

        public a(String str, long j, Request request) {
            this.f1283a = new Uri.Builder().scheme("https").authority("flurry.mydashboard.oath.com").appendQueryParameter("device_session_id", str).appendQueryParameter("expires_in", String.valueOf(j)).appendQueryParameter("device_verifier", request.f1280a).appendQueryParameter("lang", request.f1282c).build();
        }
    }
}
