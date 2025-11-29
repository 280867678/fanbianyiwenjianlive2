package com.gg.ssp.ggs.entity;

import android.text.TextUtils;
import com.gg.ssp.config.l;
import com.gg.ssp.ui.widget.xpopup.a;
import kbuild.autoconf;

public class SspConfigurationBuilder {
    String androidid;
    int buffertimeout;
    String deviceId;
    String gender;
    String immiNumber;
    String mac;
    String phomeMake;
    String phomeModel;
    boolean showNotice = true;
    String ua;
    boolean videoCache = true;
    long videoCacheValidity = 10800000;
    int waitextratimeout;

    public SspConfigurationBuilder allowShowNotify(boolean z) {
        this.showNotice = z;
        return this;
    }

    public SspConfigurationBuilder setGender(String str) {
        this.gender = str;
        return this;
    }

    public SspConfigurationBuilder setVideoCache(boolean z) {
        this.videoCache = z;
        return this;
    }

    public SspConfigurationBuilder setVideoCacheValidity(int i) {
        if (i != 0 && i > 0) {
            this.videoCacheValidity = (long) (i * 60 * 60 * 1000);
        }
        return this;
    }

    public SspConfigurationBuilder setDeviceId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.deviceId = str;
        }
        return this;
    }

    public SspConfigurationBuilder setBuffertimeout(int i) {
        if (i > 0) {
            this.buffertimeout = i;
            l.a().b("SP_VIDEO_TIMEOUT_BUFFER_KEY", i * 1000);
        }
        return this;
    }

    public SspConfigurationBuilder setWaitextratimeout(int i) {
        if (i > 0) {
            this.waitextratimeout = i;
            l.a().b("SP_VIDEO_TIMEOUT_WAITEXTRA_KEY", i);
        }
        return this;
    }

    public SspConfigurationBuilder setStatusColor(int i) {
        a.a = i;
        return this;
    }

    public SspConfiguration build() {
        if (TextUtils.isEmpty(this.gender)) {
            this.gender = "1";
        }
        if (TextUtils.isEmpty(this.androidid)) {
            this.androidid = com.gg.ssp.a.l.d(com.gg.ssp.net.x.a.b());
        }
        if (TextUtils.isEmpty(this.deviceId)) {
            this.deviceId = com.gg.ssp.a.l.e(com.gg.ssp.net.x.a.b());
        }
        if (TextUtils.isEmpty(this.mac)) {
            this.mac = com.gg.ssp.a.l.b(com.gg.ssp.net.x.a.b());
            if (TextUtils.isEmpty(this.mac)) {
                this.mac = this.deviceId;
            }
        }
        if (TextUtils.isEmpty(this.immiNumber)) {
            this.immiNumber = com.gg.ssp.a.l.b();
        }
        if (TextUtils.isEmpty(this.phomeMake)) {
            this.phomeMake = com.gg.ssp.a.l.c();
        }
        if (TextUtils.isEmpty(this.phomeModel)) {
            this.phomeModel = com.gg.ssp.a.l.i();
        }
        if (TextUtils.isEmpty(this.ua)) {
            this.ua = com.gg.ssp.a.l.c(com.gg.ssp.net.x.a.b());
            if (TextUtils.isEmpty(this.ua)) {
                this.ua = autoconf.CONFIG_BUILD_CONFIG_NAME;
            }
        }
        return new SspConfiguration(this);
    }

    public class SspConfiguration {
        public String androidid;
        public int buffertimeout;
        public String deviceId;
        public String gender;
        public String immiNumber;
        public String mac;
        public String phomeMake;
        public String phomeModel;
        public boolean preloadVideoCache;
        public long preloadVideoCacheValidity;
        public boolean showNotice;
        public String ua;
        public int waitextratimeout;

        public SspConfiguration(SspConfigurationBuilder sspConfigurationBuilder) {
            this.gender = sspConfigurationBuilder.gender;
            this.mac = sspConfigurationBuilder.mac;
            this.androidid = sspConfigurationBuilder.androidid;
            this.deviceId = sspConfigurationBuilder.deviceId;
            this.immiNumber = sspConfigurationBuilder.immiNumber;
            this.phomeMake = sspConfigurationBuilder.phomeMake;
            this.phomeModel = sspConfigurationBuilder.phomeModel;
            this.showNotice = sspConfigurationBuilder.showNotice;
            this.ua = sspConfigurationBuilder.ua;
            this.preloadVideoCache = sspConfigurationBuilder.videoCache;
            this.preloadVideoCacheValidity = sspConfigurationBuilder.videoCacheValidity;
            this.buffertimeout = sspConfigurationBuilder.buffertimeout;
            this.waitextratimeout = sspConfigurationBuilder.waitextratimeout;
        }
    }
}
