package d.e.d;

import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.shoujiduoduo.dj.R;
import d.e.b.g.n;
import d.e.d.h1.e;
import java.util.ArrayList;
import java.util.TreeSet;

/* compiled from: SelLocalSongDirFragment.java */
/* loaded from: classes.dex */
public class h0 extends e {
    private g0 B0;
    private ListView C0;

    /* compiled from: SelLocalSongDirFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            o.b(h0.this.b());
        }
    }

    public h0() {
        this.f0 = "选择本地文件中的歌曲";
    }

    private void E0() {
        TreeSet<String> a2 = n.h().a();
        if (a2.size() > 0) {
            this.B0.c(new ArrayList(a2));
        }
    }

    public static h0 F0() {
        return new h0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.e.d.h1.e
    public void d(View view) {
        super.d(view);
        view.findViewById(R.id.back_btn).setOnClickListener(new a());
        this.C0 = (ListView) view.findViewById(R.id.data_view);
        this.B0 = new g0(b());
        this.C0.setAdapter((ListAdapter) this.B0);
        E0();
    }

    @Override // d.e.d.h1.e
    protected int z0() {
        return R.layout.fragment_sel_local_song_dir;
    }
}
