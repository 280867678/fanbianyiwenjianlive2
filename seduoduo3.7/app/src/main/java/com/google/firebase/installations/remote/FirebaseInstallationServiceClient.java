package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import com.lody.virtual.server.p371pm.VUserManagerService;
import de.robv.android.xposed.callbacks.XCallback;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class FirebaseInstallationServiceClient {

    /* renamed from: a */
    public static final Pattern f27597a = Pattern.compile("[0-9]+s");

    /* renamed from: b */
    public static final Charset f27598b = Charset.forName("UTF-8");

    /* renamed from: c */
    public final Context f27599c;

    /* renamed from: d */
    public final UserAgentPublisher f27600d;

    /* renamed from: e */
    public final HeartBeatInfo f27601e;

    public FirebaseInstallationServiceClient(@NonNull Context context, @Nullable UserAgentPublisher userAgentPublisher, @Nullable HeartBeatInfo heartBeatInfo) {
        this.f27599c = context;
        this.f27600d = userAgentPublisher;
        this.f27601e = heartBeatInfo;
    }

    /* renamed from: c */
    public static void m15499c() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    @NonNull
    /* renamed from: a */
    public InstallationResponse m15510a(@NonNull String str, @Nullable String str2, @NonNull String str3, @NonNull String str4, @Nullable String str5) throws FirebaseInstallationsException {
        int responseCode;
        int i = 0;
        URL a = m15514a(String.format("projects/%s/installations", str3));
        while (i <= 1) {
            HttpURLConnection a2 = m15506a(a, str);
            try {
                a2.setRequestMethod("POST");
                a2.setDoOutput(true);
                if (str5 != null) {
                    a2.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                }
                m15508a(a2, str2, str4);
                responseCode = a2.getResponseCode();
            } catch (IOException unused) {
            } catch (Throwable th) {
                a2.disconnect();
                throw th;
            }
            if (responseCode == 200) {
                InstallationResponse a3 = m15509a(a2);
                a2.disconnect();
                return a3;
            }
            m15507a(a2, str4, str, str3);
            if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                m15499c();
                InstallationResponse a4 = InstallationResponse.m15496a().mo15489a(InstallationResponse.ResponseCode.BAD_CONFIG).mo15490a();
                a2.disconnect();
                return a4;
            }
            i++;
            a2.disconnect();
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    @NonNull
    /* renamed from: b */
    public TokenResult m15501b(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) throws FirebaseInstallationsException {
        int responseCode;
        int i = 0;
        URL a = m15514a(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        while (i <= 1) {
            HttpURLConnection a2 = m15506a(a, str);
            try {
                a2.setRequestMethod("POST");
                a2.addRequestProperty("Authorization", "FIS_v2 " + str4);
                m15497d(a2);
                responseCode = a2.getResponseCode();
            } catch (IOException unused) {
            } catch (Throwable th) {
                a2.disconnect();
                throw th;
            }
            if (responseCode == 200) {
                TokenResult c = m15498c(a2);
                a2.disconnect();
                return c;
            }
            m15507a(a2, (String) null, str, str3);
            if (!(responseCode == 401 || responseCode == 404)) {
                if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                    m15499c();
                    TokenResult a3 = TokenResult.m15484a().mo15478a(TokenResult.ResponseCode.BAD_CONFIG).mo15480a();
                    a2.disconnect();
                    return a3;
                }
                i++;
                a2.disconnect();
            }
            TokenResult a4 = TokenResult.m15484a().mo15478a(TokenResult.ResponseCode.AUTH_ERROR).mo15480a();
            a2.disconnect();
            return a4;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: d */
    public final void m15497d(HttpURLConnection httpURLConnection) throws IOException {
        m15505a(httpURLConnection, m15504a(m15515a()));
    }

    /* renamed from: c */
    public final TokenResult m15498c(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f27598b));
        TokenResult.Builder a = TokenResult.m15484a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("token")) {
                a.mo15477a(jsonReader.nextString());
            } else if (nextName.equals("expiresIn")) {
                a.mo15479a(m15502b(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return a.mo15478a(TokenResult.ResponseCode.OK).mo15480a();
    }

    /* renamed from: a */
    public final void m15508a(HttpURLConnection httpURLConnection, @Nullable String str, @NonNull String str2) throws IOException {
        m15505a(httpURLConnection, m15504a(m15513a(str, str2)));
    }

    /* renamed from: a */
    public static byte[] m15504a(JSONObject jSONObject) throws IOException {
        return jSONObject.toString().getBytes("UTF-8");
    }

    /* renamed from: b */
    public final String m15503b() {
        try {
            byte[] a = AndroidUtilsLight.m24767a(this.f27599c, this.f27599c.getPackageName());
            if (a != null) {
                return Hex.m24747a(a, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f27599c.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ContentValues", "No such package: " + this.f27599c.getPackageName(), e);
            return null;
        }
    }

    /* renamed from: a */
    public static void m15505a(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream != null) {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            try {
                gZIPOutputStream.write(bArr);
            } finally {
                try {
                    gZIPOutputStream.close();
                    outputStream.close();
                } catch (IOException unused) {
                }
            }
        } else {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
    }

    @VisibleForTesting
    /* renamed from: b */
    public static long m15502b(String str) {
        Preconditions.m24853a(f27597a.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    @Nullable
    /* renamed from: b */
    public static String m15500b(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f27598b));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb.append(readLine);
                    sb.append('\n');
                }
                String format = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return format;
            } catch (IOException unused2) {
                return null;
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static JSONObject m15513a(@Nullable String str, @NonNull String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:16.3.3");
            return jSONObject;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: a */
    public static JSONObject m15515a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:16.3.3");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    @NonNull
    /* renamed from: a */
    public void m15511a(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) throws FirebaseInstallationsException {
        int responseCode;
        int i = 0;
        URL a = m15514a(String.format("projects/%s/installations/%s", str3, str2));
        while (i <= 1) {
            HttpURLConnection a2 = m15506a(a, str);
            try {
                a2.setRequestMethod("DELETE");
                a2.addRequestProperty("Authorization", "FIS_v2 " + str4);
                responseCode = a2.getResponseCode();
            } catch (IOException unused) {
            } catch (Throwable th) {
                a2.disconnect();
                throw th;
            }
            if (!(responseCode == 200 || responseCode == 401 || responseCode == 404)) {
                m15507a(a2, (String) null, str, str3);
                if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                    m15499c();
                    throw new FirebaseInstallationsException("Bad config while trying to delete FID", FirebaseInstallationsException.Status.BAD_CONFIG);
                    break;
                }
                i++;
                a2.disconnect();
            }
            a2.disconnect();
            return;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: a */
    public final URL m15514a(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new FirebaseInstallationsException(e.getMessage(), FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* renamed from: a */
    public final HttpURLConnection m15506a(URL url, String str) throws FirebaseInstallationsException {
        HeartBeatInfo.HeartBeat a;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(XCallback.PRIORITY_HIGHEST);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(XCallback.PRIORITY_HIGHEST);
            httpURLConnection.addRequestProperty("Content-Type", "application/json");
            httpURLConnection.addRequestProperty("Accept", "application/json");
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f27599c.getPackageName());
            HeartBeatInfo heartBeatInfo = this.f27601e;
            if (!(heartBeatInfo == null || this.f27600d == null || (a = heartBeatInfo.mo15608a("fire-installations-id")) == HeartBeatInfo.HeartBeat.NONE)) {
                httpURLConnection.addRequestProperty("x-firebase-client", this.f27600d.getUserAgent());
                httpURLConnection.addRequestProperty("x-firebase-client-log-type", Integer.toString(a.m15607c()));
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m15503b());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* renamed from: a */
    public final InstallationResponse m15509a(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f27598b));
        TokenResult.Builder a = TokenResult.m15484a();
        InstallationResponse.Builder a2 = InstallationResponse.m15496a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals(VUserManagerService.TAG_NAME)) {
                a2.mo15485c(jsonReader.nextString());
            } else if (nextName.equals("fid")) {
                a2.mo15487a(jsonReader.nextString());
            } else if (nextName.equals("refreshToken")) {
                a2.mo15486b(jsonReader.nextString());
            } else if (nextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if (nextName2.equals("token")) {
                        a.mo15477a(jsonReader.nextString());
                    } else if (nextName2.equals("expiresIn")) {
                        a.mo15479a(m15502b(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                a2.mo15488a(a.mo15480a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return a2.mo15489a(InstallationResponse.ResponseCode.OK).mo15490a();
    }

    /* renamed from: a */
    public static void m15507a(HttpURLConnection httpURLConnection, @Nullable String str, @NonNull String str2, @NonNull String str3) {
        String b = m15500b(httpURLConnection);
        if (!TextUtils.isEmpty(b)) {
            Log.w("Firebase-Installations", b);
            Log.w("Firebase-Installations", m15512a(str, str2, str3));
        }
    }

    /* renamed from: a */
    public static String m15512a(@Nullable String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        Object[] objArr = new Object[3];
        objArr[0] = str2;
        objArr[1] = str3;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        objArr[2] = str4;
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", objArr);
    }
}
