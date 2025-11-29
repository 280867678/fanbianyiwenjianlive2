package cn.jiguang.common.app.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Cgroup extends ProcFile {
    public static final Parcelable.Creator<Cgroup> CREATOR = new Parcelable.Creator<Cgroup>() { // from class: cn.jiguang.common.app.entity.Cgroup.1
        /* renamed from: a */
        public Cgroup createFromParcel(Parcel parcel) {
            return new Cgroup(parcel);
        }

        /* renamed from: a */
        public Cgroup[] newArray(int i) {
            return new Cgroup[i];
        }
    };

    /* renamed from: a */
    public final ArrayList<ControlGroup> f6007a;

    private Cgroup(Parcel parcel) {
        super(parcel);
        this.f6007a = parcel.createTypedArrayList(ControlGroup.CREATOR);
    }

    private Cgroup(String str) {
        super(str);
        String[] split = this.f6011b.split(IOUtils.LINE_SEPARATOR_UNIX);
        this.f6007a = new ArrayList<>();
        for (String str2 : split) {
            try {
                this.f6007a.add(new ControlGroup(str2));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static Cgroup m19700a(int i) {
        return new Cgroup(String.format(Locale.ENGLISH, "/proc/%d/cgroup", Integer.valueOf(i)));
    }

    /* renamed from: a */
    public ControlGroup m19699a(String str) {
        Iterator<ControlGroup> it2 = this.f6007a.iterator();
        while (it2.hasNext()) {
            ControlGroup next = it2.next();
            for (String str2 : next.f6009b.split(",")) {
                if (str2.equals(str)) {
                    return next;
                }
            }
        }
        return null;
    }

    @Override // cn.jiguang.common.app.entity.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.f6007a);
    }
}
