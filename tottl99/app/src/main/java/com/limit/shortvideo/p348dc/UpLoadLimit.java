package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.UpLoadLimit */
/* loaded from: classes.dex */
public final class UpLoadLimit {
    private final int isUser;
    private final int is_comment;
    private final int is_tag;
    private final int is_uploading;
    private final UpLoadConfig uploading_config;

    public UpLoadLimit(int i, int i2, int i3, int i4, UpLoadConfig upLoadConfig) {
        C7234l.m30617e(upLoadConfig, "uploading_config");
        this.is_tag = i;
        this.isUser = i2;
        this.is_uploading = i3;
        this.is_comment = i4;
        this.uploading_config = upLoadConfig;
    }

    public /* synthetic */ UpLoadLimit(int i, int i2, int i3, int i4, UpLoadConfig upLoadConfig, int i5, C7229g c7229g) {
        this(i, i2, i3, (i5 & 8) != 0 ? 1 : i4, upLoadConfig);
    }

    public static /* synthetic */ UpLoadLimit copy$default(UpLoadLimit upLoadLimit, int i, int i2, int i3, int i4, UpLoadConfig upLoadConfig, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = upLoadLimit.is_tag;
        }
        if ((i5 & 2) != 0) {
            i2 = upLoadLimit.isUser;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = upLoadLimit.is_uploading;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = upLoadLimit.is_comment;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            upLoadConfig = upLoadLimit.uploading_config;
        }
        return upLoadLimit.copy(i, i6, i7, i8, upLoadConfig);
    }

    public final int component1() {
        return this.is_tag;
    }

    public final int component2() {
        return this.isUser;
    }

    public final int component3() {
        return this.is_uploading;
    }

    public final int component4() {
        return this.is_comment;
    }

    public final UpLoadConfig component5() {
        return this.uploading_config;
    }

    public final UpLoadLimit copy(int i, int i2, int i3, int i4, UpLoadConfig upLoadConfig) {
        C7234l.m30617e(upLoadConfig, "uploading_config");
        return new UpLoadLimit(i, i2, i3, i4, upLoadConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpLoadLimit)) {
            return false;
        }
        UpLoadLimit upLoadLimit = (UpLoadLimit) obj;
        return this.is_tag == upLoadLimit.is_tag && this.isUser == upLoadLimit.isUser && this.is_uploading == upLoadLimit.is_uploading && this.is_comment == upLoadLimit.is_comment && C7234l.m30613a(this.uploading_config, upLoadLimit.uploading_config);
    }

    public final UpLoadConfig getUploading_config() {
        return this.uploading_config;
    }

    public int hashCode() {
        return (((((((this.is_tag * 31) + this.isUser) * 31) + this.is_uploading) * 31) + this.is_comment) * 31) + this.uploading_config.hashCode();
    }

    public final int isUser() {
        return this.isUser;
    }

    public final int is_comment() {
        return this.is_comment;
    }

    public final int is_tag() {
        return this.is_tag;
    }

    public final int is_uploading() {
        return this.is_uploading;
    }

    public String toString() {
        return "UpLoadLimit(is_tag=" + this.is_tag + ", isUser=" + this.isUser + ", is_uploading=" + this.is_uploading + ", is_comment=" + this.is_comment + ", uploading_config=" + this.uploading_config + ')';
    }
}
