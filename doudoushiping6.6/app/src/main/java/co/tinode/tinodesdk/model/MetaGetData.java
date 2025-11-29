package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(m54887a = JsonInclude.Include.NON_DEFAULT)
/* loaded from: classes3.dex */
public class MetaGetData {
    public Integer before;
    public Integer limit;
    public Integer since;

    public MetaGetData() {
    }

    public MetaGetData(Integer num, Integer num2, Integer num3) {
        this.since = num;
        this.before = num2;
        this.limit = num3;
    }
}
