package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.duoduo.util.g;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.v0.a.c.c;
import java.util.ArrayList;

/* compiled from: UserSongAdapter.java */
/* loaded from: classes.dex */
public class s0 extends d.e.d.v0.a.a<r> implements View.OnCreateContextMenuListener {

    /* renamed from: i  reason: collision with root package name */
    private int f9049i;

    /* renamed from: j  reason: collision with root package name */
    private b f9050j;

    /* compiled from: UserSongAdapter.java */
    /* loaded from: classes.dex */
    class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f9051a;

        a(int i2) {
            this.f9051a = i2;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (s0.this.f9050j == null) {
                return true;
            }
            s0.this.f9050j.a(menuItem, this.f9051a);
            return true;
        }
    }

    /* compiled from: UserSongAdapter.java */
    /* loaded from: classes.dex */
    interface b {
        void a(MenuItem menuItem, int i2);
    }

    public s0(FragmentActivity fragmentActivity, int i2) {
        super(fragmentActivity, R.layout.list_item_usong, new ArrayList());
        this.f9049i = i2;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int intValue = ((Integer) view.getTag()).intValue();
        contextMenu.setHeaderTitle(f(intValue).f3688b);
        contextMenu.add(g.CONTEXT_MENU_OFFLINE).setOnMenuItemClickListener(new a(intValue));
    }

    public void a(b bVar) {
        this.f9050j = bVar;
    }

    public void a(c cVar, r rVar, int i2) {
        cVar.c(R.id.list_is_playing, e.x().c(rVar.f3687a));
        cVar.a(R.id.list_song_name, (i2 + 1) + " " + rVar.f3688b);
        int i3 = rVar.y;
        boolean z = true;
        if (i3 > 1) {
            cVar.c(R.id.list_song_rcmd, R.drawable.ic_rcmd);
        } else if (i3 == 1) {
            cVar.c(R.id.list_song_rcmd, R.drawable.ic_new);
        }
        cVar.c(R.id.list_song_rcmd, rVar.y >= 1);
        if (rVar.t != 5) {
            z = false;
        }
        cVar.c(R.id.list_song_crtype, z);
        com.duoduo.util.u0.b.b(rVar.h(), (ImageView) cVar.c(R.id.list_song_cover), R.drawable.song_cover_loading, R.drawable.default_song_cover_m);
        cVar.a(R.id.list_song_user, rVar.f3691e);
        cVar.a(R.id.list_song_hot, rVar.f());
        cVar.a(R.id.list_song_duration, rVar.d());
        cVar.C().setTag(Integer.valueOf(i2));
    }

    @Override // d.e.d.v0.a.b
    public void a(c cVar, View view) {
        super.a(cVar, view);
        if (q.k().f8059c != null && q.k().f8059c.f3717a == this.f9049i) {
            view.setOnCreateContextMenuListener(this);
        }
    }
}
