package d.k.a.a.a.d;

import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.jg.bh.BH;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: DownloadEventModel.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private String f9644a;

    /* renamed from: b  reason: collision with root package name */
    private final String f9645b;

    /* renamed from: c  reason: collision with root package name */
    private final String f9646c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f9647d;

    /* renamed from: e  reason: collision with root package name */
    private final long f9648e;

    /* renamed from: f  reason: collision with root package name */
    private final String f9649f;

    /* renamed from: g  reason: collision with root package name */
    private final long f9650g;

    /* renamed from: h  reason: collision with root package name */
    private final JSONObject f9651h;

    /* renamed from: i  reason: collision with root package name */
    private final List<String> f9652i;

    /* renamed from: j  reason: collision with root package name */
    private final int f9653j;

    /* renamed from: k  reason: collision with root package name */
    private final Object f9654k;
    private boolean l;
    private String m;
    private JSONObject n;

    /* compiled from: DownloadEventModel.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f9655a;

        /* renamed from: b  reason: collision with root package name */
        private String f9656b;

        /* renamed from: c  reason: collision with root package name */
        private String f9657c;

        /* renamed from: e  reason: collision with root package name */
        private long f9659e;

        /* renamed from: f  reason: collision with root package name */
        private String f9660f;

        /* renamed from: g  reason: collision with root package name */
        private long f9661g;

        /* renamed from: h  reason: collision with root package name */
        private JSONObject f9662h;

        /* renamed from: i  reason: collision with root package name */
        private Map<String, Object> f9663i;

        /* renamed from: j  reason: collision with root package name */
        private List<String> f9664j;

        /* renamed from: k  reason: collision with root package name */
        private int f9665k;
        private Object l;
        private String n;
        private JSONObject o;

        /* renamed from: d  reason: collision with root package name */
        private boolean f9658d = false;
        private boolean m = false;

        public a a(boolean z) {
            this.m = z;
            return this;
        }

        public a b(String str) {
            this.f9656b = str;
            return this;
        }

        public a c(String str) {
            this.f9657c = str;
            return this;
        }

        public a d(String str) {
            this.f9660f = str;
            return this;
        }

        public a a(String str) {
            this.f9655a = str;
            return this;
        }

        public a b(long j2) {
            this.f9661g = j2;
            return this;
        }

        public a a(long j2) {
            this.f9659e = j2;
            return this;
        }

        public a b(boolean z) {
            this.f9658d = z;
            return this;
        }

        public a a(JSONObject jSONObject) {
            this.f9662h = jSONObject;
            return this;
        }

        public a a(List<String> list) {
            this.f9664j = list;
            return this;
        }

        public a a(int i2) {
            this.f9665k = i2;
            return this;
        }

        public a a(Object obj) {
            this.l = obj;
            return this;
        }

        public d a() {
            if (TextUtils.isEmpty(this.f9655a)) {
                this.f9655a = AppLog.UMENG_CATEGORY;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.f9662h == null) {
                this.f9662h = new JSONObject();
            }
            try {
                if (this.f9663i != null && !this.f9663i.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.f9663i.entrySet()) {
                        if (!this.f9662h.has(entry.getKey())) {
                            this.f9662h.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.m) {
                    this.n = this.f9657c;
                    this.o = new JSONObject();
                    Iterator<String> keys = this.f9662h.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        this.o.put(next, this.f9662h.get(next));
                    }
                    this.o.put("category", this.f9655a);
                    this.o.put("tag", this.f9656b);
                    this.o.put("value", this.f9659e);
                    this.o.put("ext_value", this.f9661g);
                }
                if (this.f9658d) {
                    jSONObject.put("ad_extra_data", this.f9662h.toString());
                    if (!jSONObject.has("log_extra") && !TextUtils.isEmpty(this.f9660f)) {
                        jSONObject.put("log_extra", this.f9660f);
                    }
                    jSONObject.put("is_ad_event", BH.BH_TAG);
                } else {
                    jSONObject.put("extra", this.f9662h);
                }
                this.f9662h = jSONObject;
            } catch (Exception unused) {
            }
            return new d(this);
        }
    }

    d(a aVar) {
        this.f9644a = aVar.f9655a;
        this.f9645b = aVar.f9656b;
        this.f9646c = aVar.f9657c;
        this.f9647d = aVar.f9658d;
        this.f9648e = aVar.f9659e;
        this.f9649f = aVar.f9660f;
        this.f9650g = aVar.f9661g;
        this.f9651h = aVar.f9662h;
        this.f9652i = aVar.f9664j;
        this.f9653j = aVar.f9665k;
        this.f9654k = aVar.l;
        this.l = aVar.m;
        this.m = aVar.n;
        this.n = aVar.o;
    }

    public String a() {
        return this.f9645b;
    }

    public String b() {
        return this.f9646c;
    }

    public boolean c() {
        return this.f9647d;
    }

    public JSONObject d() {
        return this.f9651h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("category: ");
        sb.append(this.f9644a);
        sb.append("\ntag: ");
        sb.append(this.f9645b);
        sb.append("\nlabel: ");
        sb.append(this.f9646c);
        sb.append("  <------------------\nisAd: ");
        sb.append(this.f9647d);
        sb.append("\nadId: ");
        sb.append(this.f9648e);
        sb.append("\nlogExtra: ");
        sb.append(this.f9649f);
        sb.append("\nextValue: ");
        sb.append(this.f9650g);
        sb.append("\nextJson: ");
        sb.append(this.f9651h);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.f9652i;
        String str = "";
        sb.append(list != null ? list.toString() : str);
        sb.append("\neventSource: ");
        sb.append(this.f9653j);
        sb.append("\nextraObject:");
        Object obj = this.f9654k;
        sb.append(obj != null ? obj.toString() : str);
        sb.append("\nisV3");
        sb.append(this.l);
        sb.append("\nV3EventName");
        sb.append(this.m);
        sb.append("\nV3EventParams");
        JSONObject jSONObject = this.n;
        if (jSONObject != null) {
            str = jSONObject.toString();
        }
        sb.append(str);
        return sb.toString();
    }
}
