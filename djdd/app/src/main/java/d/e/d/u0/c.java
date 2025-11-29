package d.e.d.u0;

import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.dj.RootActivity;
import com.duoduo.ui.video.a;
import com.duoduo.ui.video.f;
import com.duoduo.ui.widgets.d;
import com.duoduo.ui.widgets.g;
import com.duoduo.ui.widgets.j;
import com.duoduo.util.NetworkStateUtil;
import com.duoduo.util.a0;
import com.duoduo.util.d0;
import com.duoduo.util.n0;
import com.duoduo.util.p0;
import com.duoduo.util.w;
import com.duoduo.util.w0.d;
import com.shoujiduoduo.dj.R;
import com.umeng.socialize.bean.SHARE_MEDIA;
import d.e.b.f.t;
import d.e.b.g.q;
import g.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserAction.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9088a = "UserAction";

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9089a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f9090b;

        a(Dialog dialog, o0 o0Var) {
            this.f9089a = dialog;
            this.f9090b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9089a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f9090b.a(1000);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class a0 implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f9091a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ android.support.v4.app.o f9092b;

        a0(com.duoduo.data.model.r rVar, android.support.v4.app.o oVar) {
            this.f9091a = rVar;
            this.f9092b = oVar;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            c.c(this.f9091a, this.f9092b);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9093a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f9094b;

        b(Dialog dialog, o0 o0Var) {
            this.f9093a = dialog;
            this.f9094b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9093a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f9094b.a(com.duoduo.util.g.REPORT_POLITICS_ID);
        }
    }

    /* compiled from: UserAction.java */
    /* renamed from: d.e.d.u0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class View$OnClickListenerC0256c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9097a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f9098b;

        View$OnClickListenerC0256c(Dialog dialog, o0 o0Var) {
            this.f9097a = dialog;
            this.f9098b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9097a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f9098b.a(com.duoduo.util.g.REPORT_ILLEGAL_ID);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9100a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f9101b;

        d(Dialog dialog, o0 o0Var) {
            this.f9100a = dialog;
            this.f9101b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9100a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f9101b.a(com.duoduo.util.g.REPORT_ABUSE_ID);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Dialog f9104a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ o0 f9105b;

        e(Dialog dialog, o0 o0Var) {
            this.f9104a = dialog;
            this.f9105b = o0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Dialog dialog = this.f9104a;
            if (dialog != null) {
                dialog.dismiss();
            }
            this.f9105b.a(10000);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class f implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9108a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9109b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n0 f9110c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f9111d;

        f(String str, int i2, n0 n0Var, View view) {
            this.f9108a = str;
            this.f9109b = i2;
            this.f9110c = n0Var;
            this.f9111d = view;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a("UserAction", iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            com.duoduo.util.v0.a.a("UserAction", e2);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_report_suc);
                    d.e.b.g.k a3 = d.e.b.g.k.a();
                    String str2 = this.f9108a;
                    a3.d(str2, "" + this.f9109b);
                    n0 n0Var = this.f9110c;
                    if (n0Var != null) {
                        n0Var.onSuccess();
                    }
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.user_action_report_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_report_fail);
                }
            } else {
                com.duoduo.util.n0.c("未知错误：" + str);
            }
            View view = this.f9111d;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class g implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f9112a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9113b;

        g(String str, int i2) {
            this.f9112a = str;
            this.f9113b = i2;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a("UserAction", iOException.getMessage());
        }

        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    d.e.b.g.k a3 = d.e.b.g.k.a();
                    String str2 = this.f9112a;
                    a3.d(str2, "" + this.f9113b);
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.ugc_praise_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.ugc_praise_fail);
                }
            } else {
                com.duoduo.util.n0.c("未知错误：" + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class h implements com.duoduo.util.w0.o {
        h() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.a(App.d().getString(R.string.user_action_flower_fail) + iOException.getMessage());
        }

        /* JADX WARN: Type inference failed for: r5v10, types: [android.app.Application, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r6v2, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    d.e.b.g.q.k().f8059c.y = a2.f5081c;
                    i.b.a.c.e().c(new d.e.b.f.x(d.e.b.f.h.UserInfoChanged, 1));
                    com.duoduo.util.n0.a(App.d().getString(R.string.user_action_flower_suc));
                } else if (i3 == 503) {
                    com.duoduo.util.n0.a("今日分享鲜花奖励以到上限啦~~");
                } else {
                    com.duoduo.util.n0.a(String.format(App.d().getString(R.string.user_action_flower_fail_tips), Integer.valueOf(a2.f5079a), a2.f5080b));
                }
            } else {
                com.duoduo.util.n0.c("未知错误：" + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class h0 implements d0.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f9116a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9117b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9118c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f9119d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ int f9120e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f9121f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ View f9122g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ n0 f9123h;

        h0(com.duoduo.data.model.f fVar, int i2, int i3, String str, int i4, String str2, View view, n0 n0Var) {
            this.f9116a = fVar;
            this.f9117b = i2;
            this.f9118c = i3;
            this.f9119d = str;
            this.f9120e = i4;
            this.f9121f = str2;
            this.f9122g = view;
            this.f9123h = n0Var;
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list) {
        }

        @Override // com.duoduo.util.d0.g
        public void a(List<String> list, boolean z) {
            c.a(this.f9116a, this.f9117b, this.f9118c, this.f9119d, this.f9120e, this.f9121f, this.f9122g, this.f9123h);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class i implements f.n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9124a;

        i(com.duoduo.ui.video.a aVar) {
            this.f9124a = aVar;
        }

        @Override // com.duoduo.ui.video.f.n
        public void onCancel() {
            this.f9124a.x0();
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class j implements a.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.ui.video.a f9129a;

        j(com.duoduo.ui.video.a aVar) {
            this.f9129a = aVar;
        }

        @Override // com.duoduo.ui.video.a.g
        public void a(boolean z) {
            this.f9129a.p(z);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class j0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f9130a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.v f9131b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ n0 f9132c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ View f9133d;

        j0(boolean z, com.duoduo.data.model.v vVar, n0 n0Var, View view) {
            this.f9130a = z;
            this.f9131b = vVar;
            this.f9132c = n0Var;
            this.f9133d = view;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a("UserAction", iOException.getMessage());
        }

        /* JADX WARN: Type inference failed for: r3v11, types: [android.app.Application, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r3v15, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            com.duoduo.util.v0.a.a("UserAction", e2);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    if (this.f9130a) {
                        d.e.b.e.b.k().b(this.f9131b.f3717a);
                        d.e.b.g.k.a().f("FLW" + d.e.b.g.q.k().f8059c.f3717a, "" + this.f9131b.f3717a);
                        com.duoduo.util.n0.c(App.d().getString(R.string.user_action_cancel_focus));
                    } else {
                        d.e.b.g.k.a().d("FLW" + d.e.b.g.q.k().f8059c.f3717a, "" + this.f9131b.f3717a);
                        com.duoduo.util.n0.c(App.d().getString(R.string.user_action_focus_success));
                    }
                    n0 n0Var = this.f9132c;
                    if (n0Var != null) {
                        n0Var.onSuccess();
                    }
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.user_action_focus_fail) + a2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_focus_fail);
                }
            } else {
                com.duoduo.util.n0.c("未知错误：" + str);
            }
            View view = this.f9133d;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class k implements a0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9134a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9135b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f9136c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9137d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f9138e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ String f9139f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ String f9140g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ int f9141h;

        k(int i2, String str, List list, int i3, String str2, String str3, String str4, int i4) {
            this.f9134a = i2;
            this.f9135b = str;
            this.f9136c = list;
            this.f9137d = i3;
            this.f9138e = str2;
            this.f9139f = str3;
            this.f9140g = str4;
            this.f9141h = i4;
        }

        @Override // com.duoduo.util.a0.f
        public void a(int i2) {
            c.b(this.f9134a, this.f9135b, this.f9136c, this.f9137d, this.f9138e, this.f9139f, this.f9140g, this.f9141h);
            d.e.b.a.HasTipsNetwork = true;
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class l implements d0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f9143a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9144b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f9145c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f9146d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ RootActivity f9147e;

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements q.g {
            a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
                d.e.d.i1.b.a((FragmentActivity) l.this.f9147e).a(l.this.f9147e.a(), l.this.f9143a);
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
            }
        }

        l(com.duoduo.data.model.r rVar, String str, String str2, String str3, RootActivity rootActivity) {
            this.f9143a = rVar;
            this.f9144b = str;
            this.f9145c = str2;
            this.f9146d = str3;
            this.f9147e = rootActivity;
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.duoduo.dj.RootActivity, android.app.Activity] */
        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            if (this.f9143a.f3687a >= 0) {
                if (!d.e.c.c.e().c(this.f9143a.f3687a)) {
                    d.e.b.g.k a2 = d.e.b.g.k.a();
                    if (!a2.e("L_SONG_DL", "" + this.f9143a.f3687a)) {
                        com.duoduo.util.o0.a(this.f9143a.f3687a, this.f9144b, this.f9145c, this.f9146d);
                        d.e.b.g.k a3 = d.e.b.g.k.a();
                        a3.e("L_SONG_DL", "" + this.f9143a.f3687a);
                    }
                }
                d.e.b.g.q.k().a((Activity) this.f9147e, new a());
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class m implements f.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.o f9150a;

        m(f.o oVar) {
            this.f9150a = oVar;
        }

        @Override // com.duoduo.ui.video.f.o
        public void a(int i2, int i3, int i4) {
            f.o oVar = this.f9150a;
            if (oVar != null) {
                oVar.a(i2, i3, i4);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class m0 implements q.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9151a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f9152b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9153c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f9154d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ View f9155e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ n0 f9156f;

        m0(int i2, String str, int i3, int i4, View view, n0 n0Var) {
            this.f9151a = i2;
            this.f9152b = str;
            this.f9153c = i3;
            this.f9154d = i4;
            this.f9155e = view;
            this.f9156f = n0Var;
        }

        @Override // d.e.b.g.q.g
        public void a() {
            c.a(this.f9151a, this.f9152b, this.f9153c, this.f9154d, this.f9155e, this.f9156f);
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            com.duoduo.util.n0.a(str);
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public interface n0 {
        void a();

        void onSuccess();
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public interface o0 {
        void a(int i2);
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class p implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f9157a;

        p(com.duoduo.data.model.f fVar) {
            this.f9157a = fVar;
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            c.b(this.f9157a, "mgr_del_cmt");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class q implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.f f9158a;

        q(com.duoduo.data.model.f fVar) {
            this.f9158a = fVar;
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            c.b(this.f9158a, "mgr_del_all_cmt");
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class s implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9159a;

        s(int i2) {
            this.f9159a = i2;
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            c.f(this.f9159a);
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class u implements d.c<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f9160a;

        u(Runnable runnable) {
            this.f9160a = runnable;
        }

        public void a(JSONObject jSONObject) {
            if (jSONObject == null || jSONObject.optInt("RetCode") != 200) {
                n0.e eVar = n0.e.Error;
                com.duoduo.util.n0.b(eVar, com.duoduo.util.k0.b((int) R.string.unknown_err) + jSONObject);
                return;
            }
            com.duoduo.util.n0.a(com.duoduo.util.k0.b((int) R.string.mine_code_have_send));
            Runnable runnable = this.f9160a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class v implements d.b {
        v() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class w implements d0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f9161a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FragmentActivity f9162b;

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements a0.f {
            a() {
            }

            @Override // com.duoduo.util.a0.f
            public void a(int i2) {
                w wVar = w.this;
                com.duoduo.util.e0.a((Activity) wVar.f9162b, wVar.f9161a, 1);
            }
        }

        w(com.duoduo.data.model.r rVar, FragmentActivity fragmentActivity) {
            this.f9161a = rVar;
            this.f9162b = fragmentActivity;
        }

        @Override // com.duoduo.util.d0.f
        public void a() {
        }

        /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.d0.f
        public void onGranted() {
            com.duoduo.util.o0.c();
            com.duoduo.data.model.r rVar = this.f9161a;
            if (rVar.f3695i > 240) {
                com.duoduo.util.a0.a(this.f9162b, App.d().getString(R.string.user_action_set_bell_tips), new a(), null);
            } else {
                com.duoduo.util.e0.a((Activity) this.f9162b, rVar, 1);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class z implements d.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.duoduo.data.model.r f9164a;

        z(com.duoduo.data.model.r rVar) {
            this.f9164a = rVar;
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void a() {
            com.duoduo.data.model.r rVar = this.f9164a;
            c.b("mgr_offline_song", rVar.f3687a, rVar.f3690d);
        }

        @Override // com.duoduo.ui.widgets.d.e
        public void onCancel() {
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void c(int i2) {
        d.e.b.g.d.c().b(i2);
        com.duoduo.util.n0.a(App.d().getString(R.string.user_action_have_cancel));
    }

    private static String d() {
        return ((int) ((Math.random() + 1.0d) * 100000.0d)) + "";
    }

    public static boolean e() {
        return d.e.b.g.f.b().a("UserAction", "ShareOpen", 1) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(int i2) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("AdminId", d.e.b.g.q.k().c());
            jSONObject.put("UserId", i2);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("Timestamp", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "mgr_forbid_user");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new t());
    }

    private static boolean g(int i2) {
        if (!e()) {
            com.duoduo.util.n0.a("分享功能正在维护，敬请期待");
            return false;
        } else if (d.e.b.g.f.b().a("UserAction", "ResShareEnable", 0) == 0 || i2 == 1) {
            return true;
        } else {
            com.duoduo.util.n0.a("抱歉，该资源不支持分享");
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class i0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f9125a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ n0 f9126b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f9127c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f9128d;

        i0(View view, n0 n0Var, int i2, String str) {
            this.f9125a = view;
            this.f9126b = n0Var;
            this.f9127c = i2;
            this.f9128d = str;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            View view = this.f9125a;
            if (view != null) {
                view.setVisibility(8);
            }
            com.duoduo.util.v0.a.a("UserAction", iOException.getMessage());
        }

        /* JADX WARN: Type inference failed for: r4v11, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            com.duoduo.util.v0.a.a("UserAction", e2);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.c(App.d().getString(R.string.user_action_comment_success));
                    n0 n0Var = this.f9126b;
                    if (n0Var != null) {
                        n0Var.onSuccess();
                    }
                    HashSet<String> hashSet = d.e.b.a.CommentSet;
                    hashSet.add(this.f9127c + ":" + this.f9128d);
                    com.duoduo.util.o0.b("发送评论", "成功");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.user_action_comm_fail) + a2);
                    com.duoduo.util.o0.b(a2.f5080b, "失败");
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_comm_fail);
                    com.duoduo.util.o0.b(a2.f5080b, "失败");
                }
            } else {
                com.duoduo.util.v0.a.a("UserAction", "未知错误：" + str);
                com.duoduo.util.n0.d("未知错误：" + str);
                com.duoduo.util.o0.b("Server未知错误", "失败");
            }
            View view = this.f9125a;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class n implements com.duoduo.util.w0.o {
        n() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.v0.a.a("UserAction", iOException.getMessage());
            com.duoduo.util.n0.d(App.d().getString(R.string.user_action_unknown_err) + iOException.getMessage());
        }

        /* JADX WARN: Type inference failed for: r3v6, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.d(App.d().getString(R.string.user_action_forbid));
                } else if (i3 == 0) {
                    com.duoduo.util.n0.d(com.duoduo.util.k0.b((int) R.string.user_action_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_fail);
                }
            } else {
                com.duoduo.util.n0.c("未知错误：" + str);
            }
        }
    }

    public static void b(Activity activity, int i2, String str, List<com.duoduo.data.model.r> list, int i3, String str2, String str3, String str4) {
        if (list != null && i3 >= 0 && i3 < list.size()) {
            a(activity, i2, str, list, i3, str2, str3, str4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(int i2) {
        com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.f(i2, d.e.b.g.q.k().c()).a());
    }

    public static void e(int i2) {
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "delete_list");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new c0());
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class b0 implements com.duoduo.util.w0.o {

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f9095a;

            a(String str) {
                this.f9095a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                int i2;
                try {
                    i2 = new JSONObject(this.f9095a).optInt("Id");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    i2 = 0;
                }
                c.c();
                d.e.b.f.t tVar = new d.e.b.f.t(t.a.CreateMenu);
                tVar.f7865a = i2;
                i.b.a.c.e().c(tVar);
            }
        }

        b0() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("创建失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("创建成功");
                    com.duoduo.util.w.a(w.b.NORMAL, new a(e2));
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("创建失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "创建失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class c0 implements com.duoduo.util.w0.o {

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.c();
                i.b.a.c.e().c(new d.e.b.f.t(t.a.DeleteMenu));
            }
        }

        c0() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("删除失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("删除成功");
                    com.duoduo.util.w.a(w.b.NORMAL, new a());
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("删除失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "删除失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class d0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9102a;

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.c();
                c.d(d0.this.f9102a);
                i.b.a.c.e().c(new d.e.b.f.t(d0.this.f9102a, t.a.AddSong));
            }
        }

        d0(int i2) {
            this.f9102a = i2;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("添加失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("添加成功");
                    com.duoduo.util.w.a(w.b.NORMAL, new a());
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("添加失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "添加失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class e0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9106a;

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.c();
                c.d(e0.this.f9106a);
                i.b.a.c.e().c(new d.e.b.f.t(e0.this.f9106a, t.a.RemoveSong));
            }
        }

        e0(int i2) {
            this.f9106a = i2;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("删除失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("删除成功");
                    com.duoduo.util.w.a(w.b.NORMAL, new a());
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("删除失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "删除失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class f0 implements com.duoduo.util.w0.o {
        f0() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("设置失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("设置成功");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("设置失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "设置失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class g0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9114a;

        /* compiled from: UserAction.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.d(g0.this.f9114a);
                i.b.a.c.e().c(new d.e.b.f.t(g0.this.f9114a, t.a.UpdateMenu));
            }
        }

        g0(int i2) {
            this.f9114a = i2;
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("修改失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("修改成功");
                    com.duoduo.util.w.a(w.b.NORMAL, new a());
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("修改失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "修改失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class k0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f9142a;

        k0(n0 n0Var) {
            this.f9142a = n0Var;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.a(String.format(App.d().getString(R.string.user_action_dwd_fail_tips), iOException.getMessage()));
            n0 n0Var = this.f9142a;
            if (n0Var != null) {
                n0Var.a();
            }
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_dwd_music_suc);
                    n0 n0Var = this.f9142a;
                    if (n0Var != null) {
                        n0Var.onSuccess();
                    }
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.user_action_dwd_music_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_dwd_music_fail);
                }
            } else {
                com.duoduo.util.v0.a.a("UserAction", "未知错误：" + e2);
                com.duoduo.util.n0.c(App.d().getString(R.string.user_action_dwd_music_fail) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class l0 implements com.duoduo.util.w0.o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n0 f9149a;

        l0(n0 n0Var) {
            this.f9149a = n0Var;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.a(String.format(App.d().getString(R.string.user_action_dwd_vd_fail_tips), iOException.getMessage()));
            n0 n0Var = this.f9149a;
            if (n0Var != null) {
                n0Var.a();
            }
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
        /* JADX WARN: Type inference failed for: r4v8, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.c(App.d().getString(R.string.user_action_dwd_vd_suc));
                    n0 n0Var = this.f9149a;
                    if (n0Var != null) {
                        n0Var.onSuccess();
                    }
                } else if (i3 == 0) {
                    com.duoduo.util.v0.a.a("UserAction", "未知错误：" + e2);
                    com.duoduo.util.n0.c(com.duoduo.util.k0.b((int) R.string.user_action_dwd_vd_fail) + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, (int) R.string.user_action_dwd_vd_fail);
                }
            } else {
                com.duoduo.util.v0.a.a("UserAction", "下线错误，错误信息：" + str);
                com.duoduo.util.n0.c(App.d().getString(R.string.user_action_dwd_vd_err) + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class o implements com.duoduo.util.w0.o {
        o() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("成功");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class r implements com.duoduo.util.w0.o {
        r() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("删除失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("删除成功,请刷新");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("删除失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "删除失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class t implements com.duoduo.util.w0.o {
        t() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("封禁失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("封禁成功");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("封禁失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "封禁失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    static class x implements com.duoduo.util.w0.o {
        x() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("绑定手机失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 != 200) {
                    if (i3 == 0) {
                        com.duoduo.util.n0.c("绑定手机失败:" + e2);
                        return;
                    }
                    com.duoduo.util.q.a(a2.f5080b, "绑定手机失败");
                    return;
                }
                return;
            }
            com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: UserAction.java */
    /* loaded from: classes.dex */
    public static class y implements com.duoduo.util.w0.o {
        y() {
        }

        @Override // com.duoduo.util.w0.o
        public void a(IOException iOException) {
            com.duoduo.util.n0.b(n0.e.Error, String.format("下线失败, 详细信息:%s", iOException.getMessage()));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Application, com.duoduo.dj.App] */
        @Override // com.duoduo.util.w0.o
        public void a(int i2, String str) {
            String e2 = com.duoduo.util.s0.c.e(str);
            if (!com.duoduo.util.k0.e(e2)) {
                com.duoduo.util.w0.l a2 = com.duoduo.util.w0.l.a(e2);
                int i3 = a2.f5079a;
                if (i3 == 200) {
                    com.duoduo.util.n0.a("下线成功");
                } else if (i3 == 0) {
                    com.duoduo.util.n0.c("下线失败:" + e2);
                } else {
                    com.duoduo.util.q.a(a2.f5080b, "下线失败");
                }
            } else {
                com.duoduo.util.n0.c(App.d().getString(R.string.unknown_err) + str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(com.duoduo.data.model.r rVar, android.support.v4.app.o oVar) {
        Fragment fragment;
        if (com.duoduo.util.k0.e(d.e.b.g.q.k().f8059c.F)) {
            fragment = new d.e.d.a1.i();
        } else {
            fragment = new d.e.d.a1.h();
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(d.e.d.a1.a.KEY_SONG, rVar);
        fragment.m(bundle);
        fragment.n(false);
        fragment.a(oVar, "cailing");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(int i2, String str, List<com.duoduo.data.model.r> list, int i3, String str2, String str3, String str4, int i4) {
        com.duoduo.media.e.x().b(list, i3);
        com.duoduo.media.e.x().b(str);
        com.duoduo.util.o0.e(i2, str2, str3, str4);
    }

    public static void a(Activity activity, String str, List<com.duoduo.data.model.r> list, int i2, String str2, String str3) {
        a(activity, 0, str, list, i2, String.valueOf(d.e.b.a.CUR_SRC_TYPE), str2, str3);
    }

    public static void b(Activity activity, com.duoduo.data.model.r rVar, String str, String str2, String str3) {
        if (g(rVar.J)) {
            d.e.d.d1.b.a(activity, rVar.f3687a, rVar.i(), rVar.f3688b);
            com.duoduo.util.o0.c(rVar.f3687a, str, str2, str3);
            p0.a("share", rVar.f3687a, str, str2, str3);
        }
    }

    public static void a(Activity activity, String str, List<com.duoduo.data.model.r> list, int i2, String str2, String str3, String str4) {
        if (list != null && i2 >= 0 && i2 < list.size()) {
            a(activity, 0, str, list, i2, str2, str3, str4);
        }
    }

    public static void a(Activity activity, int i2, String str, List<com.duoduo.data.model.r> list, int i3, String str2, String str3) {
        a(activity, i2, str, list, i3, String.valueOf(d.e.b.a.CUR_SRC_TYPE), str2, str3);
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(Activity activity, int i2, String str, List<com.duoduo.data.model.r> list, int i3, String str2, String str3, String str4) {
        int i4 = list.get(i3).f3687a;
        if (d.e.c.c.e().b(i4) || !NetworkStateUtil.m()) {
            b(i2, str, list, i3, str2, str3, str4, i4);
        } else if (!com.duoduo.util.f0.a(com.duoduo.util.g.SP_SAVE_DATA, true) || d.e.b.a.HasTipsNetwork) {
            b(i2, str, list, i3, str2, str3, str4, i4);
            if (i3 < list.size()) {
                com.duoduo.util.n0.a(String.format(App.d().getString(R.string.user_action_flow_tips), com.duoduo.util.c.b(list.get(i3).f3696j)));
            }
        } else {
            com.duoduo.util.a0.a(activity, App.d().getString(R.string.user_action_net_tips), new k(i2, str, list, i3, str2, str3, str4, i4), null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Application, com.duoduo.dj.App] */
    public static void b() {
        com.duoduo.util.p.a(com.duoduo.util.i.a(7), com.duoduo.media.e.x().d());
        d.e.b.j.b.a().d();
        com.duoduo.util.n0.a(App.d().getString(R.string.user_action_clean_cache_success));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c() {
        com.duoduo.util.r0.b.c().a(com.duoduo.util.r0.a.CATEGORY_HTTP, d.e.b.c.j(d.e.b.g.q.k().c()).a());
    }

    public static void b(FragmentActivity fragmentActivity, com.duoduo.data.model.r rVar) {
        com.duoduo.util.d0.a((Activity) fragmentActivity, (d0.f) new w(rVar, fragmentActivity), com.duoduo.util.k0.b((int) R.string.permission_purpose_set_ringtone));
    }

    public static void b(String str, int i2) {
        d.e.b.g.k a2 = d.e.b.g.k.a();
        if (a2.e(str, "" + i2)) {
            com.duoduo.util.n0.d(com.duoduo.util.k0.b((int) R.string.user_action_zaned));
            return;
        }
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("Cnt", 1);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "comment_zan");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.D(), aVar, new g(str, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(RootActivity rootActivity, com.duoduo.data.model.r rVar, String str, String str2, String str3) {
        com.duoduo.util.d0.a((Activity) rootActivity, (d0.f) new l(rVar, str, str2, str3, rootActivity), com.duoduo.util.k0.b((int) R.string.permission_purpose_dl));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(com.duoduo.data.model.r rVar, String str, String str2, String str3) {
        d.e.b.g.d.c().a((d.e.b.g.b) rVar);
        com.duoduo.util.o0.b(rVar.f3687a, str, str2, str3);
        com.duoduo.util.n0.a(App.d().getString(R.string.user_action_have_fav));
    }

    public static void a(Video video, String str, String str2, String str3) {
        d.e.b.g.e.c().a((d.e.b.g.b) video);
        d.e.b.g.k a2 = d.e.b.g.k.a();
        if (!a2.e("L_SV_FAV", "" + video.f3577a)) {
            com.duoduo.util.o0.d(video.f3577a, str, str2, str3);
            d.e.b.g.k a3 = d.e.b.g.k.a();
            a3.d("L_SV_FAV", "" + video.f3577a);
        }
    }

    public static void b(String str, int i2, int i3, int i4) {
        a(str, i2, i3, i4, "mgr_change_video_chn");
    }

    public static void b(com.duoduo.data.model.f fVar, android.support.v4.app.o oVar) {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("提示");
        dVar.d("确认删除本条评论？");
        dVar.a(new p(fVar));
        dVar.a(oVar, "mgr_del_cmt");
    }

    public static void a(Video video) {
        d.e.b.g.e.c().b(video.f3577a);
    }

    public static void a(Activity activity, com.duoduo.data.model.r rVar, String str, String str2, String str3) {
        if (g(rVar.J)) {
            d.e.d.d1.b.a(activity, rVar);
            d.e.b.g.k a2 = d.e.b.g.k.a();
            if (!a2.e("L_SONG_SHARE", "" + rVar.f3687a)) {
                com.duoduo.util.o0.c(rVar.f3687a, str, str2, str3);
                p0.a("share", rVar.f3687a, str, str2, str3);
                d.e.b.g.k a3 = d.e.b.g.k.a();
                a3.e("L_SONG_SHARE", "" + rVar.f3687a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.duoduo.data.model.f fVar, String str) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", fVar.f3616a);
            jSONObject.put("AdminId", d.e.b.g.q.k().c());
            jSONObject.put("UserId", fVar.f3623h);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("Timestamp", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", str);
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new r());
    }

    public static void a(Activity activity, String str, String str2, int i2) {
        if (g(i2)) {
            d.e.d.d1.b.a(activity, str, str2);
        }
    }

    public static void a(Activity activity, Video video, String str) {
        if (g(video.y)) {
            d.e.d.d1.b.a(activity, video.f3577a, str);
            p0.a("sv_share", video.f3577a, "hot", "hot", "hot");
        }
    }

    public static void a(FragmentActivity fragmentActivity, com.duoduo.data.model.r rVar) {
        com.duoduo.util.o0.b();
        d.e.d.o.b(fragmentActivity, rVar);
    }

    public static void a(FragmentActivity fragmentActivity, q.c cVar, com.duoduo.data.model.r rVar) {
        com.duoduo.util.o0.b();
        d.e.d.o.a(fragmentActivity, cVar, rVar, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, int i2, int i3) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("AdminId", d.e.b.g.q.k().c());
            jSONObject.put("UserId", i3);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("Timestamp", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", str);
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new y());
    }

    public static void a(Activity activity, com.duoduo.data.model.f fVar, int i2, int i3, String str, int i4, String str2, View view, n0 n0Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            a(fVar, i2, i3, str, i4, str2, view, n0Var);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("电话", "评论需要校验常用设备IMEI号，防止账号被盗");
        com.duoduo.util.d0.a(activity, true, new h0(fVar, i2, i3, str, i4, str2, view, n0Var), hashMap, com.yanzhenjie.permission.n.e.READ_PHONE_STATE);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(com.duoduo.data.model.f fVar, int i2, int i3, String str, int i4, String str2, View view, n0 n0Var) {
        if (d.e.b.g.q.k().f8059c.f3725i < 4) {
            com.duoduo.util.n0.a(com.duoduo.util.g.TIP_NO_COMMENT_ACCESS);
            com.duoduo.util.o0.b("权限检查", "失败");
        } else if (d.e.b.g.q.k().h()) {
            com.duoduo.util.n0.b(n0.e.Warning, com.duoduo.util.g.TIP_USERNAME_IS_ILLEGAL);
        } else {
            int a2 = d.e.b.g.f.b().a("UserUpload", "CommentDuration", com.duoduo.util.t.T_HOUR);
            if ((System.currentTimeMillis() / 1000) - com.duoduo.util.f.d(d.e.b.g.q.k().f8059c.D) < a2) {
                com.duoduo.util.n0.a("注册超过" + ((a2 / 60) / 60) + "小时以后才能评论");
                return;
            }
            int k2 = com.duoduo.media.e.x().k();
            if (com.duoduo.util.k0.e(str2) || str2.length() < 1 || str2.length() > 1000) {
                com.duoduo.util.n0.c(App.d().getString(R.string.user_action_comment_tips));
                com.duoduo.util.o0.b("长度检查", "失败");
            } else if (com.duoduo.util.k0.d(str2)) {
                com.duoduo.util.n0.c(com.duoduo.util.g.TIP_COMMENT_IS_ILLEGAL);
                com.duoduo.util.o0.b("内容检查", "失败");
            } else if (com.duoduo.util.k0.g(str2)) {
                com.duoduo.util.n0.c(com.duoduo.util.g.TIP_COMMENT_IS_ILLEGAL);
                com.duoduo.util.o0.b("内容合法性检查", "失败");
            } else {
                HashSet<String> hashSet = d.e.b.a.CommentSet;
                if (hashSet.contains(i3 + ":" + str2)) {
                    com.duoduo.util.n0.c(com.duoduo.util.g.TIP_COMMENT_IS_REPEAT);
                    com.duoduo.util.o0.b("内容重复检查", "失败");
                    return;
                }
                s.a aVar = new s.a();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("SongId", i3);
                    jSONObject.put("SongName", str);
                    jSONObject.put("Uid", i4);
                    jSONObject.put("Content", str2);
                    jSONObject.put("Type", i2);
                    jSONObject.put("ST", k2);
                    jSONObject.put("Area", "");
                    jSONObject.put("Did", com.duoduo.util.h.c());
                    jSONObject.put("Timestamp", System.currentTimeMillis());
                    if (d.e.b.g.q.k().f8059c != null) {
                        jSONObject.put("UserId", d.e.b.g.q.k().f8059c.f3717a);
                        jSONObject.put("User", d.e.b.g.q.k().f8059c.f3720d.trim());
                        jSONObject.put("UserIcon", d.e.b.g.q.k().f8059c.f3723g);
                    }
                    if (fVar != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("Id", fVar.f3616a);
                        jSONObject2.put("Content", fVar.f3617b);
                        jSONObject2.put("User", fVar.f3625j);
                        jSONObject2.put("UserId", fVar.f3623h);
                        jSONObject.put("Reply", jSONObject2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (com.duoduo.util.b0.a("PostComment", 5000L).booleanValue()) {
                    String jSONObject3 = jSONObject.toString();
                    aVar.a("act", "comment");
                    aVar.a("data", com.duoduo.util.s0.c.h(jSONObject3));
                    com.duoduo.util.q.a(d.e.b.c.D(), aVar, new i0(view, n0Var, i3, str2));
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                com.duoduo.util.n0.a(com.duoduo.util.g.TIP_TOO_MANY_COMMENT);
                com.duoduo.util.o0.b("时间间隔", "失败");
            }
        }
    }

    public static void b(Video video) {
        if (video != null) {
            b("mgr_offline_video", video.f3577a, video.f3579c);
        }
    }

    public static void b(com.duoduo.data.model.r rVar, android.support.v4.app.o oVar) {
        if (rVar != null) {
            com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
            dVar.f("下线提示");
            dVar.d("确定要下线吗？");
            dVar.a(new z(rVar));
            dVar.a(oVar, "mgr_offline_song");
        }
    }

    public static void b(int i2, int i3) {
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("Private", i3);
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "set_private");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new f0());
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(com.duoduo.data.model.v vVar, boolean z2, View view, n0 n0Var) {
        if (vVar.f3717a == d.e.b.g.q.k().c()) {
            com.duoduo.util.n0.a(App.d().getString(R.string.user_action_cant_focus));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Uid", d.e.b.g.q.k().f8059c.f3717a);
            jSONObject.put("UName", d.e.b.g.q.k().f8059c.f3720d);
            jSONObject.put("UIcon", d.e.b.g.q.k().f8059c.f3723g);
            jSONObject.put("FollowUid", vVar.f3717a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        d.e.b.c.a(z2 ? "ufollow" : "follow", jSONObject.toString(), new j0(z2, vVar, n0Var, view));
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static void a(com.duoduo.data.model.r rVar, n0 n0Var) {
        d.e.b.c.a("offlinesong", "{\"Id\":" + rVar.f3687a + ", \"UserId\":" + d.e.b.g.q.k().f8059c.f3717a + "}", new k0(n0Var));
    }

    public static void a(Video video, n0 n0Var) {
        d.e.b.c.a("offlinevideo", "{\"Id\":" + video.f3577a + ", \"UserId\":" + d.e.b.g.q.k().f8059c.f3717a + "}", new l0(n0Var));
    }

    public static void a(Activity activity, int i2, String str, int i3, int i4, View view, n0 n0Var) {
        d.e.b.g.q.k().a(activity, new m0(i2, str, i3, i4, view, n0Var));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static void a(Activity activity, o0 o0Var) {
        View inflate = LayoutInflater.from(App.d()).inflate(R.layout.comment_click_choice, (ViewGroup) null, false);
        com.duoduo.ui.widgets.g a2 = new g.a(activity).a(inflate).a();
        TextView textView = (TextView) inflate.findViewById(R.id.tv_action_more_0);
        textView.setVisibility(0);
        textView.setText(com.duoduo.util.g.REPORT_REASON_SEXY);
        textView.setOnClickListener(new a(a2, o0Var));
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_action_more_1);
        textView2.setVisibility(0);
        textView2.setText(com.duoduo.util.g.REPORT_REASON_POLITICS);
        textView2.setOnClickListener(new b(a2, o0Var));
        TextView textView3 = (TextView) inflate.findViewById(R.id.tv_action_more_2);
        textView3.setVisibility(0);
        textView3.setText(com.duoduo.util.g.REPORT_REASON_ILLEGAL);
        textView3.setOnClickListener(new View$OnClickListenerC0256c(a2, o0Var));
        TextView textView4 = (TextView) inflate.findViewById(R.id.tv_action_more_3);
        textView4.setVisibility(0);
        textView4.setText(com.duoduo.util.g.REPORT_REASON_ABUSE);
        textView4.setOnClickListener(new d(a2, o0Var));
        TextView textView5 = (TextView) inflate.findViewById(R.id.tv_action_more_5);
        textView5.setVisibility(0);
        textView5.setText(com.duoduo.util.g.REPORT_REASON_OTHER);
        textView5.setOnClickListener(new e(a2, o0Var));
        a2.show();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(int i2, String str, int i3, int i4, View view, n0 n0Var) {
        String str2 = "RPT_" + str;
        if (d.e.b.g.k.a().e(str2, "" + i2)) {
            com.duoduo.util.n0.c(App.d().getString(R.string.user_action_reported));
            return;
        }
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ItemId", i2);
            jSONObject.put("Cnt", 1);
            jSONObject.put("Uid", i4);
            jSONObject.put("FUid", d.e.b.g.q.k().c());
            jSONObject.put("Reason", i3);
            jSONObject.put("Type", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "report");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.D(), aVar, new f(str2, i2, n0Var, view));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Application, com.duoduo.dj.App] */
    public static void a(SHARE_MEDIA share_media, int i2) {
        if (d.e.b.g.q.k().f8060d) {
            String format = String.format(App.d().getString(R.string.user_action_share_suc), share_media, 3);
            com.duoduo.util.n0.a(format);
            String k2 = d.e.b.c.k();
            d.e.b.c.a(k2, "get_flower", "{\"Msg\":\"" + format + "\",\"TaskId\":1,\"Score\":3,\"Uid\":" + d.e.b.g.q.k().f8059c.f3717a + "}", new h());
        }
    }

    public static void a(android.support.v4.app.o oVar, int i2, int i3, String str, f.o oVar2) {
        com.duoduo.ui.video.a aVar = new com.duoduo.ui.video.a();
        com.duoduo.ui.video.f fVar = new com.duoduo.ui.video.f();
        fVar.a(new i(aVar));
        fVar.a(new j(aVar));
        fVar.a(new m(oVar2));
        Bundle bundle = new Bundle();
        bundle.putInt("ItemId", i2);
        bundle.putInt("ToUid", i3);
        bundle.putString("Type", str);
        fVar.m(bundle);
        aVar.a(oVar, "" + i2, fVar);
    }

    public static void a(com.duoduo.data.model.f fVar) {
        if (fVar.f3623h == d.e.b.g.q.k().c()) {
            com.duoduo.util.n0.a("不能禁止自己");
            return;
        }
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(fVar.f3623h);
            jSONObject.put("RSongIds", jSONArray);
            jSONObject.put("Uid", d.e.b.g.q.k().c());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "uf_add");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.i(), aVar, new n());
    }

    public static void a(String str, int i2, int i3, int i4) {
        a(str, i2, i3, i4, "mgr_change_song_chn");
    }

    private static void a(String str, int i2, int i3, int i4, String str2) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("AdminId", d.e.b.g.q.k().c());
            jSONObject.put("UserId", i3);
            jSONObject.put("User", str);
            jSONObject.put("ChId", i4);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("Timestamp", System.currentTimeMillis());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", str2);
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new o());
    }

    public static void a(com.duoduo.data.model.f fVar, android.support.v4.app.o oVar) {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("提示");
        dVar.d("确认删除该用户所有评论？");
        dVar.a(new q(fVar));
        dVar.a(oVar, "mgr_del_all_cmt");
    }

    public static void a(int i2, android.support.v4.app.o oVar) {
        com.duoduo.ui.widgets.d dVar = new com.duoduo.ui.widgets.d();
        dVar.f("危险操作提示");
        dVar.d("确认完全封禁该用户？");
        dVar.a(new s(i2));
        dVar.a(oVar, "mgr_forbid_user");
    }

    public static String a(String str, Runnable runnable) {
        String d2 = d();
        com.duoduo.util.w0.k.b().b(d.e.b.c.b(str, d2), new u(runnable), new v());
        return d2;
    }

    public static void a(String str) {
        s.a aVar = new s.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Phone", str);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
            jSONObject.put("UserId", d.e.b.g.q.k().c());
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "set_phone");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.F(), aVar, new x());
    }

    public static void a(android.support.v4.app.o oVar, j.a aVar) {
        com.duoduo.ui.widgets.j jVar = new com.duoduo.ui.widgets.j();
        jVar.a(aVar);
        jVar.a(oVar, "loginDialog");
    }

    public static void a(Activity activity, com.duoduo.data.model.r rVar, android.support.v4.app.o oVar) {
        d.e.b.g.q.k().a(activity, new a0(rVar, oVar));
    }

    public static void a(String str, int i2) {
        if (com.duoduo.util.k0.d(str)) {
            com.duoduo.util.n0.a("您输入的标题含有违规内容，请修正");
            return;
        }
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d.e.b.e.c.NAME, str);
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("UserIcon", d.e.b.g.q.k().f8059c.f3723g);
            jSONObject.put("Private", i2);
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "create_list");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new b0());
    }

    public static void a(int i2, int i3) {
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(i3);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "add_item");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new d0(i2));
    }

    public static void a(int i2, Integer... numArr) {
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        for (Integer num : numArr) {
            jSONArray.put(num.intValue());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "delete_item");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        String str = d.e.b.c.z() + "?act=delete_item&data=" + d.e.b.c.a(jSONObject) + "&extra=" + d.e.b.c.b();
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new e0(i2));
    }

    public static void a(String str, int i2, List<Integer> list) {
        s.a aVar = new s.a();
        JSONArray jSONArray = new JSONArray();
        for (Integer num : list) {
            jSONArray.put(num.intValue());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Id", i2);
            jSONObject.put("SongIds", jSONArray);
            jSONObject.put(d.e.b.e.c.NAME, str);
            jSONObject.put("User", d.e.b.g.q.k().b());
            jSONObject.put("UserId", d.e.b.g.q.k().c());
            jSONObject.put("OpenId", d.e.b.g.q.k().f8059c.f3718b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        String jSONObject2 = jSONObject.toString();
        aVar.a("act", "update_list");
        aVar.a("data", com.duoduo.util.s0.c.h(jSONObject2));
        com.duoduo.util.q.a(d.e.b.c.z(), aVar, new g0(i2));
    }
}
