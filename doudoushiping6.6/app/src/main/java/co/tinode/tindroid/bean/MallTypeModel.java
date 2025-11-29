package co.tinode.tindroid.bean;

import co.tinode.tinodesdk.model.JCMallData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MallTypeModel implements Serializable {
    public List<JCMallData> list;
    public String name;

    public List<JCMallData> getList() {
        if (this.list == null) {
            this.list = new ArrayList();
        }
        return this.list;
    }

    public String getName() {
        return this.name;
    }

    public void setList(List<JCMallData> list) {
        this.list = list;
    }

    public void setName(String str) {
        this.name = str;
    }
}
