package tencent.p344ka;

import android.content.Context;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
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
import tencent.p189fa.HeartBeatController;
import tencent.p220ga.Provider;
import tencent.p251ha.FirebaseInstallationsException;
import tencent.p344ka.AutoValue_TokenResult;
import tencent.p344ka.InstallationResponse;
import tencent.p344ka.TokenResult;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.ka.c */
/* loaded from: classes.dex */
public class FirebaseInstallationServiceClient {

    /* renamed from: d */
    public static final Pattern f12759d = Pattern.compile("[0-9]+s");

    /* renamed from: e */
    public static final Charset f12760e = Charset.forName("UTF-8");

    /* renamed from: a */
    public final Context f12761a;

    /* renamed from: b */
    public final Provider<HeartBeatController> f12762b;

    /* renamed from: c */
    public final RequestLimiter f12763c = new RequestLimiter();

    public FirebaseInstallationServiceClient(Context context, Provider<HeartBeatController> bVar) {
        this.f12761a = context;
        this.f12762b = bVar;
    }

    /* renamed from: b */
    public static void m7395b(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        String str4 = null;
        if (errorStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f12760e));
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
                str4 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
            } catch (IOException unused) {
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
        }
        if (!TextUtils.isEmpty(str4)) {
            Log.w("Firebase-Installations", str4);
            Object[] objArr = new Object[3];
            objArr[0] = str2;
            objArr[1] = str3;
            objArr[2] = TextUtils.isEmpty(str) ? "" : outline.m3662D(", ", str);
            Log.w("Firebase-Installations", String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", objArr));
        }
    }

    /* renamed from: d */
    public static long m7393d(String str) {
        C5817h0.m2451i(f12759d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* renamed from: i */
    public static void m7388i(URLConnection uRLConnection, byte[] bArr) {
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

    /* renamed from: a */
    public final URL m7396a(String str) {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e) {
            throw new FirebaseInstallationsException(e.getMessage(), FirebaseInstallationsException.EnumC2247a.UNAVAILABLE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009d A[Catch: NameNotFoundException -> 0x00e0, TryCatch #2 {NameNotFoundException -> 0x00e0, blocks: (B:12:0x0066, B:14:0x0080, B:16:0x0084, B:19:0x008d, B:22:0x009d, B:23:0x00b8, B:25:0x00c2, B:26:0x00db), top: B:35:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8 A[Catch: NameNotFoundException -> 0x00e0, TryCatch #2 {NameNotFoundException -> 0x00e0, blocks: (B:12:0x0066, B:14:0x0080, B:16:0x0084, B:19:0x008d, B:22:0x009d, B:23:0x00b8, B:25:0x00c2, B:26:0x00db), top: B:35:0x0066 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.HttpURLConnection m7394c(java.net.URL r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p344ka.FirebaseInstallationServiceClient.m7394c(java.net.URL, java.lang.String):java.net.HttpURLConnection");
    }

    /* renamed from: e */
    public final InstallationResponse m7392e(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f12760e));
        TokenResult.AbstractC2884a a = TokenResult.m7380a();
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        String str3 = null;
        TokenResult fVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("name")) {
                str = jsonReader.nextString();
            } else if (nextName.equals("fid")) {
                str2 = jsonReader.nextString();
            } else if (nextName.equals("refreshToken")) {
                str3 = jsonReader.nextString();
            } else if (nextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    if (nextName2.equals("token")) {
                        ((AutoValue_TokenResult.C2882b) a).f12756a = jsonReader.nextString();
                    } else if (nextName2.equals("expiresIn")) {
                        a.mo7375b(m7393d(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                fVar = a.mo7376a();
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return new AutoValue_InstallationResponse(str, str2, str3, fVar, InstallationResponse.EnumC2883a.OK, null);
    }

    /* renamed from: f */
    public final TokenResult m7391f(HttpURLConnection httpURLConnection) {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f12760e));
        TokenResult.AbstractC2884a a = TokenResult.m7380a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (nextName.equals("token")) {
                ((AutoValue_TokenResult.C2882b) a).f12756a = jsonReader.nextString();
            } else if (nextName.equals("expiresIn")) {
                a.mo7375b(m7393d(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        AutoValue_TokenResult.C2882b bVar = (AutoValue_TokenResult.C2882b) a;
        bVar.f12758c = TokenResult.EnumC2885b.OK;
        return bVar.mo7376a();
    }

    /* renamed from: g */
    public final void m7390g(HttpURLConnection httpURLConnection, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:17.0.1");
            m7388i(httpURLConnection, jSONObject.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: h */
    public final void m7389h(HttpURLConnection httpURLConnection) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:17.0.1");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            m7388i(httpURLConnection, jSONObject2.toString().getBytes("UTF-8"));
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }
}
