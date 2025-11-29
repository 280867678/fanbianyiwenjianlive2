package com.umeng.socialize.net.dplus.cache;

import android.text.TextUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.utils.C16502a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.dplus.cache.d */
/* loaded from: classes5.dex */
public class C16421d {
    /* renamed from: a */
    public static String m22861a() {
        return "dpluscache";
    }

    /* renamed from: a */
    public static boolean m22856a(JSONObject jSONObject, File file) throws JSONException, IOException {
        if (file.exists()) {
            String a = m22860a(file);
            return m22858a(a + C16737c.f52602r + jSONObject, file);
        }
        file.createNewFile();
        return m22858a(jSONObject.toString(), file);
    }

    /* renamed from: a */
    private static JSONObject m22857a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(C16398a.f51310e)) == null) {
            return new JSONObject();
        }
        return optJSONObject.optJSONObject("share");
    }

    /* renamed from: a */
    private static boolean m22858a(String str, File file) {
        Throwable th;
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(C16502a.m22599a().openFileOutput(file.getName(), 0)));
            try {
                bufferedWriter2.write(str);
                try {
                    bufferedWriter2.close();
                } catch (Exception unused) {
                }
                return true;
            } catch (Exception unused2) {
                bufferedWriter = bufferedWriter2;
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (Exception unused3) {
                    }
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
                if (bufferedWriter != null) {
                    try {
                        bufferedWriter.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static String m22860a(File file) {
        Throwable th;
        Exception e;
        if (!file.exists()) {
            return "";
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(C16502a.m22599a().openFileInput(file.getName())));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                        return "";
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                String sb2 = sb.toString();
                try {
                    bufferedReader2.close();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
                return sb2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* renamed from: b */
    public static boolean m22855b(File file) {
        return file.delete();
    }

    /* renamed from: a */
    public static File m22859a(String str) {
        if (C16502a.m22599a() == null) {
            return null;
        }
        String packageName = C16502a.m22599a().getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        String str2 = File.separator + "data" + File.separator + "data" + File.separator + packageName + File.separator + "files" + File.separator + str;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        File file = new File(str2);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }
}
