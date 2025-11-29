package cn.jiguang.common.app.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Status extends ProcFile {
    public static final Parcelable.Creator<Status> CREATOR = new Parcelable.Creator<Status>() { // from class: cn.jiguang.common.app.entity.Status.1
        /* renamed from: a */
        public Status createFromParcel(Parcel parcel) {
            return new Status(parcel);
        }

        /* renamed from: a */
        public Status[] newArray(int i) {
            return new Status[i];
        }
    };

    private Status(Parcel parcel) {
        super(parcel);
    }

    private Status(String str) {
        super(str);
    }

    /* renamed from: a */
    public static Status m19674a(int i) {
        return new Status(String.format(Locale.ENGLISH, "/proc/%d/status", Integer.valueOf(i)));
    }

    /* renamed from: a */
    public int m19675a() {
        try {
            return Integer.parseInt(m19673a("Uid").split("\\s+")[0]);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public String m19673a(String str) {
        String[] split;
        for (String str2 : this.f6011b.split(IOUtils.LINE_SEPARATOR_UNIX)) {
            if (str2.startsWith(str + ":")) {
                return str2.split(str + ":")[1].trim();
            }
        }
        return null;
    }
}
