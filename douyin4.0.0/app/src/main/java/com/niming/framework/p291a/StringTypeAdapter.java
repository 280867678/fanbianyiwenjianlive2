package com.niming.framework.p291a;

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
    public void mo12166a(JsonWriter cVar, String str) throws IOException {
        if (str == null) {
            cVar.mo16014f();
        } else {
            cVar.mo16024b(str);
        }
    }

    /* renamed from: a */
    public String mo12164b(JsonReader aVar) throws IOException {
        JsonToken f = aVar.mo16058f();
        switch (f) {
            case STRING:
                return aVar.mo16056h();
            case BEGIN_ARRAY:
                JsonArray hVar = new JsonArray();
                aVar.mo16072a();
                while (aVar.mo16059e()) {
                    hVar.m16358a(aVar.mo16056h());
                }
                aVar.mo16067b();
                return hVar.toString();
            case NULL:
                aVar.mo16054j();
                return null;
            case NUMBER:
                return aVar.mo16056h();
            default:
                throw new JsonParseException("Expected String but was " + f);
        }
    }

    /* renamed from: b */
    public static boolean m12163b(String str) {
        return !TextUtils.isEmpty(str) && (str.equalsIgnoreCase("true") || !str.equals("0"));
    }
}
