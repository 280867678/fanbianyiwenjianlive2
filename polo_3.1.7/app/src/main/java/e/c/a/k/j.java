package e.c.a.k;

import android.app.Dialog;
import android.content.Context;
import com.blmvl.blvl.activity.BuyMemberActivity;
import e.c.a.k.p;
import me.pzyhe.gdlrup.R;

/* compiled from: CustomDialogUtil.java */
/* loaded from: classes.dex */
public class j {

    /* compiled from: CustomDialogUtil.java */
    /* loaded from: classes.dex */
    public static class a implements p.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f8580a;

        public a(Context context) {
            this.f8580a = context;
        }

        @Override // e.c.a.k.p.d
        public void a(Dialog dialog, String str) {
            BuyMemberActivity.a(this.f8580a);
        }

        @Override // e.c.a.k.p.b
        public void b() {
        }
    }

    public static void a(Context context) {
        p.a(context, context.getResources().getString(R.string.str_watch_live_tips), context.getResources().getString(R.string.str_wander), context.getResources().getString(R.string.str_buy_vip_now), new a(context));
    }
}
