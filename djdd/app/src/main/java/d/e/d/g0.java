package d.e.d;

import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.duoduo.util.f0;
import com.duoduo.util.n0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.k;
import i.b.a.c;

/* compiled from: SelLocalSongDirAdapter.java */
/* loaded from: classes.dex */
public class g0 extends d.e.d.h1.b<String> {

    /* compiled from: SelLocalSongDirAdapter.java */
    /* loaded from: classes.dex */
    class a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f8434a;

        a(String str) {
            this.f8434a = str;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            f0.b(this.f8434a, z);
            c.e().c(new k());
            if (z) {
                n0.a("该目录下的歌曲已添加到本地列表");
            } else {
                n0.a("该目录下的歌曲已从本地列表中移除");
            }
        }
    }

    /* compiled from: SelLocalSongDirAdapter.java */
    /* loaded from: classes.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f8436a;

        /* renamed from: b  reason: collision with root package name */
        CheckBox f8437b;

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public g0(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // d.e.d.h1.b, android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        b bVar;
        LayoutInflater layoutInflater = this.f8639c.getLayoutInflater();
        if (view == null) {
            view = layoutInflater.inflate(R.layout.item_local_song_dir, viewGroup, false);
            bVar = new b(null);
            bVar.f8436a = (TextView) view.findViewById(R.id.dir_tv);
            bVar.f8437b = (CheckBox) view.findViewById(R.id.dir_state_cb);
            view.setTag(bVar);
        } else {
            bVar = (b) view.getTag();
        }
        String str = (String) this.f8638b.get(i2);
        bVar.f8436a.setText(str);
        if (f0.a(str, false)) {
            bVar.f8437b.setChecked(true);
        } else {
            bVar.f8437b.setChecked(false);
        }
        bVar.f8437b.setOnCheckedChangeListener(new a(str));
        return view;
    }
}
