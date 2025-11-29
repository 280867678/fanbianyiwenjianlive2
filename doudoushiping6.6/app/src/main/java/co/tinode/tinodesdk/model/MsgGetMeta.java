package co.tinode.tinodesdk.model;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Date;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class MsgGetMeta {
    public static final String DATA = "data";
    private static final int DATA_SET = 4;
    public static final String DEL = "del";
    private static final int DEL_SET = 8;
    public static final String DESC = "desc";
    private static final int DESC_SET = 1;
    public static final String SUB = "sub";
    private static final int SUB_SET = 2;
    public static final String TAGS = "tags";
    private static final int TAGS_SET = 16;
    public MetaGetData data;
    public MetaGetData del;
    public MetaGetDesc desc;
    public String fastid;
    @AbstractC4752n
    private int mSet;
    public String orderId;
    public MetaGetSub sub;
    public String what;
    public String workOrderId;

    public MsgGetMeta() {
        this.mSet = 0;
        this.what = "desc sub data del tags";
    }

    public MsgGetMeta(MetaGetDesc metaGetDesc, MetaGetSub metaGetSub, MetaGetData metaGetData, MetaGetData metaGetData2, Boolean bool) {
        this.mSet = 0;
        this.desc = metaGetDesc;
        this.sub = metaGetSub;
        this.data = metaGetData;
        this.del = metaGetData2;
        if (bool != null && bool.booleanValue()) {
            this.mSet |= 16;
        }
        buildWhat();
    }

    protected MsgGetMeta(String str) {
        this.mSet = 0;
        this.what = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(this.what);
        sb.append("] desc=[");
        MetaGetDesc metaGetDesc = this.desc;
        String str = Constants.f8361n;
        sb.append(metaGetDesc != null ? metaGetDesc.toString() : str);
        sb.append("], sub=[");
        MetaGetSub metaGetSub = this.sub;
        sb.append(metaGetSub != null ? metaGetSub.toString() : str);
        sb.append("], data=[");
        MetaGetData metaGetData = this.data;
        sb.append(metaGetData != null ? metaGetData.toString() : str);
        sb.append("], del=[");
        MetaGetData metaGetData2 = this.del;
        sb.append(metaGetData2 != null ? metaGetData2.toString() : str);
        sb.append("] tags=[");
        if ((this.mSet & 16) != 0) {
            str = "set";
        }
        sb.append(str);
        sb.append("]");
        return sb.toString();
    }

    public void setDesc(Date date) {
        if (date != null) {
            this.desc = new MetaGetDesc();
            this.desc.ims = date;
        }
        this.mSet |= 1;
        buildWhat();
    }

    public void setSub(String str, Date date, Integer num) {
        if (!(str == null && date == null && num == null)) {
            this.sub = new MetaGetSub(str, date, num);
        }
        this.mSet |= 2;
        buildWhat();
    }

    public void setData(Integer num, Integer num2, Integer num3) {
        if (!(num == null && num2 == null && num3 == null)) {
            this.data = new MetaGetData(num, num2, num3);
        }
        this.mSet |= 4;
        buildWhat();
    }

    public void setDel(Integer num, Integer num2) {
        if (!(num == null && num2 == null)) {
            this.del = new MetaGetData(num, null, num2);
        }
        this.mSet |= 8;
        buildWhat();
    }

    public void setTags() {
        this.mSet |= 16;
        buildWhat();
    }

    @AbstractC4752n
    private void buildWhat() {
        LinkedList linkedList = new LinkedList();
        StringBuilder sb = new StringBuilder();
        if (!(this.desc == null && (this.mSet & 1) == 0)) {
            linkedList.add(DESC);
        }
        if (!(this.sub == null && (this.mSet & 2) == 0)) {
            linkedList.add(SUB);
        }
        if (!(this.data == null && (this.mSet & 4) == 0)) {
            linkedList.add("data");
        }
        if (!(this.del == null && (this.mSet & 8) == 0)) {
            linkedList.add(DEL);
        }
        if ((this.mSet & 16) != 0) {
            linkedList.add("tags");
        }
        if (!linkedList.isEmpty()) {
            sb.append((String) linkedList.get(0));
            for (int i = 1; i < linkedList.size(); i++) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append((String) linkedList.get(i));
            }
        }
        this.what = sb.toString();
    }

    public static MsgGetMeta desc() {
        return new MsgGetMeta(DESC);
    }

    public static MsgGetMeta data() {
        return new MsgGetMeta("data");
    }

    public static MsgGetMeta sub() {
        return new MsgGetMeta(SUB);
    }

    public static MsgGetMeta del() {
        return new MsgGetMeta(DEL);
    }

    public static MsgGetMeta tags() {
        return new MsgGetMeta("tags");
    }
}
