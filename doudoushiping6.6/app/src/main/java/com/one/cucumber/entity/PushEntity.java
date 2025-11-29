package com.one.cucumber.entity;

import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* loaded from: classes4.dex */
public class PushEntity {
    String classify;
    String cls;
    String home;
    String movie;
    String name;
    String navigation;

    public PushEntity(MiPushMessage miPushMessage) {
        Map<String, String> extra = miPushMessage.getExtra();
        if (extra.containsKey("home")) {
            setHome(extra.get("home"));
        }
        if (extra.containsKey("movie")) {
            setMovie(extra.get("movie"));
        }
        if (extra.containsKey("classify")) {
            setClassify(extra.get("classify"));
        }
        if (extra.containsKey("navigation")) {
            setNavigation(extra.get("navigation"));
        }
        if (extra.containsKey("name")) {
            setName(extra.get("name"));
        }
        if (extra.containsKey("cls")) {
            setCls(extra.get("cls"));
        }
    }

    public String getClassify() {
        return this.classify;
    }

    public void setClassify(String str) {
        this.classify = str;
    }

    public String getNavigation() {
        return this.navigation;
    }

    public void setNavigation(String str) {
        this.navigation = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getCls() {
        return this.cls;
    }

    public void setCls(String str) {
        this.cls = str;
    }

    public String getMovie() {
        return this.movie;
    }

    public void setMovie(String str) {
        this.movie = str;
    }

    public String getHome() {
        return this.home;
    }

    public void setHome(String str) {
        this.home = str;
    }
}
