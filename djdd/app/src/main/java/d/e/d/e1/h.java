package d.e.d.e1;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.ImageView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.f0;
import com.duoduo.util.g;
import com.shoujiduoduo.dj.R;
import d.e.d.v0.a.c.c;
import java.util.ArrayList;

/* compiled from: SongMenuDetailAdapter.java */
/* loaded from: classes.dex */
public class h extends d.e.d.v0.a.a<r> {

    /* renamed from: i  reason: collision with root package name */
    private b f8357i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SongMenuDetailAdapter.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f8358a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f8359b;

        a(r rVar, int i2) {
            this.f8358a = rVar;
            this.f8359b = i2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (h.this.f8357i != null) {
                h.this.f8357i.a(this.f8358a, this.f8359b);
            }
        }
    }

    /* compiled from: SongMenuDetailAdapter.java */
    /* loaded from: classes.dex */
    interface b {
        void a(r rVar, int i2);
    }

    public h(FragmentActivity fragmentActivity) {
        super(fragmentActivity, R.layout.list_item_song_menu_detail, new ArrayList());
    }

    public void a(b bVar) {
        this.f8357i = bVar;
    }

    public void a(c cVar, r rVar, int i2) {
        int i3;
        cVar.c(R.id.list_is_playing, e.x().c(rVar.f3687a));
        cVar.a(R.id.list_song_name, (i2 + 1) + " " + rVar.f3688b);
        com.duoduo.util.u0.b.b(rVar.j(), (ImageView) cVar.c(R.id.list_song_cover), R.drawable.song_cover_loading, R.drawable.default_song_cover_m);
        cVar.a(R.id.list_song_user, rVar.f3691e);
        View C = cVar.C();
        C.setTag(Integer.valueOf(i2));
        if (e.x().c(rVar.f3687a)) {
            cVar.c(R.id.list_is_playing, true);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                i3 = this.f9174c.getResources().getColor(R.color.mine_list_item_bg_sel_classic);
            } else {
                i3 = this.f9174c.getResources().getColor(R.color.mine_list_item_bg_sel);
            }
            C.setBackgroundColor(i3);
        } else {
            cVar.c(R.id.list_is_playing, false);
            if (f0.a(g.SP_CUR_THEME_ID, 1) == 3) {
                C.setBackgroundResource(R.drawable.mine_item_bg_selector_classic);
            } else {
                C.setBackgroundResource(R.drawable.mine_item_bg_selector);
            }
        }
        cVar.a(R.id.iv_option, (View.OnClickListener) new a(rVar, i2));
    }
}
