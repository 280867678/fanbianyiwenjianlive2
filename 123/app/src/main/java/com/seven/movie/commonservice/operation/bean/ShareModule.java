package com.seven.movie.commonservice.operation.bean;

/* loaded from: classes10.dex */
public class ShareModule extends BaseCollectEvent {
    public static int DOWN_ALBUM = 4;
    public static int DOWN_APP = 3;
    private String title;
    private int tryTime;
    private int type;
    private int videoId;
    private int videoType;

    @Override // com.seven.movie.commonservice.operation.bean.BaseCollectEvent
    protected int fetchCEventType() {
        return 12;
    }

    public ShareModule(int i, String str, int i2, int i3) {
        this.videoId = i;
        this.title = str;
        this.tryTime = i2;
        this.videoType = i3;
        this.type = 1;
    }

    public ShareModule(int i, String str, int i2, int i3, int i4) {
        this.videoId = i;
        this.title = str;
        this.tryTime = i2;
        this.videoType = i3;
        this.type = i4;
    }
}
