package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.shoujiduoduo.dj.R;
import j.a.e.a.d;

/* compiled from: MiniPlaylistAdapter.java */
/* loaded from: classes.dex */
class w extends d.e.d.h1.b<r> {

    /* compiled from: MiniPlaylistAdapter.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r f9201a;

        a(r rVar) {
            this.f9201a = rVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.x().c(this.f9201a.f3687a)) {
                e.x().s();
            }
            e.x().a(this.f9201a.f3687a);
            w.this.c(e.x().i());
            e.x().b(e.x().i());
        }
    }

    /* compiled from: MiniPlaylistAdapter.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        View f9203a;

        /* renamed from: b  reason: collision with root package name */
        TextView f9204b;

        /* renamed from: c  reason: collision with root package name */
        TextView f9205c;

        /* renamed from: d  reason: collision with root package name */
        View f9206d;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        r item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_miniplaylist, viewGroup, false);
            bVar = new b(null);
            bVar.f9203a = view.findViewById(R.id.list_is_playing);
            bVar.f9204b = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f9205c = (TextView) view.findViewById(R.id.list_playing_position);
            bVar.f9206d = view.findViewById(R.id.list_song_delete);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        bVar.f9206d.setOnClickListener(new a(item));
        if (e.x().c(item.f3687a)) {
            bVar.f9205c.setVisibility(4);
            bVar.f9203a.setVisibility(0);
            bVar.f9204b.setTextColor(d.e().a(R.color.mine_list_item_title_playing));
        } else {
            bVar.f9205c.setVisibility(0);
            bVar.f9203a.setVisibility(4);
            bVar.f9204b.setTextColor(d.e().a(R.color.mine_list_item_title));
        }
        bVar.f9204b.setText(item.m());
        TextView textView = bVar.f9205c;
        textView.setText((i2 + 1) + "");
        return view;
    }
}
