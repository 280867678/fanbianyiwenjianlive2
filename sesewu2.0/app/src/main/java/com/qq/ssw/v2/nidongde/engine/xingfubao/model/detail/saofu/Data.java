package com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.saofu;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: Data.kt */
/* renamed from: com.qq.ssw.v2.nidongde.engine.xingfubao.model.detail.saofu.Data */
/* loaded from: classes.dex */
public final class Data {
    private final String pid;
    private final String size;
    private final String url;
    private final int vid;

    public Data(String str, String str2, String str3, int i) {
        outline.m3612n0(str, "pid", str2, "size", str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        this.pid = str;
        this.size = str2;
        this.url = str3;
        this.vid = i;
    }

    public static /* synthetic */ Data copy$default(Data data, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = data.pid;
        }
        if ((i2 & 2) != 0) {
            str2 = data.size;
        }
        if ((i2 & 4) != 0) {
            str3 = data.url;
        }
        if ((i2 & 8) != 0) {
            i = data.vid;
        }
        return data.copy(str, str2, str3, i);
    }

    public final String component1() {
        return this.pid;
    }

    public final String component2() {
        return this.size;
    }

    public final String component3() {
        return this.url;
    }

    public final int component4() {
        return this.vid;
    }

    public final Data copy(String str, String str2, String str3, int i) {
        C5964j.m2153e(str, "pid");
        C5964j.m2153e(str2, "size");
        C5964j.m2153e(str3, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        return new Data(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return C5964j.m2157a(this.pid, data.pid) && C5964j.m2157a(this.size, data.size) && C5964j.m2157a(this.url, data.url) && this.vid == data.vid;
    }

    public final String getPid() {
        return this.pid;
    }

    public final String getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVid() {
        return this.vid;
    }

    public int hashCode() {
        return Integer.hashCode(this.vid) + outline.m3647S(this.url, outline.m3647S(this.size, this.pid.hashCode() * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("Data(pid=");
        T.append(this.pid);
        T.append(", size=");
        T.append(this.size);
        T.append(", url=");
        T.append(this.url);
        T.append(", vid=");
        return outline.m3658H(T, this.vid, ')');
    }
}
