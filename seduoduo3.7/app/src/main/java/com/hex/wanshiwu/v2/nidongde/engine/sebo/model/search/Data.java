package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search.Data */
/* loaded from: classes2.dex */
public class Data {
    @SerializedName("rows")
    public List<Row> mRows;
    @SerializedName("total")
    public Long mTotal;

    public List<Row> getRows() {
        return this.mRows;
    }

    public Long getTotal() {
        return this.mTotal;
    }

    public void setRows(List<Row> list) {
        this.mRows = list;
    }

    public void setTotal(Long l) {
        this.mTotal = l;
    }
}
