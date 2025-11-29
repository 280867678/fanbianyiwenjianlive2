package com.niming.framework.p267a;

import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* renamed from: com.niming.framework.a.h */
/* loaded from: classes2.dex */
public class StringTypeAdapter extends TypeAdapter<String> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9776a(JsonWriter cVar, String str) throws IOException {
        if (str == null) {
            cVar.mo13429f();
        } else {
            cVar.mo13439b(str);
        }
    }

    /* renamed from: a */
    public String mo9774b(JsonReader aVar) throws IOException {
        JsonToken f = aVar.mo13473f();
        switch (f) {
            case STRING:
                return aVar.mo13471h();
            case BEGIN_ARRAY:
                JsonArray hVar = new JsonArray();
                aVar.mo13487a();
                while (aVar.mo13474e()) {
                    hVar.m13773a(aVar.mo13471h());
                }
                aVar.mo13482b();
                return hVar.toString();
            case NULL:
                aVar.mo13469j();
                return null;
            case NUMBER:
                return aVar.mo13471h();
            default:
                throw new JsonParseException("Expected String but was " + f);
        }
    }

    /* renamed from: b */
    public static boolean m9773b(String str) {
        return !TextUtils.isEmpty(str) && (str.equalsIgnoreCase("true") || !str.equals("0"));
    }
}
