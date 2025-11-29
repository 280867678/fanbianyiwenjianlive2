package d.l.c;

import d.l.c.y0;

/* loaded from: classes.dex */
public class u0 extends y0.d {

    /* renamed from: j  reason: collision with root package name */
    protected String f10906j;

    public u0(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f10906j = "MessageDeleteJob";
        this.f10906j = str3;
    }

    public static u0 a(String str) {
        return new u0(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
