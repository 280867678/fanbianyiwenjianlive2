package d.e.b.h;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IParseByJson.java */
/* loaded from: classes.dex */
public interface i<T> {
    JSONObject a(T t);

    T parse(JSONObject jSONObject) throws JSONException;
}
