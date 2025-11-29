package com.seven.movie.player.mvp.model.entity.req;

import java.util.List;

/* loaded from: classes2.dex */
public class DownAdressReq {
    private int type;
    private List<Integer> vodId;
    private int vodInfoId;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getVodInfoId() {
        return this.vodInfoId;
    }

    public void setVodInfoId(int i) {
        this.vodInfoId = i;
    }

    public List<Integer> getVodId() {
        return this.vodId;
    }

    public void setVodId(List<Integer> list) {
        this.vodId = list;
    }
}
