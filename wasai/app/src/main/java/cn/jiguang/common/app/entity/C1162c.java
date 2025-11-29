package cn.jiguang.common.app.entity;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.common.app.entity.c */
/* loaded from: classes.dex */
public class C1162c {

    /* renamed from: a */
    public String f6025a;

    /* renamed from: b */
    public String f6026b;

    /* renamed from: c */
    public String f6027c;

    /* renamed from: d */
    public String f6028d;

    /* renamed from: e */
    public int f6029e;

    /* renamed from: f */
    public String f6030f;

    /* renamed from: g */
    public long f6031g;

    /* renamed from: h */
    public long f6032h;

    /* renamed from: i */
    public long f6033i;

    /* renamed from: j */
    public long f6034j;

    /* renamed from: k */
    public int f6035k;

    /* renamed from: l */
    public String f6036l;

    /* renamed from: m */
    public String f6037m;

    /* renamed from: n */
    public long f6038n;

    /* renamed from: o */
    public long f6039o;

    /* renamed from: p */
    public long f6040p;

    /* renamed from: q */
    public long f6041q;

    /* renamed from: r */
    public long f6042r;

    /* renamed from: s */
    public int f6043s;

    /* renamed from: t */
    public int f6044t;

    /* renamed from: u */
    public int f6045u;

    /* renamed from: a */
    private static CharSequence m19659a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }

    /* renamed from: a */
    public JSONObject m19660a(int i) {
        try {
            return new JSONObject().put("uid", this.f6025a).put("pid", this.f6026b).put("ppid", this.f6027c).put("proc_name", m19659a(this.f6028d, i)).put("foreground", this.f6029e).put("state", this.f6030f).put("start_time", this.f6031g).put("priority", this.f6032h).put("num_threads", this.f6033i).put("size", this.f6034j).put("tpgid", this.f6035k).put("cpuacct", this.f6036l).put("cpu", this.f6037m).put("utime", this.f6038n).put("stime", this.f6039o).put("cutime", this.f6040p).put("cstime", this.f6041q).put("rt_priority", this.f6042r).put("oom_score", this.f6043s).put("oom_adj", this.f6044t).put("oom_score_adj", this.f6045u);
        } catch (JSONException unused) {
            return null;
        }
    }
}
