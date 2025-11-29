package com.one.cucumber.p282e.p283a;

import com.one.cucumber.constants.C8899c;
import java.util.List;
import org.xutils.common.util.KeyValue;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = "a")
/* renamed from: com.one.cucumber.e.a.b */
/* loaded from: classes3.dex */
public class C8936b {
    @Column(name = "h")
    public int currentTime;
    @Column(isId = true, name = "b")

    /* renamed from: id */
    private int f29462id;
    @Column(name = C8899c.C8901b.f28958c)
    public String json;
    @Column(name = C8899c.C8901b.f28960e)
    public int mode;
    @Column(name = "d")
    public String param;
    @Column(name = C8899c.C8901b.f28962g)
    public int state;
    @Column(name = "i")
    public int totalTime;
    @Column(name = C8899c.C8901b.f28961f)
    public String url;

    public int getCurrentTime() {
        return this.currentTime;
    }

    public void setCurrentTime(int i) {
        this.currentTime = i;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public void setTotalTime(int i) {
        this.totalTime = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public int getMode() {
        return this.mode;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public String getParam() {
        return this.param;
    }

    public static String getParam(List<KeyValue> list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).toString());
            }
        }
        return sb.toString();
    }

    public void setParam(String str) {
        this.param = str;
    }

    public int getId() {
        return this.f29462id;
    }

    public void setId(int i) {
        this.f29462id = i;
    }

    public String getJson() {
        return this.json;
    }

    public void setJson(String str) {
        this.json = str;
    }

    public String toString() {
        return "DataTable{id=" + this.f29462id + ", json='" + this.json + "', param='" + this.param + "', mode=" + this.mode + ", url='" + this.url + "', state=" + this.state + ", currentTime=" + this.currentTime + ", totalTime=" + this.totalTime + '}';
    }
}
