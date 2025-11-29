package com.seven.movie.player.mvp.model.entity.req;

import com.seven.movie.commonservice.content.bean.PVideoPage;
import java.util.List;

/* loaded from: classes3.dex */
public class SearchLikeRep {
    private List<PVideoPage> result;
    private List<PVideoPage> resultumber;

    public List<PVideoPage> getResultumber() {
        return this.resultumber;
    }

    public void setResultumber(List<PVideoPage> list) {
        this.resultumber = list;
    }

    public List<PVideoPage> getResult() {
        return this.result;
    }

    public void setResult(List<PVideoPage> list) {
        this.result = list;
    }
}
