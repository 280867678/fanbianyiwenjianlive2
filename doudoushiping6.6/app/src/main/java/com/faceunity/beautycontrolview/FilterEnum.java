package com.faceunity.beautycontrolview;

import com.faceunity.beautycontrolview.p159a.C4703b;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public enum FilterEnum {
    nature(C6639b.f21522r, C4696R.C4698drawable.nature, C6639b.f21522r, 0),
    delta("delta", C4696R.C4698drawable.delta, "delta", 0),
    electric("electric", C4696R.C4698drawable.electric, "electric", 0),
    slowlived("slowlived", C4696R.C4698drawable.slowlived, "slowlived", 0),
    tokyo("tokyo", C4696R.C4698drawable.tokyo, "tokyo", 0),
    warm("warm", C4696R.C4698drawable.warm, "warm", 0),
    ziran("ziran", C4696R.C4698drawable.origin, "自然", 1),
    danya("danya", C4696R.C4698drawable.qingxin, "淡雅", 1),
    fennen("fennen", C4696R.C4698drawable.shaonv, "粉嫩", 1),
    qingxin("qingxin", C4696R.C4698drawable.ziran, "清新", 1),
    hongrun("hongrun", C4696R.C4698drawable.hongrun, "红润", 1);
    
    private String description;
    private String filterName;
    private int filterType;
    private int resId;

    FilterEnum(String str, int i, String str2, int i2) {
        this.filterName = str;
        this.resId = i;
        this.description = str2;
        this.filterType = i2;
    }

    public String filterName() {
        return this.filterName;
    }

    public int resId() {
        return this.resId;
    }

    public String description() {
        return this.description;
    }

    public C4703b filter() {
        return new C4703b(this.filterName, this.resId, this.description, this.filterType);
    }

    public static ArrayList<C4703b> getFiltersByFilterType(int i) {
        FilterEnum[] values;
        ArrayList<C4703b> arrayList = new ArrayList<>();
        for (FilterEnum filterEnum : values()) {
            if (filterEnum.filterType == i) {
                arrayList.add(filterEnum.filter());
            }
        }
        return arrayList;
    }
}
