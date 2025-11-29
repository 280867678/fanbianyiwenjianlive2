package com.tencent.beacon.event.open;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.tencent.beacon.event.c.c;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class BeaconEvent {

    /* renamed from: a  reason: collision with root package name */
    public String f6187a;

    /* renamed from: b  reason: collision with root package name */
    public String f6188b;

    /* renamed from: c  reason: collision with root package name */
    public EventType f6189c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6190d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6191e;

    /* renamed from: f  reason: collision with root package name */
    public Map<String, String> f6192f;

    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f6193a;

        /* renamed from: b  reason: collision with root package name */
        public String f6194b;

        /* renamed from: c  reason: collision with root package name */
        public EventType f6195c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f6196d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f6197e;

        /* renamed from: f  reason: collision with root package name */
        public Map<String, String> f6198f;

        public BeaconEvent build() {
            String a2 = c.a(this.f6194b);
            if (TextUtils.isEmpty(this.f6193a)) {
                this.f6193a = com.tencent.beacon.a.c.c.d().f();
            }
            return new BeaconEvent(this.f6193a, a2, this.f6195c, this.f6196d, this.f6197e, this.f6198f);
        }

        public Builder withAppKey(String str) {
            this.f6193a = str;
            return this;
        }

        public Builder withCode(String str) {
            this.f6194b = str;
            return this;
        }

        public Builder withIsSimpleParams(boolean z) {
            this.f6196d = z;
            return this;
        }

        public Builder withIsSucceed(boolean z) {
            this.f6197e = z;
            return this;
        }

        public Builder withParams(Map<String, String> map) {
            if (map != null) {
                this.f6198f.putAll(map);
            }
            return this;
        }

        public Builder withType(EventType eventType) {
            this.f6195c = eventType;
            return this;
        }

        public Builder withParams(@NonNull String str, String str2) {
            this.f6198f.put(str, str2);
            return this;
        }

        public Builder() {
            this.f6195c = EventType.NORMAL;
            this.f6197e = true;
            this.f6198f = new HashMap();
        }

        public Builder(BeaconEvent beaconEvent) {
            this.f6195c = EventType.NORMAL;
            this.f6197e = true;
            this.f6198f = new HashMap();
            this.f6193a = beaconEvent.f6187a;
            this.f6194b = beaconEvent.f6188b;
            this.f6195c = beaconEvent.f6189c;
            this.f6196d = beaconEvent.f6190d;
            this.f6197e = beaconEvent.f6191e;
            this.f6198f.putAll(beaconEvent.f6192f);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder newBuilder(BeaconEvent beaconEvent) {
        return new Builder();
    }

    public String getAppKey() {
        return this.f6187a;
    }

    public String getCode() {
        return this.f6188b;
    }

    public Map<String, String> getParams() {
        return this.f6192f;
    }

    public EventType getType() {
        return this.f6189c;
    }

    public boolean isRealtime() {
        EventType eventType = this.f6189c;
        return eventType == EventType.DT_REALTIME || eventType == EventType.REALTIME;
    }

    public boolean isSimpleParams() {
        return this.f6190d;
    }

    public boolean isSucceed() {
        return this.f6191e;
    }

    public void setAppKey(String str) {
        this.f6187a = str;
    }

    public void setCode(String str) {
        this.f6188b = str;
    }

    public void setParams(Map<String, String> map) {
        this.f6192f = map;
    }

    public void setSimpleParams(boolean z) {
        this.f6190d = z;
    }

    public void setSucceed(boolean z) {
        this.f6191e = z;
    }

    public void setType(EventType eventType) {
        this.f6189c = eventType;
    }

    public String toString() {
        return super.toString();
    }

    public BeaconEvent(String str, String str2, EventType eventType, boolean z, boolean z2, Map<String, String> map) {
        this.f6187a = str;
        this.f6188b = str2;
        this.f6189c = eventType;
        this.f6190d = z;
        this.f6191e = z2;
        this.f6192f = map;
    }
}
