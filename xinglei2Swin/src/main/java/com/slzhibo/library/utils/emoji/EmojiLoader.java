package com.slzhibo.library.utils.emoji;

import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EmojiLoader {
    private EmojiLoader() {
    }

    public static List<Emoji> loadEmojis(InputStream inputStream) throws IOException {
        InputStream inputStream2 = null;
        try {
            JSONArray jSONArray = new JSONArray(inputStreamToString(inputStream));
            inputStream = new ArrayList(jSONArray.length());
            int i = 0;
            while (i < jSONArray.length()) {
                try {
                    Emoji buildEmojiFromJSON = buildEmojiFromJSON(jSONArray.getJSONObject(i));
                    if (buildEmojiFromJSON != null) {
                        inputStream.add(buildEmojiFromJSON);
                    }
                    i++;
                } catch (JSONException e) {
                    JSONException jSONException = e;
                    inputStream2 = inputStream;
                    inputStream = jSONException;
                }
            }
            return inputStream;
        } catch (JSONException e2) {
            inputStream = e2;
            inputStream.printStackTrace();
            return inputStream2;
        }
    }

    private static String inputStreamToString(InputStream inputStream) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        inputStream = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        while (true) {
            String readLine = inputStream.readLine();
            if (readLine != null) {
                stringBuilder.append(readLine);
            } else {
                inputStream.close();
                return stringBuilder.toString();
            }
        }
    }

    protected static Emoji buildEmojiFromJSON(JSONObject jSONObject) throws UnsupportedEncodingException, JSONException {
        String str = "emoji";
        Emoji emoji = null;
        if (!jSONObject.has(str)) {
            return null;
        }
        byte[] bytes = jSONObject.getString(str).getBytes(StandardCharsets.UTF_8);
        str = Application.description;
        if (jSONObject.has(str)) {
            emoji = jSONObject.getString(str);
        }
        String str2 = "supports_fitzpatrick";
        return new Emoji(emoji, jSONObject.has(str2) ? jSONObject.getBoolean(str2) : false, jsonArrayToStringList(jSONObject.getJSONArray("aliases")), jsonArrayToStringList(jSONObject.getJSONArray("tags")), bytes);
    }

    private static List<String> jsonArrayToStringList(JSONArray jSONArray) throws JSONException {
        List<String> arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }
}
