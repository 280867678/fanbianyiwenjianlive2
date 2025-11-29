package cn.jiguang.common.app.helper;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.Cgroup;
import cn.jiguang.common.app.entity.ProcFile;
import cn.jiguang.common.app.entity.Stat;
import cn.jiguang.common.app.entity.Status;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public class AndroidProcess implements Parcelable {
    public static final Parcelable.Creator<AndroidProcess> CREATOR = new Parcelable.Creator<AndroidProcess>() { // from class: cn.jiguang.common.app.helper.AndroidProcess.1
        /* renamed from: a */
        public AndroidProcess createFromParcel(Parcel parcel) {
            return new AndroidProcess(parcel);
        }

        /* renamed from: a */
        public AndroidProcess[] newArray(int i) {
            return new AndroidProcess[i];
        }
    };

    /* renamed from: c */
    public final String f6056c;

    /* renamed from: d */
    public final int f6057d;

    public AndroidProcess(int i) {
        this.f6057d = i;
        this.f6056c = m19657a(i);
    }

    protected AndroidProcess(Parcel parcel) {
        this.f6056c = parcel.readString();
        this.f6057d = parcel.readInt();
    }

    /* renamed from: a */
    private String m19657a(int i) {
        String str;
        try {
            str = ProcFile.m19694b(String.format(Locale.ENGLISH, "/proc/%d/cmdline", Integer.valueOf(i))).trim();
        } catch (IOException unused) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return Stat.m19690a(i).m19691a();
        } catch (Exception unused2) {
            throw new IOException(String.format(Locale.ENGLISH, "Error reading /proc/%d/stat", Integer.valueOf(i)));
        }
    }

    /* renamed from: a */
    public String m19656a(String str) {
        return ProcFile.m19694b(String.format(Locale.ENGLISH, "/proc/%d/%s", Integer.valueOf(this.f6057d), str));
    }

    /* renamed from: b */
    public Cgroup m19655b() {
        return Cgroup.m19700a(this.f6057d);
    }

    /* renamed from: c */
    public int m19654c() {
        return Integer.parseInt(m19656a("oom_score"));
    }

    /* renamed from: d */
    public int m19653d() {
        return Integer.parseInt(m19656a("oom_adj"));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public int m19652e() {
        return Integer.parseInt(m19656a("oom_score_adj"));
    }

    /* renamed from: f */
    public Stat m19651f() {
        return Stat.m19690a(this.f6057d);
    }

    /* renamed from: g */
    public Status m19650g() {
        return Status.m19674a(this.f6057d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f6056c);
        parcel.writeInt(this.f6057d);
    }
}
