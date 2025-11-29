package co.tinode.tinodesdk.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class MsgDelRange {

    /* renamed from: hi */
    public Integer f3983hi;
    public Integer low;

    public MsgDelRange() {
        this.low = 0;
    }

    public MsgDelRange(int i) {
        this.low = Integer.valueOf(i);
    }

    public MsgDelRange(int i, int i2) {
        this.low = Integer.valueOf(i);
        this.f3983hi = Integer.valueOf(i2);
    }

    protected boolean tryExtending(int i) {
        if (i == this.low.intValue()) {
            return true;
        }
        Integer num = this.f3983hi;
        if (num == null || num.intValue() == 0) {
            if (i == this.low.intValue() + 1) {
                this.f3983hi = Integer.valueOf(i + 1);
                return true;
            }
        } else if (i == this.f3983hi.intValue()) {
            this.f3983hi = Integer.valueOf(this.f3983hi.intValue() + 1);
            return true;
        }
        return false;
    }

    protected void normalize() {
        Integer num = this.f3983hi;
        if (num != null && num.intValue() <= this.low.intValue() + 1) {
            this.f3983hi = null;
        }
    }

    public static MsgDelRange[] listToRanges(List<Integer> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        MsgDelRange msgDelRange = new MsgDelRange(list.get(0).intValue());
        arrayList.add(msgDelRange);
        for (int i = 1; i < list.size(); i++) {
            if (!msgDelRange.tryExtending(list.get(i).intValue())) {
                msgDelRange.normalize();
                msgDelRange = new MsgDelRange(list.get(i).intValue());
                arrayList.add(msgDelRange);
            }
        }
        return (MsgDelRange[]) arrayList.toArray(new MsgDelRange[0]);
    }
}
