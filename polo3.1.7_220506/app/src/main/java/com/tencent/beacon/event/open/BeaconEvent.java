package com.tencent.beacon.event.open;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.event.p037c.EventUtils;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class BeaconEvent {

    /* renamed from: a */
    public String f10139a;

    /* renamed from: b */
    public String f10140b;

    /* renamed from: c */
    public EventType f10141c;

    /* renamed from: d */
    public boolean f10142d;

    /* renamed from: e */
    public boolean f10143e;

    /* renamed from: f */
    public Map<String, String> f10144f;

    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a */
        public String f10145a;

        /* renamed from: b */
        public String f10146b;

        /* renamed from: c */
        public EventType f10147c;

        /* renamed from: d */
        public boolean f10148d;

        /* renamed from: e */
        public boolean f10149e;

        /* renamed from: f */
        public Map<String, String> f10150f;

        public BeaconEvent build() {
            String a = EventUtils.m12666a(this.f10146b);
            if (TextUtils.isEmpty(this.f10145a)) {
                this.f10145a = BeaconInfo.m13006d().m13004f();
            }
            return new BeaconEvent(this.f10145a, a, this.f10147c, this.f10148d, this.f10149e, this.f10150f);
        }

        public Builder withAppKey(String str) {
            this.f10145a = str;
            return this;
        }

        public Builder withCode(String str) {
            this.f10146b = str;
            return this;
        }

        public Builder withIsSimpleParams(boolean z) {
            this.f10148d = z;
            return this;
        }

        public Builder withIsSucceed(boolean z) {
            this.f10149e = z;
            return this;
        }

        public Builder withParams(Map<String, String> map) {
            if (map != null) {
                this.f10150f.putAll(map);
            }
            return this;
        }

        public Builder withType(EventType eventType) {
            this.f10147c = eventType;
            return this;
        }

        public Builder withParams(@NonNull String str, String str2) {
            this.f10150f.put(str, str2);
            return this;
        }

        public Builder() {
            this.f10147c = EventType.NORMAL;
            this.f10149e = true;
            this.f10150f = new HashMap();
        }

        public Builder(BeaconEvent beaconEvent) {
            this.f10147c = EventType.NORMAL;
            this.f10149e = true;
            this.f10150f = new HashMap();
            this.f10145a = beaconEvent.f10139a;
            this.f10146b = beaconEvent.f10140b;
            this.f10147c = beaconEvent.f10141c;
            this.f10148d = beaconEvent.f10142d;
            this.f10149e = beaconEvent.f10143e;
            this.f10150f.putAll(beaconEvent.f10144f);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder newBuilder(BeaconEvent beaconEvent) {
        return new Builder();
    }

    public String getAppKey() {
        return this.f10139a;
    }

    public String getCode() {
        return this.f10140b;
    }

    public Map<String, String> getParams() {
        return this.f10144f;
    }

    public EventType getType() {
        return this.f10141c;
    }

    public boolean isRealtime() {
        EventType eventType = this.f10141c;
        return eventType == EventType.DT_REALTIME || eventType == EventType.REALTIME;
    }

    public boolean isSimpleParams() {
        return this.f10142d;
    }

    public boolean isSucceed() {
        return this.f10143e;
    }

    public void setAppKey(String str) {
        this.f10139a = str;
    }

    public void setCode(String str) {
        this.f10140b = str;
    }

    public void setParams(Map<String, String> map) {
        this.f10144f = map;
    }

    public void setSimpleParams(boolean z) {
        this.f10142d = z;
    }

    public void setSucceed(boolean z) {
        this.f10143e = z;
    }

    public void setType(EventType eventType) {
        this.f10141c = eventType;
    }

    public String toString() {
        return super.toString();
    }

    public BeaconEvent(String str, String str2, EventType eventType, boolean z, boolean z2, Map<String, String> map) {
        this.f10139a = str;
        this.f10140b = str2;
        this.f10141c = eventType;
        this.f10142d = z;
        this.f10143e = z2;
        this.f10144f = map;
    }
}
