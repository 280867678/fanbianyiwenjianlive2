package d.e.d.g1;

import android.graphics.Color;
import android.support.v4.app.FragmentActivity;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.media.e;
import com.shoujiduoduo.dj.R;
import j.a.e.a.d;

/* compiled from: SelSongAdapter.java */
/* loaded from: classes.dex */
public class i extends d.e.d.h1.b<r> implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    private int f8475e = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SelSongAdapter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ImageView f8476a;

        /* renamed from: b  reason: collision with root package name */
        TextView f8477b;

        /* renamed from: c  reason: collision with root package name */
        TextView f8478c;

        /* renamed from: d  reason: collision with root package name */
        TextView f8479d;

        /* renamed from: e  reason: collision with root package name */
        TextView f8480e;

        /* renamed from: f  reason: collision with root package name */
        RadioButton f8481f;

        /* renamed from: g  reason: collision with root package name */
        View f8482g;

        private b() {
        }
    }

    public i(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    private void a(int i2, b bVar, r rVar) {
        if (e.x().c(rVar.f3687a)) {
            bVar.f8482g.setBackgroundColor(Color.parseColor("#30FFFFFF"));
            bVar.f8476a.setVisibility(0);
            bVar.f8477b.setVisibility(4);
            this.f8475e = i2;
            if (e.x().q()) {
                bVar.f8476a.setImageResource(R.drawable.download_pause_selector);
            } else {
                bVar.f8476a.setImageResource(R.drawable.download_start_selector);
            }
            bVar.f8478c.setTextColor(d.e().a(R.color.mine_list_item_title_playing));
            bVar.f8479d.setTextColor(d.e().a(R.color.mine_list_item_title));
            bVar.f8480e.setTextColor(d.e().a(R.color.mine_list_item_title));
        } else {
            bVar.f8482g.setBackgroundColor(0);
            bVar.f8476a.setVisibility(8);
            bVar.f8477b.setVisibility(0);
            bVar.f8478c.setTextColor(d.e().a(R.color.mine_list_item_title));
            bVar.f8479d.setTextColor(d.e().a(R.color.mine_list_item_sub_title));
            bVar.f8480e.setTextColor(d.e().a(R.color.mine_list_item_sub_title));
            if (this.f8475e == i2) {
                this.f8475e = -1;
            }
        }
        TextView textView = bVar.f8477b;
        textView.setText("" + (i2 + 1));
        if (rVar.y > 0) {
            bVar.f8478c.setText(Html.fromHtml(rVar.f3688b + "  <font color='#FF4500'>new</font>"));
        } else {
            bVar.f8478c.setText(rVar.f3688b);
        }
        bVar.f8479d.setText(rVar.b());
        bVar.f8480e.setText(rVar.d());
        r rVar2 = d.e.b.a.CurSelUploadSong;
        if (rVar2 == null || rVar2.f3687a != rVar.f3687a) {
            bVar.f8481f.setChecked(false);
        } else {
            bVar.f8481f.setChecked(true);
        }
        bVar.f8481f.setTag(Integer.valueOf(i2));
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        r item = getItem(i2);
        if (view == null) {
            view = this.f8639c.getLayoutInflater().inflate(R.layout.list_item_selsong, viewGroup, false);
            bVar = new b();
            bVar.f8476a = (ImageView) view.findViewById(R.id.list_is_playing);
            bVar.f8477b = (TextView) view.findViewById(R.id.list_song_index);
            bVar.f8478c = (TextView) view.findViewById(R.id.list_song_name);
            bVar.f8479d = (TextView) view.findViewById(R.id.list_song_info);
            bVar.f8480e = (TextView) view.findViewById(R.id.list_song_duration);
            bVar.f8481f = (RadioButton) view.findViewById(R.id.list_song_select);
            bVar.f8481f.setOnClickListener(this.f8637a);
            bVar.f8476a.setOnClickListener(this);
            bVar.f8482g = view;
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        a(i2, bVar, item);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i2) {
        if (i2 == this.f8475e) {
            return false;
        }
        return super.isEnabled(i2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.list_is_playing) {
            ImageView imageView = (ImageView) view;
            e.x().v();
            if (e.x().q()) {
                imageView.setImageResource(R.drawable.download_pause_selector);
            } else {
                imageView.setImageResource(R.drawable.download_start_selector);
            }
        }
    }
}
