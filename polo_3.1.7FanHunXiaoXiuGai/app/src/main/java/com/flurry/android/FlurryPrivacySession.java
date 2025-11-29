package com.flurry.android;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import com.flurry.sdk.AbstractC1216eh;
import com.flurry.sdk.C1218ei;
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
    public static class Request implements AbstractC1216eh.AbstractC1217a {

        /* renamed from: a */
        public final String f2036a;

        /* renamed from: b */
        public final String f2037b;

        /* renamed from: c */
        public final String f2038c;
        public final Callback callback;
        public final Context context;
        public final String verifier = C1218ei.C1220b.m19484a();

        public Request(@NonNull Context context, @Nullable Callback callback) {
            String str;
            this.context = context;
            this.callback = callback;
            this.f2037b = context.getPackageName();
            String str2 = this.verifier;
            MessageDigest a = C1218ei.C1219a.m19485a(AESCrypt.HASH_ALGORITHM);
            if (a != null) {
                a.update(str2.getBytes(Charset.defaultCharset()));
                str = Base64.encodeToString(a.digest(), 11);
            } else {
                str = "";
            }
            this.f2036a = str;
            Locale locale = Locale.getDefault();
            String language = locale.getLanguage();
            language = TextUtils.isEmpty(language) ? AbstractC1216eh.AbstractC1217a.f2774e : language;
            String country = locale.getCountry();
            country = TextUtils.isEmpty(country) ? AbstractC1216eh.AbstractC1217a.f2773d : country;
            this.f2038c = language + "-" + country;
        }
    }

    /* renamed from: com.flurry.android.FlurryPrivacySession$a */
    /* loaded from: classes.dex */
    public static class C0936a {

        /* renamed from: a */
        public final Uri f2039a;

        public C0936a(String str, long j, Request request) {
            this.f2039a = new Uri.Builder().scheme("https").authority("flurry.mydashboard.oath.com").appendQueryParameter("device_session_id", str).appendQueryParameter("expires_in", String.valueOf(j)).appendQueryParameter("device_verifier", request.f2036a).appendQueryParameter("lang", request.f2038c).build();
        }
    }
}
