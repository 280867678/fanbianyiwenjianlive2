package e.t.a.i.k0;

import android.text.TextUtils;
import com.slzhibo.library.model.LiveEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LiveManagerUtils.java */
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public List<LiveEntity> f13976a;

    /* renamed from: b  reason: collision with root package name */
    public LiveEntity f13977b;

    /* renamed from: c  reason: collision with root package name */
    public String f13978c;

    /* compiled from: LiveManagerUtils.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final k f13979a = new k();
    }

    public static k d() {
        return b.f13979a;
    }

    public void a(String str, LiveEntity liveEntity) {
        this.f13978c = str;
        this.f13977b = liveEntity;
    }

    public int b() {
        if (TextUtils.isEmpty(this.f13978c)) {
            return 0;
        }
        for (int i2 = 0; i2 < c().size(); i2++) {
            if (TextUtils.equals(this.f13978c, c().get(i2).liveId)) {
                return i2;
            }
        }
        return 0;
    }

    public ArrayList<LiveEntity> c() {
        List<LiveEntity> list = this.f13976a;
        return list == null ? new ArrayList<>() : (ArrayList) list;
    }

    public k() {
    }

    public void a(List<LiveEntity> list) {
        this.f13976a = list;
    }

    public LiveEntity a() {
        return this.f13977b;
    }
}
