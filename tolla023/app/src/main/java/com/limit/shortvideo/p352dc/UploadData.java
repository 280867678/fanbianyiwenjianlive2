package com.limit.shortvideo.p352dc;

import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.shortvideo.dc.UploadData */
/* loaded from: classes.dex */
public final class UploadData {
    private final String video_upload;

    public UploadData(String str) {
        C7603l.m1980e(str, "video_upload");
        this.video_upload = str;
    }

    public static /* synthetic */ UploadData copy$default(UploadData uploadData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uploadData.video_upload;
        }
        return uploadData.copy(str);
    }

    public final String component1() {
        return this.video_upload;
    }

    public final UploadData copy(String str) {
        C7603l.m1980e(str, "video_upload");
        return new UploadData(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UploadData) && C7603l.m1984a(this.video_upload, ((UploadData) obj).video_upload);
    }

    public final String getVideo_upload() {
        return this.video_upload;
    }

    public int hashCode() {
        return this.video_upload.hashCode();
    }

    public String toString() {
        return "UploadData(video_upload=" + this.video_upload + ')';
    }
}
