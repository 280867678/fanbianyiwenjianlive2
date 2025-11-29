package co.tinode.tinodesdk.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Date;

@JsonInclude(m54887a = JsonInclude.Include.NON_DEFAULT)
/* loaded from: classes3.dex */
public class MetaGetSub {
    public Date ims;
    public Integer limit;
    public String user;

    public MetaGetSub() {
    }

    public MetaGetSub(String str, Date date, Integer num) {
        this.user = str;
        this.ims = date;
        this.limit = num;
    }
}
