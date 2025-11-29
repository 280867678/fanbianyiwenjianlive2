package e.c.a.k;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SubmitPlayDataResultBean;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.event.PlayNumChangeEvent;
import e.c.a.i.d;
import h.a.a.c;

/* compiled from: PlayNumUtil.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    public static volatile x f8597a;

    /* compiled from: PlayNumUtil.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f8598a;

        public a(x xVar, b bVar) {
            this.f8598a = bVar;
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            b bVar = this.f8598a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            b bVar = this.f8598a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            b bVar = this.f8598a;
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                SubmitPlayDataResultBean submitPlayDataResultBean = (SubmitPlayDataResultBean) JSON.parseObject(str, SubmitPlayDataResultBean.class);
                int left = submitPlayDataResultBean.getLeft();
                int canWatchCount = submitPlayDataResultBean.getCanWatchCount();
                if (left >= 0) {
                    b0.D().c(left);
                }
                if (canWatchCount > 0) {
                    b0.D().d(canWatchCount);
                }
                long timestamp = submitPlayDataResultBean.getTimestamp();
                if (b0.D().w() != timestamp) {
                    b0.D().b(timestamp);
                    b0.D().d();
                    b0.D().e();
                    b0.D().c();
                }
                if (this.f8598a != null) {
                    this.f8598a.a();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                b bVar = this.f8598a;
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* compiled from: PlayNumUtil.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public x() {
        a();
    }

    public static x b() {
        if (f8597a == null) {
            synchronized (x.class) {
                if (f8597a == null) {
                    f8597a = new x();
                }
            }
        }
        return f8597a;
    }

    public final void a() {
    }

    public void a(VideoBean videoBean) {
        try {
            UserBean user = AppUser.getInstance().getUser();
            if (user.getUid() != videoBean.getUser().getUid()) {
                String valueOf = String.valueOf(videoBean.getId());
                b0.D().d(valueOf);
                if (b0.D().c(valueOf, user.getIs_vip() == 1) && user.getIs_vip() != 1) {
                    c.d().a(new PlayNumChangeEvent());
                }
                a((b) null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public boolean b(VideoBean videoBean) {
        if (videoBean == null) {
            return false;
        }
        try {
            UserBean user = AppUser.getInstance().getUser();
            long w = b0.D().w();
            long j = b0.D().j();
            int uid = videoBean.getUser().getUid();
            int id = videoBean.getId();
            if (uid == user.getUid()) {
                return true;
            }
            return videoBean.getCoins() > 0 ? videoBean.getIs_pay() == 1 : user.getIs_vip() == 1 || j > w || b0.D().v().contains(String.valueOf(id)) || b0.D().l() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public void a(b bVar) {
        try {
            String h2 = b0.D().h();
            if (!TextUtils.isEmpty(h2)) {
                d.e(b0.D().x(), h2, new a(this, bVar));
            } else if (bVar != null) {
                bVar.a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            if (bVar != null) {
                bVar.a();
            }
        }
    }
}
