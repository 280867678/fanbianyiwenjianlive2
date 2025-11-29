package p067e.slzhibo.library.utils.p433h0;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: e.t.a.i.h0.c */
/* loaded from: classes2.dex */
public class EmojiLoader {
    /* renamed from: a */
    public static String m1513a(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb.append(readLine);
            } else {
                bufferedReader.close();
                return sb.toString();
            }
        }
    }

    /* renamed from: b */
    public static List<Emoji> m1510b(InputStream inputStream) throws IOException {
        JSONException e;
        ArrayList arrayList = null;
        try {
            JSONArray jSONArray = new JSONArray(m1513a(inputStream));
            ArrayList arrayList2 = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    Emoji a = m1511a(jSONArray.getJSONObject(i));
                    if (a != null) {
                        arrayList2.add(a);
                    }
                } catch (JSONException e2) {
                    e = e2;
                    arrayList = arrayList2;
                    e.printStackTrace();
                    return arrayList;
                }
            }
            return arrayList2;
        } catch (JSONException e3) {
            e = e3;
        }
    }

    /* renamed from: a */
    public static Emoji m1511a(JSONObject jSONObject) throws UnsupportedEncodingException, JSONException {
        String str = null;
        if (!jSONObject.has("emoji")) {
            return null;
        }
        byte[] bytes = jSONObject.getString("emoji").getBytes("UTF-8");
        if (jSONObject.has("description")) {
            str = jSONObject.getString("description");
        }
        return new Emoji(str, jSONObject.has("supports_fitzpatrick") ? jSONObject.getBoolean("supports_fitzpatrick") : false, m1512a(jSONObject.getJSONArray("aliases")), m1512a(jSONObject.getJSONArray("tags")), bytes);
    }

    /* renamed from: a */
    public static List<String> m1512a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }
}
