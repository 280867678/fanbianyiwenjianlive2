package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.limit.shortvideo.dc.UpLoadConfig */
/* loaded from: classes.dex */
public final class UpLoadConfig {
    private final String create_time;

    /* renamed from: id */
    private final String f22478id;
    private final int status;
    private final String update_time;
    private final double video_size_max;
    private final double video_size_min;
    private final int video_time_max;
    private final int video_time_min;
    private final int video_title_max;
    private final int video_title_min;

    public UpLoadConfig(String str, double d, double d2, int i, int i2, int i3, int i4, String str2, int i5, String str3) {
        this.f22478id = str;
        this.video_size_max = d;
        this.video_size_min = d2;
        this.video_title_max = i;
        this.video_title_min = i2;
        this.video_time_max = i3;
        this.video_time_min = i4;
        this.create_time = str2;
        this.status = i5;
        this.update_time = str3;
    }

    public /* synthetic */ UpLoadConfig(String str, double d, double d2, int i, int i2, int i3, int i4, String str2, int i5, String str3, int i6, C7229g c7229g) {
        this((i6 & 1) != 0 ? "" : str, d, d2, i, i2, i3, i4, (i6 & 128) != 0 ? "" : str2, i5, (i6 & IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED) != 0 ? "" : str3);
    }

    public final String component1() {
        return this.f22478id;
    }

    public final String component10() {
        return this.update_time;
    }

    public final double component2() {
        return this.video_size_max;
    }

    public final double component3() {
        return this.video_size_min;
    }

    public final int component4() {
        return this.video_title_max;
    }

    public final int component5() {
        return this.video_title_min;
    }

    public final int component6() {
        return this.video_time_max;
    }

    public final int component7() {
        return this.video_time_min;
    }

    public final String component8() {
        return this.create_time;
    }

    public final int component9() {
        return this.status;
    }

    public final UpLoadConfig copy(String str, double d, double d2, int i, int i2, int i3, int i4, String str2, int i5, String str3) {
        return new UpLoadConfig(str, d, d2, i, i2, i3, i4, str2, i5, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpLoadConfig)) {
            return false;
        }
        UpLoadConfig upLoadConfig = (UpLoadConfig) obj;
        return C7234l.m30613a(this.f22478id, upLoadConfig.f22478id) && C7234l.m30613a(Double.valueOf(this.video_size_max), Double.valueOf(upLoadConfig.video_size_max)) && C7234l.m30613a(Double.valueOf(this.video_size_min), Double.valueOf(upLoadConfig.video_size_min)) && this.video_title_max == upLoadConfig.video_title_max && this.video_title_min == upLoadConfig.video_title_min && this.video_time_max == upLoadConfig.video_time_max && this.video_time_min == upLoadConfig.video_time_min && C7234l.m30613a(this.create_time, upLoadConfig.create_time) && this.status == upLoadConfig.status && C7234l.m30613a(this.update_time, upLoadConfig.update_time);
    }

    public final String getCreate_time() {
        return this.create_time;
    }

    public final String getId() {
        return this.f22478id;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUpdate_time() {
        return this.update_time;
    }

    public final double getVideo_size_max() {
        return this.video_size_max;
    }

    public final double getVideo_size_min() {
        return this.video_size_min;
    }

    public final int getVideo_time_max() {
        return this.video_time_max;
    }

    public final int getVideo_time_min() {
        return this.video_time_min;
    }

    public final int getVideo_title_max() {
        return this.video_title_max;
    }

    public final int getVideo_title_min() {
        return this.video_title_min;
    }

    public int hashCode() {
        String str = this.f22478id;
        int i = 0;
        int hashCode = (((((((((((((str == null ? 0 : str.hashCode()) * 31) + Double.doubleToLongBits(this.video_size_max)) * 31) + Double.doubleToLongBits(this.video_size_min)) * 31) + this.video_title_max) * 31) + this.video_title_min) * 31) + this.video_time_max) * 31) + this.video_time_min) * 31;
        String str2 = this.create_time;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.status) * 31;
        String str3 = this.update_time;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "UpLoadConfig(id=" + ((Object) this.f22478id) + ", video_size_max=" + this.video_size_max + ", video_size_min=" + this.video_size_min + ", video_title_max=" + this.video_title_max + ", video_title_min=" + this.video_title_min + ", video_time_max=" + this.video_time_max + ", video_time_min=" + this.video_time_min + ", create_time=" + ((Object) this.create_time) + ", status=" + this.status + ", update_time=" + ((Object) this.update_time) + ')';
    }
}
