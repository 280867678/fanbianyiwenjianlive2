package d.e.b.h;

import android.os.Build;
import com.duoduo.data.model.Video;
import com.duoduo.util.k0;
import com.duoduo.util.s;
import d.e.b.e.c;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
/* compiled from: VideoParser.java */
/* loaded from: classes.dex */
public abstract class r extends Enum<r> implements i<Video> {
    public static final r Network = new a("Network", 0);
    public static final r Local = new r("Local", 1) { // from class: d.e.b.h.r.b
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.r
        public JSONObject a(Video video) {
            HashMap hashMap = new HashMap();
            hashMap.put("rid", String.valueOf(video.f3577a));
            hashMap.put("name", video.f3578b);
            hashMap.put("duration", String.valueOf(video.f3582f));
            hashMap.put("filepath", video.u);
            return new JSONObject(hashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.r, d.e.b.h.i
        public Video parse(JSONObject jSONObject) throws JSONException {
            Video video = new Video();
            video.f3578b = jSONObject.getString("name");
            String string = jSONObject.getString("duration");
            if (!k0.e(string)) {
                video.f3582f = Integer.parseInt(string);
            }
            video.f3577a = jSONObject.getInt("rid");
            video.u = jSONObject.getString("filepath");
            return video;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ r[] f8090a = {Network, Local};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier removed */
    /* compiled from: VideoParser.java */
    /* loaded from: classes.dex */
    static class a extends r {
        a(String str, int i2) {
            super(str, i2, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.r
        public JSONObject a(Video video) {
            return null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // d.e.b.h.r, d.e.b.h.i
        public Video parse(JSONObject jSONObject) throws JSONException {
            Video video = new Video();
            video.f3577a = s.a(jSONObject, "Id", 0);
            video.f3578b = s.a(jSONObject, c.NAME, "");
            video.s = s.a(jSONObject, "Desc", "");
            video.f3582f = s.a(jSONObject, "Duration", 0);
            video.f3586j = s.a(jSONObject, "Aspect", 0.0d);
            video.l = s.a(jSONObject, "PlCntAll", 0);
            video.n = s.a(jSONObject, "FavCntAll", 0);
            video.o = s.a(jSONObject, "CmtCntAll", 0);
            video.f3579c = s.a(jSONObject, "UserId", 0);
            video.f3580d = s.a(jSONObject, "User", (String) null);
            video.f3581e = s.a(jSONObject, "UserIcon", (String) null);
            video.r = s.a(jSONObject, "Cover", (String) null);
            video.f3587k = s.a(jSONObject, "Color", "#646464");
            video.t = s.a(jSONObject, "ChId", 0);
            video.y = s.a(jSONObject, "CanShare", 0);
            if (jSONObject.has("Path265") && Build.VERSION.SDK_INT >= 21) {
                String string = jSONObject.getString("Path265");
                if (!d.e.b.a.IsEncrypt || string.endsWith("mp4")) {
                    video.q = string;
                } else {
                    video.q = com.duoduo.util.s0.c.e(string);
                }
            } else if (jSONObject.has("Path")) {
                String string2 = jSONObject.getString("Path");
                if (!d.e.b.a.IsEncrypt || string2.endsWith("mp4")) {
                    video.q = string2;
                } else {
                    video.q = com.duoduo.util.s0.c.e(string2);
                }
            }
            return video;
        }
    }

    private r(String str, int i2) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f8090a.clone();
    }

    public abstract JSONObject a(Video video);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.e.b.h.i
    public abstract Video parse(JSONObject jSONObject) throws JSONException;

    /* synthetic */ r(String str, int i2, a aVar) {
        this(str, i2);
    }
}
