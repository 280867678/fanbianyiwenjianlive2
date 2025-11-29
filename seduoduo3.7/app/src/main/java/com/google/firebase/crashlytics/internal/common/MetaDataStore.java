package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.Logger;
import com.lody.virtual.client.stub.ChooseTypeAndAccountActivity;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class MetaDataStore {

    /* renamed from: a */
    public static final Charset f27041a = Charset.forName("UTF-8");

    /* renamed from: b */
    public final File f27042b;

    public MetaDataStore(File file) {
        this.f27042b = file;
    }

    /* renamed from: c */
    public static UserMetadata m16261c(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        UserMetadata userMetadata = new UserMetadata();
        userMetadata.m16232b(m16263a(jSONObject, ChooseTypeAndAccountActivity.KEY_USER_ID));
        return userMetadata;
    }

    /* renamed from: a */
    public void m16266a(String str, UserMetadata userMetadata) {
        Throwable th;
        Exception e;
        String a;
        BufferedWriter bufferedWriter;
        File b = m16262b(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                a = m16268a(userMetadata);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), f27041a));
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(a);
            bufferedWriter.flush();
            CommonUtils.m16482a((Closeable) bufferedWriter, "Failed to close user metadata file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Logger.m16548a().m16543b("Error serializing user metadata.", e);
            CommonUtils.m16482a((Closeable) bufferedWriter2, "Failed to close user metadata file.");
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.m16482a((Closeable) bufferedWriter2, "Failed to close user metadata file.");
            throw th;
        }
    }

    @NonNull
    /* renamed from: b */
    public File m16262b(String str) {
        File file = this.f27042b;
        return new File(file, str + "user.meta");
    }

    /* renamed from: d */
    public UserMetadata m16260d(String str) {
        Throwable th;
        Exception e;
        FileInputStream fileInputStream;
        File b = m16262b(str);
        if (!b.exists()) {
            return new UserMetadata();
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(b);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            UserMetadata c = m16261c(CommonUtils.m16467b(fileInputStream));
            CommonUtils.m16482a((Closeable) fileInputStream, "Failed to close user metadata file.");
            return c;
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            Logger.m16548a().m16543b("Error deserializing user metadata.", e);
            CommonUtils.m16482a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            return new UserMetadata();
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            CommonUtils.m16482a((Closeable) fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: a */
    public void m16265a(String str, Map<String, String> map) {
        Throwable th;
        Exception e;
        String a;
        BufferedWriter bufferedWriter;
        File a2 = m16267a(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                a = m16264a(map);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(a2), f27041a));
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedWriter.write(a);
            bufferedWriter.flush();
            CommonUtils.m16482a((Closeable) bufferedWriter, "Failed to close key/value metadata file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Logger.m16548a().m16543b("Error serializing key/value metadata.", e);
            CommonUtils.m16482a((Closeable) bufferedWriter2, "Failed to close key/value metadata file.");
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.m16482a((Closeable) bufferedWriter2, "Failed to close key/value metadata file.");
            throw th;
        }
    }

    @NonNull
    /* renamed from: a */
    public File m16267a(String str) {
        File file = this.f27042b;
        return new File(file, str + "keys.meta");
    }

    /* renamed from: a */
    public static String m16268a(final UserMetadata userMetadata) throws JSONException {
        return new JSONObject() { // from class: com.google.firebase.crashlytics.internal.common.MetaDataStore.1
            {
                put(ChooseTypeAndAccountActivity.KEY_USER_ID, UserMetadata.this.m16233b());
            }
        }.toString();
    }

    /* renamed from: a */
    public static String m16264a(Map<String, String> map) throws JSONException {
        return new JSONObject(map).toString();
    }

    /* renamed from: a */
    public static String m16263a(JSONObject jSONObject, String str) {
        if (!jSONObject.isNull(str)) {
            return jSONObject.optString(str, null);
        }
        return null;
    }
}
