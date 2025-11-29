package d.k.a.a.a.d;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.f.c;
import java.util.Arrays;

/* compiled from: DownloadShortInfo.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public long f9666a = -1;

    /* renamed from: b  reason: collision with root package name */
    public int f9667b = -1;

    /* renamed from: c  reason: collision with root package name */
    public long f9668c = -1;

    /* renamed from: d  reason: collision with root package name */
    public long f9669d = -1;

    /* renamed from: e  reason: collision with root package name */
    public String f9670e;

    public void a(c cVar) {
        if (cVar != null) {
            this.f9666a = cVar.q0();
            this.f9667b = cVar.A0();
            this.f9669d = cVar.q();
            this.f9668c = cVar.s();
            this.f9670e = cVar.x0();
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e) || obj == null) {
            return super.equals(obj);
        }
        e eVar = (e) obj;
        return ((this.f9666a > eVar.f9666a ? 1 : (this.f9666a == eVar.f9666a ? 0 : -1)) == 0) && (this.f9667b == eVar.f9667b) && ((this.f9668c > eVar.f9668c ? 1 : (this.f9668c == eVar.f9668c ? 0 : -1)) == 0) && ((TextUtils.isEmpty(this.f9670e) && TextUtils.isEmpty(eVar.f9670e)) || (!TextUtils.isEmpty(this.f9670e) && !TextUtils.isEmpty(eVar.f9670e) && this.f9670e.equals(eVar.f9670e)));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f9666a), Integer.valueOf(this.f9667b), Long.valueOf(this.f9668c), this.f9670e});
    }
}
